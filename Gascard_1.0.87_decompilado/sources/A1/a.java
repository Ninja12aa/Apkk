package A1;

import J5.d;
import J5.e;
import O5.h;
import android.content.Context;
import android.os.Bundle;
import io.flutter.plugins.googlemaps.r;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f27b;

    /* renamed from: a, reason: collision with root package name */
    public final r f28a;

    static {
        boolean z3;
        d dVar = e.f1592H;
        if (e.f1593L.e().nextDouble() <= 1.0E-4d) {
            z3 = true;
        } else {
            z3 = false;
        }
        f27b = z3;
    }

    public a(Context context) {
        this.f28a = new r(context, 16);
    }

    public final void a(String str, Bundle bundle) {
        if (f27b && h.h(str, "gps", false)) {
            this.f28a.J(str, bundle);
        }
    }
}
