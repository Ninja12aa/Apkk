package z;

/* loaded from: classes.dex */
public final class f extends u2.i {
    @Override // u2.i
    public final void A(g gVar, g gVar2) {
        gVar.f17892b = gVar2;
    }

    @Override // u2.i
    public final void B(g gVar, Thread thread) {
        gVar.f17891a = thread;
    }

    @Override // u2.i
    public final boolean f(h hVar, d dVar, d dVar2) {
        synchronized (hVar) {
            try {
                if (hVar.f17898b != dVar) {
                    return false;
                }
                hVar.f17898b = dVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // u2.i
    public final boolean g(h hVar, Object obj, Object obj2) {
        synchronized (hVar) {
            try {
                if (hVar.f17897a != obj) {
                    return false;
                }
                hVar.f17897a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // u2.i
    public final boolean h(h hVar, g gVar, g gVar2) {
        synchronized (hVar) {
            try {
                if (hVar.f17899c != gVar) {
                    return false;
                }
                hVar.f17899c = gVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
