import shutil
from pathlib import Path
import json

modelDir = Path("./models/misc/")
modelTextureDir = Path("./wandcomponents/model_textures/")
modID = "thaumcraft"

staffRodNames = [
    "blaze_staff_rod",
    "bone_staff_rod",
    "greatwood_staff_rod",
    "ice_staff_rod",
    "obsidian_staff_rod",
    "quartz_staff_rod",
    "reed_staff_rod",
    "silverwood_staff_rod",
    "wood_staff_rod",
    "primal_staff_rod",
]
wandRodNames = [
    "blaze_wand_rod",
    "bone_wand_rod",
    "greatwood_wand_rod",
    "ice_wand_rod",
    "obsidian_wand_rod",
    "quartz_wand_rod",
    "reed_wand_rod",
    "silverwood_wand_rod",
    "wood_wand_rod",
    "primal_wand_rod",
]
capNames = [
    "copper_wand_cap",
    "gold_wand_cap",
    "iron_wand_cap",
    "silver_wand_cap",
    "thaumium_wand_cap",
    "void_wand_cap",
]
focusNames = [
    "excavation_focus",
    "fire_focus",
    "shock_focus",
    "frost_focus",
    "hell_bat_focus",
    "pech_focus",
    "portable_hole_focus",
    "primal_focus",
]

def genCapModelFor(typeName:str):
    for wandCapName in capNames:
        outPath = Path(f"./models/misc/{typeName}_caps/" + wandCapName + "/")
        outPath.mkdir(parents=True, exist_ok=True)
        with open(outPath / f"{typeName}_cap_top.json",mode="w") as f1:
            f1.write(json.dumps({
      "loader": "forge:obj",
      "model": f"thaumcraft:models/misc/{typeName}_caps/"+ wandCapName +f"/{typeName}_cap_top.obj",
      "porting_lib:obj_marker": "_idk"
    },indent=2))
        with open(outPath / f"{typeName}_cap_bottom.json",mode="w") as f1:
            f1.write(json.dumps({
      "loader": "forge:obj",
      "model": f"thaumcraft:models/misc/{typeName}_caps/"+ wandCapName +f"/{typeName}_cap_bottom.obj",
      "porting_lib:obj_marker": "_idk"
    },indent=2))
        shutil.copy2(Path(f"./examples/caps/{typeName}/{typeName}_cap_top_example.obj"), outPath / f"{typeName}_cap_top.obj")
        shutil.copy2(Path(f"./examples/caps/{typeName}/{typeName}_cap_top_example.mtl"), outPath / f"{typeName}_cap_top.mtl")
        shutil.copy2(Path(f"./examples/caps/{typeName}/{typeName}_cap_bottom_example.obj"), outPath / f"{typeName}_cap_bottom.obj")
        shutil.copy2(Path(f"./examples/caps/{typeName}/{typeName}_cap_bottom_example.mtl"), outPath / f"{typeName}_cap_bottom.mtl")
        with open(outPath / f"{typeName}_cap_top.mtl", mode="a") as f:
            f.write(
                "\n" + f"map_Kd thaumcraft:item/wand_components/model_textures/{typeName}_caps/" + wandCapName + f"/{typeName}_cap_top")
        with open(outPath / f"{typeName}_cap_bottom.mtl", mode="a") as f:
            f.write(
                "\n" + f"map_Kd thaumcraft:item/wand_components/model_textures/{typeName}_caps/" + wandCapName + f"/{typeName}_cap_bottom")
        outPath = Path(f"./textures/item/wand_components/model_textures/{typeName}_caps/" + wandCapName + "/")
        outPath.mkdir(parents=True, exist_ok=True)
        shutil.copy2("./" + wandCapName + ".png", outPath / f"{typeName}_cap_bottom.png")
        shutil.copy2("./" + wandCapName + ".png", outPath / f"{typeName}_cap_top.png")

genCapModelFor("staff")
genCapModelFor("wand")
genCapModelFor("sceptre")

for staffRodName in staffRodNames:
    outPath = Path("./models/misc/staff_rods/" + staffRodName + "/")
    outPath.mkdir(parents=True, exist_ok=True)
    shutil.copy2(Path("examples/staff_rod_example.obj"), outPath / "staff_rod.obj")
    shutil.copy2(Path("examples/staff_rod_example.mtl"), outPath / "staff_rod.mtl")
    with open(outPath / "staff_rod.json",mode="w") as f1:
        f1.write(json.dumps({
  "loader": "forge:obj",
  "model": "thaumcraft:models/misc/staff_rods/"+ staffRodName +"/staff_rod.obj",
  "porting_lib:obj_marker": "_idk"
},indent=2))
    with open(outPath / "staff_rod.mtl", mode="a") as f:
        f.write(
            "\n" + "map_Kd thaumcraft:item/wand_components/model_textures/staff_rods/" + staffRodName + "/staff_rod")
    outPath = Path("./textures/item/wand_components/model_textures/staff_rods/" + staffRodName + "/")
    outPath.mkdir(parents=True, exist_ok=True)
    shutil.copy2("./" + staffRodName.replace("_staff_","_wand_") + ".png", outPath / "staff_rod.png")

for wandRodName in wandRodNames:
    outPath = Path("./models/misc/wand_rods/" + wandRodName + "/")
    outPath.mkdir(parents=True, exist_ok=True)
    shutil.copy2(Path("./examples/wand_rod_example.obj"), outPath / "wand_rod.obj")
    shutil.copy2(Path("./examples/wand_rod_example.mtl"), outPath / "wand_rod.mtl")
    with open(outPath / "wand_rod.json",mode="w") as f1:
        f1.write(json.dumps({
  "loader": "forge:obj",
  "model": "thaumcraft:models/misc/wand_rods/"+ wandRodName +"/wand_rod.obj",
  "porting_lib:obj_marker": "_idk"
},indent=2))
    with open(outPath / "wand_rod.mtl", mode="a") as f:
        f.write(
            "\n" + "map_Kd thaumcraft:item/wand_components/model_textures/wand_rods/" + wandRodName + "/wand_rod")
    outPath = Path("./textures/item/wand_components/model_textures/wand_rods/" + wandRodName + "/")
    outPath.mkdir(parents=True, exist_ok=True)
    shutil.copy2("./" + wandRodName + ".png", outPath / "wand_rod.png")
    
