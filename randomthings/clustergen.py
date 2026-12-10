oreNames = ["iron","gold","copper","silver","osmium","tin","lead","nickel","uranium","cinnabar"]

for oreName in oreNames:
    with open(f"clusters/{oreName}.json",mode="w+") as f:
        f.write(f"""{{
  "replace": false,
  "values": [
    {{
      "id": "thaumcraft:{oreName}_cluster",
      "required": false
    }}
  ]
}}
""")