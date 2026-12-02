package androidx.work.impl.utils;

import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.o;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class j implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private static final String f5283g = androidx.work.i.f("StopWorkRunnable");

    /* renamed from: b, reason: collision with root package name */
    private final k0.g f5284b;

    /* renamed from: e, reason: collision with root package name */
    private final String f5285e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f5286f;

    public j(k0.g gVar, String str, boolean z6) {
        this.f5284b = gVar;
        this.f5285e = str;
        this.f5286f = z6;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean o6;
        WorkDatabase q6 = this.f5284b.q();
        k0.c o7 = this.f5284b.o();
        WorkSpecDao B = q6.B();
        q6.c();
        try {
            boolean h6 = o7.h(this.f5285e);
            if (this.f5286f) {
                o6 = this.f5284b.o().n(this.f5285e);
            } else {
                if (!h6 && B.m(this.f5285e) == o.RUNNING) {
                    B.b(o.ENQUEUED, this.f5285e);
                }
                o6 = this.f5284b.o().o(this.f5285e);
            }
            androidx.work.i.c().a(f5283g, String.format("StopWorkRunnable for %s; Processor.stopWork = %s", this.f5285e, Boolean.valueOf(o6)), new Throwable[0]);
            q6.r();
            q6.g();
        } catch (Throwable th) {
            q6.g();
            throw th;
        }
    }
}
