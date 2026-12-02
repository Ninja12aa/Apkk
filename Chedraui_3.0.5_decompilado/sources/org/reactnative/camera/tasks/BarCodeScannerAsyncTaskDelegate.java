package org.reactnative.camera.tasks;

import com.google.zxing.Result;

/* loaded from: classes3.dex */
public interface BarCodeScannerAsyncTaskDelegate {
    void onBarCodeRead(Result barCode, int width, int height, byte[] imageData);

    void onBarCodeScanningTaskCompleted();
}
