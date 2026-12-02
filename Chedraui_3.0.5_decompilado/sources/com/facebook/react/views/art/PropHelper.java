package com.facebook.react.views.art;

import com.facebook.react.bridge.ReadableArray;

/* loaded from: classes.dex */
class PropHelper {
    PropHelper() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static float[] toFloatArray(ReadableArray readableArray) {
        if (readableArray == null) {
            return null;
        }
        float[] fArr = new float[readableArray.size()];
        toFloatArray(readableArray, fArr);
        return fArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int toFloatArray(ReadableArray readableArray, float[] fArr) {
        int length = readableArray.size() > fArr.length ? fArr.length : readableArray.size();
        for (int i = 0; i < length; i++) {
            fArr[i] = (float) readableArray.getDouble(i);
        }
        return readableArray.size();
    }
}
