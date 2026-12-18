package androidx.core.view;

import android.view.MotionEvent;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class k {
    public static boolean a(MotionEvent motionEvent, int i6) {
        if ((motionEvent.getSource() & i6) == i6) {
            return true;
        }
        return false;
    }
}
