package b1;

import androidx.work.l;
import androidx.work.s;
import h1.p;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class a {

    /* renamed from: d, reason: collision with root package name */
    static final String f5218d = l.f("DelayedWorkTracker");

    /* renamed from: a, reason: collision with root package name */
    final b f5219a;

    /* renamed from: b, reason: collision with root package name */
    private final s f5220b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f5221c = new HashMap();

    /* renamed from: b1.a$a, reason: collision with other inner class name */
    class RunnableC0094a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f5222a;

        RunnableC0094a(p pVar) {
            this.f5222a = pVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            l.c().a(a.f5218d, String.format("Scheduling work %s", this.f5222a.f28359a), new Throwable[0]);
            a.this.f5219a.e(this.f5222a);
        }
    }

    public a(b bVar, s sVar) {
        this.f5219a = bVar;
        this.f5220b = sVar;
    }

    public void a(p pVar) {
        Runnable runnable = (Runnable) this.f5221c.remove(pVar.f28359a);
        if (runnable != null) {
            this.f5220b.b(runnable);
        }
        RunnableC0094a runnableC0094a = new RunnableC0094a(pVar);
        this.f5221c.put(pVar.f28359a, runnableC0094a);
        this.f5220b.a(pVar.a() - System.currentTimeMillis(), runnableC0094a);
    }

    public void b(String str) {
        Runnable runnable = (Runnable) this.f5221c.remove(str);
        if (runnable != null) {
            this.f5220b.b(runnable);
        }
    }
}
