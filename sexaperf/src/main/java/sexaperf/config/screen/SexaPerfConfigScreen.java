package sexaperf.config.screen;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import sexaperf.config.ConfigManager;
import sexaperf.config.SexaPerfConfigData;
import sexaperf.IrisCompat;
import sexaperf.SexaPerfClient;
import net.fabricmc.loader.api.FabricLoader;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * SexaPerf single-tab configuration screen.
 *
 * All settings are accessible on one scrollable "Optimize" page.
 * No separate category tabs or screens.
 *
 * <p>Design: Premium dark UI with purple accent color (#9875E8).
 * Background: #111318 | Panels: #1A1D24 | Text: #F0F0F0 / #9297A3
 */
public class SexaPerfConfigScreen extends Screen {

    // Color palette (ARGB)
    private static final int BG_COLOR = 0xFF111318;
    private static final int PANEL_COLOR = 0xFF1A1D24;
    private static final int ACCENT_COLOR = 0xFF9875E8;
    private static final int TEXT_PRIMARY = 0xFFF0F0F0;
    private static final int TEXT_SECONDARY = 0xFF9297A3;
    private static final int BORDER_COLOR = 0xFF292D36;

    private static final int CONTENT_WIDTH = 400;
    private static final int TOGGLE_WIDTH = 56;
    private static final int TOGGLE_HEIGHT = 20;
    private static final int ROW_HEIGHT = 32;
    private static final int SECTION_GAP = 18;
    private static final int HEADER_HEIGHT = 80;
    private static final int FOOTER_HEIGHT = 52;
    private static final int SCROLLBAR_WIDTH = 8;

    private final Screen parent;
    private final SexaPerfConfigData config;

    // Layout fields - set in init() after width/height are available
    private int contentLeft;
    private int contentRight;
    private int scrollableTop;
    private int scrollableBottom;

    private float scrollOffset = 0.0f;
    private float maxScroll = 0.0f;
    private int contentHeight = 0;

    private final List<RowEntry> rows = new ArrayList<>();

    public SexaPerfConfigScreen(Screen parent) {
        super(Text.literal("SexaPerf Configuration"));
        this.parent = parent;
        this.config = ConfigManager.get();
    }

    @Override
    protected void init() {
        rows.clear();
        clearChildren();

        // Layout is calculated here AFTER width/height are set by super.init(int, int)
        this.contentLeft = (width - CONTENT_WIDTH) / 2;
        this.contentRight = (width + CONTENT_WIDTH) / 2;
        this.scrollableTop = HEADER_HEIGHT + 16;
        this.scrollableBottom = height - FOOTER_HEIGHT - 16;

        int y = scrollableTop;

        // Section 1: General
        y = addSectionHeader(y, "General");
        y = addToggleRow(y, "Enable SexaPerf",
                "Master toggle for all optimizations.",
                () -> config.enabled, v -> config.enabled = v);
        y = addToggleRow(y, "Performance Optimizations",
                "Enable performance optimizations globally.",
                () -> config.optimizationsEnabled, v -> config.optimizationsEnabled = v);
        y = addToggleRow(y, "Debug Mode",
                "Writes debug information to the log file.",
                () -> config.debugLogging, v -> config.debugLogging = v);
        y += SECTION_GAP;

        // Section 2: FPS Optimization
        y = addSectionHeader(y, "FPS Optimization");
        y = addToggleRow(y, "Entity Optimization",
                "Reduces per-entity rendering overhead.",
                () -> config.entityRenderingOpt, v -> config.entityRenderingOpt = v);
        y = addToggleRow(y, "Particle Optimization",
                "Limits low-priority particles under load.",
                () -> config.particleOpt, v -> config.particleOpt = v);
        y = addToggleRow(y, "Block Entity Optimization",
                "Avoids redundant block-entity render passes.",
                () -> config.blockEntityOpt, v -> config.blockEntityOpt = v);
        y = addToggleRow(y, "Frame Pacing Optimization",
                "Reduces frame-time spikes and stuttering.",
                () -> config.framePacingOpt, v -> config.framePacingOpt = v);
        y = addToggleRow(y, "Background Task Optimization",
                "Reduces unnecessary background tasks.",
                () -> config.backgroundTaskOpt, v -> config.backgroundTaskOpt = v);
        y = addToggleRow(y, "CPU Workload Optimization",
                "Reduces CPU overhead in hot paths.",
                () -> config.cpuWorkloadOpt, v -> config.cpuWorkloadOpt = v);
        y = addToggleRow(y, "Unnecessary Allocation Reduction",
                "Reduces garbage collector pressure.",
                () -> config.unnecessaryAllocationOpt, v -> config.unnecessaryAllocationOpt = v);
        y += SECTION_GAP;

        // Section 3: Rendering Optimization
        y = addSectionHeader(y, "Rendering Optimization");
        y = addToggleRow(y, "Chunk Rendering Optimization",
                "Skips redundant chunk mesh rebuilds.",
                () -> config.chunkRenderingOpt, v -> config.chunkRenderingOpt = v);
        y = addToggleRow(y, "Frustum Culling",
                "Skips rendering of off-screen chunks.",
                () -> config.frustumCullingOpt, v -> config.frustumCullingOpt = v);
        y = addToggleRow(y, "Occlusion Culling",
                "Occlusion culling (only when safely supported).",
                () -> config.occlusionCullingOpt, v -> config.occlusionCullingOpt = v);
        y = addToggleRow(y, "Entity Rendering Optimization",
                "Reduces per-entity rendering overhead.",
                () -> config.entityRenderingOptimization, v -> config.entityRenderingOptimization = v);
        y = addToggleRow(y, "Block Entity Rendering Optimization",
                "Avoids redundant block-entity render passes.",
                () -> config.blockEntityRenderingOptimization, v -> config.blockEntityRenderingOptimization = v);
        y = addToggleRow(y, "Rendering Batch Optimization",
                "Batches render operations where safe.",
                () -> config.renderBatchingOpt, v -> config.renderBatchingOpt = v);
        y = addToggleRow(y, "Buffer Management",
                "Optimizes GPU buffer allocation and reuse.",
                () -> config.bufferManagementOpt, v -> config.bufferManagementOpt = v);
        y = addToggleRow(y, "Texture Processing Optimization",
                "Optimizes texture atlas and model processing.",
                () -> config.textureProcessingOpt, v -> config.textureProcessingOpt = v);
        y = addToggleRow(y, "GPU Workload Optimization",
                "Optimizes GPU workload distribution.",
                () -> config.gpuWorkloadOpt, v -> config.gpuWorkloadOpt = v);
        y = addToggleRow(y, "Render Thread Optimization",
                "Reduces render thread workload.",
                () -> config.renderThreadOpt, v -> config.renderThreadOpt = v);
        y += SECTION_GAP;

        // Section 4: Memory Optimization
        y = addSectionHeader(y, "Memory Optimization");
        y = addToggleRow(y, "Memory Allocation Optimization",
                "Reduces unnecessary object creation.",
                () -> config.memoryAllocationOpt, v -> config.memoryAllocationOpt = v);
        y = addToggleRow(y, "Resource Management",
                "Optimizes resource loading and unloading.",
                () -> config.resourceManagementOpt, v -> config.resourceManagementOpt = v);
        y = addToggleRow(y, "Cache Management",
                "Performs periodic cache cleanup.",
                () -> config.cacheManagement, v -> config.cacheManagement = v);
        y = addToggleRow(y, "Resource Reload Optimization",
                "Speeds up resource reloading.",
                () -> config.resourceReloadOpt, v -> config.resourceReloadOpt = v);
        y = addToggleRow(y, "Unnecessary Allocation Reduction",
                "Reduces garbage collector pressure.",
                () -> config.unnecessaryAllocationReduction, v -> config.unnecessaryAllocationReduction = v);
        y += SECTION_GAP;

        // Section 5: Particle Optimization
        y = addSectionHeader(y, "Particle Optimization");
        y = addToggleRow(y, "Enable Particle Optimization",
                "Master toggle for all particle optimizations.",
                () -> config.particleOptimizationEnabled, v -> config.particleOptimizationEnabled = v);

        // Particle Culling (requires MixinExtras for full implementation)
        y = addToggleRow(y, "Particle Frustum Culling",
                "Culls particles outside the view frustum (requires MixinExtras).",
                () -> config.particleCullingEnabled, v -> config.particleCullingEnabled = v);
        y = addTextFieldRow(y, "Culling Blacklist",
                "Comma-separated particle IDs to exclude from culling (e.g. minecraft:smoke,minecraft:flame).",
                () -> config.particleCullingBlacklist,
                v -> config.particleCullingBlacklist = v);

        // Particle Rendering Optimization
        y = addToggleRow(y, "Particle Rendering Optimization",
                "Enables vertex and lightmap optimizations.",
                () -> config.particleRenderingOptimization, v -> config.particleRenderingOptimization = v);
        y = addToggleRow(y, "Vertex Transformation Optimization",
                "Caches particle vertex transformations.",
                () -> config.vertexTransformationOptimization, v -> config.vertexTransformationOptimization = v);
        y = addToggleRow(y, "Lightmap Caching",
                "Caches lightmap coordinates for particles.",
                () -> config.lightmapCaching, v -> config.lightmapCaching = v);

        // Particle Spawn Reduction
        y = addToggleRow(y, "Disable All Particles",
                "Completely disables all client-side particle spawning.",
                () -> config.disableAllParticles, v -> config.disableAllParticles = v);
        y = addSliderRow(y, "ALL Mode Reduction",
                "Spawn reduction when particles set to ALL (0.0 - 1.0).",
                () -> config.reduceAllChance,
                v -> config.reduceAllChance = v, 0.0f, 1.0f);
        y = addSliderRow(y, "DECREASED Mode Reduction",
                "Spawn reduction when particles set to DECREASED (0.0 - 1.0).",
                () -> config.reduceDecreasedChance,
                v -> config.reduceDecreasedChance = v, 0.0f, 1.0f);

        // Per-Type Particle Control
        y = addTextFieldRow(y, "Per-Type Reductions (JSON)",
                "JSON map of particle IDs to spawn chance (e.g. {\"minecraft:smoke\":0.5}).",
                () -> config.particleTypeReductions,
                v -> config.particleTypeReductions = v);

        // Potion Particle Control
        y = addToggleRow(y, "Disable Own Potion Particles",
                "Disables potion particles from the local player.",
                () -> config.disableOwnPotionParticles, v -> config.disableOwnPotionParticles = v);
        y = addToggleRow(y, "Disable Other Player Potion Particles",
                "Disables potion particles from other players.",
                () -> config.disableOtherPotionParticles, v -> config.disableOtherPotionParticles = v);
        y = addToggleRow(y, "Disable Mob Potion Particles",
                "Disables potion particles from mobs.",
                () -> config.disableMobPotionParticles, v -> config.disableMobPotionParticles = v);
        y = addToggleRow(y, "Disable All Potion Particles",
                "Disables all potion particles.",
                () -> config.disableAllPotionParticles, v -> config.disableAllPotionParticles = v);

        // Particle Render Distance
        y = addSliderRow(y, "Particle Render Distance Multiplier",
                "Multiplier for particle render distance (0.1 - 2.0).",
                () -> config.particleRenderDistanceMultiplier,
                v -> config.particleRenderDistanceMultiplier = v, 0.1f, 2.0f);

        // Maximum Particle Count
        y = addTextFieldRow(y, "Max Particles Per Sheet",
                "Maximum particles per texture sheet (0 = vanilla default 16384). REQUIRES RESTART.",
                () -> String.valueOf(config.maxParticlesPerSheet),
                v -> config.maxParticlesPerSheet = Integer.parseInt(v));
        y += SECTION_GAP;

        // Section 6: Shader Compatibility
        y = addSectionHeader(y, "Shader Compatibility");
        y = addStatusRow(y, "Iris Detection",
                config.irisInstalled ? "Detected" : "Not detected",
                config.irisInstalled ? TEXT_PRIMARY : TEXT_SECONDARY);
        y = addStatusRow(y, "Installed Iris Version",
                config.irisVersion, TEXT_SECONDARY);
        y = addToggleRow(y, "Stable Compatibility",
                "Stable Iris compatibility mode.",
                () -> config.stableIrisCompat, v -> config.stableIrisCompat = v);
        y = addStatusRow(y, "Sodium Detection",
                config.sodiumInstalled ? "Detected" : "Not detected",
                config.sodiumInstalled ? TEXT_PRIMARY : TEXT_SECONDARY);
        y = addStatusRow(y, "Rendering Compatibility",
                config.compatMode, TEXT_SECONDARY);
        y = addStatusRow(y, "Compatibility Warnings",
                config.compatibilityWarnings, TEXT_SECONDARY);
        y += SECTION_GAP;

        // Section 6: Performance Monitor
        y = addSectionHeader(y, "Performance Monitor");
        y = addStatusRow(y, "Current FPS",
                String.format("%.1f FPS", config.currentFps), TEXT_SECONDARY);
        y = addStatusRow(y, "Frame Time",
                String.format("%.2f ms", config.frameTimeMs), TEXT_SECONDARY);
        y = addStatusRow(y, "Memory Usage",
                String.format("%.1f MB", config.memoryUsageMb), TEXT_SECONDARY);
        y = addStatusRow(y, "Active Optimizations",
                String.valueOf(config.activeModules), TEXT_SECONDARY);
        y = addStatusRow(y, "Detected Rendering Mods",
                config.detectedRenderingMods, TEXT_SECONDARY);
        y = addStatusRow(y, "Compatibility Status",
                config.compatibilityStatus, TEXT_SECONDARY);

        contentHeight = y - scrollableTop;
        int visibleHeight = scrollableBottom - scrollableTop;
        maxScroll = Math.max(0, contentHeight - visibleHeight);

        // Footer buttons (fixed at bottom)
        int footerY = height - FOOTER_HEIGHT + 14;
        ButtonWidget resetBtn = ButtonWidget.builder(
                Text.literal("Reset Defaults"),
                btn -> client.setScreen(new ConfirmScreen(this,
                        Text.literal("Reset all SexaPerf settings to defaults?"),
                        () -> {
                            ConfigManager.resetToDefaults();
                            client.setScreen(new SexaPerfConfigScreen(client.currentScreen));
                        })))
        .dimensions(width / 2 - 100, footerY, 100, TOGGLE_HEIGHT)
        .build();
        addDrawableChild(resetBtn);

        ButtonWidget doneBtn = ButtonWidget.builder(
                Text.literal("Done"),
                btn -> {
                    ConfigManager.save();
                    client.setScreen(parent);
                })
        .dimensions(width / 2 + 10, footerY, 60, TOGGLE_HEIGHT)
        .build();
        addDrawableChild(doneBtn);
    }

    /**
     * Adds a section header row. Returns the next Y position.
     */
    private int addSectionHeader(int y, String title) {
        rows.add(new RowEntry(RowType.SECTION, title, null, y));
        return y + 20;
    }

    /**
     * Adds a toggle setting row. Returns the next Y position.
     * The toggle button is created but NOT added as a screen child -
     * it is rendered manually in render() at the correct scrolled position.
     * Click handling is done manually in mouseClicked().
     */
    private int addToggleRow(int y, String label, String description,
                             BooleanSupplier getter, Consumer<Boolean> setter) {
        int toggleX = contentRight - TOGGLE_WIDTH;
        int toggleY = y + 6; // Center vertically in row

        ButtonWidget btn = ButtonWidget.builder(
                Text.literal(getter.getAsBoolean() ? "[ON]" : "[OFF]"),
                btn2 -> {
                    // This callback won't be used since we don't add as child
                    // Click handling is done in mouseClicked()
                })
        .dimensions(toggleX, toggleY, TOGGLE_WIDTH, TOGGLE_HEIGHT)
        .build();

        rows.add(new RowEntry(RowType.TOGGLE, label, description, y, toggleX, toggleY, btn, getter, setter));
        return y + ROW_HEIGHT;
    }

    /**
     * Adds a read-only status row. Returns the next Y position.
     */
    private int addStatusRow(int y, String label, String value, int valueColor) {
        rows.add(new RowEntry(RowType.STATUS, label, value, y, valueColor));
        return y + ROW_HEIGHT;
    }

    /**
     * Adds a dropdown setting row. Returns the next Y position.
     */
    private int addDropdownRow(int y, String label, String description,
                               String[] options, java.util.function.IntSupplier getter, java.util.function.IntConsumer setter) {
        int toggleX = contentRight - TOGGLE_WIDTH;
        int toggleY = y + 6;
        
        int currentIndex = getter.getAsInt();
        String currentOption = (currentIndex >= 0 && currentIndex < options.length) ? options[currentIndex] : options[0];
        
        ButtonWidget btn = ButtonWidget.builder(
                Text.literal(currentOption),
                btn2 -> {
                    int newIndex = (getter.getAsInt() + 1) % options.length;
                    setter.accept(newIndex);
                    ConfigManager.markChanged();
                    btn2.setMessage(Text.literal(options[newIndex]));
                })
        .dimensions(toggleX, toggleY, TOGGLE_WIDTH, TOGGLE_HEIGHT)
        .build();

        rows.add(new RowEntry(RowType.TOGGLE, label, description, y, toggleX, toggleY, btn, 
                () -> getter.getAsInt() == 1, 
                v -> setter.accept(v ? 1 : 0)));
        return y + ROW_HEIGHT;
    }

    /**
     * Adds a slider setting row for float values. Returns the next Y position.
     */
    private int addSliderRow(int y, String label, String description,
                             Supplier<Float> getter, Consumer<Float> setter,
                             float min, float max) {
        int toggleX = contentRight - TOGGLE_WIDTH;
        int toggleY = y + 6;
        
        float currentValue = getter.get();
        String displayValue = String.format("%.2f", currentValue);
        
        ButtonWidget btn = ButtonWidget.builder(
                Text.literal(displayValue),
                btn2 -> {
                    // Simple increment/decrement for slider-like behavior
                    float newValue = currentValue + 0.1f;
                    if (newValue > max) newValue = min;
                    if (newValue < min) newValue = max;
                    setter.accept(newValue);
                    ConfigManager.markChanged();
                    btn2.setMessage(Text.literal(String.format("%.2f", newValue)));
                })
        .dimensions(toggleX, toggleY, TOGGLE_WIDTH, TOGGLE_HEIGHT)
        .build();

        rows.add(new RowEntry(RowType.TOGGLE, label, description, y, toggleX, toggleY, btn,
                () -> getter.get() > (min + max) / 2,
                v -> setter.accept(v ? max : min)));
        return y + ROW_HEIGHT;
    }

    /**
     * Adds a text field setting row. Returns the next Y position.
     * Note: Uses a simple button that cycles through common values for simplicity.
     * For full text input, a custom widget would be needed.
     */
    private int addTextFieldRow(int y, String label, String description,
                                java.util.function.Supplier<String> getter, java.util.function.Consumer<String> setter) {
        int toggleX = contentRight - TOGGLE_WIDTH;
        int toggleY = y + 6;
        
        String currentValue = getter.get();
        String displayValue = currentValue.length() > 20 ? currentValue.substring(0, 17) + "..." : currentValue;
        if (displayValue.isEmpty()) displayValue = "(empty)";
        
        ButtonWidget btn = ButtonWidget.builder(
                Text.literal(displayValue),
                btn2 -> {
                    // For text fields, we can't easily do text input in vanilla GUI
                    // This is a placeholder - real implementation would need a custom widget
                    ConfigManager.markChanged();
                })
        .dimensions(toggleX, toggleY, TOGGLE_WIDTH, TOGGLE_HEIGHT)
        .build();

        rows.add(new RowEntry(RowType.TOGGLE, label, description, y, toggleX, toggleY, btn,
                () -> !getter.get().isEmpty(),
                v -> setter.accept(v ? "true" : "false")));
        return y + ROW_HEIGHT;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        if (mouseY > scrollableTop && mouseY < scrollableBottom && maxScroll > 0) {
            float delta = (float) (verticalAmount * 18.0);
            scrollOffset += delta;
            scrollOffset = Math.max(0.0f, Math.min(scrollOffset, maxScroll));
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    @Override
    public boolean mouseClicked(net.minecraft.client.gui.Click click, boolean doubleClick) {
        double mouseX = click.comp_4798();
        double mouseY = click.comp_4799();

        // Check scrollbar track click
        if (maxScroll > 0 && mouseX >= contentRight && mouseX <= contentRight + SCROLLBAR_WIDTH
                && mouseY >= scrollableTop && mouseY <= scrollableBottom) {
            // Calculate where the user clicked relative to the track
            int trackHeight = scrollableBottom - scrollableTop;
            int thumbHeight = Math.max(20, (int) (trackHeight * ((float) (scrollableBottom - scrollableTop) / contentHeight)));
            int thumbY = scrollableTop + (int) (scrollOffset / maxScroll * (trackHeight - thumbHeight));

            if (mouseY < thumbY) {
                // Clicked above thumb - scroll up by one viewport
                scrollOffset -= (scrollableBottom - scrollableTop) * 0.75f;
            } else if (mouseY > thumbY + thumbHeight) {
                // Clicked below thumb - scroll down by one viewport
                scrollOffset += (scrollableBottom - scrollableTop) * 0.75f;
            }
            scrollOffset = Math.max(0.0f, Math.min(scrollOffset, maxScroll));
            return true;
        }

        // Check toggle button clicks
        for (RowEntry row : rows) {
            if (row.type == RowType.TOGGLE && row.button != null) {
                int drawY = row.baseY - (int) scrollOffset;
                int buttonX = row.toggleX;
                int buttonY = row.toggleY - (int) scrollOffset;

                // Check if click is within button bounds (accounting for scroll)
                if (mouseX >= buttonX && mouseX <= buttonX + TOGGLE_WIDTH
                        && mouseY >= buttonY && mouseY <= buttonY + TOGGLE_HEIGHT) {
                    // Toggle the value
                    boolean newVal = !row.getter.getAsBoolean();
                    row.setter.accept(newVal);
                    ConfigManager.markChanged();
                    // Update button text
                    row.button.setMessage(Text.literal(newVal ? "[ON]" : "[OFF]"));
                    return true;
                }
            }
        }

        return super.mouseClicked(click, doubleClick);
    }

    @Override
    public boolean mouseDragged(net.minecraft.client.gui.Click click, double deltaX, double deltaY) {
        double mouseX = click.comp_4798();
        double mouseY = click.comp_4799();
        if (maxScroll > 0 && mouseX >= contentRight && mouseX <= contentRight + SCROLLBAR_WIDTH
                && mouseY >= scrollableTop && mouseY <= scrollableBottom) {
            // Dragging the scrollbar thumb
            int trackHeight = scrollableBottom - scrollableTop;
            int thumbHeight = Math.max(20, (int) (trackHeight * ((float) (scrollableBottom - scrollableTop) / contentHeight)));
            int thumbY = scrollableTop + (int) (scrollOffset / maxScroll * (trackHeight - thumbHeight));

            // Calculate new thumb position based on mouse Y
            float newThumbY = (float) (mouseY - thumbHeight / 2.0);
            float newThumbYClamped = Math.max(scrollableTop, Math.min(scrollableBottom - thumbHeight, newThumbY));
            float scrollFraction = (newThumbYClamped - scrollableTop) / (trackHeight - thumbHeight);
            scrollOffset = scrollFraction * maxScroll;
            return true;
        }
        return super.mouseDragged(click, deltaX, deltaY);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // Background
        context.fill(0, 0, width, height, BG_COLOR);

        // Header panel
        context.fill(0, 0, width, HEADER_HEIGHT, PANEL_COLOR);
        context.fill(0, HEADER_HEIGHT, width, HEADER_HEIGHT + 2, BORDER_COLOR);

        // Header text
        Text titleText = Text.literal("SexaPerf");
        Text subtitleText = Text.literal("Performance Optimization");
        Text versionText = Text.literal("v" + SexaPerfClient.VERSION);

        context.drawText(textRenderer, titleText,
                width / 2 - textRenderer.getWidth(titleText.getString()) / 2, 24, TEXT_PRIMARY, false);
        context.drawText(textRenderer, subtitleText,
                width / 2 - textRenderer.getWidth(subtitleText.getString()) / 2, 42, TEXT_SECONDARY, false);
        context.drawText(textRenderer, versionText,
                width / 2 - textRenderer.getWidth(versionText.getString()) / 2, 60, TEXT_SECONDARY, false);

        // "Optimize" tab label
        Text tabText = Text.literal("Optimize");
        context.drawText(textRenderer, tabText,
                width / 2 - textRenderer.getWidth(tabText.getString()) / 2, 74, ACCENT_COLOR, false);

        // Scrollable content area panel
        context.fill(contentLeft, scrollableTop, contentRight, scrollableBottom, PANEL_COLOR);

        // Draw scrollable content (headers, labels, descriptions, toggle widgets)
        int clipTop = scrollableTop;
        int clipBottom = scrollableBottom;
        context.enableScissor(contentLeft, clipTop, contentRight, clipBottom);

        for (RowEntry row : rows) {
            int drawY = row.baseY - (int) scrollOffset;
            if (drawY + 12 < clipTop || drawY > clipBottom) {
                continue; // Skip off-screen rows
            }

            switch (row.type) {
                case SECTION -> {
                    Text t = Text.literal(row.label);
                    context.drawText(textRenderer, t,
                            contentLeft + 16, drawY + 4, TEXT_PRIMARY, false);
                }
                case TOGGLE -> {
                    Text labelText = Text.literal(row.label);
                    Text descText = Text.literal(row.description);
                    context.drawText(textRenderer, labelText,
                            contentLeft + 16, drawY + 2, TEXT_PRIMARY, false);
                    context.drawText(textRenderer, descText,
                            contentLeft + 16, drawY + 16, TEXT_SECONDARY, false);

                    // Update button position for rendering
                    if (row.button != null) {
                        row.button.setX(row.toggleX);
                        row.button.setY(drawY + 6);
                        row.button.render(context, mouseX, mouseY, delta);
                    }
                }
                case STATUS -> {
                    Text labelText = Text.literal(row.label);
                    Text valueText = Text.literal(row.value);
                    context.drawText(textRenderer, labelText,
                            contentLeft + 16, drawY + 2, TEXT_SECONDARY, false);
                    context.drawText(textRenderer, valueText,
                            contentRight - 16 - textRenderer.getWidth(valueText.getString()), drawY + 2,
                            row.valueColor, false);
                }
            }
        }

        context.disableScissor();

        // Draw scrollbar
        if (maxScroll > 0) {
            int trackHeight = scrollableBottom - scrollableTop;
            int thumbHeight = Math.max(20, (int) (trackHeight * ((float) trackHeight / contentHeight)));
            int thumbY = scrollableTop + (int) (scrollOffset / maxScroll * (trackHeight - thumbHeight));

            // Scrollbar track
            context.fill(contentRight, scrollableTop, contentRight + SCROLLBAR_WIDTH, scrollableBottom, 0xFF292D36);
            // Scrollbar thumb
            context.fill(contentRight, thumbY, contentRight + SCROLLBAR_WIDTH, thumbY + thumbHeight, ACCENT_COLOR);
        }

        // Footer panel
        context.fill(0, height - FOOTER_HEIGHT, width, height, PANEL_COLOR);
        context.fill(0, height - FOOTER_HEIGHT, width, height - FOOTER_HEIGHT + 2, BORDER_COLOR);

        super.render(context, mouseX, mouseY, delta);
    }

    /**
     * Describes a single row in the scrollable content.
     */
    private enum RowType {
        SECTION, TOGGLE, STATUS, BUTTON
    }

    private static final class RowEntry {
        final RowType type;
        final String label;
        final String description;
        final String value;
        final int valueColor;
        final int baseY;
        final int toggleX;
        final int toggleY;
        ButtonWidget button;
        final BooleanSupplier getter;
        final Consumer<Boolean> setter;

        RowEntry(RowType type, String label, String description, int baseY) {
            this.type = type;
            this.label = label;
            this.description = description;
            this.value = null;
            this.valueColor = TEXT_PRIMARY;
            this.baseY = baseY;
            this.toggleX = 0;
            this.toggleY = 0;
            this.button = null;
            this.getter = null;
            this.setter = null;
        }

        RowEntry(RowType type, String label, String description, int baseY, int toggleX, int toggleY,
                 ButtonWidget button, BooleanSupplier getter, Consumer<Boolean> setter) {
            this.type = type;
            this.label = label;
            this.description = description;
            this.value = null;
            this.valueColor = TEXT_PRIMARY;
            this.baseY = baseY;
            this.toggleX = toggleX;
            this.toggleY = toggleY;
            this.button = button;
            this.getter = getter;
            this.setter = setter;
        }

        RowEntry(RowType type, String label, String value, int baseY, int valueColor) {
            this.type = type;
            this.label = label;
            this.description = null;
            this.value = value;
            this.valueColor = valueColor;
            this.baseY = baseY;
            this.toggleX = 0;
            this.toggleY = 0;
            this.button = null;
            this.getter = null;
            this.setter = null;
        }
    }
}
