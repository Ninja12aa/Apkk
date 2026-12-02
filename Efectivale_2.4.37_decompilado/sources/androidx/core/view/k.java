package androidx.core.view;

import android.view.MotionEvent;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class k {
    public static boolean a(MotionEvent motionEvent, int i6) {
        if ((motionEvent.getSource() & i6) == i6) {
            return true;
        }
        return false;
    }
}
