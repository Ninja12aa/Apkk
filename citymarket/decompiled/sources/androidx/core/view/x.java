package androidx.core.view;

import android.view.MotionEvent;

/* loaded from: classes.dex */
public abstract class x {
    public static int a(MotionEvent motionEvent, int i10) {
        return motionEvent.findPointerIndex(i10);
    }

    public static int b(MotionEvent motionEvent) {
        return motionEvent.getActionIndex();
    }

    public static int c(MotionEvent motionEvent, int i10) {
        return motionEvent.getPointerId(i10);
    }

    public static float d(MotionEvent motionEvent, int i10) {
        return motionEvent.getX(i10);
    }

    public static boolean e(MotionEvent motionEvent, int i10) {
        return (motionEvent.getSource() & i10) == i10;
    }
}
