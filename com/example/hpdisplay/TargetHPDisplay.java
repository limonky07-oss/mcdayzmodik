package com.example.hpdisplay;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent.Phase;
import org.lwjgl.input.Keyboard;
import ru.mcdayz.holdclick.Settings;

@Mod(
   modid = "hpdisplay",
   name = "Target HP Hearts Above Head",
   version = "1.1",
   clientSideOnly = true,
   acceptedMinecraftVersions = "[1.12.2]"
)
public class TargetHPDisplay {
   private static final Minecraft mc = Minecraft.func_71410_x();
   public static KeyBinding moveUp = new KeyBinding("Выше (+)", 78, "HP Hearts");
   public static KeyBinding moveDown = new KeyBinding("Ниже (-)", 74, "HP Hearts");
   private static double offsetY = 0.3;
   private List<EntityPlayer> visiblePlayers = new ArrayList();

   @EventHandler
   public void init(FMLInitializationEvent event) {
      ClientRegistry.registerKeyBinding(moveUp);
      ClientRegistry.registerKeyBinding(moveDown);
      MinecraftForge.EVENT_BUS.register(this);
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent event) {
      if (event.phase == Phase.END && mc.field_71441_e != null && mc.field_71439_g != null) {
         boolean shift = Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54);
         double speed = shift ? 0.1 : 0.01;
         if (moveUp.func_151468_f()) {
            offsetY += speed;
         }

         if (moveDown.func_151468_f()) {
            offsetY -= speed;
         }

         this.visiblePlayers.clear();

         for(EntityPlayer p : mc.field_71441_e.func_72872_a(EntityPlayer.class, new AxisAlignedBB(mc.field_71439_g.field_70165_t - (double)100.0F, mc.field_71439_g.field_70163_u - (double)50.0F, mc.field_71439_g.field_70161_v - (double)100.0F, mc.field_71439_g.field_70165_t + (double)100.0F, mc.field_71439_g.field_70163_u + (double)50.0F, mc.field_71439_g.field_70161_v + (double)100.0F))) {
            if (p != mc.field_71439_g && p.func_70089_S()) {
               this.visiblePlayers.add(p);
            }
         }

      }
   }

   @SubscribeEvent
   public void onRenderWorldLast(RenderWorldLastEvent event) {
      if (Settings.healthDisplayEnabled) {
         if (!this.visiblePlayers.isEmpty()) {
            mc.func_110434_K().func_110577_a(Gui.field_110324_m);
            GlStateManager.func_179140_f();
            GlStateManager.func_179097_i();
            GlStateManager.func_179147_l();
            GlStateManager.func_179120_a(770, 771, 1, 0);

            for(EntityPlayer player : this.visiblePlayers) {
               float health = player.func_110143_aJ();
               int fullHearts = (int)(health / 2.0F);
               boolean halfHeart = health % 2.0F > 0.01F;
               double x = player.field_70142_S + (player.field_70165_t - player.field_70142_S) * (double)event.getPartialTicks();
               double y = player.field_70137_T + (player.field_70163_u - player.field_70137_T) * (double)event.getPartialTicks() + (double)player.field_70131_O + offsetY;
               double z = player.field_70136_U + (player.field_70161_v - player.field_70136_U) * (double)event.getPartialTicks();
               x -= mc.func_175598_ae().field_78730_l;
               y -= mc.func_175598_ae().field_78731_m;
               z -= mc.func_175598_ae().field_78728_n;
               double distSq = x * x + y * y + z * z;
               double distance = Math.sqrt(distSq);
               float baseScale = 0.04F;
               float distanceScale = (float)((double)1.0F + distance * 0.015);
               float finalScale = baseScale * distanceScale;
               GlStateManager.func_179094_E();
               GlStateManager.func_179137_b(x, y, z);
               GlStateManager.func_187432_a(0.0F, 1.0F, 0.0F);
               GlStateManager.func_179114_b(-mc.func_175598_ae().field_78735_i, 0.0F, 1.0F, 0.0F);
               GlStateManager.func_179114_b(mc.func_175598_ae().field_78732_j, 1.0F, 0.0F, 0.0F);
               GlStateManager.func_179152_a(-finalScale, -finalScale, finalScale);
               GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
               int maxHearts = Math.min(10, fullHearts + (halfHeart ? 1 : 0) + 1);
               int heartX = -40;

               for(int i = 0; i < maxHearts; ++i) {
                  Gui.func_146110_a(heartX, -4, 16.0F, 0.0F, 9, 9, 256.0F, 256.0F);
                  if (i < fullHearts) {
                     Gui.func_146110_a(heartX, -4, 52.0F, 0.0F, 9, 9, 256.0F, 256.0F);
                  } else if (i == fullHearts && halfHeart) {
                     Gui.func_146110_a(heartX, -4, 61.0F, 0.0F, 9, 9, 256.0F, 256.0F);
                  }

                  heartX += 8;
               }

               GlStateManager.func_179121_F();
            }

            GlStateManager.func_179126_j();
            GlStateManager.func_179145_e();
            GlStateManager.func_179084_k();
            GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
         }
      }
   }
}
