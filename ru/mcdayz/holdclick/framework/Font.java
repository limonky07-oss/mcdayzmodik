package ru.mcdayz.holdclick.framework;

import net.minecraft.client.Minecraft;

public class Font {
   private final float size;

   public Font(float size) {
      this.size = size;
   }

   public float height() {
      return (float)Minecraft.func_71410_x().field_71466_p.field_78288_b * (this.size / 8.0F);
   }

   public float getSize() {
      return this.size;
   }
}
