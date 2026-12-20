package p111h0;

import androidx.concurrent.futures.DirectExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p061dd.a;
import p077ed.i;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3289l;

/* JADX INFO: compiled from: ListenableFuture.kt */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    @Nullable
    public static final Object a(@NotNull ListenableFuture listenableFuture, @NotNull i frame) {
        try {
            if (listenableFuture.isDone()) {
                return a.m(listenableFuture);
            }
            C3289l c3289l = new C3289l(a.b(frame), 1);
            listenableFuture.c(new f(listenableFuture, c3289l), DirectExecutor.INSTANCE);
            c3289l.w(new c(listenableFuture));
            Object objR = c3289l.r();
            if (objR == CoroutineSingletons.COROUTINE_SUSPENDED) {
                Intrinsics.checkNotNullParameter(frame, "frame");
            }
            return objR;
        } catch (ExecutionException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                Intrinsics.k();
            }
            throw cause;
        }
    }
}
