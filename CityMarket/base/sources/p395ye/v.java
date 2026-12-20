package p395ye;

import kotlin.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.functions.Function1;
import p316te.E;

/* JADX INFO: compiled from: OnUndeliveredElement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class v {
    public static final <E> void a(@NotNull Function1<? super E, Unit> function1, E e10, @NotNull CoroutineContext coroutineContext) {
        I iB = b(function1, e10, null);
        if (iB != null) {
            E.a(iB, coroutineContext);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final <E> I b(@NotNull Function1<? super E, Unit> function1, E e10, @Nullable I i10) {
        try {
            function1.invoke(e10);
        } catch (Throwable th) {
            if (i10 == null || i10.getCause() == th) {
                return new I("Exception in undelivered element handler for " + e10, th);
            }
            e.a(i10, th);
        }
        return i10;
    }
}
