from pathlib import Path

root_dir = Path(".")
recursive = True  # 改成 True 可遍历所有子文件夹

pattern = "**/*.java" if recursive else "*.java"
targets = [p for p in root_dir.glob(pattern) if not p.name.endswith(".java.disabled")]

for path in targets:
    new_path = path.with_name(path.name + ".disabled")
    print(f"{path} -> {new_path}")
    if "migrated" in str(path):
        continue
    # 确认无误后取消下面这行的注释：
    path.rename(new_path)
