package W5;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class w implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f8945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8946b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC1240e f8947c;

    public w(@NonNull Executor executor, @NonNull InterfaceC1240e interfaceC1240e) {
        this.f8945a = executor;
        this.f8947c = interfaceC1240e;
    }

    @Override // W5.F
    public final void a(@NonNull Task task) {
        if (task.j()) {
            synchronized (this.f8946b) {
                try {
                    if (this.f8947c == null) {
                        return;
                    }
                    this.f8945a.execute(new v(this));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
