from pathlib import Path
from tree_sitter import Language, Parser
import tree_sitter_java as tsjava

FROM = Path("./from")
OUT_MIXIN = Path("./out/mixin")
OUT_INJ = Path("./out/injection")
INJ_PKG = "com.linearity.opentc4.mixininjections.client.block"

parser = Parser(Language(tsjava.language()))


def text_of(node, src: bytes) -> str:
    return src[node.start_byte : node.end_byte].decode("utf-8")


def find_node(node, kind: str):
    if node.type == kind:
        return node
    for child in node.children:
        found = find_node(child, kind)
        if found:
            return found
    return None


def process_file(path: Path):
    src = path.read_bytes()
    tree = parser.parse(src)
    root = tree.root_node

    cls = find_node(root, "class_declaration")
    if not cls:
        return
    cls_name_node = cls.child_by_field_name("name")
    if not cls_name_node:
        return
    cls_name = text_of(cls_name_node, src)
    if not cls_name.endswith("Mixin"):
        return

    body_node = cls.child_by_field_name("body")
    if not body_node:
        return

    target_method = None
    for child in body_node.children:
        if child.type == "method_declaration":
            name_node = child.child_by_field_name("name")
            if name_node and text_of(name_node, src) == "animateTick":
                target_method = child
                break
    if not target_method:
        return

    m_body = target_method.child_by_field_name("body")
    if not m_body:
        return

    # 方法体去掉最外层 { 和 }
    inner_body = src[m_body.start_byte + 1 : m_body.end_byte - 1].decode("utf-8")

    # 往前顺带吞掉紧邻的 marker_annotation（如 @Override）和多余空行
    cut_start = target_method.start_byte
    prev = target_method.prev_sibling
    while prev and prev.type in ("marker_annotation", "annotation"):
        cut_start = prev.start_byte
        prev = prev.prev_sibling

    cut_end = target_method.end_byte
    if cut_end < len(src) and src[cut_end : cut_end + 1] == b"\n":
        cut_end += 1

    # new_mixin = (src[:cut_start] + src[cut_end:]).decode("utf-8")

    imports = "\n".join(
        text_of(c, src) for c in root.children if c.type == "import_declaration"
    )

    base = cls_name[:-5]
    inj_name = f"{base}Injection"
    new_inj = (
        f"package {INJ_PKG};\n\n"
        f"{imports}\n\n"
        f"@Environment(EnvType.CLIENT)\n"
        f"public class {inj_name} {{\n"
        f"    public static void animateTick({base} block, BlockState blockState, Level world, BlockPos blockPos, RandomSource randomSource) {{{inner_body}}}\n"
        f"}}\n"
    )

    forward_call = (
        "    @Override\n"
        "    public void animateTick(BlockState blockState, Level level, BlockPos blockPos, RandomSource random) {\n"
        f"        {inj_name}.animateTick(({base}) (Object) this, blockState, level, blockPos, random);\n"
        "    }\n"
    )
    params = target_method.child_by_field_name("parameters")
    param_names = []
    if params:
        for child in params.children:
            if child.type == "formal_parameter":
                name_node = child.child_by_field_name("name")
                if name_node:
                    param_names.append(text_of(name_node, src))

    # 兜底，防止签名异常
    p_state, p_level, p_pos, p_rand = (param_names + ["blockState", "level", "blockPos", "random"])[:4]

    forward_call = (
        "    @Override\n"
        f"    public void animateTick(BlockState {p_state}, Level {p_level}, BlockPos {p_pos}, RandomSource {p_rand}) {{\n"
        f"        {inj_name}.animateTick(({base}) (Object) this, {p_state}, {p_level}, {p_pos}, {p_rand});\n"
        "    }\n"
    )

    new_inj = (
        f"package {INJ_PKG};\n\n"
        f"{imports}\n\n"
        f"@Environment(EnvType.CLIENT)\n"
        f"public class {inj_name} {{\n"
        f"    public static void animateTick({base} block, BlockState {p_state}, Level {p_level}, BlockPos {p_pos}, RandomSource {p_rand}) {{{inner_body}}}\n"
        f"}}\n"
    )
    new_mixin = (src[:cut_start] + forward_call.encode("utf-8") + src[cut_end:]).decode("utf-8")

    OUT_MIXIN.mkdir(parents=True, exist_ok=True)
    OUT_INJ.mkdir(parents=True, exist_ok=True)
    (OUT_MIXIN / f"{cls_name}.java").write_text(new_mixin.replace("\r\n", "\n").replace("\r", ""), encoding="utf-8")
    (OUT_INJ / f"{inj_name}.java").write_text(new_inj.replace("\r\n", "\n").replace("\r", ""), encoding="utf-8")


for p in FROM.rglob("*.java"):
    process_file(p)
