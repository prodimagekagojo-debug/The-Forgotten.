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
 if(!(e.getEntity() instanceof Zombie z)||!z.hasCustomName()||!z.getCustomName().getString().equals("The Mimic"))return;
 e.getPoseStack().scale(1.15f,1.35f,1.05f);
 }
}