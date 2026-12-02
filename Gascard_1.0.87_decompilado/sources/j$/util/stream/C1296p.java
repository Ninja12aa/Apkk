package j$.util.stream;

import j$.util.Spliterator;

/* renamed from: j$.util.stream.p, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1296p extends AbstractC1348z2 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11243b = 0;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11244c;

    /* renamed from: d, reason: collision with root package name */
    public Object f11245d;

    public /* synthetic */ C1296p(D2 d22) {
        super(d22);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1296p(e4 e4Var, D2 d22) {
        super(d22);
        this.f11245d = e4Var;
        this.f11244c = true;
    }

    @Override // j$.util.stream.AbstractC1348z2, j$.util.stream.D2
    public final void f(long j) {
        switch (this.f11243b) {
            case 0:
                this.f11244c = false;
                this.f11245d = null;
                this.f11343a.f(-1L);
                return;
            case 1:
                this.f11343a.f(-1L);
                return;
            default:
                this.f11343a.f(-1L);
                return;
        }
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f11243b) {
            case 0:
                if (obj == null) {
                    if (this.f11244c) {
                        return;
                    }
                    this.f11244c = true;
                    D2 d22 = this.f11343a;
                    this.f11245d = null;
                    d22.accept((D2) null);
                    return;
                }
                Object obj2 = this.f11245d;
                if (obj2 == null || !obj.equals(obj2)) {
                    D2 d23 = this.f11343a;
                    this.f11245d = obj;
                    d23.accept((D2) obj);
                    return;
                }
                return;
            case 1:
                InterfaceC1309r3 interfaceC1309r3 = (InterfaceC1309r3) ((C1313s2) this.f11245d).f11265t.apply(obj);
                if (interfaceC1309r3 != null) {
                    try {
                        if (!this.f11244c) {
                            ((InterfaceC1309r3) interfaceC1309r3.sequential()).forEach(this.f11343a);
                        } else {
                            Spliterator spliterator = ((InterfaceC1309r3) interfaceC1309r3.sequential()).spliterator();
                            while (!this.f11343a.h() && spliterator.tryAdvance(this.f11343a)) {
                            }
                        }
                    } catch (Throwable th) {
                        try {
                            interfaceC1309r3.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                if (interfaceC1309r3 != null) {
                    interfaceC1309r3.close();
                    return;
                }
                return;
            default:
                if (this.f11244c) {
                    boolean test = ((e4) this.f11245d).f11158t.test(obj);
                    this.f11244c = test;
                    if (test) {
                        this.f11343a.accept((D2) obj);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // j$.util.stream.AbstractC1348z2, j$.util.stream.D2
    public boolean h() {
        switch (this.f11243b) {
            case 1:
                this.f11244c = true;
                return this.f11343a.h();
            case 2:
                return !this.f11244c || this.f11343a.h();
            default:
                return super.h();
        }
    }

    @Override // j$.util.stream.AbstractC1348z2, j$.util.stream.D2
    public void end() {
        switch (this.f11243b) {
            case 0:
                this.f11244c = false;
                this.f11245d = null;
                this.f11343a.end();
                return;
            default:
                super.end();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1296p(C1313s2 c1313s2, D2 d22) {
        super(d22);
        this.f11245d = c1313s2;
    }
}
