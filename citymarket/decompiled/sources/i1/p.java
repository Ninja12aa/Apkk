package i1;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.u;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;

/* loaded from: classes.dex */
public class p implements androidx.work.h {

    /* renamed from: d, reason: collision with root package name */
    private static final String f28921d = androidx.work.l.f("WMFgUpdater");

    /* renamed from: a, reason: collision with root package name */
    private final j1.a f28922a;

    /* renamed from: b, reason: collision with root package name */
    final g1.a f28923b;

    /* renamed from: c, reason: collision with root package name */
    final h1.q f28924c;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.d f28925a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ UUID f28926b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.work.g f28927c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ Context f28928d;

        a(androidx.work.impl.utils.futures.d dVar, UUID uuid, androidx.work.g gVar, Context context) {
            this.f28925a = dVar;
            this.f28926b = uuid;
            this.f28927c = gVar;
            this.f28928d = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!this.f28925a.isCancelled()) {
                    String uuid = this.f28926b.toString();
                    u l10 = p.this.f28924c.l(uuid);
                    if (l10 == null || l10.a()) {
                        throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    p.this.f28923b.a(uuid, this.f28927c);
                    this.f28928d.startService(androidx.work.impl.foreground.a.a(this.f28928d, uuid, this.f28927c));
                }
                this.f28925a.o(null);
            } catch (Throwable th) {
                this.f28925a.p(th);
            }
        }
    }

    public p(WorkDatabase workDatabase, g1.a aVar, j1.a aVar2) {
        this.f28923b = aVar;
        this.f28922a = aVar2;
        this.f28924c = workDatabase.B();
    }

    @Override // androidx.work.h
    public ListenableFuture a(Context context, UUID uuid, androidx.work.g gVar) {
        androidx.work.impl.utils.futures.d s10 = androidx.work.impl.utils.futures.d.s();
        this.f28922a.b(new a(s10, uuid, gVar, context));
        return s10;
    }
}
