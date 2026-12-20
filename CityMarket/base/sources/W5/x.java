package W5;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Task f8948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f8949b;

    public x(y yVar, Task task) {
        this.f8948a = task;
        Objects.requireNonNull(yVar);
        this.f8949b = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y yVar = this.f8949b;
        synchronized (yVar.f8951b) {
            try {
                OnCompleteListener onCompleteListener = yVar.f8952c;
                if (onCompleteListener != null) {
                    onCompleteListener.onComplete(this.f8948a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
