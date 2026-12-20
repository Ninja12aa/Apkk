package W5;

import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class J implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L5.a f8910a = new L5.a(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(@NonNull Runnable runnable) {
        this.f8910a.post(runnable);
    }
}
