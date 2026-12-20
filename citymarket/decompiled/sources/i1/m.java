package i1;

import androidx.work.impl.WorkDatabase;
import androidx.work.u;

/* loaded from: classes.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    private static final String f28904d = androidx.work.l.f("StopWorkRunnable");

    /* renamed from: a, reason: collision with root package name */
    private final a1.j f28905a;

    /* renamed from: b, reason: collision with root package name */
    private final String f28906b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f28907c;

    public m(a1.j jVar, String str, boolean z10) {
        this.f28905a = jVar;
        this.f28906b = str;
        this.f28907c = z10;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean o10;
        WorkDatabase q10 = this.f28905a.q();
        a1.d o11 = this.f28905a.o();
        h1.q B = q10.B();
        q10.c();
        try {
            boolean h10 = o11.h(this.f28906b);
            if (this.f28907c) {
                o10 = this.f28905a.o().n(this.f28906b);
            } else {
                if (!h10 && B.l(this.f28906b) == u.RUNNING) {
                    B.a(u.ENQUEUED, this.f28906b);
                }
                o10 = this.f28905a.o().o(this.f28906b);
            }
            androidx.work.l.c().a(f28904d, String.format("StopWorkRunnable for %s; Processor.stopWork = %s", this.f28906b, Boolean.valueOf(o10)), new Throwable[0]);
            q10.r();
            q10.g();
        } catch (Throwable th) {
            q10.g();
            throw th;
        }
    }
}
