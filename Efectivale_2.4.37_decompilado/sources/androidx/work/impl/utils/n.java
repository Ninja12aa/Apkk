package androidx.work.impl.utils;

import android.content.Context;
import androidx.work.ProgressUpdater;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import androidx.work.o;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class n implements ProgressUpdater {

    /* renamed from: c, reason: collision with root package name */
    static final String f5309c = androidx.work.i.f("WorkProgressUpdater");

    /* renamed from: a, reason: collision with root package name */
    final WorkDatabase f5310a;

    /* renamed from: b, reason: collision with root package name */
    final TaskExecutor f5311b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ UUID f5312b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.work.d f5313e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.c f5314f;

        a(UUID uuid, androidx.work.d dVar, androidx.work.impl.utils.futures.c cVar) {
            this.f5312b = uuid;
            this.f5313e = dVar;
            this.f5314f = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            androidx.work.impl.model.k n6;
            String uuid = this.f5312b.toString();
            androidx.work.i c7 = androidx.work.i.c();
            String str = n.f5309c;
            c7.a(str, String.format("Updating progress for %s (%s)", this.f5312b, this.f5313e), new Throwable[0]);
            n.this.f5310a.c();
            try {
                n6 = n.this.f5310a.B().n(uuid);
            } finally {
                try {
                    return;
                } finally {
                }
            }
            if (n6 != null) {
                if (n6.f5171b == o.RUNNING) {
                    n.this.f5310a.A().c(new androidx.work.impl.model.i(uuid, this.f5313e));
                } else {
                    androidx.work.i.c().h(str, String.format("Ignoring setProgressAsync(...). WorkSpec (%s) is not in a RUNNING state.", uuid), new Throwable[0]);
                }
                this.f5314f.p(null);
                n.this.f5310a.r();
                return;
            }
            throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
        }
    }

    public n(WorkDatabase workDatabase, TaskExecutor taskExecutor) {
        this.f5310a = workDatabase;
        this.f5311b = taskExecutor;
    }

    @Override // androidx.work.ProgressUpdater
    public ListenableFuture a(Context context, UUID uuid, androidx.work.d dVar) {
        androidx.work.impl.utils.futures.c t6 = androidx.work.impl.utils.futures.c.t();
        this.f5311b.b(new a(uuid, dVar, t6));
        return t6;
    }
}
