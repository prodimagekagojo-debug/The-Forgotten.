package dev.forgotten;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.phys.Vec3;
public final class PredatorPhysics {
 public static void buff(LivingEntity e,double hp){
 var a=e.getAttribute(Attributes.MAX_HEALTH);if(a!=null){a.setBaseValue(hp);e.setHealth(e.getMaxHealth());}
 var armor=e.getAttribute(Attributes.ARMOR);if(armor!=null)armor.setBaseValue(12);
 var resist=e.getAttribute(Attributes.KNOCKBACK_RESISTANCE);if(resist!=null)resist.setBaseValue(.65);
 }
 public static void tick(Entity e){
 if(!(e instanceof Mob m))return;
 var l=m.level();var b=m.blockPosition();var v=m.getDeltaMovement();
 boolean ceiling=m.getTags().contains("forgotten_ceiling")&&l.getBlockState(b.above(2)).isSolidRender(l,b.above(2));
 if(ceiling){m.setNoGravity(true);var p=l.getNearestPlayer(m,24);if(p!=null){var dir=new Vec3(p.getX()-m.getX(),0,p.getZ()-m.getZ()).normalize();m.setDeltaMovement(dir.x*.22,0,dir.z*.22);}m.fallDistance=0;}
 else {m.setNoGravity(false);if(m.horizontalCollision){m.setDeltaMovement(v.x,.35,v.z);m.fallDistance=0;}}
 }
}