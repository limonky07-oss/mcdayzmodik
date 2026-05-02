package ru.mcdayz.holdclick.gui.components;

import net.minecraft.client.Minecraft;
import net.minecraft.util.math.MathHelper;
import ru.mcdayz.holdclick.gui.ColorUtils;
import ru.mcdayz.holdclick.gui.DisplayUtils;
import ru.mcdayz.holdclick.gui.MathUtil;
import ru.mcdayz.holdclick.gui.SliderSetting;
import ru.mcdayz.holdclick.gui.impl.Component;

public class SliderComponent extends Component {
   private final SliderSetting setting;
   private float anim;
   private boolean drag;

   public SliderComponent(SliderSetting setting) {
      this.setting = setting;
      this.setHeight(18.0F);
   }

   public void render(float mouseX, float mouseY) {
      super.render(mouseX, mouseY);
      Minecraft.func_71410_x().field_71466_p.func_175063_a(this.setting.getName(), (float)((int)(this.getX() + 5.0F)), (float)((int)(this.getY() + 2.0F)), -1);
      String valueStr = String.valueOf(this.setting.get());
      int valueWidth = Minecraft.func_71410_x().field_71466_p.func_78256_a(valueStr);
      Minecraft.func_71410_x().field_71466_p.func_175063_a(valueStr, (float)((int)(this.getX() + this.getWidth() - 5.0F - (float)valueWidth)), (float)((int)(this.getY() + 2.0F)), -1);
      DisplayUtils.drawRoundedRect(this.getX() + 5.0F, this.getY() + 11.0F, this.getWidth() - 10.0F, 2.0F, 0.6F, ColorUtils.rgb(28, 28, 31));
      this.anim = MathUtil.fast(this.anim, (this.getWidth() - 10.0F) * (this.setting.get() - this.setting.min) / (this.setting.max - this.setting.min), 20.0F);
      float sliderWidth = this.anim;
      DisplayUtils.drawRoundedRect(this.getX() + 5.0F, this.getY() + 11.0F, sliderWidth, 2.0F, 0.6F, ColorUtils.rgb(128, 132, 150));
      DisplayUtils.drawCircle(this.getX() + 5.0F + sliderWidth, this.getY() + 12.0F, 5.0F, ColorUtils.rgb(128, 132, 150));
      DisplayUtils.drawShadowCircle(this.getX() + 5.0F + sliderWidth, this.getY() + 12.0F, 6.0F, ColorUtils.rgba(128, 132, 150, 64));
      if (this.drag) {
         float newValue = (mouseX - this.getX() - 5.0F) / (this.getWidth() - 10.0F) * (this.setting.max - this.setting.min) + this.setting.min;
         newValue = MathHelper.func_76131_a(MathUtil.round(newValue, this.setting.increment), this.setting.min, this.setting.max);
         this.setting.set(newValue);
      }

   }

   public void mouseClick(float mouseX, float mouseY, int mouse) {
      if (MathUtil.isHovered(mouseX, mouseY, this.getX() + 5.0F, this.getY() + 10.0F, this.getWidth() - 10.0F, 3.0F)) {
         this.drag = true;
      }

      super.mouseClick(mouseX, mouseY, mouse);
   }

   public void mouseRelease(float mouseX, float mouseY, int mouse) {
      this.drag = false;
      super.mouseRelease(mouseX, mouseY, mouse);
   }

   public boolean isVisible() {
      return (Boolean)this.setting.getVisible().get();
   }
}
