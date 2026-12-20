package kotlinx.coroutines.internal;

import ia.t1;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    private static final boolean f30375a = false;

    private static final r a(Throwable th, String str) {
        if (f30375a) {
            return new r(th, str);
        }
        if (th != null) {
            throw th;
        }
        d();
        throw new n9.d();
    }

    static /* synthetic */ r b(Throwable th, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            th = null;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        return a(th, str);
    }

    public static final boolean c(t1 t1Var) {
        return t1Var.v() instanceof r;
    }

    public static final Void d() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    public static final t1 e(o oVar, List list) {
        try {
            return oVar.b(list);
        } catch (Throwable th) {
            return a(th, oVar.a());
        }
    }
}
