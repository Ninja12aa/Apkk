package W5;

import com.google.android.gms.tasks.Task;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Task f8934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f8935b;

    public r(s sVar, Task task) {
        this.f8934a = task;
        Objects.requireNonNull(sVar);
        this.f8935b = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Task task = this.f8934a;
        boolean zJ = task.j();
        s sVar = this.f8935b;
        if (zJ) {
            sVar.f8938c.q();
            return;
        }
        try {
            sVar.f8938c.n(sVar.f8937b.then(task));
        } catch (C1244i e10) {
            if (!(e10.getCause() instanceof Exception)) {
                sVar.f8938c.p(e10);
            } else {
                sVar.f8938c.p((Exception) e10.getCause());
            }
        } catch (Exception e11) {
            sVar.f8938c.p(e11);
        }
    }
}
