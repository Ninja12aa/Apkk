package De;

import Y7.C1297t;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3289l;

/* JADX INFO: compiled from: Tasks.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    @Nullable
    public static final Object a(@NotNull Task task, @NotNull C1297t frame) {
        if (!task.k()) {
            C3289l c3289l = new C3289l(p061dd.a.b(frame), 1);
            c3289l.t();
            task.b(a.f1316a, new b(c3289l));
            Object objR = c3289l.r();
            if (objR != CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objR;
            }
            Intrinsics.checkNotNullParameter(frame, "frame");
            return objR;
        }
        Exception exception = task.getException();
        if (exception != null) {
            throw exception;
        }
        if (!task.j()) {
            return task.getResult();
        }
        throw new CancellationException("Task " + task + " was cancelled normally.");
    }
}
