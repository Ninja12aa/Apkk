package Y2;

import java.io.File;
import java.io.IOException;

/* renamed from: Y2.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0420g0 {
    public static void a(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile == null) {
            return;
        }
        parentFile.mkdirs();
        if (parentFile.isDirectory()) {
            return;
        }
        throw new IOException("Unable to create parent directories of " + file);
    }
}
