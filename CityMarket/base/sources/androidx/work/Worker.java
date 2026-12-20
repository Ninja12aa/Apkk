package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes.dex */
public abstract class Worker extends k {
    androidx.work.impl.utils.futures.b<k.a> mFuture;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Worker worker = Worker.this;
            try {
                worker.mFuture.k(worker.doWork());
            } catch (Throwable th) {
                worker.mFuture.l(th);
            }
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.work.impl.utils.futures.b f16027a;

        public b(androidx.work.impl.utils.futures.b bVar) {
            this.f16027a = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            androidx.work.impl.utils.futures.b bVar = this.f16027a;
            try {
                bVar.k(Worker.this.getForegroundInfo());
            } catch (Throwable th) {
                bVar.l(th);
            }
        }
    }

    public Worker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @NonNull
    public abstract k.a doWork();

    @NonNull
    public e getForegroundInfo() {
        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for \n `getForegroundInfo()`");
    }

    @Override // androidx.work.k
    @NonNull
    public ListenableFuture<e> getForegroundInfoAsync() {
        androidx.work.impl.utils.futures.b bVarJ = androidx.work.impl.utils.futures.b.j();
        getBackgroundExecutor().execute(new b(bVarJ));
        return bVarJ;
    }

    @Override // androidx.work.k
    @NonNull
    public final ListenableFuture<k.a> startWork() {
        this.mFuture = androidx.work.impl.utils.futures.b.j();
        getBackgroundExecutor().execute(new a());
        return this.mFuture;
    }
}
