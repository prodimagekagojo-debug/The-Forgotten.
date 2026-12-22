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
}
