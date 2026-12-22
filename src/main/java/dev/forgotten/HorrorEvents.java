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
 static final EntityType<?>[] TYPES={EntityType.ENDERMAN,EntityType.HUSK,EntityType.SPIDER,EntityType.STRAY,EntityType.VEX,EntityType.ZOMBIE,EntityType.WITHER_SKELETON,EntityType.SKELETON,EntityType.PHANTOM,EntityType.ZOMBIE_VILLAGER,EntityType.CAVE_SPIDER,EntityType.SILVERFISH,EntityType.PILLAGER,EntityType.SKELETON_HORSE,EntityType.DROWNED,EntityType.VINDICATOR,EntityType.ENDERMITE,EntityType.WITCH,EntityType.BLAZE,EntityType.MAGMA_CUBE,EntityType.SLIME,EntityType.EVOKER};
 public static void tick(ServerPlayer p,CompoundTag d,long t,int c){
 if(c<1||t%20!=0)return;var l=p.serverLevel();var r=p.getRandom();
 if(t>=d.getLong("eclipse_next")&&c>=3){d.putLong("eclipse_next",t+72000+r.nextInt(72000));d.putLong("eclipse_end",t+2400);p.sendSystemMessage(Component.literal("Затмение. Не выходи на свет."));}
 boolean eclipse=t<d.getLong("eclipse_end");
 if(eclipse&&t%100==0){p.addEffect(new MobEffectInstance(MobEffects.DARKNESS,140,0));p.addEffect(new MobEffectInstance(MobEffects.WEAKNESS,140,0));}
 if(t<d.getLong("event_next"))return;d.putLong("event_next",t+(eclipse?600:1800)+r.nextInt(3600));
 int event=r.nextInt(5);
 if(event==0){l.playSound(null,p.blockPosition().offset(5,0,3),net.minecraft.sounds.SoundEvent.createVariableRangeEvent(new net.minecraft.resources.ResourceLocation("forgotten","whisper")),SoundSource.AMBIENT,1,.4f);return;}
 if(event==1){p.sendSystemMessage(Component.literal("Ты слышишь шаги позади."));l.playSound(null,p.blockPosition(),net.minecraft.sounds.SoundEvent.createVariableRangeEvent(new net.minecraft.resources.ResourceLocation("forgotten","pulse")),SoundSource.AMBIENT,1,.7f);return;}
 if(event==2){p.addEffect(new MobEffectInstance(MobEffects.DARKNESS,60));return;}
 int i=r.nextInt(Math.min(TYPES.length,3+c*2));var b=l.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,p.blockPosition().offset(10+r.nextInt(8),0,8));
 if(Math.abs(b.getY()-p.getBlockY())>8)return;
 var mob=TYPES[i].create(l);if(mob==null)return;mob.moveTo(b.getX()+.5,b.getY(),b.getZ()+.5,0,0);if(!l.noCollision(mob))return;
 mob.setCustomName(Component.literal(NAMES[i]));mob.addTag("forgotten_temporary");mob.getPersistentData().putLong("expire",l.getGameTime()+1200);if(mob instanceof net.minecraft.world.entity.LivingEntity living)PredatorPhysics.buff(living,100+i*10);if(i==2||i==10||i==11||i==16)mob.addTag("forgotten_ceiling");l.addFreshEntity(mob);
 }
}