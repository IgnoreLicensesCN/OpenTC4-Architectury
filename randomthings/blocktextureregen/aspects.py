def hex_int_to_rgb(color: int) -> tuple[int, int, int]:
    return ((color >> 16) & 0xFF, (color >> 8) & 0xFF, color & 0xFF)

primalsNotDone = [s.split(',') for s in '''AIR,aer, 0xffff7e
EARTH,terra, 0x56c000
FIRE,ignis, 0xff5a01
WATER,aqua, 0x3cd4fc
ORDER,ordo, 0xd5d4ec
ENTROPY,perditio, 0x404040'''.split('\n')]


compoundNotDone = [s.split(',') for s in '''VOID,vacuos, 0x888888
LIGHT,lux, 0xfff663
WEATHER,tempestas, 0xFFFFFF
MOTION,motus, 0xcdccf4
COLD,gelum, 0xe1ffff
CRYSTAL,vitreus, 0x80ffff
LIFE,victus, 0xde0005
POISON,venenum, 0x89f000
ENERGY,potentia, 0xc0ffff
EXCHANGE,permutatio, 0x578357
METAL,metallum, 0xb5b5cd
DEATH,mortuus, 0x887788
FLIGHT,volatus, 0xe7e7d7
DARKNESS,tenebrae, 0x222222
SOUL,spiritus, 0xebebfb
HEAL,sano, 0xff2f34
TRAVEL,iter, 0xe0585b
ELDRITCH,alienis, 0x805080
MAGIC,praecantatio, 0x9700c0
AURA,auram, 0xffc0ff
TAINT,vitium, 0x800080
SLIME,limus, 0x01f800
PLANT,herba, 0x01ac00
TREE,arbor, 0x876531
BEAST,bestia, 0x9f6409
FLESH,corpus, 0xee478d
UNDEAD,exanimis, 0x3a4000
MIND,cognitio, 0xffc2b3
SENSES,sensus, 0x0fd9ff
MAN,humanus, 0xffd7c0
CROP,messis, 0xe1b371
MINE,perfodio, 0xdcd2d8
TOOL,instrumentum, 0x4040ee
HARVEST,meto, 0xeead82
WEAPON,telum, 0xc05050
ARMOR,tutamen, 0x00c0c0
HUNGER,fames, 0x9a0305
GREED,lucrum, 0xe6be44
CRAFT,fabrico, 0x809d80
CLOTH,pannus, 0xeaeac2
MECHANISM,machina, 0x8080a0
TRAP,vinculum, 0x9a8080'''.split('\n')]

primals:list[tuple[str,str,tuple[int,int,int]]] = [ (i[0],i[1],hex_int_to_rgb(int(i[2].replace(' 0x',''),base=16))) for i in primalsNotDone ]
compound:list[tuple[str,str,tuple[int,int,int]]] = [ (i[0],i[1],hex_int_to_rgb(int(i[2].replace(' 0x',''),base=16))) for i in compoundNotDone ]
all = compound + primals

# print(all)
# print(compound)
# print(primals)

