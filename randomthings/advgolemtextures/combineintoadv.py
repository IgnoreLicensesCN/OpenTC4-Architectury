from pathlib import Path
from PIL import Image


def main() -> None:
    base_dir = Path(__file__).resolve().parent
    basic_dir = base_dir / "basic"
    output_dir = base_dir / "advanced"
    overlay_path = base_dir / "hell_bat_focus.png"#"golem_over_adv.png"

    output_dir.mkdir(parents=True, exist_ok=True)

    overlay = Image.open(overlay_path).convert("RGBA")

    for src_path in sorted(basic_dir.glob("*.png")):
        if not src_path.is_file():
            continue

        base_img = Image.open(src_path).convert("RGBA")

        # 若叠加层尺寸与底图不一致，则缩放到与底图相同尺寸
        current_overlay = (
            overlay.resize(base_img.size, Image.Resampling.NEAREST)
            if overlay.size != base_img.size
            else overlay
        )

        # 按 Alpha 通道将 golem_over_adv.png 叠加在底图上
        combined = Image.alpha_composite(base_img, current_overlay)

        out_path = output_dir / f"advanced_{src_path.name}"
        combined.save(out_path, format="PNG")
        print(f"已生成: {out_path.relative_to(base_dir)}")


if __name__ == "__main__":
    main()