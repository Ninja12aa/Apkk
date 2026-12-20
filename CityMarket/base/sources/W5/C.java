package W5;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f8898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8899b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC1242g f8900c;

    public C(@NonNull Executor executor, @NonNull InterfaceC1242g interfaceC1242g) {
        this.f8898a = executor;
        this.f8900c = interfaceC1242g;
    }

    @Override // W5.F
    public final void a(@NonNull Task task) {
        if (task.isSuccessful()) {
            synchronized (this.f8899b) {
                try {
                    if (this.f8900c == null) {
                        return;
                    }
                    this.f8898a.execute(new B(this, task));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
