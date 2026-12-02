package l0;

import androidx.work.RunnableScheduler;
import androidx.work.i;
import androidx.work.impl.model.k;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a {

    /* renamed from: d, reason: collision with root package name */
    static final String f13509d = i.f("DelayedWorkTracker");

    /* renamed from: a, reason: collision with root package name */
    final b f13510a;

    /* renamed from: b, reason: collision with root package name */
    private final RunnableScheduler f13511b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f13512c = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: l0.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0149a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ k f13513b;

        RunnableC0149a(k kVar) {
            this.f13513b = kVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.c().a(a.f13509d, String.format("Scheduling work %s", this.f13513b.f5170a), new Throwable[0]);
            a.this.f13510a.a(this.f13513b);
        }
    }

    public a(b bVar, RunnableScheduler runnableScheduler) {
        this.f13510a = bVar;
        this.f13511b = runnableScheduler;
    }

    public void a(k kVar) {
        Runnable runnable = (Runnable) this.f13512c.remove(kVar.f5170a);
        if (runnable != null) {
            this.f13511b.b(runnable);
        }
        RunnableC0149a runnableC0149a = new RunnableC0149a(kVar);
        this.f13512c.put(kVar.f5170a, runnableC0149a);
        this.f13511b.a(kVar.a() - System.currentTimeMillis(), runnableC0149a);
    }

    public void b(String str) {
        Runnable runnable = (Runnable) this.f13512c.remove(str);
        if (runnable != null) {
            this.f13511b.b(runnable);
        }
    }
}
