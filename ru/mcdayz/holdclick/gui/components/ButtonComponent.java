package ru.mcdayz.holdclick.gui.components;

import net.minecraft.client.Minecraft;
import ru.mcdayz.holdclick.gui.ButtonSetting;
import ru.mcdayz.holdclick.gui.ColorUtils;
import ru.mcdayz.holdclick.gui.DisplayUtils;
import ru.mcdayz.holdclick.gui.impl.Component;

public class ButtonComponent extends Component {
   private final ButtonSetting setting;
   private boolean hovered;

   public ButtonComponent(ButtonSetting setting) {
      this.setting = setting;
      this.setHeight(16.0F);
   }

   public void render(float mouseX, float mouseY) {
      this.hovered = this.isHovered(mouseX, mouseY);
      int bgColor = this.hovered ? ColorUtils.rgba(60, 60, 80, 200) : ColorUtils.rgba(40, 40, 60, 200);
      DisplayUtils.drawRoundedRect(this.getX(), this.getY(), this.getWidth(), this.getHeight(), 3.0F, bgColor);
      String text = this.setting.getName();
      int textWidth = Minecraft.func_71410_x().field_71466_p.func_78256_a(text);
      Minecraft.func_71410_x().field_71466_p.func_175063_a(text, (float)((int)(this.getX() + this.getWidth() / 2.0F - (float)(textWidth / 2))), (float)((int)(this.getY() + this.getHeight() / 2.0F - 4.0F)), -1);
   }

   public void mouseClick(float mouseX, float mouseY, int button) {
      if (button == 0 && this.isHovered(mouseX, mouseY)) {
         this.setting.execute();
      }

   }
}
