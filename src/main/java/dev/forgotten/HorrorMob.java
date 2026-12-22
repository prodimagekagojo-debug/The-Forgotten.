package dev.forgotten;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.level.Level;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
public class HorrorMob extends Monster {
 public HorrorMob(EntityType<? extends HorrorMob> type,Level level){super(type,level);}
 public static AttributeSupplier.Builder createAttributes(){return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH,100).add(Attributes.MOVEMENT_SPEED,.25).add(Attributes.ATTACK_DAMAGE,6).add(Attributes.FOLLOW_RANGE,32);}
 @Override protected void registerGoals(){goalSelector.addGoal(0,new FloatGoal(this));goalSelector.addGoal(2,new MeleeAttackGoal(this,1.1,true));goalSelector.addGoal(5,new WaterAvoidingRandomStrollGoal(this,.7));goalSelector.addGoal(6,new LookAtPlayerGoal(this,net.minecraft.world.entity.player.Player.class,8));goalSelector.addGoal(7,new RandomLookAroundGoal(this));}
 @Override protected SoundEvent getAmbientSound(){return ForgottenRegistry.WHISPER.get();}
 @Override protected SoundEvent getHurtSound(DamageSource source){return ForgottenRegistry.PULSE.get();}
 @Override protected SoundEvent getDeathSound(){return ForgottenRegistry.WHISPER.get();}
 @Override public boolean onClimbable(){return horizontalCollision||super.onClimbable();}
}