package dev.forgotten;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.client.renderer.*;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.util.*;
public class HorrorRenderer extends EntityRenderer<HorrorMob>{
 public HorrorRenderer(EntityRendererProvider.Context c){super(c);shadowRadius=.5f;}
 String id(HorrorMob m){return net.minecraftforge.registries.ForgeRegistries.ENTITY_TYPES.getKey(m.getType()).getPath();}
 String name(HorrorMob m){String id=id(m);if(id.equals("mimic"))return "The Mimic";if(id.equals("vexel"))return "Вексель";for(String n:HorrorEvents.NAMES)if(n.toLowerCase(Locale.ROOT).replace(' ','_').equals(id))return n;return "Forgotten";}
 @Override public ResourceLocation getTextureLocation(HorrorMob m){String id=id(m);return new ResourceLocation("forgotten","textures/entity/"+(id.equals("vexel")?"hollow":id)+".png");}
 @Override public void render(HorrorMob m,float yaw,float partial,PoseStack pose,MultiBufferSource buffers,int light){
 String n=name(m);var model=MimicVisual.MODELS.computeIfAbsent(n,MimicVisual::build);float t=m.tickCount+partial;float speed=m.walkAnimation.speed(partial);float phase=m.walkAnimation.position(partial);
 for(int i=0;i<2;i++){float swing=Mth.cos(phase*.6662f+i*Mth.PI)*speed;model.getChild("arm"+i).xRot=swing;model.getChild("leg"+i).xRot=-swing;model.getChild("arm"+i).zRot=(i==0?-1:1)*.12f;}
 if(m.isAggressive()){model.getChild("arm0").xRot=-1.3f+Mth.sin(t*.6f)*.4f;model.getChild("arm1").xRot=-1.3f;}
 model.getChild("head").xRot=m.getXRot()*Mth.DEG_TO_RAD;model.getChild("head").yRot=Mth.wrapDegrees(m.yHeadRot-m.yBodyRot)*Mth.DEG_TO_RAD;model.getChild("body").zRot=Mth.sin(t*.12f)*.035f;
 pose.pushPose();pose.mulPose(Axis.YP.rotationDegrees(180-yaw));
 if(m.isNoGravity()){pose.translate(0,m.getBbHeight(),0);pose.mulPose(Axis.ZP.rotationDegrees(180));}
 if(n.equals("Crawler")){pose.translate(0,.35,0);pose.mulPose(Axis.XP.rotationDegrees(75));pose.scale(.85f,.85f,.85f);}
 if(n.equals("Вексель"))pose.scale(2.4f,1.25f,1.9f);
 if(n.equals("Forgotten"))pose.scale(.85f,1.25f,.85f);
 pose.scale(-1,-1,1);pose.translate(0,-1.501,0);
 model.render(pose,buffers.getBuffer(RenderType.entityCutoutNoCull(getTextureLocation(m))),light,OverlayTexture.NO_OVERLAY);pose.popPose();super.render(m,yaw,partial,pose,buffers,light);
 }
}