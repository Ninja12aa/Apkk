package v2;

import t2.InterfaceC1713i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k implements InterfaceC1840b {

    /* renamed from: b, reason: collision with root package name */
    public static k f13793b;

    /* renamed from: c, reason: collision with root package name */
    public static final l f13794c = new l(0, false, false, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public Object f13795a;

    public /* synthetic */ k(Object obj) {
        this.f13795a = obj;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, v2.k] */
    public static synchronized k b() {
        k kVar;
        synchronized (k.class) {
            try {
                if (f13793b == null) {
                    f13793b = new Object();
                }
                kVar = f13793b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return kVar;
    }

    @Override // v2.InterfaceC1840b
    public void a(s2.b bVar) {
        Z2.a aVar = (Z2.a) this.f13795a;
        if (bVar.b()) {
            aVar.d(null, aVar.f13780w);
            return;
        }
        k kVar = aVar.f13772o;
        if (kVar != null) {
            ((InterfaceC1713i) kVar.f13795a).k(bVar);
        }
    }
}
