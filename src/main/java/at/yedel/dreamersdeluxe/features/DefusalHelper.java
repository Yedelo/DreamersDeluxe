//? if modern {

package at.yedel.dreamersdeluxe.features;



import at.yedel.dreamersdeluxe.config.DreamersConfig;
import at.yedel.dreamersdeluxe.utils.ServerLocation;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;



public class DefusalHelper {
    public static final DefusalHelper INSTANCE = new DefusalHelper();

    public static DefusalHelper getInstance() {
        return INSTANCE;
    }

    public void highlightRedstone(GuiGraphicsExtractor graphics, ItemStack stack, int x, int y) {
        if (DreamersConfig.getInstance().enabled && DreamersConfig.getInstance().bedwarsDefusalHelper && ServerLocation.getInstance().isInBedwars()) {
            if (stack == null) return;
            if (stack.getItem() != Items.REDSTONE) return;
            graphics.pose().pushMatrix();
            graphics.fill(x, y, x + 16, y + 16, DreamersConfig.getInstance().defusalHelperColor.getArgb());
            graphics.pose().popMatrix();
        }
    }
}
//?}
