package dev.forgotten;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EntityType;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.levelgen.Heightmap;
public final class RareEncounters extends SavedData {
 boolean dog;
 static RareEncounters load(CompoundTag n){var d=new RareEncounters();d.dog=n.getBoolean("dog");return d;}
 @Override public CompoundTag save(CompoundTag n){n.putBoolean("dog",dog);return n;}
 public static void tick(ServerPlayer p,long t,int c){
 if(t%20!=0||!p.level().dimension().equals(Level.OVERWORLD))return;
 var l=p.serverLevel();var data=l.getDataStorage().computeIfAbsent(RareEncounters::load,RareEncounters::new,"forgotten_rare");
 if(!data.dog){var w=EntityType.WOLF.create(l);if(w!=null){w.moveTo(p.getX()+1,p.getY(),p.getZ()+1,0,0);if(l.noCollision(w)){w.setCustomName(Component.literal("Собака Тушки"));w.setCustomNameVisible(true);w.tame(p);w.setPersistenceRequired();if(l.addFreshEntity(w)){data.dog=true;data.setDirty();}}}}
 if(c<3||t%1200!=0||p.getRandom().nextInt(240)!=0)return;
 var b=l.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,p.blockPosition().offset(18,0,12));
 var z=ForgottenRegistry.TYPES.get(23).get().create(l);if(z==null)return;z.moveTo(b.getX()+.5,b.getY(),b.getZ()+.5,0,0);if(!l.noCollision(z))return;
 z.setCustomName(Component.literal("Вексель"));z.addTag("forgotten_temporary");z.getPersistentData().putLong("expire",l.getGameTime()+2400);PredatorPhysics.buff(z,420);z.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE).setBaseValue(12);l.addFreshEntity(z);
 }
}