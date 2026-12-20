package X1;

import W1.o;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: WorkManagerTaskExecutor.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements X1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f9327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f9328b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f9329c = new a();

    /* JADX INFO: compiled from: WorkManagerTaskExecutor.java */
    public class a implements Executor {
        public a() {
        }

        @Override // java.util.concurrent.Executor
        public final void execute(@NonNull Runnable runnable) {
            b.this.f9328b.post(runnable);
        }
    }

    public b(@NonNull Executor executor) {
        this.f9327a = new o(executor);
    }
}
