import struct,zlib,random,pathlib
names=["watcher","hollow","crawler","faceless","echo","lost_miner","ash_walker","pale_one","night_guest","grave_keeper","silent_child","blind_hunter","wanderer","bone_singer","drowned_memory","false_friend","shadow","witch_of_ash","void_herald","red_eye","buried_one","forgotten","mimic"]
out=pathlib.Path("src/main/resources/assets/forgotten/textures/entity")
out.mkdir(parents=True,exist_ok=True)
def chunk(t,d):return struct.pack(">I",len(d))+t+d+struct.pack(">I",zlib.crc32(t+d)&0xffffffff)
for i,n in enumerate(names):
 r=random.Random(741+i)
 palette=[(42,39,37),(77,71,62),(38,49,43),(105,102,93),(49,43,65),(77,57,38),(53,48,46),(126,123,111),(35,40,52),(66,65,57),(83,76,80),(61,48,43),(58,67,61),(116,107,88),(39,67,72),(82,64,59),(22,24,32),(74,43,61),(37,31,57),(61,27,29),(72,56,39),(33,33,38),(95,62,54)]
 base=palette[i];rows=[]
 for y in range(64):
  row=bytearray()
  for x in range(64):
   d=r.randint(-13,13)-int(9*((x+y+i)%7==0))
   if (x*3+y*5+i)%37==0:d-=24
   c=[max(0,min(255,k+d)) for k in base]
   if 8<=y<16 and 8<=x<16:
    if n=="faceless":c=[k+8 for k in base]
    elif y in (10,11) and x in (9,10,13,14):c=[170,28,20] if i%3==0 else [195,190,157]
    elif y==14 and 10<=x<=13:c=[12,10,10]
   row.extend(c+[255])
  rows.append(b"\0"+row)
 (out/(n+".png")).write_bytes(b"\x89PNG\r\n\x1a\n"+chunk(b"IHDR",struct.pack(">IIBBBBB",64,64,8,6,0,0,0))+chunk(b"IDAT",zlib.compress(b"".join(rows)))+chunk(b"IEND",b""))
