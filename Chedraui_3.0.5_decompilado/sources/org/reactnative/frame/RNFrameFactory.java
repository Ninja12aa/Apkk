package org.reactnative.frame;

import android.graphics.Bitmap;
import com.google.mlkit.vision.common.InputImage;
import java.nio.ByteBuffer;
import org.reactnative.camera.utils.ImageDimensions;

/* loaded from: classes3.dex */
public class RNFrameFactory {
    public static RNFrame buildFrame(byte[] bitmapData, int width, int height, int rotation) {
        ByteBuffer wrap = ByteBuffer.wrap(bitmapData);
        return new RNFrame(InputImage.fromByteBuffer(wrap, width, height, rotation, 17), new ImageDimensions(width, height, rotation));
    }

    public static RNFrame buildFrame(Bitmap bitmap) {
        return new RNFrame(InputImage.fromBitmap(bitmap, 0), new ImageDimensions(bitmap.getWidth(), bitmap.getHeight()));
    }
}
