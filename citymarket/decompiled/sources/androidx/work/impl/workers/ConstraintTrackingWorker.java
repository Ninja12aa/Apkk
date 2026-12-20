package androidx.work.impl.workers;

import a1.j;
import android.content.Context;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.futures.d;
import androidx.work.l;
import com.google.common.util.concurrent.ListenableFuture;
import d1.c;
import h1.p;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class ConstraintTrackingWorker extends ListenableWorker implements c {

    /* renamed from: k, reason: collision with root package name */
    private static final String f5173k = l.f("ConstraintTrkngWrkr");

    /* renamed from: f, reason: collision with root package name */
    private WorkerParameters f5174f;

    /* renamed from: g, reason: collision with root package name */
    final Object f5175g;

    /* renamed from: h, reason: collision with root package name */
    volatile boolean f5176h;

    /* renamed from: i, reason: collision with root package name */
    d f5177i;

    /* renamed from: j, reason: collision with root package name */
    private ListenableWorker f5178j;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ConstraintTrackingWorker.this.h();
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ListenableFuture f5180a;

        b(ListenableFuture listenableFuture) {
            this.f5180a = listenableFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (ConstraintTrackingWorker.this.f5175g) {
                try {
                    if (ConstraintTrackingWorker.this.f5176h) {
                        ConstraintTrackingWorker.this.g();
                    } else {
                        ConstraintTrackingWorker.this.f5177i.q(this.f5180a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f5174f = workerParameters;
        this.f5175g = new Object();
        this.f5176h = false;
        this.f5177i = d.s();
    }

    @Override // d1.c
    public void b(List list) {
        l.c().a(f5173k, String.format("Constraints changed for %s", list), new Throwable[0]);
        synchronized (this.f5175g) {
            this.f5176h = true;
        }
    }

    public WorkDatabase d() {
        return j.m(getApplicationContext()).q();
    }

    void e() {
        this.f5177i.o(ListenableWorker.a.a());
    }

    @Override // d1.c
    public void f(List list) {
    }

    void g() {
        this.f5177i.o(ListenableWorker.a.b());
    }

    @Override // androidx.work.ListenableWorker
    public j1.a getTaskExecutor() {
        return j.m(getApplicationContext()).r();
    }

    void h() {
        String l10 = getInputData().l("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
        if (TextUtils.isEmpty(l10)) {
            l.c().b(f5173k, "No worker to delegate to.", new Throwable[0]);
        } else {
            ListenableWorker b10 = getWorkerFactory().b(getApplicationContext(), l10, this.f5174f);
            this.f5178j = b10;
            if (b10 != null) {
                p m10 = d().B().m(getId().toString());
                if (m10 == null) {
                    e();
                    return;
                }
                d1.d dVar = new d1.d(getApplicationContext(), getTaskExecutor(), this);
                dVar.d(Collections.singletonList(m10));
                if (!dVar.c(getId().toString())) {
                    l.c().a(f5173k, String.format("Constraints not met for delegate %s. Requesting retry.", l10), new Throwable[0]);
                    g();
                    return;
                }
                l.c().a(f5173k, String.format("Constraints met for delegate %s", l10), new Throwable[0]);
                try {
                    ListenableFuture startWork = this.f5178j.startWork();
                    startWork.addListener(new b(startWork), getBackgroundExecutor());
                    return;
                } catch (Throwable th) {
                    l c10 = l.c();
                    String str = f5173k;
                    c10.a(str, String.format("Delegated worker %s threw exception in startWork.", l10), th);
                    synchronized (this.f5175g) {
                        try {
                            if (this.f5176h) {
                                l.c().a(str, "Constraints were unmet, Retrying.", new Throwable[0]);
                                g();
                            } else {
                                e();
                            }
                            return;
                        } finally {
                        }
                    }
                }
            }
            l.c().a(f5173k, "No worker to delegate to.", new Throwable[0]);
        }
        e();
    }

    @Override // androidx.work.ListenableWorker
    public boolean isRunInForeground() {
        ListenableWorker listenableWorker = this.f5178j;
        return listenableWorker != null && listenableWorker.isRunInForeground();
    }

    @Override // androidx.work.ListenableWorker
    public void onStopped() {
        super.onStopped();
        ListenableWorker listenableWorker = this.f5178j;
        if (listenableWorker == null || listenableWorker.isStopped()) {
            return;
        }
        this.f5178j.stop();
    }

    @Override // androidx.work.ListenableWorker
    public ListenableFuture startWork() {
        getBackgroundExecutor().execute(new a());
        return this.f5177i;
    }
}
