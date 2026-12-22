package dev.forgotten;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraft.resources.ResourceLocation;
@Mod.EventBusSubscriber(modid="forgotten")
public final class ForgottenCommands {
 @SubscribeEvent public static void register(RegisterCommandsEvent e){
 e.getDispatcher().register(Commands.literal("forgotten")
 .then(Commands.literal("status").executes(c->{var p=c.getSource().getPlayerOrException();var d=p.getPersistentData().getCompound("PlayerPersisted");c.getSource().sendSuccess(()->Component.literal("Chapter: "+d.getInt("chapter")+" | Minutes: "+d.getLong("forgotten_ticks")/1200+" | Grandpa: "+d.getInt("grandpa_stage")),false);return 1;}))
 .then(Commands.literal("spawn").requires(s->s.hasPermission(2)).then(Commands.argument("monster",StringArgumentType.word()).suggests((c,b)->{for(var t:ForgottenRegistry.TYPES)b.suggest(t.getId().getPath());return b.buildFuture();}).executes(c->{var s=c.getSource();var id=StringArgumentType.getString(c,"monster");var type=ForgeRegistries.ENTITY_TYPES.getValue(new ResourceLocation("forgotten",id));if(type==null){s.sendFailure(Component.literal("Unknown monster"));return 0;}var m=type.create(s.getLevel());if(!(m instanceof HorrorMob h))return 0;var pos=s.getPosition();h.moveTo(pos.x+3,pos.y,pos.z,0,0);if(!s.getLevel().noCollision(h))return 0;h.addTag("forgotten_temporary");h.getPersistentData().putLong("expire",s.getLevel().getGameTime()+12000);PredatorPhysics.buff(h,id.equals("vexel")?420:150);s.getLevel().addFreshEntity(h);return 1;})))
 .then(Commands.literal("clear").requires(s->s.hasPermission(2)).executes(c->{int n=0;for(var x:c.getSource().getLevel().getAllEntities())if(x instanceof HorrorMob){x.discard();n++;}return n;}))
 .then(Commands.literal("chapter").requires(s->s.hasPermission(2)).then(Commands.argument("number",IntegerArgumentType.integer(0,12)).executes(c->{var p=c.getSource().getPlayerOrException();var root=p.getPersistentData();var d=root.getCompound("PlayerPersisted");root.put("PlayerPersisted",d);int n=IntegerArgumentType.getInteger(c,"number");d.putInt("chapter",n);d.putLong("forgotten_ticks",n==0?0:Forgotten.TIMES[n-1]*1200L);return 1;})))
 .then(Commands.literal("night").requires(s->s.hasPermission(2)).executes(c->{c.getSource().getLevel().setDayTime(18000);return 1;}))
 .then(Commands.literal("day").requires(s->s.hasPermission(2)).executes(c->{c.getSource().getLevel().setDayTime(1000);return 1;}))
 .then(Commands.literal("heal").requires(s->s.hasPermission(2)).executes(c->{var p=c.getSource().getPlayerOrException();p.setHealth(p.getMaxHealth());p.getPersistentData().remove("forgotten_bleed_until");return 1;})));
 }
}