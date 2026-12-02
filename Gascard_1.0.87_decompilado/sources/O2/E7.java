package O2;

import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class E7 {
    public static IOException a(File file, IOException iOException) {
        StringBuilder sb = new StringBuilder("Inoperable file:");
        try {
            sb.append(" canonical[" + file.getCanonicalPath() + "] freeSpace[" + file.getFreeSpace() + ']');
        } catch (IOException unused) {
            sb.append(" failed to attach additional metadata");
        }
        String sb2 = sb.toString();
        G5.i.e("toString(...)", sb2);
        return new IOException(sb2, iOException);
    }

    public static IOException b(File file, IOException iOException) {
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            return a(file, iOException);
        }
        if (parentFile.exists()) {
            if (parentFile.isFile()) {
                if (parentFile.canRead()) {
                    if (parentFile.canWrite()) {
                        return a(file, iOException);
                    }
                    return a(file, iOException);
                }
                if (parentFile.canWrite()) {
                    return a(file, iOException);
                }
                return a(file, iOException);
            }
            if (parentFile.canRead()) {
                if (parentFile.canWrite()) {
                    return a(file, iOException);
                }
                return a(file, iOException);
            }
            if (parentFile.canWrite()) {
                return a(file, iOException);
            }
            return a(file, iOException);
        }
        return a(file, iOException);
    }
}
