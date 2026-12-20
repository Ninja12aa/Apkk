package ze;

import kotlin.Result;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import p045cd.b;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function2;
import p316te.S;
import p395ye.C3396i;

/* JADX INFO: compiled from: Cancellable.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static final <R, T> void a(@NotNull Function2<? super R, ? super b<? super T>, ? extends Object> function2, R r10, @NotNull b<? super T> bVar) {
        try {
            b bVarB = p061dd.a.b(p061dd.a.a(function2, r10, bVar));
            Result.a aVar = Result.f10350b;
            C3396i.a(bVarB, Unit.f31176a);
        } catch (Throwable th) {
            th = th;
            if (th instanceof S) {
                th = ((S) th).f36266a;
            }
            Result.a aVar2 = Result.f10350b;
            bVar.resumeWith(q.a(th));
            throw th;
        }
    }
}
