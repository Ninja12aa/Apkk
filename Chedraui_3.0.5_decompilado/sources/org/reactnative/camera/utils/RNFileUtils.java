package org.reactnative.camera.utils;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.UUID;

/* loaded from: classes3.dex */
public class RNFileUtils {
    public static File ensureDirExists(File dir) throws IOException {
        if (dir.isDirectory() || dir.mkdirs()) {
            return dir;
        }
        throw new IOException("Couldn't create directory '" + dir + "'");
    }

    public static String getOutputFilePath(File directory, String extension) throws IOException {
        ensureDirExists(directory);
        return directory + File.separator + UUID.randomUUID().toString() + extension;
    }

    public static Uri uriFromFile(File file) {
        return Uri.fromFile(file);
    }
}
