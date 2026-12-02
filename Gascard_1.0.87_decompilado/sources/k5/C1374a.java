package k5;

import B.AbstractC0025m0;
import Q3.c;
import V4.AbstractActivityC0630d;
import android.app.Activity;
import android.os.Build;
import android.view.View;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: k5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1374a {

    /* renamed from: a, reason: collision with root package name */
    public Activity f11425a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11426b;

    /* renamed from: c, reason: collision with root package name */
    public final c f11427c;

    public C1374a(int i6, AbstractActivityC0630d abstractActivityC0630d, c cVar) {
        this.f11425a = abstractActivityC0630d;
        this.f11426b = i6;
        this.f11427c = cVar;
        cVar.f3867L = this;
    }

    public final int a() {
        if (Build.VERSION.SDK_INT >= 35) {
            Activity activity = this.f11425a;
            int i6 = this.f11426b;
            View findViewById = activity.findViewById(i6);
            if (findViewById != null) {
                return findViewById.getContentSensitivity();
            }
            throw new IllegalArgumentException(AbstractC0025m0.k("FlutterView with ID ", i6, "not found"));
        }
        return 2;
    }

    public final void b(int i6) {
        if (Build.VERSION.SDK_INT >= 35) {
            Activity activity = this.f11425a;
            int i7 = this.f11426b;
            View findViewById = activity.findViewById(i7);
            if (findViewById != null) {
                if (findViewById.getContentSensitivity() == i6) {
                    return;
                }
                findViewById.setContentSensitivity(i6);
                findViewById.invalidate();
                return;
            }
            throw new IllegalArgumentException(AbstractC0025m0.k("FlutterView with ID ", i7, "not found"));
        }
        throw new IllegalStateException("isSupported() should be called before attempting to set content sensitivity as it is not supported on this device.");
    }
}
