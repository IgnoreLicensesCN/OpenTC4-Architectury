import numpy as np
import trimesh

# 1. 加载模型（保持原始顶点顺序和坐标系，不自动乱改）
mesh = trimesh.load("infusion_pillar.obj", process=False)

# 2. 构造变换矩阵：先绕 X 轴（右手定则）旋转 -90°，再沿 Y 轴平移 -1
# 提示：在齐次矩阵中，直接把平移放在最后一列，就等价于【先旋转、后平移】
angle = np.deg2rad(-90)
T = trimesh.transformations.rotation_matrix(angle, [1, 0, 0])
T[:3, 3] = [0.0, -1.0, 0.0]

mesh.apply_transform(T)

# 3. 沿 XZ 平面（法向量为 Y 轴）对半切
# 获取变换后模型在 Y 轴上的正中间位置
center_y = mesh.bounds[:, 1].mean()
plane_origin = [0.0, center_y, 0.0]

# plane_normal=[0, 1, 0] 表示保留上半部分 (Y >= center_y)
# 如果你想保留下半部分 (Y <= center_y)，把法向量改成 [0, -1, 0] 即可
half_up = trimesh.intersections.slice_mesh_plane(
    mesh=mesh,
    plane_normal=[0, 1, 0],
    plane_origin=plane_origin,
    cap=False  # True = 切口自动封口；如果原模型非封闭壳体或有破洞，请改为 False
)
half_bottom = trimesh.intersections.slice_mesh_plane(
    mesh=mesh,
    plane_normal=[0, -1, 0],
    plane_origin=plane_origin,
    cap=False  # True = 切口自动封口；如果原模型非封闭壳体或有破洞，请改为 False
)

# 4. 导出结果
half_bottom.apply_translation([0,1,0])

half_up.apply_translation([0.5,0,0.5])
half_bottom.apply_translation([0.5,0,0.5])

half_up.export("infusion_pillar_up.obj")
half_bottom.export("infusion_pillar_bottom.obj")
