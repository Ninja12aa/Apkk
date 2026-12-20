package p316te;

import kotlin.e;
import org.jetbrains.annotations.NotNull;
import p174kotlin.coroutines.CoroutineContext;
import p395ye.C3393f;

/* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class E {
    public static final void a(@NotNull Throwable th, @NotNull CoroutineContext coroutineContext) {
        if (th instanceof S) {
            th = ((S) th).f36266a;
        }
        try {
            D d10 = (D) coroutineContext.j(D.f36247h3);
            if (d10 != null) {
                d10.M0(th, coroutineContext);
            } else {
                C3393f.a(th, coroutineContext);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                e.a(runtimeException, th);
                th = runtimeException;
            }
            C3393f.a(th, coroutineContext);
        }
    }
}
