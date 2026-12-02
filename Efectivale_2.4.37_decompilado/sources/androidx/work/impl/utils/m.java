package androidx.work.impl.utils;

import android.content.Context;
import androidx.work.ForegroundUpdater;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.ForegroundProcessor;
import androidx.work.impl.foreground.SystemForegroundDispatcher;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import androidx.work.o;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class m implements ForegroundUpdater {

    /* renamed from: d, reason: collision with root package name */
    private static final String f5300d = androidx.work.i.f("WMFgUpdater");

    /* renamed from: a, reason: collision with root package name */
    private final TaskExecutor f5301a;

    /* renamed from: b, reason: collision with root package name */
    final ForegroundProcessor f5302b;

    /* renamed from: c, reason: collision with root package name */
    final WorkSpecDao f5303c;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.c f5304b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ UUID f5305e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.work.f f5306f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ Context f5307g;

        a(androidx.work.impl.utils.futures.c cVar, UUID uuid, androidx.work.f fVar, Context context) {
            this.f5304b = cVar;
            this.f5305e = uuid;
            this.f5306f = fVar;
            this.f5307g = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!this.f5304b.isCancelled()) {
                    String uuid = this.f5305e.toString();
                    o m6 = m.this.f5303c.m(uuid);
                    if (m6 != null && !m6.a()) {
                        m.this.f5302b.a(uuid, this.f5306f);
                        this.f5307g.startService(SystemForegroundDispatcher.a(this.f5307g, uuid, this.f5306f));
                    } else {
                        throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                }
                this.f5304b.p(null);
            } catch (Throwable th) {
                this.f5304b.q(th);
            }
        }
    }

    public m(WorkDatabase workDatabase, ForegroundProcessor foregroundProcessor, TaskExecutor taskExecutor) {
        this.f5302b = foregroundProcessor;
        this.f5301a = taskExecutor;
        this.f5303c = workDatabase.B();
    }

    @Override // androidx.work.ForegroundUpdater
    public ListenableFuture a(Context context, UUID uuid, androidx.work.f fVar) {
        androidx.work.impl.utils.futures.c t6 = androidx.work.impl.utils.futures.c.t();
        this.f5301a.b(new a(t6, uuid, fVar, context));
        return t6;
    }
}
