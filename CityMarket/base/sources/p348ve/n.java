package p348ve;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Unit;
import p174kotlin.coroutines.EmptyCoroutineContext;
import p316te.C3279g;

/* JADX INFO: loaded from: classes3.dex */
public final class n {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <E> Object a(@NotNull z<? super E> zVar, E e10) {
        Object objG = zVar.g(e10);
        if (objG instanceof l.c) {
            return ((l) C3279g.g(EmptyCoroutineContext.f31215a, new o(zVar, e10, null))).f36766a;
        }
        l.b bVar = l.f36764b;
        Unit unit = Unit.f31176a;
        bVar.getClass();
        return unit;
    }
}
