package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.i;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.constraints.WorkConstraintsCallback;
import androidx.work.impl.model.k;
import androidx.work.impl.utils.futures.c;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.List;
import k0.g;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@RestrictTo
/* loaded from: classes.dex */
public class ConstraintTrackingWorker extends ListenableWorker implements WorkConstraintsCallback {

    /* renamed from: i, reason: collision with root package name */
    private static final String f5320i = i.f("ConstraintTrkngWrkr");

    /* renamed from: b, reason: collision with root package name */
    private WorkerParameters f5321b;

    /* renamed from: e, reason: collision with root package name */
    final Object f5322e;

    /* renamed from: f, reason: collision with root package name */
    volatile boolean f5323f;

    /* renamed from: g, reason: collision with root package name */
    c f5324g;

    /* renamed from: h, reason: collision with root package name */
    private ListenableWorker f5325h;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ConstraintTrackingWorker.this.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ListenableFuture f5327b;

        b(ListenableFuture listenableFuture) {
            this.f5327b = listenableFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (ConstraintTrackingWorker.this.f5322e) {
                try {
                    if (ConstraintTrackingWorker.this.f5323f) {
                        ConstraintTrackingWorker.this.d();
                    } else {
                        ConstraintTrackingWorker.this.f5324g.r(this.f5327b);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public ConstraintTrackingWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f5321b = workerParameters;
        this.f5322e = new Object();
        this.f5323f = false;
        this.f5324g = c.t();
    }

    public WorkDatabase a() {
        return g.m(getApplicationContext()).q();
    }

    @Override // androidx.work.impl.constraints.WorkConstraintsCallback
    public void b(List list) {
        i.c().a(f5320i, String.format("Constraints changed for %s", list), new Throwable[0]);
        synchronized (this.f5322e) {
            this.f5323f = true;
        }
    }

    void c() {
        this.f5324g.p(ListenableWorker.a.a());
    }

    void d() {
        this.f5324g.p(ListenableWorker.a.b());
    }

    void e() {
        String l6 = getInputData().l("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
        if (TextUtils.isEmpty(l6)) {
            i.c().b(f5320i, "No worker to delegate to.", new Throwable[0]);
            c();
            return;
        }
        ListenableWorker b7 = getWorkerFactory().b(getApplicationContext(), l6, this.f5321b);
        this.f5325h = b7;
        if (b7 == null) {
            i.c().a(f5320i, "No worker to delegate to.", new Throwable[0]);
            c();
            return;
        }
        k n6 = a().B().n(getId().toString());
        if (n6 == null) {
            c();
            return;
        }
        androidx.work.impl.constraints.b bVar = new androidx.work.impl.constraints.b(getApplicationContext(), getTaskExecutor(), this);
        bVar.d(Collections.singletonList(n6));
        if (bVar.c(getId().toString())) {
            i.c().a(f5320i, String.format("Constraints met for delegate %s", l6), new Throwable[0]);
            try {
                ListenableFuture startWork = this.f5325h.startWork();
                startWork.a(new b(startWork), getBackgroundExecutor());
                return;
            } catch (Throwable th) {
                i c7 = i.c();
                String str = f5320i;
                c7.a(str, String.format("Delegated worker %s threw exception in startWork.", l6), th);
                synchronized (this.f5322e) {
                    try {
                        if (this.f5323f) {
                            i.c().a(str, "Constraints were unmet, Retrying.", new Throwable[0]);
                            d();
                        } else {
                            c();
                        }
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
        i.c().a(f5320i, String.format("Constraints not met for delegate %s. Requesting retry.", l6), new Throwable[0]);
        d();
    }

    @Override // androidx.work.ListenableWorker
    public TaskExecutor getTaskExecutor() {
        return g.m(getApplicationContext()).r();
    }

    @Override // androidx.work.ListenableWorker
    public boolean isRunInForeground() {
        ListenableWorker listenableWorker = this.f5325h;
        if (listenableWorker != null && listenableWorker.isRunInForeground()) {
            return true;
        }
        return false;
    }

    @Override // androidx.work.ListenableWorker
    public void onStopped() {
        super.onStopped();
        ListenableWorker listenableWorker = this.f5325h;
        if (listenableWorker != null && !listenableWorker.isStopped()) {
            this.f5325h.stop();
        }
    }

    @Override // androidx.work.ListenableWorker
    public ListenableFuture startWork() {
        getBackgroundExecutor().execute(new a());
        return this.f5324g;
    }

    @Override // androidx.work.impl.constraints.WorkConstraintsCallback
    public void f(List list) {
    }
}
