package ru.mcdayz.holdclick;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.audio.ISound.AttenuationType;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent.ElementType;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent.Phase;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public class HitMarker {
   private static final Minecraft mc = Minecraft.func_71410_x();
   private final CopyOnWriteArrayList<HitMark> hitMarks = new CopyOnWriteArrayList();
   private final Map<Integer, Float> healthMap = new HashMap();
   private final Map<Integer, Long> recentHits = new HashMap();
   private long lastShotTime = 0L;
   private int killStreak = 0;
   private long lastKillTime = 0L;
   private static final float HIT_R = 1.0F;
   private static final float HIT_G = 0.3F;
   private static final float HIT_B = 0.0F;
   private static final float HEADSHOT_R = 1.0F;
   private static final float HEADSHOT_G = 0.84F;
   private static final float HEADSHOT_B = 0.0F;
   private static final SoundEvent HIT_SOUND = (SoundEvent)(new SoundEvent(new ResourceLocation("mcdayzholdclick", "hit"))).setRegistryName("hit");
   private static final SoundEvent KILL_SOUND = (SoundEvent)(new SoundEvent(new ResourceLocation("mcdayzholdclick", "kill"))).setRegistryName("kill");
   private static final SoundEvent HEADSHOT_SOUND = (SoundEvent)(new SoundEvent(new ResourceLocation("mcdayzholdclick", "headshot"))).setRegistryName("headshot");

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent event) {
      if (mc.field_71441_e != null && mc.field_71439_g != null && event.phase == Phase.END) {
         if (Settings.hitMarkerEnabled) {
            if (System.currentTimeMillis() - this.lastKillTime > 5000L) {
               this.killStreak = 0;
            }

            long now = System.currentTimeMillis();
            if (Mouse.isButtonDown(0)) {
               this.lastShotTime = now;
            }

            for(EntityLivingBase entity : mc.field_71441_e.func_175644_a(EntityLivingBase.class, (e) -> e != mc.field_71439_g)) {
               int id = entity.func_145782_y();
               float currentHealth = entity.func_110143_aJ();
               if (this.healthMap.containsKey(id)) {
                  float lastHealth = (Float)this.healthMap.get(id);
                  if (currentHealth < lastHealth) {
                     float damage = lastHealth - currentHealth;
                     boolean ourHit = false;
                     double distance = (double)mc.field_71439_g.func_70032_d(entity);
                     long timeSinceShot = now - this.lastShotTime;
                     if (timeSinceShot < 3000L) {
                        ourHit = true;
                     }

                     if (!ourHit && this.recentHits.containsKey(id) && now - (Long)this.recentHits.get(id) < 500L) {
                        ourHit = true;
                     }

                     if (!ourHit && distance < (double)6.0F) {
                        ourHit = true;
                     }

                     if (ourHit) {
                        boolean isHeadshot = false;
                        double eyeHeightDiff = entity.field_70163_u + (double)entity.func_70047_e() - (mc.field_71439_g.field_70163_u + (double)mc.field_71439_g.func_70047_e());
                        if (eyeHeightDiff > -0.3 && eyeHeightDiff < (double)0.5F) {
                           isHeadshot = true;
                        }

                        this.hitMarks.add(new HitMark(now, isHeadshot));
                        if (Settings.hitSoundEnabled) {
                           this.playHitSound(isHeadshot);
                        }

                        this.recentHits.put(id, now);
                        System.out.println("[HitMarker] ✓ HIT! entity=" + entity.func_70005_c_() + " damage=" + String.format("%.1f", damage) + " distance=" + String.format("%.1f", distance) + " timeSinceShot=" + timeSinceShot + "ms headshot=" + isHeadshot);
                     }
                  }

                  if ((currentHealth <= 0.0F || entity.field_70128_L) && lastHealth > 0.0F && this.recentHits.containsKey(id) && now - (Long)this.recentHits.get(id) < 4000L) {
                     if (Settings.killSoundEnabled) {
                        this.playKillSound();
                     }

                     ++this.killStreak;
                     this.lastKillTime = now;
                     System.out.println("[HitMarker] ★ KILL! entity=" + entity.func_70005_c_() + " killstreak=" + this.killStreak);
                  }
               }

               this.healthMap.put(id, currentHealth);
               if (entity.field_70128_L) {
                  this.healthMap.remove(id);
                  this.recentHits.remove(id);
               }
            }

            this.recentHits.entrySet().removeIf((entry) -> now - (Long)entry.getValue() > 4000L);
         }
      }
   }

   @SubscribeEvent
   public void onRender(RenderGameOverlayEvent.Post event) {
      if (event.getType() == ElementType.CROSSHAIRS) {
         if (Settings.hitMarkerEnabled) {
            ScaledResolution sr = new ScaledResolution(mc);
            int centerX = sr.func_78326_a() / 2;
            int centerY = sr.func_78328_b() / 2;
            GlStateManager.func_179094_E();
            GlStateManager.func_179147_l();
            GlStateManager.func_179090_x();
            GlStateManager.func_179097_i();
            long now = System.currentTimeMillis();

            for(HitMark mark : this.hitMarks) {
               long age = now - mark.time;
               if (age > 500L) {
                  this.hitMarks.remove(mark);
               } else {
                  float progress = (float)age / 500.0F;
                  float alpha = 1.0F - progress;
                  switch (Settings.hitMarkerStyle) {
                     case 0:
                        this.drawExpandingCross(centerX, centerY, progress, alpha, mark.isHeadshot);
                        break;
                     case 1:
                        this.drawRotatingCross(centerX, centerY, progress, alpha, mark.isHeadshot);
                        break;
                     case 2:
                        this.drawCircle(centerX, centerY, progress, alpha, mark.isHeadshot);
                        break;
                     case 3:
                        this.drawSquare(centerX, centerY, progress, alpha, mark.isHeadshot);
                        break;
                     case 4:
                        this.drawPlus(centerX, centerY, progress, alpha, mark.isHeadshot);
                  }
               }
            }

            if (Settings.showKillstreak && this.killStreak > 1) {
               GlStateManager.func_179098_w();
               String text = "x" + this.killStreak;
               int textWidth = mc.field_71466_p.func_78256_a(text);
               float pulse = 1.0F + (float)Math.sin((double)System.currentTimeMillis() / (double)100.0F) * 0.1F;
               GlStateManager.func_179094_E();
               GlStateManager.func_179109_b((float)centerX, (float)(centerY + 15), 0.0F);
               GlStateManager.func_179152_a(pulse, pulse, 1.0F);
               mc.field_71466_p.func_175063_a(text, (float)(-textWidth / 2), 0.0F, -65536);
               GlStateManager.func_179121_F();
               GlStateManager.func_179090_x();
            }

            GlStateManager.func_179126_j();
            GlStateManager.func_179098_w();
            GlStateManager.func_179084_k();
            GlStateManager.func_179121_F();
         }
      }
   }

   private void drawExpandingCross(int cx, int cy, float progress, float alpha, boolean headshot) {
      float size = 5.0F + progress * 15.0F;
      float thickness = headshot ? 4.0F : 3.0F;
      GL11.glLineWidth(thickness);
      if (headshot) {
         GlStateManager.func_179131_c(1.0F, 0.84F, 0.0F, alpha);
      } else {
         GlStateManager.func_179131_c(1.0F, 0.3F, 0.0F, alpha);
      }

      this.drawLine((double)((float)cx - size), (double)((float)cy - size), (double)((float)cx - size + 6.0F), (double)((float)cy - size + 6.0F));
      this.drawLine((double)((float)cx + size), (double)((float)cy - size), (double)((float)cx + size - 6.0F), (double)((float)cy - size + 6.0F));
      this.drawLine((double)((float)cx - size), (double)((float)cy + size), (double)((float)cx - size + 6.0F), (double)((float)cy + size - 6.0F));
      this.drawLine((double)((float)cx + size), (double)((float)cy + size), (double)((float)cx + size - 6.0F), (double)((float)cy + size - 6.0F));
      if (headshot) {
         GL11.glLineWidth(1.5F);
         GlStateManager.func_179131_c(1.0F, 0.0F, 0.0F, alpha * 0.5F);
         float glowSize = size + 2.0F;
         this.drawLine((double)((float)cx - glowSize), (double)((float)cy - glowSize), (double)((float)cx - glowSize + 6.0F), (double)((float)cy - glowSize + 6.0F));
         this.drawLine((double)((float)cx + glowSize), (double)((float)cy - glowSize), (double)((float)cx + glowSize - 6.0F), (double)((float)cy - glowSize + 6.0F));
         this.drawLine((double)((float)cx - glowSize), (double)((float)cy + glowSize), (double)((float)cx - glowSize + 6.0F), (double)((float)cy + glowSize - 6.0F));
         this.drawLine((double)((float)cx + glowSize), (double)((float)cy + glowSize), (double)((float)cx + glowSize - 6.0F), (double)((float)cy + glowSize - 6.0F));
      }

   }

   private void drawRotatingCross(int cx, int cy, float progress, float alpha, boolean headshot) {
      float size = 10.0F;
      float angle = progress * 720.0F;
      float thickness = headshot ? 4.0F : 3.0F;
      GL11.glLineWidth(thickness);
      if (headshot) {
         GlStateManager.func_179131_c(1.0F, 0.84F, 0.0F, alpha);
      } else {
         GlStateManager.func_179131_c(1.0F, 0.3F, 0.0F, alpha);
      }

      GlStateManager.func_179094_E();
      GlStateManager.func_179109_b((float)cx, (float)cy, 0.0F);
      GlStateManager.func_179114_b(angle, 0.0F, 0.0F, 1.0F);
      this.drawLine((double)(-size), (double)(-size), (double)(-size + 6.0F), (double)(-size + 6.0F));
      this.drawLine((double)size, (double)(-size), (double)(size - 6.0F), (double)(-size + 6.0F));
      this.drawLine((double)(-size), (double)size, (double)(-size + 6.0F), (double)(size - 6.0F));
      this.drawLine((double)size, (double)size, (double)(size - 6.0F), (double)(size - 6.0F));
      GlStateManager.func_179121_F();
   }

   private void drawCircle(int cx, int cy, float progress, float alpha, boolean headshot) {
      float radius = 5.0F + progress * 12.0F;
      float thickness = headshot ? 4.0F : 3.0F;
      GL11.glLineWidth(thickness);
      if (headshot) {
         GlStateManager.func_179131_c(1.0F, 0.84F, 0.0F, alpha);
      } else {
         GlStateManager.func_179131_c(1.0F, 0.3F, 0.0F, alpha);
      }

      GL11.glBegin(2);

      for(int i = 0; i < 48; ++i) {
         double angle = (Math.PI * 2D) * (double)i / (double)48.0F;
         GL11.glVertex2d((double)cx + Math.cos(angle) * (double)radius, (double)cy + Math.sin(angle) * (double)radius);
      }

      GL11.glEnd();
      if (headshot) {
         GL11.glLineWidth(2.0F);
         GlStateManager.func_179131_c(1.0F, 0.0F, 0.0F, alpha * 0.6F);
         GL11.glBegin(2);

         for(int i = 0; i < 48; ++i) {
            double angle = (Math.PI * 2D) * (double)i / (double)48.0F;
            GL11.glVertex2d((double)cx + Math.cos(angle) * (double)(radius - 3.0F), (double)cy + Math.sin(angle) * (double)(radius - 3.0F));
         }

         GL11.glEnd();
      }

   }

   private void drawSquare(int cx, int cy, float progress, float alpha, boolean headshot) {
      float size = 5.0F + progress * 12.0F;
      float thickness = headshot ? 4.0F : 3.0F;
      GL11.glLineWidth(thickness);
      if (headshot) {
         GlStateManager.func_179131_c(1.0F, 0.84F, 0.0F, alpha);
      } else {
         GlStateManager.func_179131_c(1.0F, 0.3F, 0.0F, alpha);
      }

      GL11.glBegin(2);
      GL11.glVertex2d((double)((float)cx - size), (double)((float)cy - size));
      GL11.glVertex2d((double)((float)cx + size), (double)((float)cy - size));
      GL11.glVertex2d((double)((float)cx + size), (double)((float)cy + size));
      GL11.glVertex2d((double)((float)cx - size), (double)((float)cy + size));
      GL11.glEnd();
      if (headshot) {
         GL11.glLineWidth(2.0F);
         GlStateManager.func_179131_c(1.0F, 0.0F, 0.0F, alpha * 0.5F);
         this.drawLine((double)((float)cx - size), (double)((float)cy - size), (double)((float)cx + size), (double)((float)cy + size));
         this.drawLine((double)((float)cx + size), (double)((float)cy - size), (double)((float)cx - size), (double)((float)cy + size));
      }

   }

   private void drawPlus(int cx, int cy, float progress, float alpha, boolean headshot) {
      float size = 5.0F + progress * 12.0F;
      float thickness = headshot ? 4.0F : 3.0F;
      GL11.glLineWidth(thickness);
      if (headshot) {
         GlStateManager.func_179131_c(1.0F, 0.84F, 0.0F, alpha);
      } else {
         GlStateManager.func_179131_c(1.0F, 0.3F, 0.0F, alpha);
      }

      this.drawLine((double)cx, (double)((float)cy - size), (double)cx, (double)((float)cy + size));
      this.drawLine((double)((float)cx - size), (double)cy, (double)((float)cx + size), (double)cy);
      if (headshot) {
         GL11.glPointSize(6.0F);
         GlStateManager.func_179131_c(1.0F, 0.0F, 0.0F, alpha);
         GL11.glBegin(0);
         GL11.glVertex2d((double)cx, (double)((float)cy - size));
         GL11.glVertex2d((double)cx, (double)((float)cy + size));
         GL11.glVertex2d((double)((float)cx - size), (double)cy);
         GL11.glVertex2d((double)((float)cx + size), (double)cy);
         GL11.glEnd();
      }

   }

   private void drawLine(double x1, double y1, double x2, double y2) {
      GL11.glBegin(1);
      GL11.glVertex2d(x1, y1);
      GL11.glVertex2d(x2, y2);
      GL11.glEnd();
   }

   private void playHitSound(boolean headshot) {
      try {
         if (!Settings.hitSoundEnabled) {
            return;
         }

         SoundEvent sound = headshot && Settings.headshotSoundEnabled ? HEADSHOT_SOUND : HIT_SOUND;
         float pitch = headshot ? 1.2F : 1.0F;
         mc.func_147118_V().func_147682_a(new PositionedSoundRecord(sound.func_187503_a(), SoundCategory.PLAYERS, 3.0F, pitch, false, 0, AttenuationType.NONE, 0.0F, 0.0F, 0.0F));
      } catch (Exception e) {
         e.printStackTrace();
      }

   }

   private void playKillSound() {
      try {
         if (!Settings.killSoundEnabled) {
            return;
         }

         mc.func_147118_V().func_147682_a(new PositionedSoundRecord(KILL_SOUND.func_187503_a(), SoundCategory.PLAYERS, 3.0F, 1.0F, false, 0, AttenuationType.NONE, 0.0F, 0.0F, 0.0F));
      } catch (Exception e) {
         e.printStackTrace();
      }

   }

   private static class HitMark {
      long time;
      boolean isHeadshot;

      HitMark(long time, boolean isHeadshot) {
         this.time = time;
         this.isHeadshot = isHeadshot;
      }
   }
}
