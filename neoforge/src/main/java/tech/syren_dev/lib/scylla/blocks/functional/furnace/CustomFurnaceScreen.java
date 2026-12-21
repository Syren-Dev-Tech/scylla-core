package tech.syren_dev.lib.scylla.blocks.functional.furnace;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.InventoryMenu;

/**
 * Custom furnace screen/GUI.
 * 
 * Client-side screen for interacting with the furnace.
 * Displays:
 * - Texture background
 * - Progress bar for cooking
 * - Fuel level indicator
 * - Tooltips on hover
 */
public class CustomFurnaceScreen extends AbstractContainerScreen<CustomFurnaceMenu> {
    private static final ResourceLocation TEXTURE = 
        ResourceLocation.fromNamespaceAndPath("minecraft", "textures/gui/container/furnace.png");
    private static final int TEXTURE_WIDTH = 176;
    private static final int TEXTURE_HEIGHT = 166;

    public CustomFurnaceScreen(CustomFurnaceMenu pMenu, Inventory pPlayerInventory, Component pComponent) {
        super(pMenu, pPlayerInventory, pComponent);
        this.imageWidth = TEXTURE_WIDTH;
        this.imageHeight = TEXTURE_HEIGHT;
        this.leftPos = (this.width - this.imageWidth) / 2;
        this.topPos = (this.height - this.imageHeight) / 2;
    }

    @Override
    public void render(GuiGraphics guiGraphics, int pMouseX, int pMouseY, float pPartialTick) {
        this.renderBg(guiGraphics, pPartialTick, pMouseX, pMouseY);
        super.render(guiGraphics, pMouseX, pMouseY, pPartialTick);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float pPartialTick, int pMouseX, int pMouseY) {
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        
        this.minecraft.getTextureManager().bindForSetup(TEXTURE);
        guiGraphics.blit(TEXTURE, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight);

        // Draw cook progress bar
        if (this.menu.getCookTime() > 0) {
            int cookProgress = (int)(this.menu.getCookTime() * 13.0F / 200.0F);
            guiGraphics.blit(TEXTURE, this.leftPos + 79, this.topPos + 35, 176, 0, cookProgress, 16);
        }
    }

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int pMouseX, int pMouseY) {
        // Custom label rendering if needed
        guiGraphics.drawString(this.font, this.title, 8, 6, 4210752, false);
    }
}
