package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;

/* compiled from: CompletionState.kt */
/* loaded from: classes2.dex */
public abstract class CompletionStateKt {
    public static final Object toState(Object obj) {
        Throwable m354exceptionOrNullimpl = Result.m354exceptionOrNullimpl(obj);
        return m354exceptionOrNullimpl == null ? obj : new CompletedExceptionally(m354exceptionOrNullimpl, false, 2, null);
    }

    public static final Object toState(Object obj, CancellableContinuation cancellableContinuation) {
        Throwable m354exceptionOrNullimpl = Result.m354exceptionOrNullimpl(obj);
        if (m354exceptionOrNullimpl == null) {
            return obj;
        }
        if (DebugKt.getRECOVER_STACK_TRACES() && (cancellableContinuation instanceof CoroutineStackFrame)) {
            m354exceptionOrNullimpl = StackTraceRecoveryKt.access$recoverFromStackFrame(m354exceptionOrNullimpl, (CoroutineStackFrame) cancellableContinuation);
        }
        return new CompletedExceptionally(m354exceptionOrNullimpl, false, 2, null);
    }

    public static final Object recoverResult(Object obj, Continuation continuation) {
        if (obj instanceof CompletedExceptionally) {
            Result.Companion companion = Result.Companion;
            Throwable th = ((CompletedExceptionally) obj).cause;
            if (DebugKt.getRECOVER_STACK_TRACES() && (continuation instanceof CoroutineStackFrame)) {
                th = StackTraceRecoveryKt.access$recoverFromStackFrame(th, (CoroutineStackFrame) continuation);
            }
            return Result.m353constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m353constructorimpl(obj);
    }
}
