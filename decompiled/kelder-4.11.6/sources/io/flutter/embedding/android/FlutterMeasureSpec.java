package io.flutter.embedding.android;

import android.view.View;

/* loaded from: classes.dex */
class FlutterMeasureSpec {

    public interface MeasureCallback {
        void onMeasure(int i5, int i6);
    }

    public static void onMeasure(int i5, int i6, MeasureCallback measureCallback) {
        int mode = View.MeasureSpec.getMode(i5);
        measureCallback.onMeasure(Math.max(View.MeasureSpec.getSize(i5), mode == 0 ? 1 : 0), Math.max(View.MeasureSpec.getSize(i6), View.MeasureSpec.getMode(i6) == 0 ? 1 : 0));
    }
}
