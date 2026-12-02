package r1;

import android.app.Activity;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private final Object f14491a;

    public c(Activity activity) {
        t1.e.n(activity, "Activity must not be null");
        this.f14491a = activity;
    }

    public final Activity a() {
        return (Activity) this.f14491a;
    }

    public final androidx.fragment.app.q b() {
        return (androidx.fragment.app.q) this.f14491a;
    }

    public final boolean c() {
        return this.f14491a instanceof Activity;
    }

    public final boolean d() {
        return this.f14491a instanceof androidx.fragment.app.q;
    }
}
