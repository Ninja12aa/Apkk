package org.reactnative.frame;

import com.google.mlkit.vision.common.InputImage;
import org.reactnative.camera.utils.ImageDimensions;

/* loaded from: classes3.dex */
public class RNFrame {
    private ImageDimensions mDimensions;
    private InputImage mFrame;

    public RNFrame(InputImage frame, ImageDimensions dimensions) {
        this.mFrame = frame;
        this.mDimensions = dimensions;
    }

    public InputImage getFrame() {
        return this.mFrame;
    }

    public ImageDimensions getDimensions() {
        return this.mDimensions;
    }
}
