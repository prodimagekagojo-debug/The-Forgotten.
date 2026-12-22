package dev.forgotten;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.sounds.*;
import org.joml.Vector3f;
@Mod.EventBusSubscriber(modid="forgotten")
public final class InjuryEffects {
 static final DustParticleOptions BLOOD=new DustParticleOptions(new Vector3f(.48f,.025f,.025f),.8f);
 @SubscribeEvent public static void hurt(LivingHurtEvent e){
 if(!(e.getEntity().level() instanceof ServerLevel l)||e.getAmount()<1)return;
 var mob=e.getEntity();
 l.sendParticles(BLOOD,mob.getX(),mob.getY()+mob.getBbHeight()*.6,mob.getZ(),Math.min(24,(int)(e.getAmount()*3)),.25,.25,.25,.08);
 if(mob instanceof ServerPlayer p&&e.getAmount()>=6)p.getPersistentData().putLong("forgotten_bleed_until",l.getGameTime()+200);
 }
 @SubscribeEvent public static void tick(TickEvent.PlayerTickEvent e){
 if(e.phase!=TickEvent.Phase.END||!(e.player instanceof ServerPlayer p)||!p.isAlive()||p.isCreative()||p.isSpectator())return;
 var l=p.serverLevel();long t=l.getGameTime();
 if(t%10==0&&t<p.getPersistentData().getLong("forgotten_bleed_until"))l.sendParticles(BLOOD,p.getX(),p.getY()+.08,p.getZ(),3,.12,.02,.12,0);
 if(t%40==0&&t<p.getPersistentData().getLong("forgotten_bleed_until")&&p.getHealth()>2){p.setHealth(Math.max(2,p.getHealth()-1));p.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SLOWDOWN,45,0,false,false));}
 if(t%30==0&&p.getHealth()<p.getMaxHealth()*.35f)l.playSound(null,p.blockPosition(),ForgottenRegistry.PULSE.get(),SoundSource.PLAYERS,.45f,1.3f);
 }
}