package dev.forgotten;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.effect.*;
import net.minecraft.sounds.*;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.TickEvent;
@Mod.EventBusSubscriber(modid="forgotten")
public final class EncounterBrain {
 @SubscribeEvent public static void physics(TickEvent.LevelTickEvent e){
 if(e.phase!=TickEvent.Phase.END||!(e.level instanceof ServerLevel l))return;
 for(var x:l.getAllEntities())if(x.getTags().contains("forgotten_temporary"))PredatorPhysics.tick(x);
 }
 public static void tick(ServerLevel l,Zombie z){
 var id=ForgeRegistries.ENTITY_TYPES.getKey(z.getType());if(id==null||!id.getNamespace().equals("forgotten")||id.getPath().equals("mimic"))return;
 var p=l.getNearestPlayer(z,32);if(p==null||p.isCreative()||p.isSpectator())return;
 double dist=z.distanceTo(p);String name=id.getPath();var speed=z.getAttribute(Attributes.MOVEMENT_SPEED);
 if(speed!=null)speed.setBaseValue(switch(name){case "crawler","blind_hunter","red_eye" -> .34;case "buried_one","grave_keeper","forgotten" -> .19;default -> .25;});
 switch(name){
 case "watcher","pale_one","shadow" -> {boolean seen=p.getViewVector(1).dot(z.position().subtract(p.position()).normalize())>.65&&p.hasLineOfSight(z);if(seen){z.setTarget(null);z.getNavigation().stop();}else {z.setTarget(p);z.getNavigation().moveTo(p,1.1);}}
 case "echo","bone_singer","lost_miner" -> {if(z.getRandom().nextInt(8)==0)l.playSound(null,z.blockPosition(),ForgottenRegistry.WHISPER.get(),SoundSource.HOSTILE,.8f,.65f);z.setTarget(p);}
 case "witch_of_ash","void_herald","drowned_memory" -> {if(dist<7&&z.getRandom().nextInt(5)==0)p.addEffect(new MobEffectInstance(name.equals("witch_of_ash")?MobEffects.WEAKNESS:name.equals("drowned_memory")?MobEffects.MOVEMENT_SLOWDOWN:MobEffects.DARKNESS,80));z.setTarget(p);}
 case "blind_hunter" -> {if(p.isShiftKeyDown()&&dist>3){z.setTarget(null);z.getNavigation().stop();}else z.setTarget(p);}
 default -> z.setTarget(p);
 }
 }
}