package dev.forgotten;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.sounds.*;
public final class GrandpaChapter {
 public static void tick(ServerPlayer p,CompoundTag d,long t,int c){
 if(c<2||t%20!=0)return;
 var l=p.serverLevel();int stage=d.getInt("grandpa_stage");
 if(stage==0){
 if(!l.dimension().equals(net.minecraft.world.level.Level.OVERWORLD))return;
 var b=l.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,p.blockPosition().offset(24,0,24));
 if(!l.getBiome(b).is(net.minecraft.tags.BiomeTags.IS_FOREST))return;
 for(int x=-4;x<=4;x++)for(int z=-3;z<=3;z++){
 var floor=b.offset(x,-1,z);if(!l.getBlockState(floor).isSolidRender(l,floor))return;
 for(int y=0;y<=4;y++){var q=b.offset(x,y,z);if(!l.getBlockState(q).isAir())return;}
 }
 for(int x=-4;x<=4;x++)for(int z=-3;z<=3;z++)for(int y=0;y<=4;y++){
 boolean edge=Math.abs(x)==4||Math.abs(z)==3;
 if(y==0||y==4)l.setBlock(b.offset(x,y,z),Blocks.SPRUCE_PLANKS.defaultBlockState(),3);
 else if(edge&&!(z==-3&&x==0&&y<=2))l.setBlock(b.offset(x,y,z),x==4&&z==0&&(y==1||y==2)?Blocks.GLASS.defaultBlockState():Blocks.SPRUCE_PLANKS.defaultBlockState(),3);
 }
 l.setBlock(b.offset(-3,1,2),Blocks.CRAFTING_TABLE.defaultBlockState(),3);l.setBlock(b.offset(-2,1,2),Blocks.FURNACE.defaultBlockState(),3);l.setBlock(b.offset(2,1,2),Blocks.CHEST.defaultBlockState(),3);l.setBlock(b.offset(-3,1,-2),Blocks.LANTERN.defaultBlockState(),3);
 var v=EntityType.VILLAGER.create(l);if(v==null)return;v.moveTo(b.getX()+.5,b.getY()+1,b.getZ()+.5,0,0);v.setCustomName(Component.literal("Дедушка"));v.setCustomNameVisible(true);v.setNoAi(true);v.setInvulnerable(true);l.addFreshEntity(v);
 d.putUUID("grandpa_uuid",v.getUUID());d.putLong("grandpa_pos",b.asLong());d.putInt("grandpa_stage",1);
 p.sendSystemMessage(Component.literal("В лесу виднеется дача. Координаты: "+b.getX()+", "+b.getZ()));return;
 }
 if(stage>=5||!l.dimension().equals(net.minecraft.world.level.Level.OVERWORLD))return;
 var b=BlockPos.of(d.getLong("grandpa_pos"));if(p.blockPosition().distSqr(b)>144)return;
 var entity=l.getEntity(d.getUUID("grandpa_uuid"));if(!(entity instanceof Villager v))return;
 if(stage==1){p.sendSystemMessage(Component.literal("Дедушка: Заходи, внучек. Только после темноты к окну не подходи."));d.putLong("grandpa_next",t+600);d.putInt("grandpa_stage",2);return;}
 if(t<d.getLong("grandpa_next"))return;
 if(stage==2){p.sendSystemMessage(Component.literal("Дедушка: Вчера кто-то стучал в окно. Дом стоит здесь сорок лет, а такого я не слышал."));d.putLong("grandpa_next",t+900);d.putInt("grandpa_stage",3);return;}
 if(stage==3){long day=l.getDayTime()%24000;if(day<13000||day>=23000)return;
 l.playSound(null,b.offset(4,2,0),SoundEvents.GLASS_BREAK,SoundSource.BLOCKS,1,1);l.destroyBlock(b.offset(4,2,0),false);l.destroyBlock(b.offset(4,1,0),false);
 var mob=ForgottenRegistry.TYPES.get(21).get().create(l);if(mob!=null){mob.moveTo(b.getX()+5.5,b.getY()+1,b.getZ()+.5,0,0);mob.setCustomName(Component.literal("Forgotten"));mob.addTag("forgotten_temporary");mob.getPersistentData().putLong("expire",l.getGameTime()+300);l.addFreshEntity(mob);}
 p.sendSystemMessage(Component.literal("Дедушка: Не подходи! Беги!"));d.putInt("grandpa_stage",4);d.putLong("grandpa_next",t+20);d.putInt("grandpa_drag",0);return;}
 if(stage==4){int k=d.getInt("grandpa_drag")+1;d.putInt("grandpa_drag",k);v.teleportTo(b.getX()+.5+k*1.1,b.getY()+1+(k>=3&&k<=4?1:0),b.getZ()+.5);if(k>=6){v.discard();d.putInt("grandpa_stage",5);p.sendSystemMessage(Component.literal("За разбитым окном стало тихо. Дедушка исчез. На полу осталась его записка: «Не ищи меня после полуночи»."));}}
 }
}