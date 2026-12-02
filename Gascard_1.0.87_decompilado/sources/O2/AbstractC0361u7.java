package O2;

import android.os.Build;
import android.widget.EdgeEffect;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.u7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0361u7 {
    public static float a(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return q0.c.b(edgeEffect);
        }
        return 0.0f;
    }

    public static float b(EdgeEffect edgeEffect, float f2, float f6) {
        if (Build.VERSION.SDK_INT >= 31) {
            return q0.c.c(edgeEffect, f2, f6);
        }
        q0.b.a(edgeEffect, f2, f6);
        return f2;
    }
}
