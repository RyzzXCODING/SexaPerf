package sexaperf.config.screen;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import sexaperf.config.ConfigManager;
import sexaperf.config.SexaPerfConfigData;

/**
 * Category configuration screen showing toggle buttons for settings in one category.
 */
public class CategoryScreen extends Screen {

    private static final int BUTTON_WIDTH = 220;
    private static final int BUTTON_HEIGHT = 20;
    private static final int BUTTON_SPACING = 24;

    private final Screen parent;
    private final String category;
    private final SexaPerfConfigData config;

    public CategoryScreen(Screen parent, String category) {
        super(Text.literal(category.substring(0, 1).toUpperCase() + category.substring(1) + " Settings"));
        this.parent = parent;
        this.category = category;
        this.config = ConfigManager.get();
    }

    @Override
    protected void init() {
        int centerX = width / 2;
        int y = 40;

        switch (category) {
            case "general" -> initGeneral(centerX, y);
            case "fps" -> initFps(centerX, y);
            case "rendering" -> initRendering(centerX, y);
            case "memory" -> initMemory(centerX, y);
            case "shader" -> initShader(centerX, y);
            case "performance" -> initPerformance(centerX, y);
        }

        // Back button
        ButtonWidget back = ButtonWidget.builder(
                Text.literal("Back"),
                btn -> client.setScreen(parent)
        ).dimensions(centerX - BUTTON_WIDTH / 2, height - 40, BUTTON_WIDTH, BUTTON_HEIGHT).build();
        addDrawableChild(back);
    }

    private void addBoolButton(int centerX, int y, Text label, boolean[] ref, Runnable onChange) {
        boolean value = ref[0];
        ButtonWidget btn = ButtonWidget.builder(
                Text.literal((value ? "[ON]  " : "[OFF] ") + label.getString()),
                btn2 -> {
                    ref[0] = !ref[0];
                    onChange.run();
                    ConfigManager.markChanged();
                    client.setScreen(new CategoryScreen(client.currentScreen, category));
                })
        .dimensions(centerX - BUTTON_WIDTH / 2, y, BUTTON_WIDTH, BUTTON_HEIGHT).build();
        addDrawableChild(btn);
    }

    private void initGeneral(int centerX, int y) {
        addBoolButton(centerX, y, Text.literal("Enable SexaPerf"),
                new boolean[]{config.enabled}, () -> config.enabled = !config.enabled);
        addBoolButton(centerX, y + BUTTON_SPACING, Text.literal("Performance Optimizations"),
                new boolean[]{config.optimizationsEnabled}, () -> config.optimizationsEnabled = !config.optimizationsEnabled);
        addBoolButton(centerX, y + BUTTON_SPACING * 2, Text.literal("Debug Logging"),
                new boolean[]{config.debugLogging}, () -> config.debugLogging = !config.debugLogging);
    }

    private void initFps(int centerX, int y) {
        addBoolButton(centerX, y, Text.literal("Enable FPS Optimizations"),
                new boolean[]{config.fpsOptimizations}, () -> config.fpsOptimizations = !config.fpsOptimizations);
        addBoolButton(centerX, y + BUTTON_SPACING, Text.literal("Entity Rendering Optimization"),
                new boolean[]{config.entityRenderingOpt}, () -> config.entityRenderingOpt = !config.entityRenderingOpt);
        addBoolButton(centerX, y + BUTTON_SPACING * 2, Text.literal("Particle Optimization"),
                new boolean[]{config.particleOpt}, () -> config.particleOpt = !config.particleOpt);
        addBoolButton(centerX, y + BUTTON_SPACING * 3, Text.literal("Block Entity Optimization"),
                new boolean[]{config.blockEntityOpt}, () -> config.blockEntityOpt = !config.blockEntityOpt);
        addBoolButton(centerX, y + BUTTON_SPACING * 4, Text.literal("Frame Pacing Optimization"),
                new boolean[]{config.framePacingOpt}, () -> config.framePacingOpt = !config.framePacingOpt);
        addBoolButton(centerX, y + BUTTON_SPACING * 5, Text.literal("Background Task Optimization"),
                new boolean[]{config.backgroundTaskOpt}, () -> config.backgroundTaskOpt = !config.backgroundTaskOpt);
    }

    private void initRendering(int centerX, int y) {
        addBoolButton(centerX, y, Text.literal("Chunk Rendering Optimization"),
                new boolean[]{config.chunkRenderingOpt}, () -> config.chunkRenderingOpt = !config.chunkRenderingOpt);
        addBoolButton(centerX, y + BUTTON_SPACING, Text.literal("Frustum Culling Optimization"),
                new boolean[]{config.frustumCullingOpt}, () -> config.frustumCullingOpt = !config.frustumCullingOpt);
        addBoolButton(centerX, y + BUTTON_SPACING * 2, Text.literal("Occlusion Culling Optimization"),
                new boolean[]{config.occlusionCullingOpt}, () -> config.occlusionCullingOpt = !config.occlusionCullingOpt);
        addBoolButton(centerX, y + BUTTON_SPACING * 3, Text.literal("Rendering Batch Optimization"),
                new boolean[]{config.renderBatchingOpt}, () -> config.renderBatchingOpt = !config.renderBatchingOpt);
        addBoolButton(centerX, y + BUTTON_SPACING * 4, Text.literal("Buffer Management Optimization"),
                new boolean[]{config.bufferManagementOpt}, () -> config.bufferManagementOpt = !config.bufferManagementOpt);
        addBoolButton(centerX, y + BUTTON_SPACING * 5, Text.literal("Texture Processing Optimization"),
                new boolean[]{config.textureProcessingOpt}, () -> config.textureProcessingOpt = !config.textureProcessingOpt);
    }

    private void initMemory(int centerX, int y) {
        addBoolButton(centerX, y, Text.literal("Memory Allocation Optimization"),
                new boolean[]{config.memoryAllocationOpt}, () -> config.memoryAllocationOpt = !config.memoryAllocationOpt);
        addBoolButton(centerX, y + BUTTON_SPACING, Text.literal("Resource Management Optimization"),
                new boolean[]{config.resourceManagementOpt}, () -> config.resourceManagementOpt = !config.resourceManagementOpt);
        addBoolButton(centerX, y + BUTTON_SPACING * 2, Text.literal("Cache Management"),
                new boolean[]{config.cacheManagement}, () -> config.cacheManagement = !config.cacheManagement);
        addBoolButton(centerX, y + BUTTON_SPACING * 3, Text.literal("Resource Reload Optimization"),
                new boolean[]{config.resourceReloadOpt}, () -> config.resourceReloadOpt = !config.resourceReloadOpt);
    }

    private void initShader(int centerX, int y) {
        addBoolButton(centerX, y, Text.literal("Iris Installed"),
                new boolean[]{config.irisInstalled}, () -> config.irisInstalled = !config.irisInstalled);

        ButtonWidget irisVer = ButtonWidget.builder(
                Text.literal("Iris Version: " + config.irisVersion),
                btn -> { /* read-only diagnostic */ })
        .dimensions(centerX - BUTTON_WIDTH / 2, y + BUTTON_SPACING, BUTTON_WIDTH, BUTTON_HEIGHT).build();
        addDrawableChild(irisVer);

        addBoolButton(centerX, y + BUTTON_SPACING * 2, Text.literal("Stable Iris Compatibility"),
                new boolean[]{config.stableIrisCompat}, () -> config.stableIrisCompat = !config.stableIrisCompat);

        addBoolButton(centerX, y + BUTTON_SPACING * 3, Text.literal("Sodium Installed"),
                new boolean[]{config.sodiumInstalled}, () -> config.sodiumInstalled = !config.sodiumInstalled);

        String[] modes = {"Vanilla", "Iris", "Sodium+Iris", "Safe Fallback"};
        int idx = java.util.Arrays.asList(modes).indexOf(config.compatMode);
        ButtonWidget compatBtn = ButtonWidget.builder(
                Text.literal("Compatibility Mode: " + config.compatMode),
                btn -> {
                    config.compatMode = modes[(idx + 1) % modes.length];
                    ConfigManager.markChanged();
                    client.setScreen(new CategoryScreen(client.currentScreen, category));
                })
        .dimensions(centerX - BUTTON_WIDTH / 2, y + BUTTON_SPACING * 4, BUTTON_WIDTH, BUTTON_HEIGHT).build();
        addDrawableChild(compatBtn);

        addBoolButton(centerX, y + BUTTON_SPACING * 5, Text.literal("Safe Fallback"),
                new boolean[]{config.safeFallback}, () -> config.safeFallback = !config.safeFallback);
    }

    private void initPerformance(int centerX, int y) {
        addBoolButton(centerX, y, Text.literal("Show Performance Stats"),
                new boolean[]{config.showPerformanceStats}, () -> config.showPerformanceStats = !config.showPerformanceStats);

        ButtonWidget fpsBtn = ButtonWidget.builder(
                Text.literal("Current FPS: " + String.format("%.1f", config.currentFps)),
                btn -> { /* read-only */ })
        .dimensions(centerX - BUTTON_WIDTH / 2, y + BUTTON_SPACING, BUTTON_WIDTH, BUTTON_HEIGHT).build();
        addDrawableChild(fpsBtn);

        ButtonWidget avgBtn = ButtonWidget.builder(
                Text.literal("Average FPS: " + String.format("%.1f", config.averageFps)),
                btn -> { /* read-only */ })
        .dimensions(centerX - BUTTON_WIDTH / 2, y + BUTTON_SPACING * 2, BUTTON_WIDTH, BUTTON_HEIGHT).build();
        addDrawableChild(avgBtn);

        ButtonWidget ftBtn = ButtonWidget.builder(
                Text.literal("Frame Time: " + String.format("%.2f ms", config.frameTimeMs)),
                btn -> { /* read-only */ })
        .dimensions(centerX - BUTTON_WIDTH / 2, y + BUTTON_SPACING * 3, BUTTON_WIDTH, BUTTON_HEIGHT).build();
        addDrawableChild(ftBtn);

        ButtonWidget memBtn = ButtonWidget.builder(
                Text.literal("Memory Usage: " + String.format("%.1f MB", config.memoryUsageMb)),
                btn -> { /* read-only */ })
        .dimensions(centerX - BUTTON_WIDTH / 2, y + BUTTON_SPACING * 4, BUTTON_WIDTH, BUTTON_HEIGHT).build();
        addDrawableChild(memBtn);

        ButtonWidget modBtn = ButtonWidget.builder(
                Text.literal("Active Modules: " + config.activeModules),
                btn -> { /* read-only */ })
        .dimensions(centerX - BUTTON_WIDTH / 2, y + BUTTON_SPACING * 5, BUTTON_WIDTH, BUTTON_HEIGHT).build();
        addDrawableChild(modBtn);

        ButtonWidget warnBtn = ButtonWidget.builder(
                Text.literal("Compat Warnings: " + config.compatibilityWarnings),
                btn -> { /* read-only */ })
        .dimensions(centerX - BUTTON_WIDTH / 2, y + BUTTON_SPACING * 6, BUTTON_WIDTH, BUTTON_HEIGHT).build();
        addDrawableChild(warnBtn);
    }
}
