package x5;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class t {
    public static final void a(CoroutineContext coroutineContext, Throwable th) {
        try {
            CoroutineExceptionHandler coroutineExceptionHandler = (CoroutineExceptionHandler) coroutineContext.m(CoroutineExceptionHandler.f13406c);
            if (coroutineExceptionHandler != null) {
                coroutineExceptionHandler.d0(coroutineContext, th);
            } else {
                s.a(coroutineContext, th);
            }
        } catch (Throwable th2) {
            s.a(coroutineContext, b(th, th2));
        }
    }

    public static final Throwable b(Throwable th, Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        g5.b.a(runtimeException, th);
        return runtimeException;
    }
}
