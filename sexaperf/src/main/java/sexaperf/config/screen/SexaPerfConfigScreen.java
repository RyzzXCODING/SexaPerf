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

        int centerX = width / 2;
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
        y += SECTION_GAP;

        // Section 3: Rendering
        y = addSectionHeader(y, "Rendering");
        y = addToggleRow(y, "Chunk Rendering Optimization",
                "Skips redundant chunk mesh rebuilds.",
                () -> config.chunkRenderingOpt, v -> config.chunkRenderingOpt = v);
        y = addToggleRow(y, "Frustum Culling",
                "Skips rendering of off-screen chunks.",
                () -> config.frustumCullingOpt, v -> config.frustumCullingOpt = v);
        y = addToggleRow(y, "Occlusion Culling",
                "Occlusion culling (only when safely supported).",
                () -> config.occlusionCullingOpt, v -> config.occlusionCullingOpt = v);
        y = addToggleRow(y, "Rendering Optimization",
                "Batches render operations where safe.",
                () -> config.renderBatchingOpt, v -> config.renderBatchingOpt = v);
        y = addToggleRow(y, "Buffer Management",
                "Optimizes GPU buffer allocation and reuse.",
                () -> config.bufferManagementOpt, v -> config.bufferManagementOpt = v);
        y = addToggleRow(y, "Texture Processing",
                "Optimizes texture atlas and model processing.",
                () -> config.textureProcessingOpt, v -> config.textureProcessingOpt = v);
        y += SECTION_GAP;

        // Section 4: Memory
        y = addSectionHeader(y, "Memory");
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
        y += SECTION_GAP;

        // Section 5: Shader Compatibility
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
                            client.setScreen(SexaPerfConfigScreen.this);
                        })))
        .dimensions(width / 2 - TOGGLE_WIDTH - 26, footerY, TOGGLE_WIDTH + 90, TOGGLE_HEIGHT)
        .build();
        addDrawableChild(resetBtn);

        ButtonWidget doneBtn = ButtonWidget.builder(
                Text.literal("Done"),
                btn -> {
                    ConfigManager.save();
                    client.setScreen(parent);
                })
        .dimensions(width / 2 + 26, footerY, TOGGLE_WIDTH + 50, TOGGLE_HEIGHT)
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
        boolean currentValue = getter.getAsBoolean();
        String toggleText = currentValue ? "[ON]" : "[OFF]";

        int toggleX = contentRight - TOGGLE_WIDTH;
        int toggleY = y + 4; // Align with name line

        ButtonWidget btn = ButtonWidget.builder(
                Text.literal(toggleText),
                btn2 -> {
                    boolean newVal = !getter.getAsBoolean();
                    setter.accept(newVal);
                    ConfigManager.markChanged();
                    // Rebuild screen to reflect updated states
                    client.setScreen(new SexaPerfConfigScreen(client.currentScreen));
                })
        .dimensions(toggleX, toggleY, TOGGLE_WIDTH, TOGGLE_HEIGHT)
        .build();
        addDrawableChild(btn);

        rows.add(new RowEntry(RowType.TOGGLE, label, description, y, toggleX, btn));
        return y + ROW_HEIGHT;
    }

    /**
     * Adds a read-only status row. Returns the next Y position.
     */
    private int addStatusRow(int y, String label, String value, int valueColor) {
        rows.add(new RowEntry(RowType.STATUS, label, value, y, valueColor));
        return y + ROW_HEIGHT;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        if (mouseY > scrollableTop && mouseY < scrollableBottom && maxScroll > 0) {
            float delta = (float) (verticalAmount * 18.0);
            scrollOffset += delta;
            scrollOffset = Math.max(0.0f, Math.min(scrollOffset, maxScroll));
            updateScrollablePositions();
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    private void updateScrollablePositions() {
        for (RowEntry row : rows) {
            if (row.button != null) {
                int newY = row.baseY - (int) scrollOffset;
                row.button.setY(newY);
            }
        }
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

        // Draw scrollable content (headers, labels, descriptions)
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
                    boolean currentValue;
                    if (row.label.equals("Enable SexaPerf")) currentValue = config.enabled;
                    else if (row.label.equals("Performance Optimizations")) currentValue = config.optimizationsEnabled;
                    else if (row.label.equals("Debug Mode")) currentValue = config.debugLogging;
                    else if (row.label.equals("Entity Optimization")) currentValue = config.entityRenderingOpt;
                    else if (row.label.equals("Particle Optimization")) currentValue = config.particleOpt;
                    else if (row.label.equals("Block Entity Optimization")) currentValue = config.blockEntityOpt;
                    else if (row.label.equals("Frame Pacing Optimization")) currentValue = config.framePacingOpt;
                    else if (row.label.equals("Background Task Optimization")) currentValue = config.backgroundTaskOpt;
                    else if (row.label.equals("Chunk Rendering Optimization")) currentValue = config.chunkRenderingOpt;
                    else if (row.label.equals("Frustum Culling")) currentValue = config.frustumCullingOpt;
                    else if (row.label.equals("Occlusion Culling")) currentValue = config.occlusionCullingOpt;
                    else if (row.label.equals("Rendering Optimization")) currentValue = config.renderBatchingOpt;
                    else if (row.label.equals("Buffer Management")) currentValue = config.bufferManagementOpt;
                    else if (row.label.equals("Texture Processing")) currentValue = config.textureProcessingOpt;
                    else if (row.label.equals("Memory Allocation Optimization")) currentValue = config.memoryAllocationOpt;
                    else if (row.label.equals("Resource Management")) currentValue = config.resourceManagementOpt;
                    else if (row.label.equals("Cache Management")) currentValue = config.cacheManagement;
                    else if (row.label.equals("Resource Reload Optimization")) currentValue = config.resourceReloadOpt;
                    else if (row.label.equals("Stable Compatibility")) currentValue = config.stableIrisCompat;
                    else currentValue = false;

                    String toggleText = currentValue ? "[ON]" : "[OFF]";

                    Text labelText = Text.literal(row.label);
                    Text descText = Text.literal(row.description);
                    context.drawText(textRenderer, labelText,
                            contentLeft + 16, drawY + 2, TEXT_PRIMARY, false);
                    context.drawText(textRenderer, descText,
                            contentLeft + 16, drawY + 16, TEXT_SECONDARY, false);

                    // Draw toggle button state text manually (button is rendered by addDrawableChild)
                    // The button itself is rendered by Screen.render via children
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
        ButtonWidget button;

        RowEntry(RowType type, String label, String description, int baseY) {
            this.type = type;
            this.label = label;
            this.description = description;
            this.value = null;
            this.valueColor = TEXT_PRIMARY;
            this.baseY = baseY;
            this.toggleX = 0;
            this.button = null;
        }

        RowEntry(RowType type, String label, String description, int baseY, int toggleX, ButtonWidget button) {
            this.type = type;
            this.label = label;
            this.description = description;
            this.value = null;
            this.valueColor = TEXT_PRIMARY;
            this.baseY = baseY;
            this.toggleX = toggleX;
            this.button = button;
        }

        RowEntry(RowType type, String label, String value, int baseY, int valueColor) {
            this.type = type;
            this.label = label;
            this.description = null;
            this.value = value;
            this.valueColor = valueColor;
            this.baseY = baseY;
            this.toggleX = 0;
            this.button = null;
        }
    }
}
