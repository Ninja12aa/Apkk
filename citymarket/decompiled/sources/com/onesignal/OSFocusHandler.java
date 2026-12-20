package com.onesignal;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.c;
import androidx.work.n;
import com.onesignal.w3;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class OSFocusHandler {

    /* renamed from: b, reason: collision with root package name */
    private static boolean f24860b;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f24861c;

    /* renamed from: d, reason: collision with root package name */
    private static boolean f24862d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f24863e = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private Runnable f24864a;

    public static final class OnLostFocusWorker extends Worker {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnLostFocusWorker(Context context, WorkerParameters workerParameters) {
            super(context, workerParameters);
            aa.k.f(context, "context");
            aa.k.f(workerParameters, "workerParams");
        }

        @Override // androidx.work.Worker
        public ListenableWorker.a doWork() {
            OSFocusHandler.f24863e.a();
            ListenableWorker.a c10 = ListenableWorker.a.c();
            aa.k.e(c10, "Result.success()");
            return c10;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final void a() {
            com.onesignal.a b10 = com.onesignal.b.b();
            if (b10 == null || b10.d() == null) {
                w3.F1(false);
            }
            w3.g1(w3.w.DEBUG, "OSFocusHandler running onAppLostFocus");
            OSFocusHandler.f24861c = true;
            w3.d1();
            OSFocusHandler.f24862d = true;
        }
    }

    static final class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public static final b f24865a = new b();

        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            OSFocusHandler.f24860b = true;
            w3.g1(w3.w.DEBUG, "OSFocusHandler setting stop state: true");
        }
    }

    private final androidx.work.c d() {
        androidx.work.c a10 = new c.a().b(androidx.work.m.CONNECTED).a();
        aa.k.e(a10, "Constraints.Builder()\n  …TED)\n            .build()");
        return a10;
    }

    private final void h() {
        i();
        f24861c = false;
    }

    private final void i() {
        f24860b = false;
        Runnable runnable = this.f24864a;
        if (runnable != null) {
            l3.b().a(runnable);
        }
    }

    public final void e(String str, Context context) {
        aa.k.f(str, "tag");
        aa.k.f(context, "context");
        androidx.work.v.g(context).a(str);
    }

    public final boolean f() {
        return f24861c;
    }

    public final boolean g() {
        return f24862d;
    }

    public final void j() {
        h();
        w3.g1(w3.w.DEBUG, "OSFocusHandler running onAppFocus");
        w3.b1();
    }

    public final void k(String str, long j10, Context context) {
        aa.k.f(str, "tag");
        aa.k.f(context, "context");
        androidx.work.w b10 = ((n.a) ((n.a) ((n.a) new n.a(OnLostFocusWorker.class).f(d())).g(j10, TimeUnit.MILLISECONDS)).a(str)).b();
        aa.k.e(b10, "OneTimeWorkRequest.Build…tag)\n            .build()");
        androidx.work.v.g(context).e(str, androidx.work.f.KEEP, (androidx.work.n) b10);
    }

    public final void l() {
        if (!f24860b) {
            i();
            return;
        }
        f24860b = false;
        this.f24864a = null;
        w3.g1(w3.w.DEBUG, "OSFocusHandler running onAppStartFocusLogic");
        w3.e1();
    }

    public final void m() {
        b bVar = b.f24865a;
        l3.b().c(1500L, bVar);
        n9.u uVar = n9.u.f31761a;
        this.f24864a = bVar;
    }
}
