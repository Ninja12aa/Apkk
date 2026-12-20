package W5;

import com.google.android.gms.tasks.Task;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Task f8939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f8940b;

    public t(u uVar, Task task) {
        this.f8939a = task;
        Objects.requireNonNull(uVar);
        this.f8940b = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u uVar = this.f8940b;
        try {
            Task task = (Task) uVar.f8942b.then(this.f8939a);
            if (task == null) {
                uVar.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            I i10 = C1247l.f8922b;
            task.f(i10, uVar);
            task.d(i10, uVar);
            task.a(i10, uVar);
        } catch (C1244i e10) {
            if (!(e10.getCause() instanceof Exception)) {
                uVar.f8943c.p(e10);
            } else {
                uVar.f8943c.p((Exception) e10.getCause());
            }
        } catch (Exception e11) {
            uVar.f8943c.p(e11);
        }
    }
}
