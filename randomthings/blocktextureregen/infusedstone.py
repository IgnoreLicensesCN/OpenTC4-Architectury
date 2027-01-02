import json
import shutil
from pathlib import Path
from PIL import Image
from aspects import primals


def tint_rgb(val: int, tint: int) -> int:
    return round(val * tint / 255)


def preprocess_infused_stone_animation(
    inner_path: str,
    outer_path: str,
    out_dir: str,
    rgb: tuple[int, int, int],
    filename: str,
    mcmeta_path: str | None = None,
    frametime: int = 2,
) -> None:
    out_path = Path(out_dir)
    out_path.mkdir(parents=True, exist_ok=True)

    outer = Image.open(outer_path).convert("RGBA")
    frame_size = outer.size

    inner_raw = Image.open(inner_path).convert("RGBA")
    iw, ih = inner_raw.size

    frame_count = max(1, ih // iw) if iw > 0 and ih >= iw else 1

    r_tint, g_tint, b_tint = rgb
    composited_frames: list[Image.Image] = []

    for i in range(frame_count):
        top = i * iw
        bottom = top + iw if ih >= iw else ih
        frame_img = inner_raw.crop((0, top, iw, bottom)).resize(frame_size, Image.Resampling.NEAREST)

        tinted_px = []
        for r, g, b, a in frame_img.getdata():
            if a == 0:
                tinted_px.append((0, 0, 0, 0))
            else:
                tinted_px.append((
                    tint_rgb(r, r_tint),
                    tint_rgb(g, g_tint),
                    tint_rgb(b, b_tint),
                    a,
                ))

        tinted_inner = Image.new("RGBA", frame_size)
        tinted_inner.putdata(tinted_px)

        combined_frame = Image.alpha_composite(outer, tinted_inner)
        composited_frames.append(combined_frame)

    w, h = frame_size
    sheet = Image.new("RGBA", (w, h * len(composited_frames)))
    for idx, f_img in enumerate(composited_frames):
        sheet.paste(f_img, (0, idx * h))

    out_png = out_path / filename
    sheet.save(out_png)

    out_mcmeta = out_png.with_suffix(out_png.suffix + ".mcmeta")
    if mcmeta_path and Path(mcmeta_path).exists():
        shutil.copyfile(mcmeta_path, out_mcmeta)
    else:
        out_mcmeta.write_text(
            json.dumps({"animation": {"frametime": frametime}}, indent=2),
            encoding="utf-8",
        )


def write_block_assets(
    assets_root: str,
    namespace: str,
    block_id: str,
) -> None:
    base = Path(assets_root) / "assets" / namespace
    blockstates_dir = base / "blockstates"
    block_models_dir = base / "models" / "block" / "infused_stones"
    item_models_dir = base / "models" / "item"

    blockstates_dir.mkdir(parents=True, exist_ok=True)
    block_models_dir.mkdir(parents=True, exist_ok=True)
    item_models_dir.mkdir(parents=True, exist_ok=True)

    model_ref = f"{namespace}:block/infused_stones/{block_id}"

    # 1. blockstates/<id>.json
    blockstate_json = {
        "variants": {
            "": {"model": model_ref}
        }
    }
    (blockstates_dir / f"{block_id}.json").write_text(
        json.dumps(blockstate_json, indent=2),
        encoding="utf-8",
    )

    # 2. models/block/<id>.json
    block_model_json = {
        "parent": "minecraft:block/cube_all",
        "textures": {
            "all": model_ref
        },
    }
    (block_models_dir / f"{block_id}.json").write_text(
        json.dumps(block_model_json, indent=2),
        encoding="utf-8",
    )

    # 3. models/item/<id>.json
    item_model_json = {
        "parent": model_ref
    }
    (item_models_dir / f"{block_id}.json").write_text(
        json.dumps(item_model_json, indent=2),
        encoding="utf-8",
    )


if __name__ == "__main__":
    namespace = "thaumcraft"
    out_dir = Path("./output_assets")
    textures_out_dir = out_dir / "assets" / namespace / "textures" / "block" / "infused_stones"

    for p in primals:
        block_id = f"deepslate_{p[0].lower()}_infused_stone"
        filename = f"deepslate_{block_id}.png"

        raw_color = p[2]
        if isinstance(raw_color, int):
            rgb_tuple = ((raw_color >> 16) & 0xFF, (raw_color >> 8) & 0xFF, raw_color & 0xFF)
        else:
            rgb_tuple = raw_color

        preprocess_infused_stone_animation(
            inner_path="textures/infused_stone_inner.png",
            outer_path="textures/deepslate.png",
            out_dir=str(textures_out_dir),
            rgb=rgb_tuple,
            filename=filename,
            mcmeta_path="textures/infused_stone_inner.png.mcmeta",
            frametime=2,
        )

        # 直接在循环末尾生成 blockstate、block model 和 item model
        write_block_assets(
            assets_root=str(out_dir),
            namespace=namespace,
            block_id=block_id,
        )