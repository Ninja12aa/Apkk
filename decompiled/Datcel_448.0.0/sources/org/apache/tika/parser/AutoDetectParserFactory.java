package org.apache.tika.parser;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import org.apache.tika.config.TikaConfig;

/* loaded from: classes.dex */
public class AutoDetectParserFactory extends ParserFactory {
    public static final String TIKA_CONFIG_PATH = "tika_config_path";

    public AutoDetectParserFactory(Map<String, String> map) {
        super(map);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0051  */
    @Override // org.apache.tika.parser.ParserFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Parser build() {
        TikaConfig tikaConfig;
        Path path;
        boolean isReadable;
        Path path2;
        String remove = this.args.remove(TIKA_CONFIG_PATH);
        if (remove != null) {
            path = Paths.get(remove, new String[0]);
            isReadable = Files.isReadable(path);
            if (isReadable) {
                path2 = Paths.get(remove, new String[0]);
                tikaConfig = new TikaConfig(path2);
            } else if (getClass().getResource(remove) != null) {
                InputStream resourceAsStream = getClass().getResourceAsStream(remove);
                try {
                    tikaConfig = new TikaConfig(resourceAsStream);
                    if (resourceAsStream != null) {
                        resourceAsStream.close();
                    }
                } catch (Throwable th) {
                    if (resourceAsStream != null) {
                        try {
                            resourceAsStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            if (tikaConfig == null) {
                tikaConfig = TikaConfig.getDefaultConfig();
            }
            return new AutoDetectParser(tikaConfig);
        }
        tikaConfig = null;
        if (tikaConfig == null) {
        }
        return new AutoDetectParser(tikaConfig);
    }
}
