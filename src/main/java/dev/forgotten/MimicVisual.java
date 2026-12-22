package dev.forgotten;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import com.mojang.math.Axis;
import java.util.*;
@Mod.EventBusSubscriber(modid="forgotten",value=Dist.CLIENT)
public final class MimicVisual {
 static final Map<String,ModelPart> MODELS=new HashMap<>();
 static final Set<String> NAMES=Set.of("Watcher","Hollow","Crawler","Faceless","Echo","Lost Miner","Ash Walker","Pale One","Night Guest","Grave Keeper","Silent Child","Blind Hunter","Wanderer","Bone Singer","Drowned Memory","False Friend","Shadow","Witch of Ash","Void Herald","Red Eye","Buried One","Forgotten","The Mimic","Вексель");
 static ModelPart build(String name){
 var mesh=new MeshDefinition();var root=mesh.getRoot();boolean crawl=Set.of("Crawler","Silent Child","Blind Hunter","Shadow").contains(name);
 float h= name.equals("Forgotten")?18:12+(Math.floorMod(name.hashCode(),5));
 root.addOrReplaceChild("body",CubeListBuilder.create().texOffs(16,16).addBox(-4,-h,-3,8,h,6),PartPose.offset(0,12,0));
 root.addOrReplaceChild("head",CubeListBuilder.create().texOffs(0,0).addBox(-4,-8,-4,8,8,8),PartPose.offset(0,12-h,0));
 for(int i=0;i<2;i++){float sign=i==0?-1:1;
 root.addOrReplaceChild("arm"+i,CubeListBuilder.create().texOffs(40,16).addBox(-2,0,-2,4,crawl?18:14,4),PartPose.offset(sign*6,14-h,0));
 root.addOrReplaceChild("leg"+i,CubeListBuilder.create().texOffs(0,16).addBox(-2,0,-2,4,12,4),PartPose.offset(sign*2.5f,12,0));}
 if(crawl){for(int i=0;i<4;i++)root.addOrReplaceChild("spine"+i,CubeListBuilder.create().texOffs(0,0).addBox(-1,-5,-1,2,5,2),PartPose.offset(0,3-i*3,3));}
 if(Set.of("Forgotten","Void Herald","Bone Singer","Grave Keeper").contains(name)){for(int i=0;i<2;i++)root.addOrReplaceChild("horn"+i,CubeListBuilder.create().texOffs(0,0).addBox(-1,-7,-1,2,7,2),PartPose.offset(i==0?-3:3,4-h,0));}
 if(name.equals("Lost Miner"))root.addOrReplaceChild("helmet",CubeListBuilder.create().texOffs(0,0).addBox(-5,-9,-5,10,3,10),PartPose.offset(0,12-h,0));
 return LayerDefinition.create(mesh,64,64).bakeRoot();
 }
 @SubscribeEvent public static void pre(RenderLivingEvent.Pre<?,?> e){
 var mob=e.getEntity();if(!net.minecraftforge.registries.ForgeRegistries.ENTITY_TYPES.getKey(mob.getType()).getNamespace().equals("forgotten")||!mob.hasCustomName())return;String name=mob.getCustomName().getString();if(!NAMES.contains(name))return;
 var model=MODELS.computeIfAbsent(name,MimicVisual::build);
 float t=mob.tickCount+e.getPartialTick();float speed=(float)Math.min(1,mob.getDeltaMovement().horizontalDistance()*8);
 for(int i=0;i<2;i++){float swing=Mth.cos(t*.65f+i*Mth.PI)*speed;model.getChild("arm"+i).xRot=swing;model.getChild("leg"+i).xRot=-swing;}
 if(mob instanceof net.minecraft.world.entity.Mob m&&m.isAggressive()){model.getChild("arm0").xRot=-1.5f+Mth.sin(t*.8f)*.5f;model.getChild("arm1").xRot=-1.5f;}
 model.getChild("head").xRot=mob.getXRot()*Mth.DEG_TO_RAD+Mth.sin(t*.09f)*.04f;
 model.getChild("head").yRot=Mth.wrapDegrees(mob.yHeadRot-mob.yBodyRot)*Mth.DEG_TO_RAD;
 model.getChild("body").zRot=Mth.sin(t*.12f)*.035f;
 for(int i=0;i<2;i++)model.getChild("arm"+i).zRot=(i==0?-1:1)*(.08f+Mth.sin(t*.15f)*.035f);
 if(mob.isNoGravity())for(int i=0;i<2;i++){model.getChild("arm"+i).xRot=-1.1f+Mth.sin(t*.4f+i*Mth.PI)*.4f;model.getChild("leg"+i).xRot=.7f+Mth.cos(t*.4f+i*Mth.PI)*.4f;}
 var pose=e.getPoseStack();pose.pushPose();pose.mulPose(Axis.YP.rotationDegrees(180-mob.yBodyRot));
 if(mob.isNoGravity()){pose.translate(0,mob.getBbHeight(),0);pose.mulPose(Axis.ZP.rotationDegrees(180));}else if(mob.horizontalCollision&&!mob.onGround())pose.mulPose(Axis.XP.rotationDegrees(-90));
 if(name.equals("Вексель"))pose.scale(2.4f,1.25f,1.9f);pose.scale(-1,-1,1);pose.translate(0,-1.501,0);
 String texture=name.equals("Вексель")?"hollow":name.equals("The Mimic")?"mimic":name.toLowerCase(Locale.ROOT).replace(' ','_');
 model.render(pose,e.getMultiBufferSource().getBuffer(RenderType.entityCutoutNoCull(new ResourceLocation("forgotten","textures/entity/"+texture+".png"))),e.getPackedLight(),OverlayTexture.NO_OVERLAY);
 pose.popPose();e.setCanceled(true);
 }
}