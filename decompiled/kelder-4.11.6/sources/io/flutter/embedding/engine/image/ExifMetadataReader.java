package io.flutter.embedding.engine.image;

import K0.g;
import io.flutter.Log;
import java.io.ByteArrayInputStream;
import java.io.IOException;

/* loaded from: classes.dex */
class ExifMetadataReader {
    private static final String TAG = "ExifMetadataReader";

    public static void read(byte[] bArr, Metadata metadata) {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                metadata.orientation = new g(byteArrayInputStream).e(1, "Orientation");
                byteArrayInputStream.close();
            } finally {
            }
        } catch (IOException e6) {
            Log.e(TAG, "Failed to read EXIF metadata", e6);
        }
    }
}
