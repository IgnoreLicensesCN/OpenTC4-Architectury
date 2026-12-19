import json
import math
import random
from pathlib import Path

try:
    from PIL import Image
    HAS_PIL = True
except ImportError:
    HAS_PIL = False

CRYSTAL_VARIANTS = [
    ("air",     0, 0xFFFF7E),
    ("fire",    1, 0xFF3C01),
    ("water",   2, 0x0090FF),
    ("earth",   3, 0x00A000),
    ("order",   4, 0xEECCFF),
    ("entropy", 5, 0x555577),
    ("mixed",   6, 0x555577),
]

SCALE = 0.0625 / 2
TEX_W, TEX_H = 64.0, 32.0

BOX = (-16.0, -16.0, 0.0, 16, 16, 16)
PIVOT = (0.0, 32.0, 0.0)
MODEL_ROT = (0.7071, 0.0, 0.7071)  # XYZ Euler (radians)


def mul_mat4(a, b):
    return [
        [sum(a[i][k] * b[k][j] for k in range(4)) for j in range(4)]
        for i in range(4)
    ]


def apply_mat4(m, v):
    x, y, z = v
    nx = m[0][0] * x + m[0][1] * y + m[0][2] * z + m[0][3]
    ny = m[1][0] * x + m[1][1] * y + m[1][2] * z + m[1][3]
    nz = m[2][0] * x + m[2][1] * y + m[2][2] * z + m[2][3]
    w = m[3][0] * x + m[3][1] * y + m[3][2] * z + m[3][3]
    return (nx / w, ny / w, nz / w)


def mat_translate(tx, ty, tz):
    return [
        [1, 0, 0, tx],
        [0, 1, 0, ty],
        [0, 0, 1, tz],
        [0, 0, 0, 1],
    ]


def mat_scale(sx, sy, sz):
    return [
        [sx, 0, 0, 0],
        [0, sy, 0, 0],
        [0, 0, sz, 0],
        [0, 0, 0, 1],
    ]


def mat_rot_xyz(rx, ry, rz):
    cx, sx = math.cos(rx), math.sin(rx)
    cy, sy = math.cos(ry), math.sin(ry)
    cz, sz = math.cos(rz), math.sin(rz)
    mx = [[1, 0, 0, 0], [0, cx, -sx, 0], [0, sx, cx, 0], [0, 0, 0, 1]]
    my = [[cy, 0, sy, 0], [0, 1, 0, 0], [-sy, 0, cy, 0], [0, 0, 0, 1]]
    mz = [[cz, -sz, 0, 0], [sz, cz, 0, 0], [0, 0, 1, 0], [0, 0, 0, 1]]
    return mul_mat4(mz, mul_mat4(my, mx))


def orientation_matrix(ori: int):
    deg = math.radians
    if ori == 0:
        return mul_mat4(mat_translate(0.5, 1.3, 0.5), mat_rot_xyz(deg(180), 0, 0))
    if ori == 1:
        return mat_translate(0.5, -0.3, 0.5)
    if ori == 2:
        return mul_mat4(mat_translate(0.5, 0.5, 1.3), mat_rot_xyz(deg(-90), 0, 0))
    if ori == 3:
        return mul_mat4(mat_translate(0.5, 0.5, -0.3), mat_rot_xyz(deg(90), 0, 0))
    if ori == 4:
        return mul_mat4(mat_translate(1.3, 0.5, 0.5), mat_rot_xyz(0, 0, deg(90)))
    if ori == 5:
        return mul_mat4(mat_translate(-0.3, 0.5, 0.5), mat_rot_xyz(0, 0, deg(-90)))
    return mat_translate(0.5, 0.0, 0.5)


def color_to_rgb_220(rgb_int: int, denom: float = 220.0):
    r = min(1.0, ((rgb_int >> 16) & 0xFF) / denom)
    g = min(1.0, ((rgb_int >> 8) & 0xFF) / denom)
    b = min(1.0, (rgb_int & 0xFF) / denom)
    return (r, g, b)


def tint_texture(src_path: Path, dst_path: Path, rgb_int: int, denom: float = 220.0):
    if not HAS_PIL or not src_path.exists():
        return
    img = Image.open(src_path).convert("RGBA")
    r_mul, g_mul, b_mul = color_to_rgb_220(rgb_int, denom)
    px = img.load()
    w, h = img.size
    for y in range(h):
        for x in range(w):
            r, g, b, a = px[x, y]
            px[x, y] = (
                min(255, int(r * r_mul)),
                min(255, int(g * g_mul)),
                min(255, int(b * b_mul)),
                a,
            )
    img.save(dst_path)


def normalize_to_y_axis_origin(verts, y_offset: float = 0.0):
    xs = [v[0] for v in verts]
    ys = [v[1] for v in verts]
    zs = [v[2] for v in verts]

    cx = 0.5 * (min(xs) + max(xs))
    cz = 0.5 * (min(zs) + max(zs))
    min_y = min(ys)

    return [
        (x - cx + 0.5, y - min_y + y_offset, z - cz + 0.5)
        for (x, y, z) in verts
    ]


def build_cluster(
    prefix: str,
    # out_dir: Path,
    base_tex: Path,
    md: int = 6,
    ori: int = 1,
    seed: int = 42,
    denom: float = 220.0,
    flip_y_for_blender: bool = False,
):
    out_model_path_name = f"models/block/crystals/{prefix}_crystal_cluster/"
    out_model_dir = Path(f"./{out_model_path_name}")
    out_model_dir.mkdir(parents=True, exist_ok=True)
    out_texture_path_name = f"block/crystals/{prefix}_crystal_cluster/"
    out_texture_dir = Path(f"./textures/{out_texture_path_name}")
    out_texture_dir.mkdir(parents=True,exist_ok=True)
    out_block_state_dir = Path(f"./blockstates/")
    out_block_state_dir.mkdir(parents=True,exist_ok=True)
    rng = random.Random(seed)

    x0, y0, z0, x1, y1, z1 = BOX
    corners = [
        (x0, y0, z0), (x1, y0, z0), (x1, y1, z0), (x0, y1, z0),
        (x0, y0, z1), (x1, y0, z1), (x1, y1, z1), (x0, y1, z1),
    ]
    faces = [
        (0, 1, 2, 3), (5, 4, 7, 6), (4, 0, 3, 7),
        (1, 5, 6, 2), (3, 2, 6, 7), (4, 5, 1, 0),
    ]

    def uv(u, v):
        return (u / TEX_W, 1.0 - v / TEX_H)

    uv_quad = [uv(0, 0), uv(16, 0), uv(16, 16), uv(0, 16)]

    base_color = CRYSTAL_VARIANTS[5][2] if md == 6 else CRYSTAL_VARIANTS[md][2]
    specs = []
    a1_0 = (rng.random() - rng.random()) * 5.0
    a2_0 = (rng.random() - rng.random()) * 5.0
    specs.append(("crystal_0", a1_0, a2_0, 1.1, base_color, rng.random(), rng.random(), rng.random()))

    for a in range(1, 6):
        if md == 6:
            c_int = CRYSTAL_VARIANTS[a - 1][2]  # air, fire, water, earth, order
        else:
            c_int = base_color
        angle1 = rng.randrange(36) + 72 * a
        angle2 = 15 + rng.randrange(15)
        specs.append((f"crystal_{a}", float(angle1), float(angle2), 0.8, c_int, rng.random(), rng.random(), rng.random()))

    ori_mat = orientation_matrix(ori)
    model_mat = mul_mat4(
        mat_translate(PIVOT[0] * SCALE, PIVOT[1] * SCALE, PIVOT[2] * SCALE),
        mul_mat4(mat_rot_xyz(*MODEL_ROT), mat_scale(SCALE, SCALE, SCALE)),
    )

    stem = f"{prefix}_crystal_cluster"
    mtl_filename = f"{stem}.mtl"
    obj_filename = f"{stem}.obj"
    model_json_filename = f"{stem}.json"

    mtl_lines = []
    part_entries = []
    all_verts = []

    for name, a1, a2, size, c_int, rf0, rf1, rf2 in specs:
        sx = (0.15 + rf0 * 0.075) * size
        sy = (0.50 + rf1 * 0.100) * size
        sz = (0.15 + rf2 * 0.050) * size

        inst_mat = mul_mat4(
            ori_mat,
            mul_mat4(
                mat_rot_xyz(0.0, math.radians(a1), 0.0),
                mul_mat4(mat_rot_xyz(math.radians(a2), 0.0, 0.0), mat_scale(sx, sy, sz)),
            ),
        )
        full_mat = mul_mat4(inst_mat, model_mat)

        tex_name = f"{name}.png"#f"{name}_{c_int:06X}.png"
        tint_texture(base_tex, out_texture_dir / tex_name, c_int, denom=denom)

        mtl_name = f"mat_{name}" # f"mat_{name}_{c_int:06X}"
        r, g, b = color_to_rgb_220(c_int, denom=denom)
        used_tex = tex_name if (out_texture_dir / tex_name).exists() else base_tex.name
        mtl_lines += [
            f"newmtl {mtl_name}",
            f"Kd 1.0000 1.0000 1.0000",
            f"d 0.6000",
            # f"Kd {r:.4f} {g:.4f} {b:.4f}",
            f"map_Kd thaumcraft:{out_texture_path_name}{used_tex.replace(".png","")}",
            "",
        ]

        part_verts = []
        for c in corners:
            vx, vy, vz = apply_mat4(full_mat, c)
            if flip_y_for_blender:
                vy = -vy
            part_verts.append((vx, vy, vz))

        v_start = len(all_verts)
        all_verts.extend(part_verts)
        part_entries.append((name, mtl_name, v_start))

    all_verts = normalize_to_y_axis_origin(all_verts, y_offset=0.0)

    obj_lines = [f"mtllib {mtl_filename}"]
    for vx, vy, vz in all_verts:
        obj_lines.append(f"v {vx:.6f} {vy:.6f} {vz:.6f}")

    vt_offset = 0
    for name, mtl_name, v_start in part_entries:
        obj_lines.append(f"g {name}")
        obj_lines.append(f"usemtl {mtl_name}")

        for u, v in uv_quad:
            obj_lines.append(f"vt {u:.6f} {v:.6f}")

        for a, b_idx, c_idx, d in faces:
            v1, v2, v3, v4 = [v_start + i + 1 for i in (a, d, c_idx, b_idx)]
            t1, t2, t3, t4 = [vt_offset + i + 1 for i in (0, 3, 2, 1)]
            obj_lines.append(f"f {v1}/{t1} {v2}/{t2} {v3}/{t3} {v4}/{t4}")

        vt_offset += 4

    (out_model_dir / obj_filename).write_text("\n".join(obj_lines), encoding="utf-8")
    (out_model_dir / mtl_filename).write_text("\n".join(mtl_lines), encoding="utf-8")
    model_path = f"thaumcraft:block/crystals/{stem}/{stem}"
    (out_block_state_dir / model_json_filename).write_text(
        json.dumps(
            {
                "variants": {
                    "facing=north": {"model": model_path, "x": 90},
                    "facing=east": {"model": model_path, "x": 90, "y": 90},
                    "facing=south": {"model": model_path, "x": 90, "y": 180},
                    "facing=west": {"model": model_path, "x": 90, "y": 270},
                    "facing=up": {"model": model_path},
                    "facing=down": {"model": model_path, "x": 180},
                }
            },
            indent=2,
        ),
        encoding="utf-8",
    )
    (out_model_dir/model_json_filename).write_text(
        json.dumps({
  "parent": "minecraft:block/cube",
  "loader": "forge:obj",
  "model": f"thaumcraft:models/block/crystals/{stem}/{stem}.obj",
  "textures": {
    "particle": f"thaumcraft:block/crystals/{stem}/crystal_0"
  }
}),
        encoding="utf-8",
    )
    print(f"Exported: {out_model_dir / obj_filename}")


if __name__ == "__main__":
    here = Path(__file__).resolve().parent
    base_tex = here / "crystal.png"
    for prefix, md, _ in CRYSTAL_VARIANTS:
        build_cluster(
            prefix=prefix,
            # out_name=here / f"{prefix}_crystal_cluster",
            base_tex=base_tex,
            md=md,
            ori=1,
            seed=42,
            denom=220.0,
            flip_y_for_blender=False,
        )
