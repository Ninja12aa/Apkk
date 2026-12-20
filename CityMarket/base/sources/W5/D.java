package W5;

import com.google.android.gms.tasks.Task;
import java.util.Objects;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class D implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Task f8901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E f8902b;

    public D(E e10, Task task) {
        this.f8901a = task;
        Objects.requireNonNull(e10);
        this.f8902b = e10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        E e10 = this.f8902b;
        try {
            Task taskThen = e10.f8904b.then(this.f8901a.getResult());
            if (taskThen == null) {
                e10.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            I i10 = C1247l.f8922b;
            taskThen.f(i10, e10);
            taskThen.d(i10, e10);
            taskThen.a(i10, e10);
        } catch (C1244i e11) {
            if (e11.getCause() instanceof Exception) {
                e10.onFailure((Exception) e11.getCause());
            } else {
                e10.onFailure(e11);
            }
        } catch (CancellationException unused) {
            e10.b();
        } catch (Exception e12) {
            e10.onFailure(e12);
        }
    }
}
