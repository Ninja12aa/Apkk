package i1;

import android.content.Context;
import androidx.work.ListenableWorker;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes.dex */
public class o implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    static final String f28910g = androidx.work.l.f("WorkForegroundRunnable");

    /* renamed from: a, reason: collision with root package name */
    final androidx.work.impl.utils.futures.d f28911a = androidx.work.impl.utils.futures.d.s();

    /* renamed from: b, reason: collision with root package name */
    final Context f28912b;

    /* renamed from: c, reason: collision with root package name */
    final h1.p f28913c;

    /* renamed from: d, reason: collision with root package name */
    final ListenableWorker f28914d;

    /* renamed from: e, reason: collision with root package name */
    final androidx.work.h f28915e;

    /* renamed from: f, reason: collision with root package name */
    final j1.a f28916f;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.d f28917a;

        a(androidx.work.impl.utils.futures.d dVar) {
            this.f28917a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f28917a.q(o.this.f28914d.getForegroundInfoAsync());
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.d f28919a;

        b(androidx.work.impl.utils.futures.d dVar) {
            this.f28919a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                androidx.work.g gVar = (androidx.work.g) this.f28919a.get();
                if (gVar == null) {
                    throw new IllegalStateException(String.format("Worker was marked important (%s) but did not provide ForegroundInfo", o.this.f28913c.f28361c));
                }
                androidx.work.l.c().a(o.f28910g, String.format("Updating notification for %s", o.this.f28913c.f28361c), new Throwable[0]);
                o.this.f28914d.setRunInForeground(true);
                o oVar = o.this;
                oVar.f28911a.q(oVar.f28915e.a(oVar.f28912b, oVar.f28914d.getId(), gVar));
            } catch (Throwable th) {
                o.this.f28911a.p(th);
            }
        }
    }

    public o(Context context, h1.p pVar, ListenableWorker listenableWorker, androidx.work.h hVar, j1.a aVar) {
        this.f28912b = context;
        this.f28913c = pVar;
        this.f28914d = listenableWorker;
        this.f28915e = hVar;
        this.f28916f = aVar;
    }

    public ListenableFuture a() {
        return this.f28911a;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!this.f28913c.f28375q || androidx.core.os.a.c()) {
            this.f28911a.o(null);
            return;
        }
        androidx.work.impl.utils.futures.d s10 = androidx.work.impl.utils.futures.d.s();
        this.f28916f.a().execute(new a(s10));
        s10.addListener(new b(s10), this.f28916f.a());
    }
}
