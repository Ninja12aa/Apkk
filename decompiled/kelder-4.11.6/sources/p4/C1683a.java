package p4;

import com.google.firebase.perf.FirebasePerformance_Factory;

/* renamed from: p4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1683a implements InterfaceC1684b {

    /* renamed from: U, reason: collision with root package name */
    public static final Object f11520U = new Object();

    /* renamed from: S, reason: collision with root package name */
    public volatile FirebasePerformance_Factory f11521S;

    /* renamed from: T, reason: collision with root package name */
    public volatile Object f11522T;

    @Override // E4.a
    public final Object get() {
        Object obj;
        Object obj2 = this.f11522T;
        Object obj3 = f11520U;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.f11522T;
            if (obj == obj3) {
                obj = this.f11521S.get();
                Object obj4 = this.f11522T;
                if (obj4 != obj3 && obj4 != obj) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                }
                this.f11522T = obj;
                this.f11521S = null;
            }
        }
        return obj;
    }
}
