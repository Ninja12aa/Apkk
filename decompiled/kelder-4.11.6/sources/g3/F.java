package g3;

/* loaded from: classes.dex */
public final class F {

    /* renamed from: f, reason: collision with root package name */
    public static final Object f9053f = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final String f9054a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1412w f9055b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f9056c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f9057d = new Object();

    /* renamed from: e, reason: collision with root package name */
    public volatile Object f9058e = null;

    public /* synthetic */ F(String str, Object obj, InterfaceC1412w interfaceC1412w) {
        this.f9054a = str;
        this.f9056c = obj;
        this.f9055b = interfaceC1412w;
    }

    public final Object a(Object obj) {
        synchronized (this.f9057d) {
        }
        if (obj != null) {
            return obj;
        }
        if (D0.f9044n == null) {
            return this.f9056c;
        }
        synchronized (f9053f) {
            try {
                if (I3.a.k()) {
                    return this.f9058e == null ? this.f9056c : this.f9058e;
                }
                try {
                    for (F f6 : G.f9110a) {
                        if (I3.a.k()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object obj2 = null;
                        try {
                            InterfaceC1412w interfaceC1412w = f6.f9055b;
                            if (interfaceC1412w != null) {
                                obj2 = interfaceC1412w.zza();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (f9053f) {
                            f6.f9058e = obj2;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                InterfaceC1412w interfaceC1412w2 = this.f9055b;
                if (interfaceC1412w2 != null) {
                    try {
                        return interfaceC1412w2.zza();
                    } catch (IllegalStateException | SecurityException unused3) {
                    }
                }
                return this.f9056c;
            } finally {
            }
        }
    }
}
