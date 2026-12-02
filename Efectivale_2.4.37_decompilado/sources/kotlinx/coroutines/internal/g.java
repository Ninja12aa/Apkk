package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f13428a = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "_cur");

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
                androidx.concurrent.futures.b.a(f13428a, this, hVar, hVar.i());
            }
        }
    }

    public final void b() {
        while (true) {
            h hVar = (h) this._cur;
            if (hVar.d()) {
                return;
            } else {
                androidx.concurrent.futures.b.a(f13428a, this, hVar, hVar.i());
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
            if (j6 != h.f13432h) {
                return j6;
            }
            androidx.concurrent.futures.b.a(f13428a, this, hVar, hVar.i());
        }
    }
}
