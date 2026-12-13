package Z4;

import J5.C0134l;
import S0.f0;

/* loaded from: classes.dex */
public final class n implements B5.b {

    /* renamed from: c, reason: collision with root package name */
    public static final f0 f8160c = new f0(8);

    /* renamed from: d, reason: collision with root package name */
    public static final C0134l f8161d = new C0134l(2);

    /* renamed from: a, reason: collision with root package name */
    public B5.a f8162a;

    /* renamed from: b, reason: collision with root package name */
    public volatile B5.b f8163b;

    public n(f0 f0Var, B5.b bVar) {
        this.f8162a = f0Var;
        this.f8163b = bVar;
    }

    public final void a(B5.a aVar) {
        B5.b bVar;
        B5.b bVar2;
        B5.b bVar3 = this.f8163b;
        C0134l c0134l = f8161d;
        if (bVar3 != c0134l) {
            aVar.a(bVar3);
            return;
        }
        synchronized (this) {
            bVar = this.f8163b;
            if (bVar != c0134l) {
                bVar2 = bVar;
            } else {
                this.f8162a = new D0.b(8, this.f8162a, aVar);
                bVar2 = null;
            }
        }
        if (bVar2 != null) {
            aVar.a(bVar);
        }
    }

    @Override // B5.b
    public final Object get() {
        return this.f8163b.get();
    }
}
