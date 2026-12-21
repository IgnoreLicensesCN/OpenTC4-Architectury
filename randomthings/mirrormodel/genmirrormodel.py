from pathlib import Path
from PIL import Image

# ==================== 常量配置（按需修改） ====================
OUTER_PATH = Path("item_mirror_frame.png")      # 外层图（需带透明通道/镂空）
INNER_PATH = Path("mirror_pane.png")      # 内层图
OUT_OBJ_PATH = Path("item_mirror_model.obj")

AXIS = "z"                                 # "z" 贴墙向后挤出；"y" 垂直向下挤出
SCALE = 1                             # 全局缩放（例如 1/16 方块；原尺寸填 1.0）
OUTER_HEIGHT = 0.0625                       # 外层柱高（缩放前单位）
INNER_HEIGHT = 0.0625/2                      # 内层柱高（缩放前单位）
INNER_OFFSET = 0.02                        # 内层相对起点的偏移（缩放前单位）
MAX_HEIGHT = 0.25                          # 柱高上限保护（防止填错变巨柱）
ALPHA_THRESHOLD = 16                       # 透明判定阈值 (0~255)
MERGE_HORIZONTAL = True                    # True: 同行连续像素合并成条，减少面数
# ============================================================


def clamp_height(h: float) -> float:
    return max(0.0, min(h, MAX_HEIGHT))


def build_pillar_obj():
    outer_img = Image.open(OUTER_PATH).convert("RGBA")
    inner_img = Image.open(INNER_PATH).convert("RGBA")

    if outer_img.size != inner_img.size:
        inner_img = inner_img.resize(outer_img.size, Image.Resampling.NEAREST)

    w, h = outer_img.size
    outer_px = outer_img.load()
    inner_px = inner_img.load()

    outer_h = clamp_height(OUTER_HEIGHT)
    inner_h = clamp_height(INNER_HEIGHT)
    inner_off = clamp_height(INNER_OFFSET)

    vertices = []
    uvs = []
    lines = [
        "# Generated from mirror PNG alpha masks",
        f"# Size: {w}x{h}, AXIS={AXIS}, SCALE={SCALE}, MERGE_HORIZONTAL={MERGE_HORIZONTAL}",
        "",
    ]

    def add_uv(u0, v0, u1, v1):
        base = len(uvs) + 1
        uvs.extend([(u0, v0), (u1, v0), (u1, v1), (u0, v1)])
        return base, base + 1, base + 2, base + 3

    def to_xyz(x, y, d):
        sx, sy, sd = x * SCALE, y * SCALE, d * SCALE
        if AXIS == "z":
            return (sx, sy, sd)
        if AXIS == "y":
            return (sx, -sd, sy)
        raise ValueError("AXIS must be 'z' or 'y'")

    def emit_box(x0, y0, x1, y1, d0, d1, uv_rect):
        u0, v0, u1, v1 = uv_rect
        t0, t1, t2, t3 = add_uv(u0, v0, u1, v1)

        corners = [
            to_xyz(x0, y0, d0),
            to_xyz(x1, y0, d0),
            to_xyz(x1, y1, d0),
            to_xyz(x0, y1, d0),
            to_xyz(x0, y0, d1),
            to_xyz(x1, y0, d1),
            to_xyz(x1, y1, d1),
            to_xyz(x0, y1, d1),
        ]
        v_base = len(vertices) + 1
        vertices.extend(corners)
        v = [v_base + i for i in range(8)]

        faces = [
            (v[0], v[1], v[2], v[3]),
            (v[5], v[4], v[7], v[6]),
            (v[4], v[0], v[3], v[7]),
            (v[1], v[5], v[6], v[2]),
            (v[3], v[2], v[6], v[7]),
            (v[4], v[5], v[1], v[0]),
        ]
        for a, b, c, d in faces:
            lines.append(f"f {a}/{t0} {b}/{t1} {c}/{t2} {d}/{t3}")

    def emit_layer(img_px, group_name, d_start, d_end):
        lines.append(f"g {group_name}")
        for py in range(h):
            px = 0
            while px < w:
                if img_px[px, py][3] < ALPHA_THRESHOLD:
                    px += 1
                    continue

                start_x = px
                px += 1
                if MERGE_HORIZONTAL:
                    while px < w and img_px[px, py][3] >= ALPHA_THRESHOLD:
                        px += 1

                x0 = start_x / w
                x1 = px / w
                y1 = 1.0 - (py / h)
                y0 = 1.0 - ((py + 1) / h)
                uv_rect = (x0, y0, x1, y1)
                emit_box(x0, y0, x1, y1, d_start, d_end, uv_rect)
        lines.append("")

    emit_layer(outer_px, "outer_pillar", 0.0, outer_h)
    emit_layer(inner_px, "inner_pillar", inner_off, inner_off + inner_h)

    header = []
    for vx, vy, vz in vertices:
        header.append(f"v {vx:.6f} {vy:.6f} {vz:.6f}")
    for u, v in uvs:
        header.append(f"vt {u:.6f} {v:.6f}")

    OUT_OBJ_PATH.write_text("\n".join(header + lines) + "\n", encoding="utf-8")


if __name__ == "__main__":
    build_pillar_obj()