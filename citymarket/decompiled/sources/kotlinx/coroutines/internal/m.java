package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes3.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f30362a = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_cur");
    private volatile /* synthetic */ Object _cur;

    public m(boolean z10) {
        this._cur = new n(8, z10);
    }

    public final boolean a(Object obj) {
        while (true) {
            n nVar = (n) this._cur;
            int a10 = nVar.a(obj);
            if (a10 == 0) {
                return true;
            }
            if (a10 == 1) {
                androidx.work.impl.utils.futures.b.a(f30362a, this, nVar, nVar.i());
            } else if (a10 == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            n nVar = (n) this._cur;
            if (nVar.d()) {
                return;
            } else {
                androidx.work.impl.utils.futures.b.a(f30362a, this, nVar, nVar.i());
            }
        }
    }

    public final int c() {
        return ((n) this._cur).f();
    }

    public final Object d() {
        while (true) {
            n nVar = (n) this._cur;
            Object j10 = nVar.j();
            if (j10 != n.f30366h) {
                return j10;
            }
            androidx.work.impl.utils.futures.b.a(f30362a, this, nVar, nVar.i());
        }
    }
}
