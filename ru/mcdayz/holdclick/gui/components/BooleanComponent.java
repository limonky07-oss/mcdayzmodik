package ru.mcdayz.holdclick.gui.components;

import net.minecraft.client.Minecraft;
import ru.mcdayz.holdclick.gui.Animation;
import ru.mcdayz.holdclick.gui.BooleanSetting;
import ru.mcdayz.holdclick.gui.ColorUtils;
import ru.mcdayz.holdclick.gui.DisplayUtils;
import ru.mcdayz.holdclick.gui.MathUtil;
import ru.mcdayz.holdclick.gui.impl.Component;

public class BooleanComponent extends Component {
   private final BooleanSetting setting;
   private Animation animation = new Animation();
   private float width;
   private float height;

   public BooleanComponent(BooleanSetting setting) {
      this.setting = setting;
      this.setHeight(16.0F);
      this.animation.animate(setting.get() ? (double)1.0F : (double)0.0F, 0.2);
   }

   public void render(float mouseX, float mouseY) {
      super.render(mouseX, mouseY);
      this.animation.update();
      Minecraft.func_71410_x().field_71466_p.func_175063_a(this.setting.getName(), (float)((int)(this.getX() + 5.0F)), (float)((int)(this.getY() + 4.0F)), -1);
      this.width = 15.0F;
      this.height = 7.0F;
      float switchX = this.getX() + this.getWidth() - this.width - 7.0F;
      float switchY = this.getY() + this.getHeight() / 2.0F - this.height / 2.0F;
      DisplayUtils.drawRoundedRect(switchX, switchY, this.width, this.height, 3.0F, ColorUtils.rgb(29, 29, 31));
      int color = ColorUtils.interpolate(ColorUtils.rgb(56, 61, 75), ColorUtils.rgb(129, 132, 151), 1.0F - (float)this.animation.getValue());
      float circleX = (float)((double)(switchX + 4.0F) + (double)7.0F * this.animation.getValue());
      float circleY = switchY + 3.5F;
      DisplayUtils.drawCircle(circleX, circleY, 5.0F, color);
      DisplayUtils.drawShadowCircle(circleX, circleY, 7.0F, ColorUtils.setAlpha(color, (int)((double)128.0F * this.animation.getValue())));
   }

   public void mouseClick(float mouseX, float mouseY, int mouse) {
      float switchX = this.getX() + this.getWidth() - this.width - 7.0F;
      float switchY = this.getY() + this.getHeight() / 2.0F - this.height / 2.0F;
      if (MathUtil.isHovered(mouseX, mouseY, switchX, switchY, this.width, this.height)) {
         this.setting.set(!this.setting.get());
         this.animation.animate(this.setting.get() ? (double)1.0F : (double)0.0F, 0.2);
      }

      super.mouseClick(mouseX, mouseY, mouse);
   }

   public boolean isVisible() {
      return (Boolean)this.setting.getVisible().get();
   }
}
