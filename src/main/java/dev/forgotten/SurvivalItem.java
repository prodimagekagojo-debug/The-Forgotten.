package dev.forgotten;
import net.minecraft.world.item.*;
import net.minecraft.world.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.effect.*;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
public class SurvivalItem extends Item {
 final String kind;
 public SurvivalItem(String kind){super(new Item.Properties().stacksTo(16));this.kind=kind;}
 @Override public InteractionResultHolder<ItemStack> use(Level l,Player p,InteractionHand hand){
 var stack=p.getItemInHand(hand);
 if(l instanceof ServerLevel s){
 switch(kind){
 case "bandage" -> {p.getPersistentData().remove("forgotten_bleed_until");p.heal(2);}
 case "ward" -> {for(var m:l.getEntitiesOfClass(Monster.class,p.getBoundingBox().inflate(8)))if(net.minecraftforge.registries.ForgeRegistries.ENTITY_TYPES.getKey(m.getType()).getNamespace().equals("forgotten")){m.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN,160,2));m.setTarget(null);}}
 case "flare" -> {p.removeEffect(MobEffects.BLINDNESS);p.removeEffect(MobEffects.DARKNESS);p.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION,400));p.getPersistentData().putLong("forgotten_flare_until",l.getGameTime()+400);s.sendParticles(ParticleTypes.FLAME,p.getX(),p.getY()+1,p.getZ(),40,.5,.5,.5,.03);}
 case "tonic" -> p.addEffect(new MobEffectInstance(MobEffects.REGENERATION,160,1));
 }
 if(!p.getAbilities().instabuild)stack.shrink(1);p.getCooldowns().addCooldown(this,40);
 }
 return InteractionResultHolder.sidedSuccess(stack,l.isClientSide());
 }
}