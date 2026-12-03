package sexaperf.config.screen;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

/**
 * Confirmation dialog for destructive actions like resetting configuration.
 */
public class ConfirmScreen extends Screen {

    private final Screen parent;
    private final Text question;
    private final Runnable onConfirm;

    public ConfirmScreen(Screen parent, Text question, Runnable onConfirm) {
        super(Text.literal("Confirm"));
        this.parent = parent;
        this.question = question;
        this.onConfirm = onConfirm;
    }

    @Override
    protected void init() {
        int centerX = width / 2;

        ButtonWidget yes = ButtonWidget.builder(
                Text.literal("Yes"),
                btn -> {
                    onConfirm.run();
                    client.setScreen(parent);
                })
        .dimensions(centerX - 110, height / 2 + 10, 100, 20).build();
        addDrawableChild(yes);

        ButtonWidget no = ButtonWidget.builder(
                Text.literal("No"),
                btn -> client.setScreen(parent))
        .dimensions(centerX + 10, height / 2 + 10, 100, 20).build();
        addDrawableChild(no);
    }
}
