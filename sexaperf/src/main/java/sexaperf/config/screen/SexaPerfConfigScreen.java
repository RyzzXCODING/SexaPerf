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
    private static final int CONTROL_WIDTH = 80;  // Width for numeric controls (+/- + value)
    private static final int CONTROL_HEIGHT = 20;
    private static final int ROW_HEIGHT = 32;
    private static final int SECTION_GAP = 18;
    private static final int HEADER_HEIGHT = 80;
    private static final int FOOTER_HEIGHT = 52;
    private static final int SCROLLBAR_WIDTH = 8;

    // Numeric step constants
    private static final float DEFAULT_FLOAT_STEP = 0.25f;
    private static final int DEFAULT_INT_STEP = 1;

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

        // Particle Culling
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
        
        // Numeric controls with proper +/- buttons and 0.25 step
        y = addFloatNumericRow(y, "ALL Mode Reduction",
                "Spawn reduction when particles set to ALL (0.0 - 1.0). Step: 0.25",
                () -> config.reduceAllChance,
                v -> config.reduceAllChance = v,
                0.0f, 1.0f, DEFAULT_FLOAT_STEP);
        y = addFloatNumericRow(y, "DECREASED Mode Reduction",
                "Spawn reduction when particles set to DECREASED (0.0 - 1.0). Step: 0.25",
                () -> config.reduceDecreasedChance,
                v -> config.reduceDecreasedChance = v,
                0.0f, 1.0f, DEFAULT_FLOAT_STEP);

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
        y = addFloatNumericRow(y, "Particle Render Distance Multiplier",
                "Multiplier for particle render distance (0.1 - 2.0). Step: 0.25",
                () -> config.particleRenderDistanceMultiplier,
                v -> config.particleRenderDistanceMultiplier = v,
                0.1f, 2.0f, DEFAULT_FLOAT_STEP);

        // Maximum Particle Count - integer numeric control
        y = addIntNumericRow(y, "Max Particles Per Sheet",
                "Maximum particles per texture sheet (0 = vanilla default 16384). REQUIRES RESTART. Step: 1",
                () -> config.maxParticlesPerSheet,
                v -> config.maxParticlesPerSheet = v,
                0, 32768, DEFAULT_INT_STEP);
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

        // Section 7: Performance Monitor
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
        .dimensions(width / 2 - 100, footerY, 100, CONTROL_HEIGHT)
        .build();
        addDrawableChild(resetBtn);

        ButtonWidget doneBtn = ButtonWidget.builder(
                Text.literal("Done"),
                btn -> {
                    ConfigManager.save();
                    client.setScreen(parent);
                })
        .dimensions(width / 2 + 10, footerY, 60, CONTROL_HEIGHT)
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
     */
    private int addToggleRow(int y, String label, String description,
                             BooleanSupplier getter, Consumer<Boolean> setter) {
        int controlX = contentRight - CONTROL_WIDTH;
        int controlY = y + 6;

        ButtonWidget btn = ButtonWidget.builder(
                Text.literal(getter.getAsBoolean() ? "[ON]" : "[OFF]"),
                btn2 -> {
                    // Click handling is done in mouseClicked()
                })
        .dimensions(controlX, controlY, CONTROL_WIDTH, CONTROL_HEIGHT)
        .build();

        rows.add(new RowEntry(RowType.TOGGLE, label, description, y, controlX, controlY, btn, getter, setter));
        return y + ROW_HEIGHT;
    }

    /**
     * Adds a float numeric setting row with +/- buttons. Returns the next Y position.
     */
    private int addFloatNumericRow(int y, String label, String description,
                                   Supplier<Float> getter, Consumer<Float> setter,
                                   float min, float max, float step) {
        int controlX = contentRight - CONTROL_WIDTH;
        int controlY = y + 6;

        // Create the numeric control widget (handles +/- buttons internally)
        NumericControlWidget<Float> control = new NumericControlWidget<>(
                controlX, controlY, CONTROL_WIDTH, CONTROL_HEIGHT,
                getter, setter, min, max, step,
                v -> String.format("%.2f", v),
                Float::compare);

        rows.add(new RowEntry(RowType.NUMERIC, label, description, y, controlX, controlY, control));
        return y + ROW_HEIGHT;
    }

    /**
     * Adds an integer numeric setting row with +/- buttons. Returns the next Y position.
     */
    private int addIntNumericRow(int y, String label, String description,
                                 Supplier<Integer> getter, Consumer<Integer> setter,
                                 int min, int max, int step) {
        int controlX = contentRight - CONTROL_WIDTH;
        int controlY = y + 6;

        NumericControlWidget<Integer> control = new NumericControlWidget<>(
                controlX, controlY, CONTROL_WIDTH, CONTROL_HEIGHT,
                getter, setter, min, max, step,
                String::valueOf,
                Integer::compare);

        rows.add(new RowEntry(RowType.NUMERIC, label, description, y, controlX, controlY, control));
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
     * Adds a text field setting row (for JSON/comma-separated values). Returns the next Y position.
     */
    private int addTextFieldRow(int y, String label, String description,
                                Supplier<String> getter, Consumer<String> setter) {
        int controlX = contentRight - CONTROL_WIDTH;
        int controlY = y + 6;

        String currentValue = getter.get();
        String displayValue = currentValue.length() > 20 ? currentValue.substring(0, 17) + "..." : currentValue;
        if (displayValue.isEmpty()) displayValue = "(empty)";

        ButtonWidget btn = ButtonWidget.builder(
                Text.literal(displayValue),
                btn2 -> {
                    // Placeholder - full text input would need custom widget
                    ConfigManager.markChanged();
                })
        .dimensions(controlX, controlY, CONTROL_WIDTH, CONTROL_HEIGHT)
        .build();

        rows.add(new RowEntry(RowType.TEXT_FIELD, label, description, y, controlX, controlY, btn, getter, setter));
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
            int trackHeight = scrollableBottom - scrollableTop;
            int thumbHeight = Math.max(20, (int) (trackHeight * ((float) (scrollableBottom - scrollableTop) / contentHeight)));
            int thumbY = scrollableTop + (int) (scrollOffset / maxScroll * (trackHeight - thumbHeight));

            if (mouseY < thumbY) {
                scrollOffset -= (scrollableBottom - scrollableTop) * 0.75f;
            } else if (mouseY > thumbY + thumbHeight) {
                scrollOffset += (scrollableBottom - scrollableTop) * 0.75f;
            }
            scrollOffset = Math.max(0.0f, Math.min(scrollOffset, maxScroll));
            return true;
        }

        // Check control clicks (toggle, numeric, text field)
        for (RowEntry row : rows) {
            int drawY = row.baseY - (int) scrollOffset;
            int controlX = row.controlX;
            int controlY = row.controlY - (int) scrollOffset;

            // Check button clicks (toggle buttons, text field buttons)
            if (row.button != null) {
                if (mouseX >= controlX && mouseX <= controlX + CONTROL_WIDTH
                        && mouseY >= controlY && mouseY <= controlY + CONTROL_HEIGHT) {
                    // Toggle the value
                    boolean newVal = !row.getter.getAsBoolean();
                    row.setter.accept(newVal);
                    ConfigManager.markChanged();
                    // Update button text
                    row.button.setMessage(Text.literal(newVal ? "[ON]" : "[OFF]"));
                    return true;
                }
            }

            // Check numeric control clicks
            if (row.control != null) {
                if (mouseX >= controlX && mouseX <= controlX + CONTROL_WIDTH
                        && mouseY >= controlY && mouseY <= controlY + CONTROL_HEIGHT) {
                    // Delegate to control's click handler
                    if (row.control.onClick(mouseX, mouseY, controlX, controlY)) {
                        ConfigManager.markChanged();
                        return true;
                    }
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
            int trackHeight = scrollableBottom - scrollableTop;
            int thumbHeight = Math.max(20, (int) (trackHeight * ((float) (scrollableBottom - scrollableTop) / contentHeight)));
            int thumbY = scrollableTop + (int) (scrollOffset / maxScroll * (trackHeight - thumbHeight));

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

        // Draw scrollable content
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

                    if (row.button != null) {
                        row.button.setX(row.controlX);
                        row.button.setY(drawY + 6);
                        row.button.render(context, mouseX, mouseY, delta);
                    }
                }
                case NUMERIC -> {
                    Text labelText = Text.literal(row.label);
                    Text descText = Text.literal(row.description);
                    context.drawText(textRenderer, labelText,
                            contentLeft + 16, drawY + 2, TEXT_PRIMARY, false);
                    context.drawText(textRenderer, descText,
                            contentLeft + 16, drawY + 16, TEXT_SECONDARY, false);

                    if (row.control != null) {
                        row.control.setPosition(row.controlX, drawY + 6);
                        row.control.render(context, textRenderer, mouseX, mouseY, delta);
                    }
                }
                case TEXT_FIELD -> {
                    Text labelText = Text.literal(row.label);
                    Text descText = Text.literal(row.description);
                    context.drawText(textRenderer, labelText,
                            contentLeft + 16, drawY + 2, TEXT_PRIMARY, false);
                    context.drawText(textRenderer, descText,
                            contentLeft + 16, drawY + 16, TEXT_SECONDARY, false);

                    if (row.button != null) {
                        row.button.setX(row.controlX);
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

            context.fill(contentRight, scrollableTop, contentRight + SCROLLBAR_WIDTH, scrollableBottom, 0xFF292D36);
            context.fill(contentRight, thumbY, contentRight + SCROLLBAR_WIDTH, thumbY + thumbHeight, ACCENT_COLOR);
        }

        // Footer panel
        context.fill(0, height - FOOTER_HEIGHT, width, height, PANEL_COLOR);
        context.fill(0, height - FOOTER_HEIGHT, width, height - FOOTER_HEIGHT + 2, BORDER_COLOR);

        super.render(context, mouseX, mouseY, delta);
    }

    /**
     * Row types in the scrollable content.
     */
    private enum RowType {
        SECTION, TOGGLE, NUMERIC, TEXT_FIELD, STATUS, BUTTON
    }

    /**
     * Generic numeric control widget with +/- buttons.
     */
    private static class NumericControlWidget<T extends Number & Comparable<T>> {
        private int x, y, width, height;
        private final Supplier<T> getter;
        private final Consumer<T> setter;
        private final T min, max, step;
        private final java.util.function.Function<T, String> formatter;
        private final java.util.Comparator<T> comparator;

        // Button dimensions
        private static final int BUTTON_SIZE = 20;
        private int minusButtonX, plusButtonX, valueX;
        private int buttonY;

        NumericControlWidget(int x, int y, int width, int height,
                             Supplier<T> getter, Consumer<T> setter,
                             T min, T max, T step,
                             java.util.function.Function<T, String> formatter,
                             java.util.Comparator<T> comparator) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.getter = getter;
            this.setter = setter;
            this.min = min;
            this.max = max;
            this.step = step;
            this.formatter = formatter;
            this.comparator = comparator;

            // Layout: [ - ] [ value ] [ + ]
            int buttonSize = BUTTON_SIZE;
            int valueWidth = width - 2 * buttonSize;
            this.minusButtonX = x;
            this.valueX = x + buttonSize;
            this.plusButtonX = x + buttonSize + valueWidth;
            this.buttonY = y;
        }

        void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
            this.minusButtonX = x;
            this.valueX = x + BUTTON_SIZE;
            this.plusButtonX = x + BUTTON_SIZE + (width - 2 * BUTTON_SIZE);
            this.buttonY = y;
        }

        boolean onClick(double mouseX, double mouseY, int controlX, int controlY) {
            int buttonSize = BUTTON_SIZE;
            int minusX = controlX;
            int plusX = controlX + width - buttonSize;

            // Check minus button
            if (mouseX >= minusX && mouseX <= minusX + buttonSize
                    && mouseY >= controlY && mouseY <= controlY + height) {
                T current = getter.get();
                T newValue = subtractStep(current, step);
                if (comparator.compare(newValue, min) >= 0) {
                    setter.accept(newValue);
                }
                return true;
            }

            // Check plus button
            if (mouseX >= plusX && mouseX <= plusX + buttonSize
                    && mouseY >= controlY && mouseY <= controlY + height) {
                T current = getter.get();
                T newValue = addStep(current, step);
                if (comparator.compare(newValue, max) <= 0) {
                    setter.accept(newValue);
                }
                return true;
            }

            return false;
        }

        @SuppressWarnings("unchecked")
        private T addStep(T value, T step) {
            if (value instanceof Float) {
                return (T) Float.valueOf(Math.round((value.floatValue() + step.floatValue()) * 100.0f) / 100.0f);
            } else if (value instanceof Double) {
                return (T) Double.valueOf(Math.round((value.doubleValue() + step.doubleValue()) * 100.0) / 100.0);
            } else if (value instanceof Integer) {
                return (T) Integer.valueOf(value.intValue() + step.intValue());
            } else if (value instanceof Long) {
                return (T) Long.valueOf(value.longValue() + step.longValue());
            }
            return value;
        }

        @SuppressWarnings("unchecked")
        private T subtractStep(T value, T step) {
            if (value instanceof Float) {
                return (T) Float.valueOf(Math.round((value.floatValue() - step.floatValue()) * 100.0f) / 100.0f);
            } else if (value instanceof Double) {
                return (T) Double.valueOf(Math.round((value.doubleValue() - step.doubleValue()) * 100.0) / 100.0);
            } else if (value instanceof Integer) {
                return (T) Integer.valueOf(value.intValue() - step.intValue());
            } else if (value instanceof Long) {
                return (T) Long.valueOf(value.longValue() - step.longValue());
            }
            return value;
        }

        void render(DrawContext context, net.minecraft.client.font.TextRenderer textRenderer, int mouseX, int mouseY, float delta) {
            int buttonSize = BUTTON_SIZE;
            int valueWidth = width - 2 * buttonSize;

            // Background for entire control
            context.fill(x, y, x + width, y + height, 0xFF292D36);
            // Draw border manually (top, bottom, left, right)
            context.fill(x, y, x + width, y + 1, ACCENT_COLOR); // top
            context.fill(x, y + height - 1, x + width, y + height, ACCENT_COLOR); // bottom
            context.fill(x, y, x + 1, y + height, ACCENT_COLOR); // left
            context.fill(x + width - 1, y, x + width, y + height, ACCENT_COLOR); // right

            // Minus button
            boolean minusHovered = mouseX >= x && mouseX <= x + buttonSize && mouseY >= y && mouseY <= y + height;
            context.fill(x, y, x + buttonSize, y + height, minusHovered ? 0xFF9875E8 : 0xFF3D4250);
            context.drawText(textRenderer, Text.literal("-"),
                    x + buttonSize / 2 - textRenderer.getWidth("-") / 2,
                    y + (height - 8) / 2, TEXT_PRIMARY, true);

            // Value display
            T current = getter.get();
            String valueStr = formatter.apply(current);
            int valueXPos = x + buttonSize + (valueWidth - textRenderer.getWidth(valueStr)) / 2;
            context.fill(x + buttonSize, y, x + buttonSize + valueWidth, y + height, 0xFF1A1D24);
            context.drawText(textRenderer, Text.literal(valueStr), valueXPos,
                    y + (height - 8) / 2, TEXT_PRIMARY, true);

            // Plus button
            int plusX = x + buttonSize + valueWidth;
            boolean plusHovered = mouseX >= plusX && mouseX <= plusX + buttonSize && mouseY >= y && mouseY <= y + height;
            context.fill(plusX, y, plusX + buttonSize, y + height, plusHovered ? 0xFF9875E8 : 0xFF3D4250);
            context.drawText(textRenderer, Text.literal("+"),
                    plusX + buttonSize / 2 - textRenderer.getWidth("+") / 2,
                    y + (height - 8) / 2, TEXT_PRIMARY, true);
        }
    }

    private static final class RowEntry {
        final RowType type;
        final String label;
        final String description;
        final String value;
        final int valueColor;
        final int baseY;
        final int controlX;
        final int controlY;
        ButtonWidget button;
        NumericControlWidget<?> control;
        final BooleanSupplier getter;
        final Consumer<Boolean> setter;
        final Supplier<String> stringGetter;
        final Consumer<String> stringSetter;

        RowEntry(RowType type, String label, String description, int baseY) {
            this.type = type;
            this.label = label;
            this.description = description;
            this.value = null;
            this.valueColor = TEXT_PRIMARY;
            this.baseY = baseY;
            this.controlX = 0;
            this.controlY = 0;
            this.button = null;
            this.control = null;
            this.getter = null;
            this.setter = null;
            this.stringGetter = null;
            this.stringSetter = null;
        }

        RowEntry(RowType type, String label, String description, int baseY, int controlX, int controlY,
                 ButtonWidget button, BooleanSupplier getter, Consumer<Boolean> setter) {
            this.type = type;
            this.label = label;
            this.description = description;
            this.value = null;
            this.valueColor = TEXT_PRIMARY;
            this.baseY = baseY;
            this.controlX = controlX;
            this.controlY = controlY;
            this.button = button;
            this.control = null;
            this.getter = getter;
            this.setter = setter;
            this.stringGetter = null;
            this.stringSetter = null;
        }

        RowEntry(RowType type, String label, String description, int baseY, int controlX, int controlY,
                 NumericControlWidget<?> control) {
            this.type = type;
            this.label = label;
            this.description = description;
            this.value = null;
            this.valueColor = TEXT_PRIMARY;
            this.baseY = baseY;
            this.controlX = controlX;
            this.controlY = controlY;
            this.button = null;
            this.control = control;
            this.getter = null;
            this.setter = null;
            this.stringGetter = null;
            this.stringSetter = null;
        }

        RowEntry(RowType type, String label, String description, int baseY, int controlX, int controlY,
                 ButtonWidget button, Supplier<String> getter, Consumer<String> setter) {
            this.type = type;
            this.label = label;
            this.description = description;
            this.value = null;
            this.valueColor = TEXT_PRIMARY;
            this.baseY = baseY;
            this.controlX = controlX;
            this.controlY = controlY;
            this.button = button;
            this.control = null;
            this.getter = null;
            this.setter = null;
            this.stringGetter = getter;
            this.stringSetter = setter;
        }

        RowEntry(RowType type, String label, String value, int baseY, int valueColor) {
            this.type = type;
            this.label = label;
            this.description = null;
            this.value = value;
            this.valueColor = valueColor;
            this.baseY = baseY;
            this.controlX = 0;
            this.controlY = 0;
            this.button = null;
            this.control = null;
            this.getter = null;
            this.setter = null;
            this.stringGetter = null;
            this.stringSetter = null;
        }
    }
}
