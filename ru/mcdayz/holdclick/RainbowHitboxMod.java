package ru.mcdayz.holdclick;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager.DestFactor;
import net.minecraft.client.renderer.GlStateManager.SourceFactor;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityEgg;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.lwjgl.opengl.GL11;

@Mod(
   modid = "rainbowhitbox",
   name = "Rainbow Hitbox",
   version = "1.0",
   clientSideOnly = true,
   acceptedMinecraftVersions = "[1.12.2]"
)
public class RainbowHitboxMod {
   @EventHandler
   public void init(FMLInitializationEvent event) {
      MinecraftForge.EVENT_BUS.register(this);
   }

   @SubscribeEvent
   public void onRenderWorldLast(RenderWorldLastEvent event) {
      if (Settings.rainbowHitboxEnabled) {
         Minecraft mc = Minecraft.func_71410_x();
         EntityPlayer viewer = mc.field_71439_g;
         if (viewer != null && mc.field_71441_e != null) {
            double interpolatedX = viewer.field_70142_S + (viewer.field_70165_t - viewer.field_70142_S) * (double)event.getPartialTicks();
            double interpolatedY = viewer.field_70137_T + (viewer.field_70163_u - viewer.field_70137_T) * (double)event.getPartialTicks();
            double interpolatedZ = viewer.field_70136_U + (viewer.field_70161_v - viewer.field_70136_U) * (double)event.getPartialTicks();
            List<EntityPlayer> players = mc.field_71441_e.field_73010_i;
            GlStateManager.func_179090_x();
            GlStateManager.func_179140_f();
            GlStateManager.func_179097_i();
            GlStateManager.func_179147_l();
            GlStateManager.func_187428_a(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA, SourceFactor.ONE, DestFactor.ZERO);
            GL11.glLineWidth(1.0F);
            Tessellator tessellator = Tessellator.func_178181_a();
            BufferBuilder buffer = tessellator.func_178180_c();
            buffer.func_181668_a(1, DefaultVertexFormats.field_181706_f);
            float r = 0.0F;
            float g = 0.5F;
            float b = 1.0F;
            float a = 1.0F;

            for(EntityPlayer entity : players) {
               if (entity != viewer || mc.field_71474_y.field_74320_O != 0) {
                  double entityX = entity.field_70142_S + (entity.field_70165_t - entity.field_70142_S) * (double)event.getPartialTicks();
                  double entityY = entity.field_70137_T + (entity.field_70163_u - entity.field_70137_T) * (double)event.getPartialTicks();
                  double entityZ = entity.field_70136_U + (entity.field_70161_v - entity.field_70136_U) * (double)event.getPartialTicks();
                  double x = entityX - interpolatedX;
                  double y = entityY - interpolatedY;
                  double z = entityZ - interpolatedZ;
                  AxisAlignedBB box = entity.func_174813_aQ();
                  this.addBoxToBuffer(buffer, box, entity, x, y, z, r, g, b, a);
               }
            }

            if (Settings.hitboxEggsEnabled) {
               for(Entity entity : mc.field_71441_e.field_72996_f) {
                  if (entity instanceof EntityEgg) {
                     double entityX = entity.field_70142_S + (entity.field_70165_t - entity.field_70142_S) * (double)event.getPartialTicks();
                     double entityY = entity.field_70137_T + (entity.field_70163_u - entity.field_70137_T) * (double)event.getPartialTicks();
                     double entityZ = entity.field_70136_U + (entity.field_70161_v - entity.field_70136_U) * (double)event.getPartialTicks();
                     double x = entityX - interpolatedX;
                     double y = entityY - interpolatedY;
                     double z = entityZ - interpolatedZ;
                     AxisAlignedBB box = entity.func_174813_aQ();
                     this.addBoxToBuffer(buffer, box, entity, x, y, z, r, g, b, a);
                  }
               }
            }

            tessellator.func_78381_a();
            GlStateManager.func_179084_k();
            GlStateManager.func_179126_j();
            GlStateManager.func_179098_w();
            GlStateManager.func_179145_e();
         }
      }
   }

   private void addBoxToBuffer(BufferBuilder buffer, AxisAlignedBB box, Entity entity, double x, double y, double z, float r, float g, float b, float a) {
      double minX = box.field_72340_a - entity.field_70165_t + x;
      double minY = box.field_72338_b - entity.field_70163_u + y;
      double minZ = box.field_72339_c - entity.field_70161_v + z;
      double maxX = box.field_72336_d - entity.field_70165_t + x;
      double maxY = box.field_72337_e - entity.field_70163_u + y;
      double maxZ = box.field_72334_f - entity.field_70161_v + z;
      buffer.func_181662_b(minX, minY, minZ).func_181666_a(r, g, b, a).func_181675_d();
      buffer.func_181662_b(maxX, minY, minZ).func_181666_a(r, g, b, a).func_181675_d();
      buffer.func_181662_b(maxX, minY, minZ).func_181666_a(r, g, b, a).func_181675_d();
      buffer.func_181662_b(maxX, minY, maxZ).func_181666_a(r, g, b, a).func_181675_d();
      buffer.func_181662_b(maxX, minY, maxZ).func_181666_a(r, g, b, a).func_181675_d();
      buffer.func_181662_b(minX, minY, maxZ).func_181666_a(r, g, b, a).func_181675_d();
      buffer.func_181662_b(minX, minY, maxZ).func_181666_a(r, g, b, a).func_181675_d();
      buffer.func_181662_b(minX, minY, minZ).func_181666_a(r, g, b, a).func_181675_d();
      buffer.func_181662_b(minX, maxY, minZ).func_181666_a(r, g, b, a).func_181675_d();
      buffer.func_181662_b(maxX, maxY, minZ).func_181666_a(r, g, b, a).func_181675_d();
      buffer.func_181662_b(maxX, maxY, minZ).func_181666_a(r, g, b, a).func_181675_d();
      buffer.func_181662_b(maxX, maxY, maxZ).func_181666_a(r, g, b, a).func_181675_d();
      buffer.func_181662_b(maxX, maxY, maxZ).func_181666_a(r, g, b, a).func_181675_d();
      buffer.func_181662_b(minX, maxY, maxZ).func_181666_a(r, g, b, a).func_181675_d();
      buffer.func_181662_b(minX, maxY, maxZ).func_181666_a(r, g, b, a).func_181675_d();
      buffer.func_181662_b(minX, maxY, minZ).func_181666_a(r, g, b, a).func_181675_d();
      buffer.func_181662_b(minX, minY, minZ).func_181666_a(r, g, b, a).func_181675_d();
      buffer.func_181662_b(minX, maxY, minZ).func_181666_a(r, g, b, a).func_181675_d();
      buffer.func_181662_b(maxX, minY, minZ).func_181666_a(r, g, b, a).func_181675_d();
      buffer.func_181662_b(maxX, maxY, minZ).func_181666_a(r, g, b, a).func_181675_d();
      buffer.func_181662_b(maxX, minY, maxZ).func_181666_a(r, g, b, a).func_181675_d();
      buffer.func_181662_b(maxX, maxY, maxZ).func_181666_a(r, g, b, a).func_181675_d();
      buffer.func_181662_b(minX, minY, maxZ).func_181666_a(r, g, b, a).func_181675_d();
      buffer.func_181662_b(minX, maxY, maxZ).func_181666_a(r, g, b, a).func_181675_d();
   }
}
