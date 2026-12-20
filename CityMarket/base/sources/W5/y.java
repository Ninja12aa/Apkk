package W5;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class y implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f8950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8951b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final OnCompleteListener f8952c;

    public y(@NonNull Executor executor, @NonNull OnCompleteListener onCompleteListener) {
        this.f8950a = executor;
        this.f8952c = onCompleteListener;
    }

    @Override // W5.F
    public final void a(@NonNull Task task) {
        synchronized (this.f8951b) {
            try {
                if (this.f8952c == null) {
                    return;
                }
                this.f8950a.execute(new x(this, task));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
