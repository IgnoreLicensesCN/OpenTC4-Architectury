import os
import glob

# 支持的图片后缀优先级
IMG_EXTS = ['.png', '.tga', '.jpg', '.jpeg']

def find_texture(mat_name, folder):
    """根据材质名在同级目录查找同名贴图"""
    for ext in IMG_EXTS:
        candidate = mat_name + ext
        if os.path.exists(os.path.join(folder, candidate)):
            return candidate
    # 如果没找到精确匹配，尝试不区分大小写匹配
    lower_target = mat_name.lower()
    for fname in os.listdir(folder):
        name, ext = os.path.splitext(fname)
        if name.lower() == lower_target and ext.lower() in IMG_EXTS:
            return fname
    return None

def process_folder(folder="."):
    obj_files = glob.glob(os.path.join(folder, "*.obj"))
    if not obj_files:
        print("当前文件夹下没有找到 .obj 文件！")
        return

    for obj_path in obj_files:
        base_name = os.path.splitext(os.path.basename(obj_path))[0]
        mtl_filename = f"{base_name}.mtl"
        mtl_path = os.path.join(folder, mtl_filename)

        with open(obj_path, "r", encoding="utf-8", errors="ignore") as f:
            lines = f.readlines()

        # 提取所有 usemtl 材质名（保持出现顺序）
        materials = []
        has_mtllib = False
        new_lines = []

        for line in lines:
            stripped = line.strip()
            if stripped.startswith("mtllib "):
                has_mtllib = True
                new_lines.append(f"mtllib {mtl_filename}\n")
            else:
                new_lines.append(line)
                if stripped.startswith("usemtl "):
                    mat_name = stripped[7:].strip()
                    if mat_name and mat_name not in materials:
                        materials.append(mat_name)

        # 如果原本没有 mtllib 行，插在文件最前面
        if not has_mtllib:
            new_lines.insert(0, f"mtllib {mtl_filename}\n")

        # 写回更新后的 .obj
        with open(obj_path, "w", encoding="utf-8") as f:
            f.writelines(new_lines)

        # 生成对应的 .mtl 文件
        mtl_lines = [f"# Auto-generated MTL for {base_name}.obj\n\n"]
        
        # 情况1：obj里有 usemtl 标记
        if materials:
            for mat in materials:
                tex_file = find_texture(mat, folder) or f"{mat}.png"
                mtl_lines.append(f"newmtl {mat}\n")
                mtl_lines.append("Kd 1.000 1.000 1.000\n")
                mtl_lines.append("Ks 0.000 0.000 0.000\n")
                mtl_lines.append(f"map_Kd {tex_file}\n")
                mtl_lines.append(f"map_d {tex_file}\n\n")
        # 情况2：obj里连 usemtl 都没有，直接按 obj 同名找贴图并补上默认材质
        else:
            tex_file = find_texture(base_name, folder) or f"{base_name}.png"
            mtl_lines.append(f"newmtl {base_name}\n")
            mtl_lines.append("Kd 1.000 1.000 1.000\n")
            mtl_lines.append("Ks 0.000 0.000 0.000\n")
            mtl_lines.append(f"map_Kd {tex_file}\n")
            mtl_lines.append(f"map_d {tex_file}\n\n")
            
            # 在第一个面(f )出现前插入 usemtl
            for idx, l in enumerate(new_lines):
                if l.strip().startswith("f "):
                    new_lines.insert(idx, f"usemtl {base_name}\n")
                    break
            with open(obj_path, "w", encoding="utf-8") as f:
                f.writelines(new_lines)

        with open(mtl_path, "w", encoding="utf-8") as f:
            f.writelines(mtl_lines)

        print(f"已处理: {base_name}.obj -> 生成 {mtl_filename} (共 {max(1, len(materials))} 个材质)")

if __name__ == "__main__":
    process_folder()
    input("\n全部完成！按回车键退出...")
