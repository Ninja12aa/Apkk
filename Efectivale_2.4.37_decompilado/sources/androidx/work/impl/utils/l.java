package androidx.work.impl.utils;

import android.content.Context;
import androidx.core.os.BuildCompat;
import androidx.work.ForegroundUpdater;
import androidx.work.ListenableWorker;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class l implements Runnable {

    /* renamed from: j, reason: collision with root package name */
    static final String f5289j = androidx.work.i.f("WorkForegroundRunnable");

    /* renamed from: b, reason: collision with root package name */
    final androidx.work.impl.utils.futures.c f5290b = androidx.work.impl.utils.futures.c.t();

    /* renamed from: e, reason: collision with root package name */
    final Context f5291e;

    /* renamed from: f, reason: collision with root package name */
    final androidx.work.impl.model.k f5292f;

    /* renamed from: g, reason: collision with root package name */
    final ListenableWorker f5293g;

    /* renamed from: h, reason: collision with root package name */
    final ForegroundUpdater f5294h;

    /* renamed from: i, reason: collision with root package name */
    final TaskExecutor f5295i;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.c f5296b;

        a(androidx.work.impl.utils.futures.c cVar) {
            this.f5296b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5296b.r(l.this.f5293g.getForegroundInfoAsync());
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.c f5298b;

        b(androidx.work.impl.utils.futures.c cVar) {
            this.f5298b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                androidx.work.f fVar = (androidx.work.f) this.f5298b.get();
                if (fVar != null) {
                    androidx.work.i.c().a(l.f5289j, String.format("Updating notification for %s", l.this.f5292f.f5172c), new Throwable[0]);
                    l.this.f5293g.setRunInForeground(true);
                    l lVar = l.this;
                    lVar.f5290b.r(lVar.f5294h.a(lVar.f5291e, lVar.f5293g.getId(), fVar));
                    return;
                }
                throw new IllegalStateException(String.format("Worker was marked important (%s) but did not provide ForegroundInfo", l.this.f5292f.f5172c));
            } catch (Throwable th) {
                l.this.f5290b.q(th);
            }
        }
    }

    public l(Context context, androidx.work.impl.model.k kVar, ListenableWorker listenableWorker, ForegroundUpdater foregroundUpdater, TaskExecutor taskExecutor) {
        this.f5291e = context;
        this.f5292f = kVar;
        this.f5293g = listenableWorker;
        this.f5294h = foregroundUpdater;
        this.f5295i = taskExecutor;
    }

    public ListenableFuture a() {
        return this.f5290b;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f5292f.f5186q && !BuildCompat.c()) {
            androidx.work.impl.utils.futures.c t6 = androidx.work.impl.utils.futures.c.t();
            this.f5295i.a().execute(new a(t6));
            t6.a(new b(t6), this.f5295i.a());
            return;
        }
        this.f5290b.p(null);
    }
}
