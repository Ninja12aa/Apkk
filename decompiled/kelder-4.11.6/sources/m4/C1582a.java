package m4;

import H1.RunnableC0146c;
import androidx.lifecycle.InterfaceC0695u;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import l4.C1561c;
import org.json.JSONObject;

/* renamed from: m4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1582a extends o {

    /* renamed from: S, reason: collision with root package name */
    public final e f10945S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f10946T = false;

    /* renamed from: V, reason: collision with root package name */
    public long f10948V = 0;

    /* renamed from: U, reason: collision with root package name */
    public long f10947U = System.currentTimeMillis();

    static {
        C1561c c1561c = C1561c.f10722a;
    }

    public C1582a(e eVar) {
        this.f10945S = eVar;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(InterfaceC0695u interfaceC0695u) {
        e eVar = this.f10945S;
        ScheduledFuture scheduledFuture = eVar.f10970f;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            eVar.f10970f = null;
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(InterfaceC0695u interfaceC0695u) {
        e eVar = this.f10945S;
        long j = this.f10947U;
        try {
            JSONObject put = o4.d.c(Long.valueOf(j)).put("latency", System.currentTimeMillis() - j);
            eVar.getClass();
            e.f(put, "foreground");
        } catch (Exception unused) {
        }
        this.f10948V = System.currentTimeMillis();
        ScheduledFuture scheduledFuture = eVar.f10970f;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            eVar.f10970f = null;
        }
        this.f10946T = true;
        C1561c c1561c = C1561c.f10722a;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(InterfaceC0695u interfaceC0695u) {
        e eVar = this.f10945S;
        if (this.f10946T) {
            long j = this.f10948V;
            try {
                JSONObject put = o4.d.c(Long.valueOf(j)).put("latency", System.currentTimeMillis() - j);
                eVar.getClass();
                e.f(put, "background");
            } catch (Exception unused) {
            }
            this.f10947U = System.currentTimeMillis();
            eVar.getClass();
            try {
                e.f10962k.schedule(new d(eVar, 2), 0, TimeUnit.SECONDS);
            } catch (Exception e6) {
                l.a(2, "m4.e", e6);
            }
            int i5 = e.f10961i;
            if (i5 != 0) {
                eVar.d(i5, true);
            }
            eVar.f10972h.b();
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(InterfaceC0695u interfaceC0695u) {
        RunnableC0146c runnableC0146c = new RunnableC0146c(19);
        this.f10945S.getClass();
        e.b(runnableC0146c);
        e.b(new RunnableC0146c(23));
    }
}
