package androidx.tracing;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes.dex */
public final class TraceKt {
    public static final <T> T trace(@NotNull String label, @NotNull Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(block, "block");
        Trace.beginSection(label);
        try {
            return block.invoke();
        } finally {
            InlineMarker.finallyStart(1);
            Trace.endSection();
            InlineMarker.finallyEnd(1);
        }
    }

    public static final <T> T trace(@NotNull Function0<String> lazyLabel, @NotNull Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(lazyLabel, "lazyLabel");
        Intrinsics.checkNotNullParameter(block, "block");
        boolean isEnabled = Trace.isEnabled();
        if (isEnabled) {
            Trace.beginSection(lazyLabel.invoke());
        }
        try {
            return block.invoke();
        } finally {
            InlineMarker.finallyStart(1);
            if (isEnabled) {
                Trace.endSection();
            }
            InlineMarker.finallyEnd(1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object traceAsync(@NotNull String str, int i, @NotNull Function1<? super Continuation<? super T>, ? extends Object> function1, @NotNull Continuation<? super T> continuation) {
        TraceKt$traceAsync$1 traceKt$traceAsync$1;
        int i2;
        try {
            if (continuation instanceof TraceKt$traceAsync$1) {
                traceKt$traceAsync$1 = (TraceKt$traceAsync$1) continuation;
                int i3 = traceKt$traceAsync$1.label;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    traceKt$traceAsync$1.label = i3 - Integer.MIN_VALUE;
                    Object obj = traceKt$traceAsync$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i2 = traceKt$traceAsync$1.label;
                    if (i2 != 0) {
                        ResultKt.throwOnFailure(obj);
                        Trace.beginAsyncSection(str, i);
                        traceKt$traceAsync$1.L$0 = str;
                        traceKt$traceAsync$1.I$0 = i;
                        traceKt$traceAsync$1.label = 1;
                        obj = function1.invoke(traceKt$traceAsync$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i = traceKt$traceAsync$1.I$0;
                        str = (String) traceKt$traceAsync$1.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    return obj;
                }
            }
            if (i2 != 0) {
            }
            return obj;
        } finally {
            InlineMarker.finallyStart(1);
            Trace.endAsyncSection(str, i);
            InlineMarker.finallyEnd(1);
        }
        traceKt$traceAsync$1 = new TraceKt$traceAsync$1(continuation);
        Object obj2 = traceKt$traceAsync$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i2 = traceKt$traceAsync$1.label;
    }

    public static final <T> T traceAsync(@NotNull Function0<String> lazyMethodName, @NotNull Function0<Integer> lazyCookie, @NotNull Function0<? extends T> block) {
        String str;
        int i;
        Intrinsics.checkNotNullParameter(lazyMethodName, "lazyMethodName");
        Intrinsics.checkNotNullParameter(lazyCookie, "lazyCookie");
        Intrinsics.checkNotNullParameter(block, "block");
        if (Trace.isEnabled()) {
            str = lazyMethodName.invoke();
            i = lazyCookie.invoke().intValue();
            Trace.beginAsyncSection(str, i);
        } else {
            str = null;
            i = 0;
        }
        try {
            return block.invoke();
        } finally {
            InlineMarker.finallyStart(1);
            if (str != null) {
                Trace.endAsyncSection(str, i);
            }
            InlineMarker.finallyEnd(1);
        }
    }
}
