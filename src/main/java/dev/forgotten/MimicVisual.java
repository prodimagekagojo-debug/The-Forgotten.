package dev.forgotten;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraft.client.model.ZombieModel;
import net.minecraft.world.entity.monster.Zombie;
@Mod.EventBusSubscriber(modid="forgotten",value=Dist.CLIENT)
public final class MimicVisual {
 @SubscribeEvent public static void pre(RenderLivingEvent.Pre<?,?> e){
 var mob=e.getEntity();
 if(!mob.hasCustomName())return;
 String name=mob.getCustomName().getString();
 var pose=e.getPoseStack();
 if(name.equals("The Mimic"))pose.scale(1.15f,1.35f,1.05f);
 boolean crawler=java.util.Set.of("Crawler","Silent Child","Blind Hunter","Shadow").contains(name);
 if(!crawler)return;
 if(mob.isNoGravity()){
 pose.translate(0,mob.getBbHeight(),0);
 pose.mulPose(com.mojang.math.Axis.ZP.rotationDegrees(180));
 }else if(mob.horizontalCollision&&!mob.onGround()){
 pose.mulPose(com.mojang.math.Axis.XP.rotationDegrees(-90));
 }
 }
}