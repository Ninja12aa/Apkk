package y3;

import java.util.LinkedHashSet;
import x3.InterfaceC1883b;

/* loaded from: classes.dex */
public final class b extends K3.e {

    /* renamed from: T, reason: collision with root package name */
    public final int f12659T;

    /* renamed from: U, reason: collision with root package name */
    public final LinkedHashSet f12660U;

    /* renamed from: V, reason: collision with root package name */
    public final E3.b f12661V;

    public b() {
        super(5);
        this.f12659T = 100;
        this.f12660U = new LinkedHashSet();
        this.f12661V = new E3.b(new B3.a(0.0d, 1.0d, 0.0d, 1.0d));
    }

    public final boolean D(InterfaceC1883b interfaceC1883b) {
        boolean add;
        a aVar = new a(interfaceC1883b);
        synchronized (this.f12661V) {
            try {
                add = this.f12660U.add(aVar);
                if (add) {
                    E3.b bVar = this.f12661V;
                    bVar.getClass();
                    D3.a a3 = aVar.a();
                    if (bVar.f1416a.a(a3.f1210a, a3.f1211b)) {
                        bVar.a(a3.f1210a, a3.f1211b, aVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return add;
    }
}
