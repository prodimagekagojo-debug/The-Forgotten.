package dev.forgotten;
import net.minecraft.world.entity.*;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.*;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import java.util.*;
public final class ForgottenRegistry {
 public static final DeferredRegister<EntityType<?>> ENTITIES=DeferredRegister.create(ForgeRegistries.ENTITY_TYPES,"forgotten");
 public static final DeferredRegister<SoundEvent> SOUNDS=DeferredRegister.create(ForgeRegistries.SOUND_EVENTS,"forgotten");
 public static final RegistryObject<SoundEvent> WHISPER=SOUNDS.register("whisper",()->SoundEvent.createVariableRangeEvent(new ResourceLocation("forgotten","whisper")));
 public static final RegistryObject<SoundEvent> PULSE=SOUNDS.register("pulse",()->SoundEvent.createVariableRangeEvent(new ResourceLocation("forgotten","pulse")));
 public static final DeferredRegister<net.minecraft.world.item.Item> ITEMS=DeferredRegister.create(ForgeRegistries.ITEMS,"forgotten");
 public static final List<RegistryObject<EntityType<HorrorMob>>> TYPES=new ArrayList<>();
 public static final RegistryObject<net.minecraft.world.item.Item> BANDAGE=ITEMS.register("bandage",()->new SurvivalItem("bandage"));
 public static final RegistryObject<net.minecraft.world.item.Item> WARD=ITEMS.register("ward",()->new SurvivalItem("ward"));
 public static final RegistryObject<net.minecraft.world.item.Item> FLARE=ITEMS.register("flare",()->new SurvivalItem("flare"));
 public static final RegistryObject<net.minecraft.world.item.Item> TONIC=ITEMS.register("tonic",()->new SurvivalItem("tonic"));
 static {for(String name:HorrorEvents.NAMES) register(name.toLowerCase(Locale.ROOT).replace(' ','_'));register("mimic");TYPES.add(ENTITIES.register("vexel",()->EntityType.Builder.<HorrorMob>of(HorrorMob::new,MobCategory.MONSTER).sized(1.7f,2.4f).clientTrackingRange(10).build("forgotten:vexel")));}
 static void register(String id){TYPES.add(ENTITIES.register(id,()->EntityType.Builder.<HorrorMob>of(HorrorMob::new,MobCategory.MONSTER).sized(id.equals("crawler")?1.2f:.65f,id.equals("crawler")?.85f:id.equals("forgotten")?2.8f:1.95f).clientTrackingRange(10).build("forgotten:"+id)));}
 public static void init(IEventBus bus){ITEMS.register(bus);ENTITIES.register(bus);SOUNDS.register(bus);bus.addListener(ForgottenRegistry::attributes);}
 static void attributes(EntityAttributeCreationEvent e){for(var type:TYPES)e.put(type.get(),HorrorMob.createAttributes().build());}
}