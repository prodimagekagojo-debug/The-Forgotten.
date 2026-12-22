package dev.forgotten;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.*;
import net.minecraft.world.level.LightLayer;
public final class NightDarkness {
 public static void tick(ServerPlayer p,long t){
 if(t%20!=0)return;
 var level=p.serverLevel();
 if(level.getGameTime()<p.getPersistentData().getLong("forgotten_flare_until"))return;
 if(!level.dimensionType().hasSkyLight())return;
 long day=level.getDayTime()%24000;
 if(day<13000||day>=23000)return;
 int light=level.getBrightness(LightLayer.BLOCK,p.blockPosition());
 if(light<=3)p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS,45,0,false,false,false));
 else if(light<=7)p.addEffect(new MobEffectInstance(MobEffects.DARKNESS,45,0,false,false,false));
 }
}