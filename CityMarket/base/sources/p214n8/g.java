package p214n8;

import android.os.Looper;
import com.huawei.hmf.tasks.Task;
import java.util.concurrent.ExecutionException;
import p230o8.e;
import p230o8.f;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p230o8.g f33676a = new p230o8.g();

    public static <TResult> TResult a(Task<TResult> task) throws ExecutionException, InterruptedException {
        f33676a.getClass();
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("await must not be called on the UI thread");
        }
        if (task.d()) {
            if (task.e()) {
                return task.c();
            }
            throw new ExecutionException(task.b());
        }
        o8.g.a aVar = new o8.g.a();
        f fVar = (f) task;
        fVar.f(new e(f.f33673c.f33675b, aVar));
        fVar.g(aVar);
        aVar.f33967a.await();
        if (task.e()) {
            return task.c();
        }
        throw new ExecutionException(task.b());
    }
}
