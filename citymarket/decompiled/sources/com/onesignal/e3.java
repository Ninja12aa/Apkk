package com.onesignal;

import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Context;
import com.onesignal.f0;
import com.onesignal.w3;
import java.lang.ref.WeakReference;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

/* loaded from: classes3.dex */
class e3 extends g1 {

    /* renamed from: e, reason: collision with root package name */
    private static final Object f25041e = new Object();

    /* renamed from: f, reason: collision with root package name */
    private static e3 f25042f;

    /* renamed from: d, reason: collision with root package name */
    private Long f25043d = 0L;

    static class a extends c {

        /* renamed from: a, reason: collision with root package name */
        private WeakReference f25044a;

        a(Service service) {
            this.f25044a = new WeakReference(service);
        }

        @Override // com.onesignal.e3.c
        protected void a() {
            w3.a(w3.w.DEBUG, "LegacySyncRunnable:Stopped");
            if (this.f25044a.get() != null) {
                ((Service) this.f25044a.get()).stopSelf();
            }
        }
    }

    static class b extends c {

        /* renamed from: a, reason: collision with root package name */
        private WeakReference f25045a;

        /* renamed from: b, reason: collision with root package name */
        private JobParameters f25046b;

        b(JobService jobService, JobParameters jobParameters) {
            this.f25045a = new WeakReference(jobService);
            this.f25046b = jobParameters;
        }

        @Override // com.onesignal.e3.c
        protected void a() {
            w3.a(w3.w.DEBUG, "LollipopSyncRunnable:JobFinished needsJobReschedule: " + e3.q().f25136a);
            boolean z10 = e3.q().f25136a;
            e3.q().f25136a = false;
            if (this.f25045a.get() != null) {
                ((JobService) this.f25045a.get()).jobFinished(this.f25046b, z10);
            }
        }
    }

    static abstract class c implements Runnable {

        class a implements f0.b {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ BlockingQueue f25047a;

            a(BlockingQueue blockingQueue) {
                this.f25047a = blockingQueue;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.onesignal.f0.b
            public void a(f0.d dVar) {
                f0.d dVar2 = dVar;
                if (dVar == null) {
                    dVar2 = new Object();
                }
                this.f25047a.offer(dVar2);
            }

            @Override // com.onesignal.f0.b
            public f0.f getType() {
                return f0.f.SYNC_SERVICE;
            }
        }

        c() {
        }

        protected abstract void a();

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (g1.f25135c) {
                e3.q().f25043d = 0L;
            }
            if (w3.C0() == null) {
                a();
                return;
            }
            w3.f25642d = w3.r0();
            m4.k();
            try {
                ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(1);
                f0.g(w3.f25638b, false, false, new a(arrayBlockingQueue));
                Object take = arrayBlockingQueue.take();
                if (take instanceof f0.d) {
                    m4.w((f0.d) take);
                }
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
            m4.u(true);
            w3.d0().d();
            a();
        }
    }

    e3() {
    }

    static e3 q() {
        if (f25042f == null) {
            synchronized (f25041e) {
                try {
                    if (f25042f == null) {
                        f25042f = new e3();
                    }
                } finally {
                }
            }
        }
        return f25042f;
    }

    @Override // com.onesignal.g1
    protected Class c() {
        return SyncJobService.class;
    }

    @Override // com.onesignal.g1
    protected Class d() {
        return SyncService.class;
    }

    @Override // com.onesignal.g1
    protected int e() {
        return 2071862118;
    }

    @Override // com.onesignal.g1
    protected String f() {
        return "OS_SYNCSRV_BG_SYNC";
    }

    void p(Context context) {
        synchronized (g1.f25135c) {
            try {
                this.f25043d = 0L;
                if (f0.m(context)) {
                    return;
                }
                a(context);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void r(Context context, long j10) {
        w3.a(w3.w.VERBOSE, "OSSyncService scheduleLocationUpdateTask:delayMs: " + j10);
        t(context, j10);
    }

    protected void s(Context context) {
        w3.a(w3.w.VERBOSE, "OSSyncService scheduleSyncTask:SYNC_AFTER_BG_DELAY_MS: 30000");
        t(context, 30000L);
    }

    protected void t(Context context, long j10) {
        synchronized (g1.f25135c) {
            try {
                if (this.f25043d.longValue() == 0 || w3.z0().getCurrentTimeMillis() + j10 <= this.f25043d.longValue()) {
                    if (j10 < 5000) {
                        j10 = 5000;
                    }
                    i(context, j10);
                    this.f25043d = Long.valueOf(w3.z0().getCurrentTimeMillis() + j10);
                    return;
                }
                w3.a(w3.w.VERBOSE, "OSSyncService scheduleSyncTask already update scheduled nextScheduledSyncTimeMs: " + this.f25043d);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
