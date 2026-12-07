package net.blay09.mods.craftingtweaks.client;

import net.blay09.mods.craftingtweaks.CraftingTweaks;
import net.blay09.mods.craftingtweaks.api.ButtonProperties;
import net.blay09.mods.craftingtweaks.api.ButtonState;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class GuiImageButton extends Button {

    private static final Identifier texture = Identifier.fromNamespaceAndPath(CraftingTweaks.MOD_ID, "gui.png");

    protected ButtonProperties properties;

    public GuiImageButton(int x, int y, ButtonProperties properties) {
        super(x, y, properties.getWidth(), properties.getHeight(), Component.empty(), _ -> {
        }, Button.DEFAULT_NARRATION);
        this.properties = properties;
    }

    @Override
    public void extractContents(GuiGraphicsExtractor graphics) {
        final var mouseX = graphics.mouseX();
        final var mouseY = graphics.mouseY();
        isHovered = active && visible && mouseX >= getX() && mouseY >= getY() && mouseX < getX() + width && mouseY < getY() + height;
        var state = isHovered ? ButtonState.HOVER : ButtonState.NORMAL;
        if(!active) {
            state = ButtonState.DISABLED;
        }
        var stateProperties = properties.getState(state);
        graphics.blit(GuiPipeline.TEXTURED, texture, getX(), getY(), stateProperties.getTextureX(), stateProperties.getTextureY(), width, height, 256, 256);
    }

}
