package codes.antti.bluemaptowny;

import com.palmergames.bukkit.towny.object.Town;
import de.bluecolored.bluemap.api.math.Color;

import static codes.antti.bluemaptowny.StringUtil.nonEmpty;

public class ColorUtil {
    public static Color getFillColor(Town town) {
        var cfg = BlueMapTowny.getInstance().getConfig();
        String opacity = String.format("%02X", (int) Math.max(0, Math.min(255, cfg.getDouble("style.fill-opacity", 0.4D) * 255)));
        try {
            if (cfg.getBoolean("dynamic-town-colors", false)) {
                String hex = town == null ? null : town.getMapColorHexCode();
                if (hex != null && !hex.isEmpty()) return new Color("#" + hex + opacity);
            }
            if (cfg.getBoolean("dynamic-nation-colors", false)) {
                String hex = town == null ? null : town.getNationMapColorHexCode();
                if (hex != null && !hex.isEmpty()) return new Color("#" + hex + opacity);
            }
            String base = nonEmpty(cfg.getString("style.fill-color"), "#00FF00"); // default green-ish
            return new Color(base + opacity);
        } catch (Throwable t) {
            return new Color("#00FF00" + opacity);
        }
    }

    public static Color getLineColor(Town town) {
        var cfg = BlueMapTowny.getInstance().getConfig();
        String opacity = String.format("%02X", (int) Math.max(0, Math.min(255, cfg.getDouble("style.border-opacity", 0.8D) * 255)));
        try {
            if (cfg.getBoolean("dynamic-nation-colors", false)) {
                String hex = town == null ? null : town.getNationMapColorHexCode();
                if (hex != null && !hex.isEmpty()) return new Color("#" + hex + opacity);
            }
            if (cfg.getBoolean("dynamic-town-colors", false)) {
                String hex = town == null ? null : town.getMapColorHexCode();
                if (hex != null && !hex.isEmpty()) return new Color("#" + hex + opacity);
            }
            String base = nonEmpty(cfg.getString("style.border-color"), "#000000");
            return new Color(base + opacity);
        } catch (Throwable t) {
            return new Color("#000000" + opacity);
        }
    }
}
