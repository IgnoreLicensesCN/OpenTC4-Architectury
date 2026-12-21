import numpy as np
import trimesh
mesh = trimesh.load("item_mirror_model.obj", process=False)
angle = np.deg2rad(-90)
T = trimesh.transformations.rotation_matrix(angle, [1, 0, 0])

mesh.apply_transform(T)
mesh.apply_translation([0,0,1])
mesh.export("item_mirror_model_r.obj")