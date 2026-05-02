package ru.mcdayz.holdclick;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent.Phase;
import org.lwjgl.input.Keyboard;

public class ChestSorter {
   private static final Minecraft mc = Minecraft.func_71410_x();
   private boolean isSorting = false;
   private int sortTick = 0;
   private List<ItemStack> itemsToPlace = new ArrayList();
   private int currentItemIndex = 0;
   private int targetSlot = 0;

   @SubscribeEvent
   public void onKeyInput(GuiScreenEvent.KeyboardInputEvent.Pre event) {
      if (Settings.chestSortEnabled) {
         if (mc.field_71462_r instanceof GuiChest && Keyboard.getEventKey() == 50 && Keyboard.getEventKeyState() && !this.isSorting) {
            this.startSort();
         }

      }
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent event) {
      if (event.phase == Phase.END) {
         if (this.isSorting) {
            if (!(mc.field_71462_r instanceof GuiChest)) {
               this.isSorting = false;
            } else {
               ++this.sortTick;
               if (this.sortTick >= Settings.chestSortDelay) {
                  this.sortTick = 0;
                  this.processSort();
               }
            }
         }
      }
   }

   private void startSort() {
      if (mc.field_71462_r instanceof GuiChest) {
         GuiChest gui = (GuiChest)mc.field_71462_r;
         Container container = gui.field_147002_h;
         int chestSize = container.field_75151_b.size() - 36;
         if (chestSize > 0) {
            List<ItemStack> allItems = new ArrayList();

            for(int i = 0; i < chestSize; ++i) {
               ItemStack stack = container.func_75139_a(i).func_75211_c();
               if (!stack.func_190926_b()) {
                  allItems.add(stack.func_77946_l());
               }
            }

            if (!allItems.isEmpty()) {
               this.itemsToPlace.clear();
               List<String> sortedGroupNames = new ArrayList(Settings.chestGroupOrder.keySet());
               sortedGroupNames.sort(Comparator.comparingInt((name) -> (Integer)Settings.chestGroupOrder.get(name)));

               for(String groupName : sortedGroupNames) {
                  List<String> itemIds = (List)Settings.chestSortGroups.get(groupName);
                  if (itemIds != null) {
                     for(String itemId : itemIds) {
                        Iterator<ItemStack> iterator = allItems.iterator();

                        while(iterator.hasNext()) {
                           ItemStack stack = (ItemStack)iterator.next();
                           String stackId = stack.func_77973_b().getRegistryName().toString();
                           if (stackId.equals(itemId) || stackId.endsWith(":" + itemId)) {
                              this.itemsToPlace.add(stack);
                              iterator.remove();
                           }
                        }
                     }

                     if (Settings.chestSortSpacing && !this.itemsToPlace.isEmpty()) {
                        this.itemsToPlace.add(ItemStack.field_190927_a);
                     }
                  }
               }

               allItems.sort((a, b) -> a.func_82833_r().compareTo(b.func_82833_r()));
               this.itemsToPlace.addAll(allItems);
               this.currentItemIndex = 0;
               this.targetSlot = Settings.chestSortStartRow * 9;
               this.isSorting = true;
               this.sortTick = 0;
            }
         }
      }
   }

   private void processSort() {
      if (!(mc.field_71462_r instanceof GuiChest)) {
         this.isSorting = false;
      } else {
         GuiChest gui = (GuiChest)mc.field_71462_r;
         Container container = gui.field_147002_h;
         int chestSize = container.field_75151_b.size() - 36;
         if (this.currentItemIndex >= this.itemsToPlace.size()) {
            this.isSorting = false;
         } else {
            ItemStack targetItem = (ItemStack)this.itemsToPlace.get(this.currentItemIndex);
            if (targetItem.func_190926_b()) {
               ++this.targetSlot;
               ++this.currentItemIndex;
            } else if (this.targetSlot >= chestSize) {
               this.isSorting = false;
            } else {
               int sourceSlot = this.findItemInChest(container, targetItem, chestSize);
               if (sourceSlot != -1) {
                  if (!container.func_75139_a(this.targetSlot).func_75211_c().func_190926_b()) {
                     int freeSlot = this.findFreeSlot(container, chestSize);
                     if (freeSlot != -1) {
                        mc.field_71442_b.func_187098_a(container.field_75152_c, this.targetSlot, 0, ClickType.PICKUP, mc.field_71439_g);
                        mc.field_71442_b.func_187098_a(container.field_75152_c, freeSlot, 0, ClickType.PICKUP, mc.field_71439_g);
                        return;
                     }
                  }

                  mc.field_71442_b.func_187098_a(container.field_75152_c, sourceSlot, 0, ClickType.PICKUP, mc.field_71439_g);
                  mc.field_71442_b.func_187098_a(container.field_75152_c, this.targetSlot, 0, ClickType.PICKUP, mc.field_71439_g);
                  ++this.targetSlot;
                  ++this.currentItemIndex;
               } else {
                  ++this.currentItemIndex;
               }

            }
         }
      }
   }

   private int findItemInChest(Container container, ItemStack target, int chestSize) {
      String targetId = target.func_77973_b().getRegistryName().toString();

      for(int i = 0; i < chestSize; ++i) {
         ItemStack stack = container.func_75139_a(i).func_75211_c();
         if (!stack.func_190926_b()) {
            String stackId = stack.func_77973_b().getRegistryName().toString();
            if (stackId.equals(targetId) && stack.func_77960_j() == target.func_77960_j()) {
               return i;
            }
         }
      }

      return -1;
   }

   private int findFreeSlot(Container container, int chestSize) {
      for(int i = 0; i < chestSize; ++i) {
         if (container.func_75139_a(i).func_75211_c().func_190926_b()) {
            return i;
         }
      }

      return -1;
   }
}
