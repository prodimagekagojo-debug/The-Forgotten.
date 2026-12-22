package dev.forgotten;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.InteractionHand;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.*;
public final class MimicBrain {
 public static void tick(ServerLevel l,Zombie z){
 var d=z.getPersistentData(); if(!d.hasUUID("victim"))return;
 var target=l.getPlayerByUUID(d.getUUID("victim"));if(target==null)return;
 if(l.getGameTime()>=d.getLong("reveal")){z.setCustomName(net.minecraft.network.chat.Component.literal("The Mimic"));z.setTarget(target);z.setSilent(false);z.setSprinting(true);return;}
 z.setTarget(null);z.setAggressive(false);
 if(z.getNavigation() instanceof GroundPathNavigation n)n.setCanOpenDoors(true);
 var r=z.getRandom();var b=z.blockPosition();
 z.setShiftKeyDown(r.nextInt(8)==0);z.setSprinting(r.nextInt(5)==0);
 if(r.nextInt(4)==0)z.getLookControl().setLookAt(target,30,30);
 for(var pos:BlockPos.betweenClosed(b.offset(-2,-1,-2),b.offset(2,2,2))){
 var state=l.getBlockState(pos);
 if(state.getBlock() instanceof DoorBlock door&&!state.getValue(DoorBlock.OPEN)&&!state.is(net.minecraft.world.level.block.Blocks.IRON_DOOR)){door.setOpen(z,l,state,pos,true);break;}
 if(l.getBlockEntity(pos) instanceof ChestBlockEntity chest&&r.nextInt(8)==0){
 z.getLookControl().setLookAt(pos.getX()+.5,pos.getY()+.5,pos.getZ()+.5);
 z.swing(InteractionHand.MAIN_HAND);
 l.playSound(null,pos,SoundEvents.CHEST_OPEN,SoundSource.BLOCKS,.6f,1f);
 int slot=r.nextInt(chest.getContainerSize());int other=r.nextInt(chest.getContainerSize());
 if(slot!=other){var item=chest.getItem(slot);chest.setItem(slot,chest.getItem(other));chest.setItem(other,item);chest.setChanged();}
 break;
 }}
 if(z.getNavigation().isDone()||r.nextInt(6)==0){double x=target.getX()+r.nextInt(13)-6;double y=target.getY();double zz=target.getZ()+r.nextInt(13)-6;z.getNavigation().moveTo(x,y,zz,z.isSprinting()?1.25:.85);}
 }
}