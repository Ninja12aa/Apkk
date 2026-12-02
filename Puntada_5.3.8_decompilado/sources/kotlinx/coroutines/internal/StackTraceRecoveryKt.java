package kotlinx.coroutines.internal;

import _COROUTINE.ArtificialStackFrames;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;

/* loaded from: classes2.dex */
public abstract class StackTraceRecoveryKt {
    private static final StackTraceElement ARTIFICIAL_FRAME = new ArtificialStackFrames().coroutineBoundary();
    private static final String baseContinuationImplClassName;
    private static final String stackTraceRecoveryClassName;

    public static final Throwable recoverStackTrace(Throwable th) {
        return th;
    }

    static {
        Object m419constructorimpl;
        Object m419constructorimpl2;
        try {
            Result.Companion companion = Result.Companion;
            m419constructorimpl = Result.m419constructorimpl(BaseContinuationImpl.class.getCanonicalName());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m419constructorimpl = Result.m419constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m421exceptionOrNullimpl(m419constructorimpl) != null) {
            m419constructorimpl = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        baseContinuationImplClassName = (String) m419constructorimpl;
        try {
            m419constructorimpl2 = Result.m419constructorimpl(StackTraceRecoveryKt.class.getCanonicalName());
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            m419constructorimpl2 = Result.m419constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m421exceptionOrNullimpl(m419constructorimpl2) != null) {
            m419constructorimpl2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        stackTraceRecoveryClassName = (String) m419constructorimpl2;
    }
}
