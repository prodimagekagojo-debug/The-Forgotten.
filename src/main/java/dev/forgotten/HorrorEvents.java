package dev.forgotten;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.*;
import net.minecraft.world.effect.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.levelgen.Heightmap;
public final class HorrorEvents {
 static final String[] NAMES={"Watcher","Hollow","Crawler","Faceless","Echo","Lost Miner","Ash Walker","Pale One","Night Guest","Grave Keeper","Silent Child","Blind Hunter","Wanderer","Bone Singer","Drowned Memory","False Friend","Shadow","Witch of Ash","Void Herald","Red Eye","Buried One","Forgotten"};
 public static void tick(ServerPlayer p,CompoundTag d,long t,int c){
 if(c<1||t%20!=0)return;var l=p.serverLevel();var r=p.getRandom();
 if(t>=d.getLong("eclipse_next")&&c>=3){d.putLong("eclipse_next",t+72000+r.nextInt(72000));d.putLong("eclipse_end",t+2400);p.sendSystemMessage(Component.literal("Затмение. Не выходи на свет."));}
 boolean eclipse=t<d.getLong("eclipse_end");
 if(eclipse&&t%100==0){p.addEffect(new MobEffectInstance(MobEffects.DARKNESS,140,0));p.addEffect(new MobEffectInstance(MobEffects.WEAKNESS,140,0));}
 if(t<d.getLong("event_next"))return;d.putLong("event_next",t+(eclipse?600:1800)+r.nextInt(3600));
 int event=r.nextInt(8);
 if(event==5){l.playSound(null,p.blockPosition().offset(-4,0,2),SoundEvents.WOODEN_DOOR_OPEN,SoundSource.AMBIENT,.7f,.8f);return;}
 if(event==6){l.playSound(null,p.blockPosition().offset(0,3,0),SoundEvents.STONE_STEP,SoundSource.AMBIENT,1,.6f);return;}
 if(event==7){l.playSound(null,p.blockPosition().offset(3,0,-3),SoundEvents.GLASS_BREAK,SoundSource.AMBIENT,.6f,.7f);return;}
 if(event==0){l.playSound(null,p.blockPosition().offset(5,0,3),ForgottenRegistry.WHISPER.get(),SoundSource.AMBIENT,1,.4f);return;}
 if(event==1){p.sendSystemMessage(Component.literal("Ты слышишь шаги позади."));l.playSound(null,p.blockPosition(),ForgottenRegistry.PULSE.get(),SoundSource.AMBIENT,1,.7f);return;}
 if(event==2){p.addEffect(new MobEffectInstance(MobEffects.DARKNESS,60));return;}
 int i=r.nextInt(Math.min(ForgottenRegistry.TYPES.size()-1,3+c*2));var b=l.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,p.blockPosition().offset(10+r.nextInt(8),0,8));
 if(Math.abs(b.getY()-p.getBlockY())>8)return;
 var mob=ForgottenRegistry.TYPES.get(i).get().create(l);if(mob==null)return;mob.moveTo(b.getX()+.5,b.getY(),b.getZ()+.5,0,0);if(!l.noCollision(mob))return;
 mob.setCustomName(Component.literal(NAMES[i]));mob.addTag("forgotten_temporary");mob.getPersistentData().putLong("expire",l.getGameTime()+1200);PredatorPhysics.buff(mob,100+i*10);if(i==2||i==10||i==11||i==16)mob.addTag("forgotten_ceiling");l.addFreshEntity(mob);
 }
}