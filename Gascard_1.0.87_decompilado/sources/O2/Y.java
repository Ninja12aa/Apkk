package O2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Y extends AbstractC0300o5 {
    @Override // O2.AbstractC0300o5
    public final V a(AbstractC0185d0 abstractC0185d0) {
        V v6;
        V v7 = V.f2661d;
        synchronized (abstractC0185d0) {
            try {
                v6 = abstractC0185d0.f2785L;
                if (v6 != v7) {
                    abstractC0185d0.f2785L = v7;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return v6;
    }

    @Override // O2.AbstractC0300o5
    public final C0175c0 b(AbstractC0185d0 abstractC0185d0) {
        C0175c0 c0175c0;
        C0175c0 c0175c02 = C0175c0.f2768c;
        synchronized (abstractC0185d0) {
            try {
                c0175c0 = abstractC0185d0.f2786M;
                if (c0175c0 != c0175c02) {
                    abstractC0185d0.f2786M = c0175c02;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0175c0;
    }

    @Override // O2.AbstractC0300o5
    public final void c(C0175c0 c0175c0, C0175c0 c0175c02) {
        c0175c0.f2770b = c0175c02;
    }

    @Override // O2.AbstractC0300o5
    public final void d(C0175c0 c0175c0, Thread thread) {
        c0175c0.f2769a = thread;
    }

    @Override // O2.AbstractC0300o5
    public final boolean e(AbstractC0185d0 abstractC0185d0, V v6, V v7) {
        synchronized (abstractC0185d0) {
            try {
                if (abstractC0185d0.f2785L == v6) {
                    abstractC0185d0.f2785L = v7;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // O2.AbstractC0300o5
    public final boolean f(AbstractC0185d0 abstractC0185d0, Object obj, Object obj2) {
        synchronized (abstractC0185d0) {
            try {
                if (abstractC0185d0.f2784H == obj) {
                    abstractC0185d0.f2784H = obj2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // O2.AbstractC0300o5
    public final boolean g(AbstractC0185d0 abstractC0185d0, C0175c0 c0175c0, C0175c0 c0175c02) {
        synchronized (abstractC0185d0) {
            try {
                if (abstractC0185d0.f2786M == c0175c0) {
                    abstractC0185d0.f2786M = c0175c02;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
