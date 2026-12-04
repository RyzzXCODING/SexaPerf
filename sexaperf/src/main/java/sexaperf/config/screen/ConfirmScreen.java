package sexaperf.config.screen;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

/**
 * Simple confirmation dialog screen.
 * Used for Reset Defaults confirmation.
 */
public class ConfirmScreen extends Screen {

    private final Screen parent;
    private final Text message;
    private final Runnable onConfirm;

    private static final int DIALOG_WIDTH = 300;
    private static final int DIALOG_HEIGHT = 100;

    public ConfirmScreen(Screen parent, Text message, Runnable onConfirm) {
        super(Text.literal("Confirm"));
        this.parent = parent;
        this.message = message;
        this.onConfirm = onConfirm;
    }

    @Override
    protected void init() {
        int centerX = width / 2;
        int centerY = height / 2;

        // Confirm button
        ButtonWidget confirmBtn = ButtonWidget.builder(
                Text.literal("Yes"),
                btn -> {
                    onConfirm.run();
                    client.setScreen(parent);
                })
        .dimensions(centerX - 100, centerY + 10, 90, 20)
        .build();
        addDrawableChild(confirmBtn);

        // Cancel button
        ButtonWidget cancelBtn = ButtonWidget.builder(
                Text.literal("No"),
                btn -> client.setScreen(parent))
        .dimensions(centerX + 10, centerY + 10, 90, 20)
        .build();
        addDrawableChild(cancelBtn);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // Dim background
        context.fill(0, 0, width, height, 0x80000000);

        // Dialog background
        int dialogX = (width - DIALOG_WIDTH) / 2;
        int dialogY = (height - DIALOG_HEIGHT) / 2;
        context.fill(dialogX, dialogY, dialogX + DIALOG_WIDTH, dialogY + DIALOG_HEIGHT, 0xFF1A1D24);
        context.fill(dialogX, dialogY, dialogX + DIALOG_WIDTH, dialogY + 2, 0xFF9875E8);

        // Message text
        context.drawText(textRenderer, message,
                width / 2 - textRenderer.getWidth(message.getString()) / 2,
                dialogY + 20, 0xFFF0F0F0, false);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return true;
    }

    @Override
    public void close() {
        client.setScreen(parent);
    }
}
