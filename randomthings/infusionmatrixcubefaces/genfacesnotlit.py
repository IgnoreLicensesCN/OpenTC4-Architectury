import json
import math
import os
from pathlib import Path

from PIL import Image

faces = [
    Path("./particles") / filename for filename in os.listdir("./particles")
]
base = Path("base.png")
blackColor = (0x18,0x18,0x18)
purpleColor = (204,26,255)

def multiply_tint(
    base_rgba: Image.Image,
    rgb: tuple[int, int, int],
    alpha: float = 1.0,  # 0.0 ~ 1.0
) -> Image.Image:
    rgba = base_rgba.convert("RGBA")
    r_mul, g_mul, b_mul = (c / 255.0 for c in rgb)
    a_mul = max(0.0, min(1.0, alpha))

    r_ch, g_ch, b_ch, a_ch = rgba.split()

    r_out = r_ch.point(lambda p: round(p * r_mul))
    g_out = g_ch.point(lambda p: round(p * g_mul))
    b_out = b_ch.point(lambda p: round(p * b_mul))
    a_out = a_ch.point(lambda p: round(p * a_mul))

    return Image.merge("RGBA", (r_out, g_out, b_out, a_out))

def stack_vertical(images: list[Image.Image]) -> Image.Image:
    if not images:
        raise ValueError("images 不能为空")

    rgba_imgs = [im.convert("RGBA") for im in images]
    width = max(im.width for im in rgba_imgs)
    total_height = sum(im.height for im in rgba_imgs)

    out = Image.new("RGBA", (width, total_height), (0, 0, 0, 0))
    y = 0
    for im in rgba_imgs:
        out.paste(im, (0, y), im)
        y += im.height
    return out

baseImg = Image.open(base).convert("RGBA")

counter = 0
for face in faces:
    faceImg = multiply_tint(Image.open(face).convert("RGBA"),rgb=blackColor)

    combined = Image.alpha_composite(baseImg,faceImg)
    combined.save(f"./out_black/rune_{counter}_not_lit.png")

    coloredImages:list[Image.Image] = []
    for i in range(25):
        stoneWithBlack = Image.open(f"./out_black/rune_{counter}_not_lit.png")
        runeWithColor = multiply_tint(Image.open(face).convert("RGBA"),rgb=purpleColor,alpha=(math.sin((i + counter)/4.0)*0.1+0.2))
        coloredImages.append(Image.alpha_composite(stoneWithBlack,runeWithColor))
    stack_vertical(coloredImages).save(f"./out_black/rune_{counter}_lit.png")
    with open(f"./out_black/rune_{counter}_lit.png.mcmeta",mode="w+") as f:
        f.write(json.dumps({
  "animation": {
 "frametime": 2  }
}
))

    counter += 1