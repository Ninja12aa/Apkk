package ia;

import java.util.concurrent.CancellationException;
import r9.g;

/* loaded from: classes3.dex */
public interface k1 extends g.b {
    public static final b U2 = b.f29405a;

    public static final class a {
        public static /* synthetic */ void a(k1 k1Var, CancellationException cancellationException, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i10 & 1) != 0) {
                cancellationException = null;
            }
            k1Var.V(cancellationException);
        }

        public static Object b(k1 k1Var, Object obj, z9.p pVar) {
            return g.b.a.a(k1Var, obj, pVar);
        }

        public static g.b c(k1 k1Var, g.c cVar) {
            return g.b.a.b(k1Var, cVar);
        }

        public static /* synthetic */ u0 d(k1 k1Var, boolean z10, boolean z11, z9.l lVar, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
            }
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            if ((i10 & 2) != 0) {
                z11 = true;
            }
            return k1Var.p(z10, z11, lVar);
        }

        public static r9.g e(k1 k1Var, g.c cVar) {
            return g.b.a.c(k1Var, cVar);
        }

        public static r9.g f(k1 k1Var, r9.g gVar) {
            return g.b.a.d(k1Var, gVar);
        }
    }

    public static final class b implements g.c {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ b f29405a = new b();

        private b() {
        }
    }

    boolean O();

    void V(CancellationException cancellationException);

    boolean isActive();

    CancellationException k();

    q n(s sVar);

    u0 p(boolean z10, boolean z11, z9.l lVar);

    boolean start();
}
