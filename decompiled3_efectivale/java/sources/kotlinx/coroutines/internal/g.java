package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f13425a = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "_cur");

    @NotNull
    private volatile /* synthetic */ Object _cur;

    public g(boolean z6) {
        this._cur = new h(8, z6);
    }

    public final boolean a(Object obj) {
        while (true) {
            h hVar = (h) this._cur;
            int a7 = hVar.a(obj);
            if (a7 == 0) {
                return true;
            }
            if (a7 != 1) {
                if (a7 == 2) {
                    return false;
                }
            } else {
                androidx.concurrent.futures.b.a(f13425a, this, hVar, hVar.i());
            }
        }
    }

    public final void b() {
        while (true) {
            h hVar = (h) this._cur;
            if (hVar.d()) {
                return;
            } else {
                androidx.concurrent.futures.b.a(f13425a, this, hVar, hVar.i());
            }
        }
    }

    public final int c() {
        return ((h) this._cur).f();
    }

    public final Object d() {
        while (true) {
            h hVar = (h) this._cur;
            Object j6 = hVar.j();
            if (j6 != h.f13429h) {
                return j6;
            }
            androidx.concurrent.futures.b.a(f13425a, this, hVar, hVar.i());
        }
    }
}
