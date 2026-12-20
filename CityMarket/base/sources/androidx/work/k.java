package androidx.work;

import W1.v;
import W1.w;
import W1.x;
import W1.y;
import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ListenableWorker.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    @NonNull
    private Context mAppContext;
    private volatile boolean mStopped;
    private boolean mUsed;

    @NonNull
    private WorkerParameters mWorkerParams;

    /* JADX INFO: compiled from: ListenableWorker.java */
    public static abstract class a {

        /* JADX INFO: renamed from: androidx.work.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ListenableWorker.java */
        public static final class C0206a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final d f16162a;

            public C0206a() {
                this(d.f16080c);
            }

            public C0206a(@NonNull d dVar) {
                this.f16162a = dVar;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C0206a.class != obj.getClass()) {
                    return false;
                }
                return this.f16162a.equals(((C0206a) obj).f16162a);
            }

            public final int hashCode() {
                return this.f16162a.hashCode() + (C0206a.class.getName().hashCode() * 31);
            }

            @NonNull
            public final String toString() {
                return "Failure {mOutputData=" + this.f16162a + '}';
            }
        }

        /* JADX INFO: compiled from: ListenableWorker.java */
        public static final class b extends a {
            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return obj != null && b.class == obj.getClass();
            }

            public final int hashCode() {
                return b.class.getName().hashCode();
            }

            @NonNull
            public final String toString() {
                return "Retry";
            }
        }

        /* JADX INFO: compiled from: ListenableWorker.java */
        public static final class c extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final d f16163a;

            public c() {
                this(d.f16080c);
            }

            public c(@NonNull d dVar) {
                this.f16163a = dVar;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || c.class != obj.getClass()) {
                    return false;
                }
                return this.f16163a.equals(((c) obj).f16163a);
            }

            public final int hashCode() {
                return this.f16163a.hashCode() + (c.class.getName().hashCode() * 31);
            }

            @NonNull
            public final String toString() {
                return "Success {mOutputData=" + this.f16163a + '}';
            }
        }
    }

    public k(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.mAppContext = context;
        this.mWorkerParams = workerParameters;
    }

    @NonNull
    public final Context getApplicationContext() {
        return this.mAppContext;
    }

    @NonNull
    public Executor getBackgroundExecutor() {
        return this.mWorkerParams.f16034f;
    }

    @NonNull
    public ListenableFuture<e> getForegroundInfoAsync() {
        androidx.work.impl.utils.futures.b bVarJ = androidx.work.impl.utils.futures.b.j();
        bVarJ.l(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return bVarJ;
    }

    @NonNull
    public final UUID getId() {
        return this.mWorkerParams.f16029a;
    }

    @NonNull
    public final d getInputData() {
        return this.mWorkerParams.f16030b;
    }

    public final Network getNetwork() {
        return this.mWorkerParams.f16032d.f16041c;
    }

    public final int getRunAttemptCount() {
        return this.mWorkerParams.f16033e;
    }

    @NonNull
    public final Set<String> getTags() {
        return this.mWorkerParams.f16031c;
    }

    @NonNull
    public X1.a getTaskExecutor() {
        return this.mWorkerParams.f16035g;
    }

    @NonNull
    public final List<String> getTriggeredContentAuthorities() {
        return this.mWorkerParams.f16032d.f16039a;
    }

    @NonNull
    public final List<Uri> getTriggeredContentUris() {
        return this.mWorkerParams.f16032d.f16040b;
    }

    @NonNull
    public t getWorkerFactory() {
        return this.mWorkerParams.f16036h;
    }

    public final boolean isStopped() {
        return this.mStopped;
    }

    public final boolean isUsed() {
        return this.mUsed;
    }

    public void onStopped() {
    }

    @NonNull
    public final ListenableFuture<Void> setForegroundAsync(@NonNull e eVar) {
        f fVar = this.mWorkerParams.f16038j;
        Context applicationContext = getApplicationContext();
        UUID id2 = getId();
        w wVar = (w) fVar;
        wVar.getClass();
        androidx.work.impl.utils.futures.b bVarJ = androidx.work.impl.utils.futures.b.j();
        wVar.f8793a.a(new v(wVar, bVarJ, id2, eVar, applicationContext));
        return bVarJ;
    }

    @NonNull
    public ListenableFuture<Void> setProgressAsync(@NonNull d dVar) {
        o oVar = this.mWorkerParams.f16037i;
        getApplicationContext();
        UUID id2 = getId();
        y yVar = (y) oVar;
        yVar.getClass();
        androidx.work.impl.utils.futures.b bVarJ = androidx.work.impl.utils.futures.b.j();
        yVar.f8802b.a(new x(yVar, id2, dVar, bVarJ));
        return bVarJ;
    }

    public final void setUsed() {
        this.mUsed = true;
    }

    @NonNull
    public abstract ListenableFuture<a> startWork();

    public final void stop() {
        this.mStopped = true;
        onStopped();
    }
}
