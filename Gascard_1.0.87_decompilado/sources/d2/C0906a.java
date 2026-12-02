package d2;

import r5.InterfaceC1637a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: d2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0906a implements InterfaceC1637a {

    /* renamed from: M, reason: collision with root package name */
    public static final Object f7129M = new Object();

    /* renamed from: H, reason: collision with root package name */
    public volatile InterfaceC0907b f7130H;

    /* renamed from: L, reason: collision with root package name */
    public volatile Object f7131L;

    /* JADX WARN: Type inference failed for: r0v1, types: [r5.a, java.lang.Object, d2.a] */
    public static InterfaceC1637a a(InterfaceC0907b interfaceC0907b) {
        if (interfaceC0907b instanceof C0906a) {
            return interfaceC0907b;
        }
        ?? obj = new Object();
        obj.f7131L = f7129M;
        obj.f7130H = interfaceC0907b;
        return obj;
    }

    @Override // r5.InterfaceC1637a
    public final Object get() {
        Object obj;
        Object obj2 = this.f7131L;
        Object obj3 = f7129M;
        if (obj2 == obj3) {
            synchronized (this) {
                try {
                    obj = this.f7131L;
                    if (obj == obj3) {
                        obj = this.f7130H.get();
                        Object obj4 = this.f7131L;
                        if (obj4 != obj3 && obj4 != obj) {
                            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                        }
                        this.f7131L = obj;
                        this.f7130H = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return obj;
        }
        return obj2;
    }
}
