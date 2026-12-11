package F2;

import java.util.Objects;

/* renamed from: F2.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0139o implements InterfaceC0128d, InterfaceC0126b, InterfaceC0127c {

    /* renamed from: b, reason: collision with root package name */
    public static C0139o f1594b;

    /* renamed from: c, reason: collision with root package name */
    public static final C0140p f1595c = new C0140p(0, false, false, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public Object f1596a;

    public /* synthetic */ C0139o(Object obj) {
        this.f1596a = obj;
    }

    public static synchronized C0139o b() {
        C0139o c0139o;
        synchronized (C0139o.class) {
            try {
                if (f1594b == null) {
                    f1594b = new C0139o();
                }
                c0139o = f1594b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0139o;
    }

    @Override // F2.InterfaceC0128d
    public void a(C2.b bVar) {
        boolean z2 = bVar.f807T == 0;
        AbstractC0129e abstractC0129e = (AbstractC0129e) this.f1596a;
        if (z2) {
            abstractC0129e.l(null, abstractC0129e.m());
            return;
        }
        InterfaceC0127c interfaceC0127c = abstractC0129e.f1547p;
        if (interfaceC0127c != null) {
            interfaceC0127c.e(bVar);
        }
    }

    @Override // F2.InterfaceC0126b
    public void d(int i5) {
        ((D2.h) this.f1596a).d(i5);
    }

    @Override // F2.InterfaceC0127c
    public void e(C2.b bVar) {
        ((D2.i) this.f1596a).e(bVar);
    }

    @Override // F2.InterfaceC0126b
    public void f() {
        ((D2.h) this.f1596a).f();
    }

    public C0139o(AbstractC0129e abstractC0129e) {
        Objects.requireNonNull(abstractC0129e);
        this.f1596a = abstractC0129e;
    }
}
