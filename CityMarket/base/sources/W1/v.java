package W1;

import android.content.Context;
import java.util.UUID;

/* JADX INFO: compiled from: WorkForegroundUpdater.java */
/* JADX INFO: loaded from: classes.dex */
public class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.work.impl.utils.futures.b f8788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UUID f8789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.work.e f8790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f8791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f8792e;

    public v(w wVar, androidx.work.impl.utils.futures.b bVar, UUID uuid, androidx.work.e eVar, Context context) {
        this.f8792e = wVar;
        this.f8788a = bVar;
        this.f8789b = uuid;
        this.f8790c = eVar;
        this.f8791d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (!(this.f8788a.f16131a instanceof androidx.work.impl.utils.futures.a.c)) {
                String string = this.f8789b.toString();
                V1.r rVarQ = this.f8792e.f8795c.q(string);
                if (rVarQ == null || rVarQ.f8450b.isFinished()) {
                    throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                }
                ((N1.q) this.f8792e.f8794b).g(string, this.f8790c);
                this.f8791d.startService(U1.c.a(this.f8791d, V1.u.a(rVarQ), this.f8790c));
            }
            this.f8788a.k(null);
        } catch (Throwable th) {
            this.f8788a.l(th);
        }
    }
}
