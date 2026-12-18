package r1;

import android.app.Activity;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private final Object f14488a;

    public c(Activity activity) {
        t1.e.n(activity, "Activity must not be null");
        this.f14488a = activity;
    }

    public final Activity a() {
        return (Activity) this.f14488a;
    }

    public final androidx.fragment.app.q b() {
        return (androidx.fragment.app.q) this.f14488a;
    }

    public final boolean c() {
        return this.f14488a instanceof Activity;
    }

    public final boolean d() {
        return this.f14488a instanceof androidx.fragment.app.q;
    }
}
