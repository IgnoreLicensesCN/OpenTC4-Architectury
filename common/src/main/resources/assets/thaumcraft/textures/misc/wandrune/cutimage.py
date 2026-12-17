from pathlib import Path
from PIL import Image

src = Path("script.png")
out_dir = Path("./")
out_dir.mkdir(exist_ok=True)

tile_size = 16
with Image.open(src) as img:
    w, h = img.size
    for idx, x in enumerate(range(0, w, tile_size)):
        # 切出 [x, 0, x + tile_size, tile_size] 的正方形
        tile = img.crop((x, 0, x + tile_size, tile_size))
        tile.save(out_dir / f"script_{idx:02d}.png")
