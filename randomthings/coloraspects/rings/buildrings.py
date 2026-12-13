from pathlib import Path
from PIL import Image

try:
    from coloraspects import aspect_color_mapping
except ImportError:
    import sys
    sys.path.insert(0, str(Path(__file__).resolve().parent.parent))
    from coloraspects import aspect_color_mapping


def multiply_tint(base_rgba: Image.Image, rgb: tuple[int, int, int]) -> Image.Image:
    """对 RGBA 图像应用 MC 颜色乘积算法，并保持 Alpha 通道不变。"""
    r_mul, g_mul, b_mul = (c / 255.0 for c in rgb)
    r_ch, g_ch, b_ch, a_ch = base_rgba.split()

    r_out = r_ch.point(lambda p: round(p * r_mul))
    g_out = g_ch.point(lambda p: round(p * g_mul))
    b_out = b_ch.point(lambda p: round(p * b_mul))

    return Image.merge("RGBA", (r_out, g_out, b_out, a_ch))


def iter_aspect_colors(mapping: object):
    """兼容 dict 或 (aspectName, color) 可迭代对象。"""
    if isinstance(mapping, dict):
        return mapping.items()
    return mapping


def main() -> None:
    base_dir = Path(__file__).resolve().parent
    src_path = base_dir / "bauble_ring_iron.png"
    base_img = Image.open(src_path).convert("RGBA")

    raw_mapping = aspect_color_mapping.PRIMAL_ASPECTS_TO_COLORS

    for aspect_name, color in iter_aspect_colors(raw_mapping):
        tinted = multiply_tint(base_img, color)
        # 注意：原示例里有一个多余的右括号 ")"，这里修正为标准文件名；如需保留可改回
        file_name = f"{aspect_name}_apprentices_ring.png"
        out_path = base_dir / file_name
        tinted.save(out_path, format="PNG")
        print(f"已生成: {out_path.name}")


if __name__ == "__main__":
    main()