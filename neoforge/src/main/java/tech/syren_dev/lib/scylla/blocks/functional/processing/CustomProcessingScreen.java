package tech.syren_dev.lib.scylla.blocks.functional.processing;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

/**
 * Custom processing machine screen/GUI.
 * 
 * Displays:
 * - Processing progress bar
 * - Energy level
 * - Input/output slots
 * - Machine stats
 */
public class CustomProcessingScreen extends AbstractContainerScreen<CustomProcessingMenu> {
    private static final ResourceLocation TEXTURE = 
        ResourceLocation.fromNamespaceAndPath("minecraft", "textures/gui/container/furnace.png");
    private static final int TEXTURE_WIDTH = 176;
    private static final int TEXTURE_HEIGHT = 166;

    public CustomProcessingScreen(CustomProcessingMenu pMenu, Inventory pPlayerInventory, Component pComponent) {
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

        // Draw processing progress bar
        if (this.menu.getProcessingProgress() > 0) {
            int progress = (int)(this.menu.getProcessingProgress() * 13.0F / 100.0F);
            guiGraphics.blit(TEXTURE, this.leftPos + 79, this.topPos + 35, 176, 0, progress, 16);
        }

        // Draw energy bar
        int maxEnergy = this.menu.getMaxEnergy() > 0 ? this.menu.getMaxEnergy() : 1;
        int energy = (int)(this.menu.getEnergy() * 13.0F / maxEnergy);
        guiGraphics.fill(this.leftPos + 79, this.topPos + 53, this.leftPos + 79 + energy, this.topPos + 61, 0xFFFF0000);
    }

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int pMouseX, int pMouseY) {
        guiGraphics.drawString(this.font, this.title, 8, 6, 4210752, false);
        guiGraphics.drawString(this.font, Component.literal("Inventory"), 8, this.imageHeight - 96, 4210752, false);
    }
}
