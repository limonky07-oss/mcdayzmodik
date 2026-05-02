package ru.mcdayz.holdclick;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class Freecam {
   private final Minecraft mc = Minecraft.func_71410_x();
   private boolean isRidingEntity;
   private Entity ridingEntity;
   private EntityOtherPlayerMP clonedPlayer;
   private double posX;
   private double posY;
   private double posZ;
   private float pitch;
   private float yaw;
   private boolean wasEnabled = false;

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent event) {
      if (this.mc.field_71441_e != null && this.mc.field_71439_g != null && this.mc.field_71439_g.func_110124_au() != null) {
         if (Settings.freecamEnabled && !this.wasEnabled) {
            this.onEnable();
            this.wasEnabled = true;
         } else if (!Settings.freecamEnabled && this.wasEnabled) {
            this.onDisable();
            this.wasEnabled = false;
         }

         if (Settings.freecamEnabled) {
            if (this.mc.field_71439_g == null) {
               Settings.freecamEnabled = false;
            } else {
               this.mc.field_71439_g.field_71075_bZ.field_75100_b = true;
               this.mc.field_71439_g.field_71075_bZ.func_75092_a((float)Settings.freecamSpeed / 100.0F);
               this.mc.field_71439_g.field_70145_X = true;
               this.mc.field_71439_g.field_70122_E = false;
               this.mc.field_71439_g.field_70143_R = 0.0F;
            }
         }
      }
   }

   @SubscribeEvent
   public void onLivingUpdate(LivingEvent.LivingUpdateEvent event) {
      if (Settings.freecamEnabled) {
         if (this.mc.field_71441_e != null && this.mc.field_71439_g != null && this.mc.field_71439_g.func_110124_au() != null) {
            this.mc.field_71439_g.field_70145_X = true;
         }
      }
   }

   private void onEnable() {
      if (this.mc.field_71439_g != null) {
         this.mc.field_71439_g.field_70181_x = (double)0.0F;
         this.isRidingEntity = this.mc.field_71439_g.func_184187_bx() != null;
         if (this.mc.field_71439_g.func_184187_bx() == null) {
            this.mc.field_71439_g.field_70145_X = true;
            this.posX = this.mc.field_71439_g.field_70165_t;
            this.posY = this.mc.field_71439_g.field_70163_u;
            this.posZ = this.mc.field_71439_g.field_70161_v;
         } else {
            this.ridingEntity = this.mc.field_71439_g.func_184187_bx();
            this.mc.field_71439_g.func_184210_p();
         }

         this.pitch = this.mc.field_71439_g.field_70125_A;
         this.yaw = this.mc.field_71439_g.field_70177_z;
         this.mc.field_71439_g.field_70145_X = true;
         this.clonedPlayer = new EntityOtherPlayerMP(this.mc.field_71441_e, this.mc.func_110432_I().func_148256_e());
         this.clonedPlayer.func_82149_j(this.mc.field_71439_g);
         this.clonedPlayer.field_70759_as = this.mc.field_71439_g.field_70759_as;
         this.mc.field_71441_e.func_73027_a(-100, this.clonedPlayer);
         this.mc.field_71439_g.field_71075_bZ.field_75100_b = true;
         this.clonedPlayer.field_71071_by = this.mc.field_71439_g.field_71071_by;
         this.mc.field_71439_g.field_71075_bZ.func_75092_a((float)Settings.freecamSpeed / 100.0F);
      }

   }

   private void onDisable() {
      EntityPlayer localPlayer = this.mc.field_71439_g;
      if (localPlayer != null) {
         this.mc.field_71439_g.func_70080_a(this.posX, this.posY, this.posZ, this.yaw, this.pitch);
         this.mc.field_71441_e.func_73028_b(-100);
         this.posX = this.posY = this.posZ = (double)0.0F;
         this.pitch = this.yaw = 0.0F;
         this.mc.field_71439_g.field_71075_bZ.field_75100_b = false;
         this.mc.field_71439_g.field_71075_bZ.func_75092_a(0.05F);
         this.mc.field_71439_g.field_70145_X = false;
         this.mc.field_71439_g.field_70159_w = this.mc.field_71439_g.field_70181_x = this.mc.field_71439_g.field_70179_y = (double)0.0F;
         if (this.isRidingEntity) {
            this.mc.field_71439_g.func_184205_a(this.ridingEntity, true);
         }
      }

   }
}
