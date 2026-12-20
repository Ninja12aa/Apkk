package W5;

import com.google.android.gms.tasks.Task;
import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Task f8953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A f8954b;

    public z(A a10, Task task) {
        this.f8953a = task;
        Objects.requireNonNull(a10);
        this.f8954b = a10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        A a10 = this.f8954b;
        synchronized (a10.f8894b) {
            try {
                InterfaceC1241f interfaceC1241f = a10.f8895c;
                if (interfaceC1241f != null) {
                    Exception exception = this.f8953a.getException();
                    C3247p.h(exception);
                    interfaceC1241f.onFailure(exception);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
