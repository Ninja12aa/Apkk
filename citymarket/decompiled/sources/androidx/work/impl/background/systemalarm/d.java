package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.e;
import androidx.work.l;
import h1.p;
import i1.n;
import i1.r;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class d implements d1.c, a1.b, r.b {

    /* renamed from: j, reason: collision with root package name */
    private static final String f5077j = l.f("DelayMetCommandHandler");

    /* renamed from: a, reason: collision with root package name */
    private final Context f5078a;

    /* renamed from: b, reason: collision with root package name */
    private final int f5079b;

    /* renamed from: c, reason: collision with root package name */
    private final String f5080c;

    /* renamed from: d, reason: collision with root package name */
    private final e f5081d;

    /* renamed from: e, reason: collision with root package name */
    private final d1.d f5082e;

    /* renamed from: h, reason: collision with root package name */
    private PowerManager.WakeLock f5085h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f5086i = false;

    /* renamed from: g, reason: collision with root package name */
    private int f5084g = 0;

    /* renamed from: f, reason: collision with root package name */
    private final Object f5083f = new Object();

    d(Context context, int i10, String str, e eVar) {
        this.f5078a = context;
        this.f5079b = i10;
        this.f5081d = eVar;
        this.f5080c = str;
        this.f5082e = new d1.d(context, eVar.f(), this);
    }

    private void d() {
        synchronized (this.f5083f) {
            try {
                this.f5082e.e();
                this.f5081d.h().c(this.f5080c);
                PowerManager.WakeLock wakeLock = this.f5085h;
                if (wakeLock != null && wakeLock.isHeld()) {
                    l.c().a(f5077j, String.format("Releasing wakelock %s for WorkSpec %s", this.f5085h, this.f5080c), new Throwable[0]);
                    this.f5085h.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void g() {
        synchronized (this.f5083f) {
            try {
                if (this.f5084g < 2) {
                    this.f5084g = 2;
                    l c10 = l.c();
                    String str = f5077j;
                    c10.a(str, String.format("Stopping work for WorkSpec %s", this.f5080c), new Throwable[0]);
                    Intent g10 = b.g(this.f5078a, this.f5080c);
                    e eVar = this.f5081d;
                    eVar.k(new e.b(eVar, g10, this.f5079b));
                    if (this.f5081d.e().g(this.f5080c)) {
                        l.c().a(str, String.format("WorkSpec %s needs to be rescheduled", this.f5080c), new Throwable[0]);
                        Intent f10 = b.f(this.f5078a, this.f5080c);
                        e eVar2 = this.f5081d;
                        eVar2.k(new e.b(eVar2, f10, this.f5079b));
                    } else {
                        l.c().a(str, String.format("Processor does not have WorkSpec %s. No need to reschedule ", this.f5080c), new Throwable[0]);
                    }
                } else {
                    l.c().a(f5077j, String.format("Already stopped work for %s", this.f5080c), new Throwable[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // i1.r.b
    public void a(String str) {
        l.c().a(f5077j, String.format("Exceeded time limits on execution for %s", str), new Throwable[0]);
        g();
    }

    @Override // d1.c
    public void b(List list) {
        g();
    }

    @Override // a1.b
    public void c(String str, boolean z10) {
        l.c().a(f5077j, String.format("onExecuted %s, %s", str, Boolean.valueOf(z10)), new Throwable[0]);
        d();
        if (z10) {
            Intent f10 = b.f(this.f5078a, this.f5080c);
            e eVar = this.f5081d;
            eVar.k(new e.b(eVar, f10, this.f5079b));
        }
        if (this.f5086i) {
            Intent a10 = b.a(this.f5078a);
            e eVar2 = this.f5081d;
            eVar2.k(new e.b(eVar2, a10, this.f5079b));
        }
    }

    void e() {
        this.f5085h = n.b(this.f5078a, String.format("%s (%s)", this.f5080c, Integer.valueOf(this.f5079b)));
        l c10 = l.c();
        String str = f5077j;
        c10.a(str, String.format("Acquiring wakelock %s for WorkSpec %s", this.f5085h, this.f5080c), new Throwable[0]);
        this.f5085h.acquire();
        p m10 = this.f5081d.g().q().B().m(this.f5080c);
        if (m10 == null) {
            g();
            return;
        }
        boolean b10 = m10.b();
        this.f5086i = b10;
        if (b10) {
            this.f5082e.d(Collections.singletonList(m10));
        } else {
            l.c().a(str, String.format("No constraints for %s", this.f5080c), new Throwable[0]);
            f(Collections.singletonList(this.f5080c));
        }
    }

    @Override // d1.c
    public void f(List list) {
        if (list.contains(this.f5080c)) {
            synchronized (this.f5083f) {
                try {
                    if (this.f5084g == 0) {
                        this.f5084g = 1;
                        l.c().a(f5077j, String.format("onAllConstraintsMet for %s", this.f5080c), new Throwable[0]);
                        if (this.f5081d.e().j(this.f5080c)) {
                            this.f5081d.h().b(this.f5080c, 600000L, this);
                        } else {
                            d();
                        }
                    } else {
                        l.c().a(f5077j, String.format("Already started work for %s", this.f5080c), new Throwable[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
