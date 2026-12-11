package k3;

import F2.C;
import U2.C0182b;

/* renamed from: k3.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1498k {

    /* renamed from: a, reason: collision with root package name */
    public final C1504q f10495a = new C1504q();

    public C1498k() {
    }

    public final void a(Exception exc) {
        this.f10495a.q(exc);
    }

    public final void b(Object obj) {
        this.f10495a.o(obj);
    }

    public final boolean c(Exception exc) {
        C1504q c1504q = this.f10495a;
        c1504q.getClass();
        C.i(exc, "Exception must not be null");
        synchronized (c1504q.f10514a) {
            try {
                if (c1504q.f10516c) {
                    return false;
                }
                c1504q.f10516c = true;
                c1504q.f10519f = exc;
                c1504q.f10515b.l(c1504q);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(Object obj) {
        this.f10495a.p(obj);
    }

    public C1498k(i1.n nVar) {
        nVar.k(new C0182b(this));
    }
}
