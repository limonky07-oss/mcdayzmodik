package ru.mcdayz.holdclick;

import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent.ElementType;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;

@Mod(
   modid = "healthheartmod",
   name = "Health Hearts Pro",
   version = "1.2",
   acceptedMinecraftVersions = "[1.12.2]"
)
public class HealthDisplayMod {
   public static final String MODID = "healthheartmod";
   public static final String NAME = "Health Hearts Pro";
   public static final String VERSION = "1.2";
   private static int posX = 10;
   private static int posY = 10;
   private static Configuration config;
   private static KeyBinding keyOpenGui;
   private static final ResourceLocation ICONS = new ResourceLocation("textures/gui/icons.png");
   private static final Random rand = new Random();

   @EventHandler
   public void preInit(FMLPreInitializationEvent event) {
      config = new Configuration(event.getSuggestedConfigurationFile());
      posX = config.getInt("posX", "General", 10, 0, 2000, "X Position");
      posY = config.getInt("posY", "General", 10, 0, 2000, "Y Position");
   }

   @EventHandler
   public void init(FMLInitializationEvent event) {
      MinecraftForge.EVENT_BUS.register(this);
      keyOpenGui = new KeyBinding("Move Health Display", 35, "Health Mod");
      ClientRegistry.registerKeyBinding(keyOpenGui);
   }

   private static void renderHUD(Minecraft mc) {
      float health = mc.field_71439_g.func_110143_aJ();
      float maxHealth = mc.field_71439_g.func_110138_aP();
      float absorption = mc.field_71439_g.func_110139_bj();
      boolean highlight = false;
      if (health < 4.0F && System.currentTimeMillis() / 250L % 2L == 0L) {
         highlight = true;
      }

      GlStateManager.func_179094_E();
      GlStateManager.func_179152_a(1.5F, 1.5F, 1.5F);
      String text = String.format("%.1f / %.1f HP", health, maxHealth);
      mc.field_71466_p.func_175063_a(text, (float)posX / 1.5F, (float)posY / 1.5F, highlight ? 16777215 : 16724787);
      GlStateManager.func_179121_F();
      mc.func_110434_K().func_110577_a(ICONS);
      GlStateManager.func_179147_l();
      GlStateManager.func_179097_i();
      int totalHearts = MathHelper.func_76123_f(maxHealth / 2.0F);
      int absorbHearts = MathHelper.func_76123_f(absorption / 2.0F);

      for(int i = 0; i < totalHearts + absorbHearts; ++i) {
         int row = i / 10;
         int col = i % 10;
         int x = posX + col * 12;
         int y = posY + 22 + row * 13;
         if (health <= 4.0F) {
            y += rand.nextInt(2);
         }

         GlStateManager.func_179094_E();
         GlStateManager.func_179109_b((float)x, (float)y, 0.0F);
         GlStateManager.func_179152_a(1.3F, 1.3F, 1.3F);
         mc.field_71456_v.func_73729_b(0, 0, highlight ? 25 : 16, 0, 9, 9);
         if (i < totalHearts) {
            if (health > (float)(i * 2 + 1)) {
               mc.field_71456_v.func_73729_b(0, 0, 52, 0, 9, 9);
            } else if (health > (float)(i * 2)) {
               mc.field_71456_v.func_73729_b(0, 0, 61, 0, 9, 9);
            }
         } else {
            int aIndex = i - totalHearts;
            if (absorption > (float)(aIndex * 2 + 1)) {
               mc.field_71456_v.func_73729_b(0, 0, 160, 0, 9, 9);
            } else if (absorption > (float)(aIndex * 2)) {
               mc.field_71456_v.func_73729_b(0, 0, 169, 0, 9, 9);
            }
         }

         GlStateManager.func_179121_F();
      }

      GlStateManager.func_179126_j();
      GlStateManager.func_179084_k();
   }

   @SubscribeEvent
   public void onRenderOverlay(RenderGameOverlayEvent.Post event) {
      if (event.getType() == ElementType.ALL) {
         Minecraft mc = Minecraft.func_71410_x();
         if (mc.field_71439_g != null && !(mc.field_71462_r instanceof MoveGui)) {
            renderHUD(mc);
         }
      }

   }

   @SubscribeEvent
   public void onKeyInput(InputEvent.KeyInputEvent event) {
      if (keyOpenGui.func_151468_f()) {
         Minecraft.func_71410_x().func_147108_a(new MoveGui());
      }

   }

   public static class MoveGui extends GuiScreen {
      private boolean dragging = false;
      private int lastX;
      private int lastY;

      public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
         this.func_146276_q_();
         HealthDisplayMod.renderHUD(this.field_146297_k);
         this.func_73732_a(this.field_146289_q, "Перетащите мышкой | ESC чтобы сохранить", this.field_146294_l / 2, 20, 16777215);
         super.func_73863_a(mouseX, mouseY, partialTicks);
      }

      protected void func_73864_a(int mouseX, int mouseY, int mouseButton) {
         if (mouseX >= HealthDisplayMod.posX && mouseX <= HealthDisplayMod.posX + 80 && mouseY >= HealthDisplayMod.posY && mouseY <= HealthDisplayMod.posY + 30) {
            this.dragging = true;
            this.lastX = mouseX;
            this.lastY = mouseY;
         }

      }

      protected void func_146286_b(int mouseX, int mouseY, int state) {
         if (this.dragging) {
            this.dragging = false;
            HealthDisplayMod.config.get("General", "posX", 10).set(HealthDisplayMod.posX);
            HealthDisplayMod.config.get("General", "posY", 10).set(HealthDisplayMod.posY);
            HealthDisplayMod.config.save();
         }

      }

      protected void func_146273_a(int mouseX, int mouseY, int clickedMouseButton, long timeSinceLastClick) {
         if (this.dragging) {
            HealthDisplayMod.posX = HealthDisplayMod.posX + (mouseX - this.lastX);
            HealthDisplayMod.posY = HealthDisplayMod.posY + (mouseY - this.lastY);
            this.lastX = mouseX;
            this.lastY = mouseY;
         }

      }

      public boolean func_73868_f() {
         return false;
      }
   }
}
