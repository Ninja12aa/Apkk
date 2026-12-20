package Pc;

import A.G;
import Fc.i;
import Fc.q;
import Fc.u;
import Ic.n;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ScalarXMapZHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g {
    private g() {
        throw new IllegalStateException("No instances!");
    }

    public static <T> boolean a(Object obj, n<? super T, ? extends Fc.c> nVar, Fc.b bVar) {
        Fc.c cVar;
        if (!(obj instanceof Callable)) {
            return false;
        }
        try {
            G.a aVar = (Object) ((Callable) obj).call();
            if (aVar != null) {
                Fc.c cVarApply = nVar.apply(aVar);
                io.reactivex.internal.functions.a.b(cVarApply, "The mapper returned a null CompletableSource");
                cVar = cVarApply;
            } else {
                cVar = null;
            }
            if (cVar == null) {
                EmptyDisposable.complete(bVar);
            } else {
                cVar.a(bVar);
            }
            return true;
        } catch (Throwable th) {
            Hc.b.a(th);
            EmptyDisposable.error(th, bVar);
            return true;
        }
    }

    public static <T, R> boolean b(Object obj, n<? super T, ? extends i<? extends R>> nVar, q<? super R> qVar) {
        i<? extends R> iVar;
        if (!(obj instanceof Callable)) {
            return false;
        }
        try {
            G.a aVar = (Object) ((Callable) obj).call();
            if (aVar != null) {
                i<? extends R> iVarApply = nVar.apply(aVar);
                io.reactivex.internal.functions.a.b(iVarApply, "The mapper returned a null MaybeSource");
                iVar = iVarApply;
            } else {
                iVar = null;
            }
            if (iVar == null) {
                EmptyDisposable.complete(qVar);
            } else {
                iVar.a(new Oc.b(qVar));
            }
            return true;
        } catch (Throwable th) {
            Hc.b.a(th);
            EmptyDisposable.error(th, qVar);
            return true;
        }
    }

    public static <T, R> boolean c(Object obj, n<? super T, ? extends u<? extends R>> nVar, q<? super R> qVar) {
        u<? extends R> uVar;
        if (!(obj instanceof Callable)) {
            return false;
        }
        try {
            G.a aVar = (Object) ((Callable) obj).call();
            if (aVar != null) {
                u<? extends R> uVarApply = nVar.apply(aVar);
                io.reactivex.internal.functions.a.b(uVarApply, "The mapper returned a null SingleSource");
                uVar = uVarApply;
            } else {
                uVar = null;
            }
            if (uVar == null) {
                EmptyDisposable.complete(qVar);
            } else {
                uVar.a(new io.reactivex.internal.operators.single.c.a(qVar));
            }
            return true;
        } catch (Throwable th) {
            Hc.b.a(th);
            EmptyDisposable.error(th, qVar);
            return true;
        }
    }
}
