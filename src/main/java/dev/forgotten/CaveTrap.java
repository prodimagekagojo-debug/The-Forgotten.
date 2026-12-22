package dev.forgotten;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.sounds.*;
public final class CaveTrap {
 public static void tick(ServerPlayer p, CompoundTag d,long t,int c){
 if(t%20!=0||c<2)return;
 var l=p.serverLevel();var b=p.blockPosition();
 if(!l.dimension().equals(net.minecraft.world.level.Level.OVERWORLD))return;
 int depth=l.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,b.getX(),b.getZ())-b.getY();
 if(depth<5){d.remove("cave_anchor");return;}
 if(!d.contains("cave_anchor")){d.putLong("cave_anchor",b.asLong());return;}
 var a=BlockPos.of(d.getLong("cave_anchor"));
 if(depth<15||a.distSqr(b)<2500||t<d.getLong("cave_cooldown")||!l.hasChunkAt(a))return;
 if(!l.getBlockState(a).isAir()||!l.getBlockState(a.above()).isAir()||!l.getBlockState(a.below()).isSolidRender(l,a.below()))return;
 if(!l.getEntitiesOfClass(net.minecraft.world.entity.LivingEntity.class,new net.minecraft.world.phys.AABB(a).inflate(2)).isEmpty())return;
 l.setBlockAndUpdate(a,Blocks.STONE.defaultBlockState());l.setBlockAndUpdate(a.above(),Blocks.STONE.defaultBlockState());
 l.playSound(null,b,SoundEvents.STONE_BREAK,SoundSource.BLOCKS,1f,.5f);
 d.putLong("cave_cooldown",t+24000);d.remove("cave_anchor");
 }
}