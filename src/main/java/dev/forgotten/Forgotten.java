package dev.forgotten;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.*;
import net.minecraft.world.effect.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.item.*;
import net.minecraft.nbt.*;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.block.*;
@Mod("forgotten")
public class Forgotten {
 public Forgotten(){MinecraftForge.EVENT_BUS.register(this);ForgottenRegistry.init(net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext.get().getModEventBus());}
 static final int[] TIMES={1,45,100,180,260,360,480,600,720,900,1140,1440};
 static final String[] NOTES={"Запись 01. Если ты нашёл эту книгу, значит, часы снова пошли. Не отвечай на шаги за спиной. Я оставил метку у входа в шахту.","Запись 02. Сегодня вернулся человек, которого мы похоронили. Он знал наши имена, но не помнил, где жил. Проверь, кто стоит рядом с тобой.","Запись 03. В шахте появился второй выход. На карте его нет. Камень за моей спиной сомкнулся. Я выбрался только с киркой.","Запись 04. Двойник повторяет жесты, но не понимает их смысла. Он открывает сундуки и ждёт, пока ты отвернёшься.","Запись 05. Солнце исчезло среди дня. Тени двигались против света. Не считай рассвет гарантией безопасности.","Запись 06. Мы назвали его Забытым. Остальные — лишь обрывки людей, которых он запомнил. Некоторые ползают там, куда мы не смотрим.","Запись 07. Я нашёл свой дневник в чужом сундуке. Последняя запись была сделана завтра. Если увидишь себя, не подходи.","Запись 08. Ночью дверь открылась сама. За ней никого. Утром все вещи лежали не на своих местах.","Запись 09. Голос из глубины звал меня по имени. Я не ответил. Он начал говорить моим голосом.","Запись 10. Следы на потолке ведут к старой шахте. Существо не ищет выход. Оно ждёт, когда ты войдёшь.","Запись 11. Остался один час. Я думал, что время спасёт нас. Теперь понимаю: часы отсчитывают не его исчезновение, а наше.","Запись 12. Сутки закончились. Ты выжил. Но на последней странице появился новый почерк: «Теперь я знаю, как ты выглядишь»."};
 @SubscribeEvent public void tick(TickEvent.PlayerTickEvent e){
 if(e.phase!=TickEvent.Phase.END || !(e.player instanceof ServerPlayer p)||!p.isAlive()||p.isCreative()||p.isSpectator())return;
 var root=p.getPersistentData(); var d=root.getCompound("PlayerPersisted");root.put("PlayerPersisted",d);
 long t=d.getLong("forgotten_ticks")+1;d.putLong("forgotten_ticks",t);
 int c=d.getInt("chapter");
 if(c<TIMES.length&&t>=TIMES[c]*1200L){
 var book=new ItemStack(Items.WRITTEN_BOOK);var tag=book.getOrCreateTag();tag.putString("title","The Forgotten "+(c+1));tag.putString("author","Unknown");var pages=new ListTag();pages.add(StringTag.valueOf(Component.Serializer.toJson(Component.literal(NOTES[c]))));tag.put("pages",pages);if(!p.getInventory().add(book))p.drop(book,false);
 p.sendSystemMessage(Component.literal(NOTES[c]));d.putInt("chapter",++c);if(c==12&&d.getInt("grandpa_stage")==5)p.sendSystemMessage(Component.literal("В последней записи дедушки обнаружилось предупреждение: не отвечай двойнику. Ты сохранил память о нём."));
 }
 RareEncounters.tick(p,t,c);
 GrandpaChapter.tick(p,d,t,c);
 NightDarkness.tick(p,t);
 CaveTrap.tick(p,d,t,c); HorrorEvents.tick(p,d,t,c);
 if(c==0||t%4800!=0)return;
 var l=p.serverLevel();
 l.playSound(null,p.blockPosition().offset(4,0,-4),SoundEvents.ENDERMAN_STARE,SoundSource.AMBIENT,0.7f,0.6f);
 if(c>=3)p.addEffect(new MobEffectInstance(MobEffects.DARKNESS,80));
 if(c>=2&&t%9600==0){
 var b=l.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,p.blockPosition().offset(8,0,8));
 if(Math.abs(b.getY()-p.getBlockY())>6)return;
 var z=ForgottenRegistry.TYPES.get(22).get().create(l);if(z==null)return;
 var others=l.players().stream().filter(q->q!=p).toList();var q=others.isEmpty()?p:others.get(p.getRandom().nextInt(others.size()));
 z.moveTo(b.getX()+.5,b.getY(),b.getZ()+.5,0,0);if(!l.noCollision(z))return;
 z.setCustomName(Component.literal(q.getGameProfile().getName()));z.setCustomNameVisible(true);z.setSilent(true);z.setNoAi(false);
 for(var slot:EquipmentSlot.values()){z.setItemSlot(slot,q.getItemBySlot(slot).copy());z.setDropChance(slot,0f);}
 z.addTag("forgotten_temporary");z.getPersistentData().putLong("expire",l.getGameTime()+3600);z.getPersistentData().putUUID("victim",p.getUUID());z.getPersistentData().putLong("reveal",l.getGameTime()+600+p.getRandom().nextInt(1200));
 PredatorPhysics.buff(z,240);l.addFreshEntity(z);
 
 }
 }
 @SubscribeEvent public void cleanup(TickEvent.LevelTickEvent e){if(e.phase!=TickEvent.Phase.END||!(e.level instanceof ServerLevel l)||l.getGameTime()%20!=0)return;for(var x:l.getAllEntities())if(x.getTags().contains("forgotten_temporary")){if(l.getGameTime()>=x.getPersistentData().getLong("expire"))x.discard();else {if(x instanceof HorrorMob z){MimicBrain.tick(l,z);EncounterBrain.tick(l,z);}}}}
}