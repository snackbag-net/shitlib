package net.snackbag.shit.config.rework;

import net.snackbag.shit.config.rework.types.CValue;
import net.snackbag.shit.config.rework.utils.CCategory;
import net.snackbag.shit.config.rework.utils.CMap;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

public record CExporter(Path configDir) {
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

    public void export(Format format, CMap data, String fileName) {
        if (!fileName.endsWith(format.extension())) {
            fileName += format.extension();
        }

        Path outputPath = configDir.resolve(fileName);
        try {
            Files.createDirectories(outputPath.getParent());

            switch (format) {
                case JSON5 -> writeJson5(data.map(), outputPath);
                case TOML -> writeToml(data.map(), outputPath);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void writeJson5(Map<CCategory, LinkedHashMap<String, CValue<?>>> data, Path path) {

    }

    private void writeToml(Map<CCategory, LinkedHashMap<String, CValue<?>>> data, Path path) throws IOException {

    }
}