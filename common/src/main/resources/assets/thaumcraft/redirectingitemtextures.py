import json
from pathlib import Path


def is_target_model(data: object) -> bool:
    """严格判断 JSON 是否仅包含指定的键与值。"""
    if not isinstance(data, dict):
        return False
    if set(data.keys()) != {"parent", "textures"}:
        return False
    if data["parent"] != "minecraft:item/generated":
        return False

    textures = data["textures"]
    if not isinstance(textures, dict):
        return False
    if set(textures.keys()) != {"layer0"}:
        return False

    return "thaumcraft:item/" in textures["layer0"]


def build_png_index(textures_item_dir: Path) -> dict[str, list[Path]]:
    """扫描 textures/item 及其子目录，按文件名（不含扩展名）建立 PNG 索引。"""
    index: dict[str, list[Path]] = {}
    if not textures_item_dir.is_dir():
        return index

    for png_path in sorted(textures_item_dir.rglob("*.png")):
        if png_path.is_file():
            index.setdefault(png_path.stem, []).append(png_path)
    return index


def main() -> None:
    base_dir = Path(__file__).resolve().parent
    models_item_dir = base_dir / "models" / "item"
    textures_item_dir = base_dir / "textures" / "item"

    if not models_item_dir.is_dir():
        print(f"未找到目录: {models_item_dir}")
        return

    png_index = build_png_index(textures_item_dir)
    updated_count = 0

    for json_path in sorted(models_item_dir.rglob("*.json")):
        if not json_path.is_file():
            continue

        try:
            raw_text = json_path.read_text(encoding="utf-8")
            data = json.loads(raw_text)
        except (OSError, json.JSONDecodeError) as exc:
            print(f"跳过无法读取的 JSON ({json_path}): {exc}")
            continue

        if not is_target_model(data):
            continue

        matches = png_index.get(json_path.stem, [])
        if not matches:
            continue

        chosen_png = matches[0]
        if len(matches) > 1:
            rel_list = [p.relative_to(textures_item_dir).as_posix() for p in matches]
            print(f"警告: {json_path.stem}.png 找到多个匹配 {rel_list}，使用第一个: {rel_list[0]}")

        rel_no_ext = chosen_png.relative_to(textures_item_dir).with_suffix("").as_posix()
        data["textures"]["layer0"] = f"thaumcraft:item/{rel_no_ext}"

        json_path.write_text(
            json.dumps(data, indent=2, ensure_ascii=False) + "\n",
            encoding="utf-8",
            )
        updated_count += 1
        print(f"已更新: {json_path.relative_to(base_dir)} -> thaumcraft:item/{rel_no_ext}")

    print(f"处理完成，共更新 {updated_count} 个模型文件。")


if __name__ == "__main__":
    main()