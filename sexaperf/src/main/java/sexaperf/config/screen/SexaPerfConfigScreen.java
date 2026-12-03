package sexaperf.config.screen;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import sexaperf.config.ConfigManager;
import sexaperf.SexaPerfClient;

/**
 * SexaPerf main configuration screen.
 */
public class SexaPerfConfigScreen extends Screen {

    private static final int BUTTON_WIDTH = 200;
    private static final int BUTTON_HEIGHT = 20;
    private static final int BUTTON_SPACING = 24;

    private final Screen parent;

    public SexaPerfConfigScreen(Screen parent) {
        super(Text.literal("SexaPerf Configuration"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int centerX = width / 2;
        int startY = 60;

        ButtonWidget b;

        b = ButtonWidget.builder(
                Text.literal("General"),
                btn -> client.setScreen(new CategoryScreen(this, "general"))
        ).dimensions(centerX - BUTTON_WIDTH / 2, startY, BUTTON_WIDTH, BUTTON_HEIGHT).build();
        addDrawableChild(b);

        b = ButtonWidget.builder(
                Text.literal("FPS Optimization"),
                btn -> client.setScreen(new CategoryScreen(this, "fps"))
        ).dimensions(centerX - BUTTON_WIDTH / 2, startY + BUTTON_SPACING, BUTTON_WIDTH, BUTTON_HEIGHT).build();
        addDrawableChild(b);

        b = ButtonWidget.builder(
                Text.literal("Rendering"),
                btn -> client.setScreen(new CategoryScreen(this, "rendering"))
        ).dimensions(centerX - BUTTON_WIDTH / 2, startY + BUTTON_SPACING * 2, BUTTON_WIDTH, BUTTON_HEIGHT).build();
        addDrawableChild(b);

        b = ButtonWidget.builder(
                Text.literal("Memory"),
                btn -> client.setScreen(new CategoryScreen(this, "memory"))
        ).dimensions(centerX - BUTTON_WIDTH / 2, startY + BUTTON_SPACING * 3, BUTTON_WIDTH, BUTTON_HEIGHT).build();
        addDrawableChild(b);

        b = ButtonWidget.builder(
                Text.literal("Shader Compatibility"),
                btn -> client.setScreen(new CategoryScreen(this, "shader"))
        ).dimensions(centerX - BUTTON_WIDTH / 2, startY + BUTTON_SPACING * 4, BUTTON_WIDTH, BUTTON_HEIGHT).build();
        addDrawableChild(b);

        b = ButtonWidget.builder(
                Text.literal("Performance Information"),
                btn -> client.setScreen(new CategoryScreen(this, "performance"))
        ).dimensions(centerX - BUTTON_WIDTH / 2, startY + BUTTON_SPACING * 5, BUTTON_WIDTH, BUTTON_HEIGHT).build();
        addDrawableChild(b);

        // Reset button
        b = ButtonWidget.builder(
                Text.literal("Reset to Defaults"),
                btn -> client.setScreen(new ConfirmScreen(this,
                        Text.literal("Reset all SexaPerf settings to defaults?"),
                        () -> {
                            ConfigManager.resetToDefaults();
                            client.setScreen(SexaPerfConfigScreen.this);
                        }))
        ).dimensions(centerX - BUTTON_WIDTH / 2, startY + BUTTON_SPACING * 6, BUTTON_WIDTH, BUTTON_HEIGHT).build();
        addDrawableChild(b);

        // Done button
        b = ButtonWidget.builder(
                Text.literal("Done"),
                btn -> {
                    ConfigManager.save();
                    client.setScreen(parent);
                }
        ).dimensions(centerX - BUTTON_WIDTH / 2, startY + BUTTON_SPACING * 7, BUTTON_WIDTH, BUTTON_HEIGHT).build();
        addDrawableChild(b);
    }
}
