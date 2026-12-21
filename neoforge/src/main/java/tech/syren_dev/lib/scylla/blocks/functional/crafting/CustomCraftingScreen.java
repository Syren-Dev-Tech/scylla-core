package tech.syren_dev.lib.scylla.blocks.functional.crafting;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

/**
 * Custom crafting station screen/GUI.
 * 
 * Displays:
 * - Crafting progress bar
 * - Crafting grid
 * - Output slots
 * - Machine stats
 */
public class CustomCraftingScreen extends AbstractContainerScreen<CustomCraftingMenu> {
    private static final ResourceLocation TEXTURE = 
        ResourceLocation.fromNamespaceAndPath("minecraft", "textures/gui/container/crafting_table.png");
    private static final int TEXTURE_WIDTH = 176;
    private static final int TEXTURE_HEIGHT = 166;

    public CustomCraftingScreen(CustomCraftingMenu pMenu, Inventory pPlayerInventory, Component pComponent) {
        super(pMenu, pPlayerInventory, pComponent);
        this.imageWidth = TEXTURE_WIDTH;
        this.imageHeight = TEXTURE_HEIGHT;
        this.leftPos = (this.width - this.imageWidth) / 2;
        this.topPos = (this.height - this.imageHeight) / 2;
    }

    @Override
    public void render(GuiGraphics guiGraphics, int pMouseX, int pMouseY, float pPartialTick) {
        this.renderBackground(guiGraphics, pMouseX, pMouseY, pPartialTick);
        this.renderBg(guiGraphics, pPartialTick, pMouseX, pMouseY);
        super.render(guiGraphics, pMouseX, pMouseY, pPartialTick);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float pPartialTick, int pMouseX, int pMouseY) {
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        
        this.minecraft.getTextureManager().bindForSetup(TEXTURE);
        guiGraphics.blit(TEXTURE, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight);

        // Draw crafting progress bar
        if (this.menu.getCraftingProgress() > 0) {
            int progress = (int)(this.menu.getCraftingProgress() * 13.0F / 100.0F);
            guiGraphics.blit(TEXTURE, this.leftPos + 79, this.topPos + 35, 176, 0, progress, 16);
        }
    }

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int pMouseX, int pMouseY) {
        guiGraphics.drawString(this.font, this.title, 8, 6, 4210752, false);
    }
}
