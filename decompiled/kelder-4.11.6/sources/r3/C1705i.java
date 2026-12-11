package r3;

import Y2.AbstractC0474m0;

/* renamed from: r3.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1705i extends AbstractC0474m0 {
    @Override // Y2.AbstractC0474m0
    public final boolean a(r rVar, C1703g c1703g, C1703g c1703g2) {
        synchronized (rVar) {
            try {
                if (rVar.f11688T != c1703g) {
                    return false;
                }
                rVar.f11688T = c1703g2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // Y2.AbstractC0474m0
    public final boolean b(r rVar, Object obj, Object obj2) {
        synchronized (rVar) {
            try {
                if (rVar.f11687S != obj) {
                    return false;
                }
                rVar.f11687S = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // Y2.AbstractC0474m0
    public final boolean c(r rVar, C1713q c1713q, C1713q c1713q2) {
        synchronized (rVar) {
            try {
                if (rVar.f11689U != c1713q) {
                    return false;
                }
                rVar.f11689U = c1713q2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // Y2.AbstractC0474m0
    public final C1703g d(r rVar) {
        C1703g c1703g;
        C1703g c1703g2 = C1703g.f11668d;
        synchronized (rVar) {
            c1703g = rVar.f11688T;
            if (c1703g != c1703g2) {
                rVar.f11688T = c1703g2;
            }
        }
        return c1703g;
    }

    @Override // Y2.AbstractC0474m0
    public final C1713q e(r rVar) {
        C1713q c1713q;
        C1713q c1713q2 = C1713q.f11680c;
        synchronized (rVar) {
            c1713q = rVar.f11689U;
            if (c1713q != c1713q2) {
                rVar.f11689U = c1713q2;
            }
        }
        return c1713q;
    }

    @Override // Y2.AbstractC0474m0
    public final void f(C1713q c1713q, C1713q c1713q2) {
        c1713q.f11682b = c1713q2;
    }

    @Override // Y2.AbstractC0474m0
    public final void g(C1713q c1713q, Thread thread) {
        c1713q.f11681a = thread;
    }
}
