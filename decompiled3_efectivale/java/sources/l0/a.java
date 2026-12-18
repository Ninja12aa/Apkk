package l0;

import androidx.work.RunnableScheduler;
import androidx.work.i;
import androidx.work.impl.model.k;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a {

    /* renamed from: d, reason: collision with root package name */
    static final String f13506d = i.f("DelayedWorkTracker");

    /* renamed from: a, reason: collision with root package name */
    final b f13507a;

    /* renamed from: b, reason: collision with root package name */
    private final RunnableScheduler f13508b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f13509c = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* renamed from: l0.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0149a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ k f13510b;

        RunnableC0149a(k kVar) {
            this.f13510b = kVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.c().a(a.f13506d, String.format("Scheduling work %s", this.f13510b.f5170a), new Throwable[0]);
            a.this.f13507a.a(this.f13510b);
        }
    }

    public a(b bVar, RunnableScheduler runnableScheduler) {
        this.f13507a = bVar;
        this.f13508b = runnableScheduler;
    }

    public void a(k kVar) {
        Runnable runnable = (Runnable) this.f13509c.remove(kVar.f5170a);
        if (runnable != null) {
            this.f13508b.b(runnable);
        }
        RunnableC0149a runnableC0149a = new RunnableC0149a(kVar);
        this.f13509c.put(kVar.f5170a, runnableC0149a);
        this.f13508b.a(kVar.a() - System.currentTimeMillis(), runnableC0149a);
    }

    public void b(String str) {
        Runnable runnable = (Runnable) this.f13509c.remove(str);
        if (runnable != null) {
            this.f13508b.b(runnable);
        }
    }
}
