package a0;

import O2.Z5;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f extends Z5 {
    @Override // O2.Z5
    public final boolean a(h hVar, d dVar, d dVar2) {
        synchronized (hVar) {
            try {
                if (hVar.f5382L == dVar) {
                    hVar.f5382L = dVar2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // O2.Z5
    public final boolean b(h hVar, Object obj, Object obj2) {
        synchronized (hVar) {
            try {
                if (hVar.f5381H == obj) {
                    hVar.f5381H = obj2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // O2.Z5
    public final boolean c(h hVar, g gVar, g gVar2) {
        synchronized (hVar) {
            try {
                if (hVar.f5383M == gVar) {
                    hVar.f5383M = gVar2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // O2.Z5
    public final void d(g gVar, g gVar2) {
        gVar.f5376b = gVar2;
    }

    @Override // O2.Z5
    public final void e(g gVar, Thread thread) {
        gVar.f5375a = thread;
    }
}
