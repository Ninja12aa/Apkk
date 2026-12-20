package i1;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.u;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;

/* loaded from: classes.dex */
public class q implements androidx.work.q {

    /* renamed from: c, reason: collision with root package name */
    static final String f28930c = androidx.work.l.f("WorkProgressUpdater");

    /* renamed from: a, reason: collision with root package name */
    final WorkDatabase f28931a;

    /* renamed from: b, reason: collision with root package name */
    final j1.a f28932b;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ UUID f28933a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.work.e f28934b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.d f28935c;

        a(UUID uuid, androidx.work.e eVar, androidx.work.impl.utils.futures.d dVar) {
            this.f28933a = uuid;
            this.f28934b = eVar;
            this.f28935c = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            h1.p m10;
            String uuid = this.f28933a.toString();
            androidx.work.l c10 = androidx.work.l.c();
            String str = q.f28930c;
            c10.a(str, String.format("Updating progress for %s (%s)", this.f28933a, this.f28934b), new Throwable[0]);
            q.this.f28931a.c();
            try {
                m10 = q.this.f28931a.B().m(uuid);
            } finally {
                try {
                } finally {
                }
            }
            if (m10 == null) {
                throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
            }
            if (m10.f28360b == u.RUNNING) {
                q.this.f28931a.A().a(new h1.m(uuid, this.f28934b));
            } else {
                androidx.work.l.c().h(str, String.format("Ignoring setProgressAsync(...). WorkSpec (%s) is not in a RUNNING state.", uuid), new Throwable[0]);
            }
            this.f28935c.o(null);
            q.this.f28931a.r();
        }
    }

    public q(WorkDatabase workDatabase, j1.a aVar) {
        this.f28931a = workDatabase;
        this.f28932b = aVar;
    }

    @Override // androidx.work.q
    public ListenableFuture a(Context context, UUID uuid, androidx.work.e eVar) {
        androidx.work.impl.utils.futures.d s10 = androidx.work.impl.utils.futures.d.s();
        this.f28932b.b(new a(uuid, eVar, s10));
        return s10;
    }
}
