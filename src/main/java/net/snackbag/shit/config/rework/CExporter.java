package net.snackbag.shit.config.rework;

import net.fabricmc.loader.api.FabricLoader;
import net.snackbag.shit.config.rework.types.CBoolean;
import net.snackbag.shit.config.rework.types.CEnum;
import net.snackbag.shit.config.rework.types.CMask;
import net.snackbag.shit.config.rework.types.CValue;
import net.snackbag.shit.config.rework.utils.CCategory;
import net.snackbag.shit.config.rework.utils.CMap;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class CExporter {
    public enum Format {
        JSON5(".json5"),
        TOML(".toml");

        private final String extension;

        Format(String extension) {
            this.extension = extension;
        }

        public String extension() {
            return extension;
        }
    }

    private static Path getConfigDir() {
        return FabricLoader.getInstance().getConfigDir().toAbsolutePath(); //TODO: get rid of ModLoader depending codedummy methods
    }

    public static boolean reload(CMap config, String fileName, Format format) {
        return load(config, fileName, format).equals(config) && save(config, fileName, format);
    }

    public static CMap load(CMap defaults, String fileName, Format format) {
        fileName += format.extension();
        Path inputPath = getConfigDir().resolve(fileName);

        if (!Files.exists(inputPath)) {
            System.out.println("Config file " + fileName + " not found, creating new one.");
            save(defaults, fileName, format);
            return new CMap();
        }

        try {
            String content = Files.readString(inputPath);

            if (format == Format.JSON5) {
                // TODO: return CMap from parsed JSON5
            } else if (format == Format.TOML) {
                // TODO: return CMap from parsed TOML
            }

            return defaults;
        } catch (IOException e) {
            e.printStackTrace();
            return defaults;
        }
    }

    public static boolean save(CMap config, String fileName, Format format){
        fileName += format.extension();

        Path outputPath = getConfigDir().resolve(fileName);
        try {
            Files.createDirectories(outputPath.getParent());
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }

        StringBuilder builder = new StringBuilder();


        addStart(format, builder);
        for (CCategory category : config.map().keySet()) {
            for (String descStr : category.description()) {
                addComment(format, builder, descStr);
            }
            addCategory(format, builder, category);
            for (Map.Entry<String, CValue<?>> entry : config.map().get(category).entrySet()) {
                addValue(entry.getKey(), entry.getValue(), format, builder);
            }
            addCategoryEnd(format, builder);
        }
        addEnd(format, builder);


        try {
            Files.writeString(outputPath, builder.toString());
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }

        return true;
    }

    private static void addStart(Format format, StringBuilder builder) {
        if (format == Format.JSON5) {
            builder.append("{\n");
        }
    }

    private static void addComment(Format format, StringBuilder builder, String comment) {
        if (format == Format.JSON5) {
            builder.append("    // ").append(comment).append("\n");
        } else if (format == Format.TOML) {
            builder.append("# ").append(comment).append("\n");
        }
    }

    private static void addCategory(Format format, StringBuilder builder, CCategory category) {
        if (format == Format.JSON5) {
            builder.append("    \"").append(category.id()).append("\": {\n");
        } else if (format == Format.TOML) {
            builder.append("[").append(category.id()).append("]\n");
        }
    }

    private static void addCategoryEnd(Format format, StringBuilder builder) {
        if (format == Format.JSON5) {
            builder.append("    },\n");
        }
    }

    private static void addValue(String key, CValue<?> value, Format format, StringBuilder builder) {
        if (format == Format.JSON5) {
            builder.append("        \"").append(key).append("\": ");

            if (value instanceof CBoolean cBoolean) {
                builder.append(cBoolean.get()).append(",").append(" // ").append(value.comment).append("\n");
            } else if (value instanceof CEnum<?> cEnum) {
                builder.append("\"").append(cEnum.get().name()).append("\",").append(" // ").append(value.comment);
                addEnumComment(builder, cEnum);
            } else if (value instanceof CMask cMask) {
                builder.append("[ // ").append(value.comment);
                for (String maskStr : cMask.getMaskStr()) {
                    builder.append("\n").append("            \"").append(maskStr).append("\",");
                }
                builder.append("\n").append("        ]").append("\n");
            }
        } else if (format == Format.TOML) {
            if (!(value instanceof CMask)) {
                builder.append(key).append(" = ");
            }
            if (value instanceof CBoolean cBoolean) {
                builder.append(cBoolean.get()).append(" # ").append(value.comment).append("\n");
            } else if (value instanceof CEnum<?> cEnum) {
                builder.append("\"").append(cEnum.get().name()).append("\"").append(" # ").append(value.comment);
                addEnumComment(builder, cEnum);
            } else if (value instanceof CMask cMask) {
                builder.append("# ").append(value.comment).append("\n");
                builder.append(key).append(" = ").append("\"\"\"");
                for (String maskStr : cMask.getMaskStr()) {
                    builder.append("\n    ").append(maskStr).append("\n");
                }
                builder.append("\"\"\"");
            }
        }
    }

    private static void addEnumComment(StringBuilder builder, CEnum<?> cEnum) {
        builder.append(" [");
        for (Enum<?> enumValue : cEnum.getEnumClass().getEnumConstants()) {
            builder.append(enumValue.name()).append(" / ");
        }
        builder.deleteCharAt(builder.length() - 3);
        builder.deleteCharAt(builder.length() - 2);
        builder.deleteCharAt(builder.length() - 1);
        builder.append("]").append("\n");
    }

    private static void addEnd(Format format, StringBuilder builder) {
        if (format == Format.JSON5) {
            builder.append("}");
        }
    }
}