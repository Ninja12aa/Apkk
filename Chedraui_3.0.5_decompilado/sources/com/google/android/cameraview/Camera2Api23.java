package com.google.android.cameraview;

import android.content.Context;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Handler;
import com.google.android.cameraview.CameraViewImpl;

/* loaded from: classes.dex */
class Camera2Api23 extends Camera2 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public Camera2Api23(CameraViewImpl.Callback callback, PreviewImpl preview, Context context, Handler bgHandler) {
        super(callback, preview, context, bgHandler);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.cameraview.Camera2
    public void collectPictureSizes(SizeMap sizes, StreamConfigurationMap map) {
        if (map.getHighResolutionOutputSizes(256) != null) {
            for (android.util.Size size : map.getHighResolutionOutputSizes(256)) {
                sizes.add(new Size(size.getWidth(), size.getHeight()));
            }
        }
        if (sizes.isEmpty()) {
            super.collectPictureSizes(sizes, map);
        }
    }
}
