package W5;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class A implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f8893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8894b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC1241f f8895c;

    public A(@NonNull Executor executor, @NonNull InterfaceC1241f interfaceC1241f) {
        this.f8893a = executor;
        this.f8895c = interfaceC1241f;
    }

    @Override // W5.F
    public final void a(@NonNull Task task) {
        if (task.isSuccessful() || task.j()) {
            return;
        }
        synchronized (this.f8894b) {
            try {
                if (this.f8895c == null) {
                    return;
                }
                this.f8893a.execute(new z(this, task));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
