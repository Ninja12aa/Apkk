package x5;

import g5.l;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a0 {
    public static final void a(z zVar, int i6) {
        boolean z6;
        Continuation c7 = zVar.c();
        if (i6 == 4) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (!z6 && (c7 instanceof kotlinx.coroutines.internal.b) && b(i6) == b(zVar.f15520f)) {
            r rVar = ((kotlinx.coroutines.internal.b) c7).f13414g;
            CoroutineContext context = c7.getContext();
            if (rVar.t0(context)) {
                rVar.m0(context, zVar);
                return;
            } else {
                e(zVar);
                return;
            }
        }
        d(zVar, c7, z6);
    }

    public static final boolean b(int i6) {
        if (i6 == 1 || i6 == 2) {
            return true;
        }
        return false;
    }

    public static final boolean c(int i6) {
        if (i6 == 2) {
            return true;
        }
        return false;
    }

    public static final void d(z zVar, Continuation continuation, boolean z6) {
        Object e6;
        Object g6 = zVar.g();
        Throwable d6 = zVar.d(g6);
        if (d6 != null) {
            l.a aVar = g5.l.f11908b;
            e6 = g5.m.a(d6);
        } else {
            l.a aVar2 = g5.l.f11908b;
            e6 = zVar.e(g6);
        }
        Object a7 = g5.l.a(e6);
        if (z6) {
            kotlinx.coroutines.internal.b bVar = (kotlinx.coroutines.internal.b) continuation;
            Continuation continuation2 = bVar.f13415h;
            Object obj = bVar.f13417j;
            CoroutineContext context = continuation2.getContext();
            Object c7 = kotlinx.coroutines.internal.r.c(context, obj);
            if (c7 != kotlinx.coroutines.internal.r.f13442a) {
                q.b(continuation2, context, c7);
            }
            try {
                bVar.f13415h.resumeWith(a7);
                g5.r rVar = g5.r.f11914a;
                return;
            } finally {
                kotlinx.coroutines.internal.r.a(context, c7);
            }
        }
        continuation.resumeWith(a7);
    }

    private static final void e(z zVar) {
        c0 a7 = q0.f15507a.a();
        if (a7.B0()) {
            a7.x0(zVar);
            return;
        }
        a7.z0(true);
        try {
            d(zVar, zVar.c(), true);
            do {
            } while (a7.D0());
        } finally {
            try {
            } finally {
            }
        }
    }
}
