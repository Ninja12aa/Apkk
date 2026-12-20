package W5;

import com.google.android.gms.tasks.Task;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class B implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Task f8896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C f8897b;

    public B(C c10, Task task) {
        this.f8896a = task;
        Objects.requireNonNull(c10);
        this.f8897b = c10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C c10 = this.f8897b;
        synchronized (c10.f8899b) {
            try {
                InterfaceC1242g interfaceC1242g = c10.f8900c;
                if (interfaceC1242g != null) {
                    interfaceC1242g.onSuccess(this.f8896a.getResult());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
