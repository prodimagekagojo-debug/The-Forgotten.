package dev.forgotten;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraft.client.renderer.entity.ZombieRenderer;
@Mod.EventBusSubscriber(modid="forgotten",bus=Mod.EventBusSubscriber.Bus.MOD,value=Dist.CLIENT)
public final class RegisteredRenderers {
 @SubscribeEvent public static void register(EntityRenderersEvent.RegisterRenderers e){for(var type:ForgottenRegistry.TYPES)e.registerEntityRenderer(type.get(),ZombieRenderer::new);}
}