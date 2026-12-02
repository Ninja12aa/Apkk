package j$.util.stream;

import java.util.concurrent.CountedCompleter;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class j0 extends b {

    /* renamed from: j, reason: collision with root package name */
    public final c0 f12672j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f12673k;

    public j0(c0 c0Var, boolean z6, a aVar, j$.util.i1 i1Var) {
        super(aVar, i1Var);
        this.f12673k = z6;
        this.f12672j = c0Var;
    }

    public j0(j0 j0Var, j$.util.i1 i1Var) {
        super(j0Var, i1Var);
        this.f12673k = j0Var.f12673k;
        this.f12672j = j0Var.f12672j;
    }

    @Override // j$.util.stream.d
    public final d c(j$.util.i1 i1Var) {
        return new j0(this, i1Var);
    }

    @Override // j$.util.stream.b
    public final Object h() {
        return this.f12672j.f12576b;
    }

    @Override // j$.util.stream.d
    public final Object a() {
        u3 u3Var = this.f12590a;
        g8 g8Var = (g8) this.f12672j.f12578d.get();
        u3Var.E0(this.f12591b, g8Var);
        Object obj = g8Var.get();
        if (this.f12673k) {
            if (obj != null) {
                d dVar = this;
                while (dVar != null) {
                    d dVar2 = (d) dVar.getCompleter();
                    if (dVar2 != null && dVar2.f12593d != dVar) {
                        g();
                        return obj;
                    }
                    dVar = dVar2;
                }
                AtomicReference atomicReference = this.f12552h;
                while (!atomicReference.compareAndSet(null, obj) && atomicReference.get() == null) {
                }
                return obj;
            }
        } else if (obj != null) {
            AtomicReference atomicReference2 = this.f12552h;
            while (!atomicReference2.compareAndSet(null, obj) && atomicReference2.get() == null) {
            }
        }
        return null;
    }

    @Override // j$.util.stream.d, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        if (this.f12673k) {
            j0 j0Var = (j0) this.f12593d;
            j0 j0Var2 = null;
            while (true) {
                if (j0Var != j0Var2) {
                    Object i6 = j0Var.i();
                    if (i6 == null || !this.f12672j.f12577c.test(i6)) {
                        j0Var2 = j0Var;
                        j0Var = (j0) this.f12594e;
                    } else {
                        d(i6);
                        d dVar = this;
                        while (true) {
                            if (dVar == null) {
                                AtomicReference atomicReference = this.f12552h;
                                while (!atomicReference.compareAndSet(null, i6) && atomicReference.get() == null) {
                                }
                            } else {
                                d dVar2 = (d) dVar.getCompleter();
                                if (dVar2 != null && dVar2.f12593d != dVar) {
                                    g();
                                    break;
                                }
                                dVar = dVar2;
                            }
                        }
                    }
                } else {
                    break;
                }
            }
        }
        super.onCompletion(countedCompleter);
    }
}
