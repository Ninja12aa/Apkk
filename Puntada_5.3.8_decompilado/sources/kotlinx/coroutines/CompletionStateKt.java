package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public abstract class CompletionStateKt {
    public static final Object toState(Object obj) {
        Throwable m421exceptionOrNullimpl = Result.m421exceptionOrNullimpl(obj);
        return m421exceptionOrNullimpl == null ? obj : new CompletedExceptionally(m421exceptionOrNullimpl, false, 2, null);
    }

    public static final Object toState(Object obj, CancellableContinuation cancellableContinuation) {
        Throwable m421exceptionOrNullimpl = Result.m421exceptionOrNullimpl(obj);
        return m421exceptionOrNullimpl == null ? obj : new CompletedExceptionally(m421exceptionOrNullimpl, false, 2, null);
    }

    public static final Object recoverResult(Object obj, Continuation continuation) {
        if (obj instanceof CompletedExceptionally) {
            Result.Companion companion = Result.Companion;
            return Result.m419constructorimpl(ResultKt.createFailure(((CompletedExceptionally) obj).cause));
        }
        return Result.m419constructorimpl(obj);
    }
}
