package e4;

import com.google.firebase.installations.time.Clock;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a implements Clock {

    /* renamed from: a, reason: collision with root package name */
    private static a f11728a;

    private a() {
    }

    public static a b() {
        if (f11728a == null) {
            f11728a = new a();
        }
        return f11728a;
    }

    @Override // com.google.firebase.installations.time.Clock
    public long a() {
        return System.currentTimeMillis();
    }
}
