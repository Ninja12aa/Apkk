package androidx.work.impl.background.systemalarm;

import a1.j;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.l;
import i1.k;
import i1.n;
import i1.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class e implements a1.b {

    /* renamed from: k, reason: collision with root package name */
    static final String f5087k = l.f("SystemAlarmDispatcher");

    /* renamed from: a, reason: collision with root package name */
    final Context f5088a;

    /* renamed from: b, reason: collision with root package name */
    private final j1.a f5089b;

    /* renamed from: c, reason: collision with root package name */
    private final r f5090c;

    /* renamed from: d, reason: collision with root package name */
    private final a1.d f5091d;

    /* renamed from: e, reason: collision with root package name */
    private final j f5092e;

    /* renamed from: f, reason: collision with root package name */
    final androidx.work.impl.background.systemalarm.b f5093f;

    /* renamed from: g, reason: collision with root package name */
    private final Handler f5094g;

    /* renamed from: h, reason: collision with root package name */
    final List f5095h;

    /* renamed from: i, reason: collision with root package name */
    Intent f5096i;

    /* renamed from: j, reason: collision with root package name */
    private c f5097j;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar;
            d dVar;
            synchronized (e.this.f5095h) {
                e eVar2 = e.this;
                eVar2.f5096i = (Intent) eVar2.f5095h.get(0);
            }
            Intent intent = e.this.f5096i;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = e.this.f5096i.getIntExtra("KEY_START_ID", 0);
                l c10 = l.c();
                String str = e.f5087k;
                c10.a(str, String.format("Processing command %s, %s", e.this.f5096i, Integer.valueOf(intExtra)), new Throwable[0]);
                PowerManager.WakeLock b10 = n.b(e.this.f5088a, String.format("%s (%s)", action, Integer.valueOf(intExtra)));
                try {
                    l.c().a(str, String.format("Acquiring operation wake lock (%s) %s", action, b10), new Throwable[0]);
                    b10.acquire();
                    e eVar3 = e.this;
                    eVar3.f5093f.p(eVar3.f5096i, intExtra, eVar3);
                    l.c().a(str, String.format("Releasing operation wake lock (%s) %s", action, b10), new Throwable[0]);
                    b10.release();
                    eVar = e.this;
                    dVar = new d(eVar);
                } catch (Throwable th) {
                    try {
                        l c11 = l.c();
                        String str2 = e.f5087k;
                        c11.b(str2, "Unexpected error in onHandleIntent", th);
                        l.c().a(str2, String.format("Releasing operation wake lock (%s) %s", action, b10), new Throwable[0]);
                        b10.release();
                        eVar = e.this;
                        dVar = new d(eVar);
                    } catch (Throwable th2) {
                        l.c().a(e.f5087k, String.format("Releasing operation wake lock (%s) %s", action, b10), new Throwable[0]);
                        b10.release();
                        e eVar4 = e.this;
                        eVar4.k(new d(eVar4));
                        throw th2;
                    }
                }
                eVar.k(dVar);
            }
        }
    }

    static class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final e f5099a;

        /* renamed from: b, reason: collision with root package name */
        private final Intent f5100b;

        /* renamed from: c, reason: collision with root package name */
        private final int f5101c;

        b(e eVar, Intent intent, int i10) {
            this.f5099a = eVar;
            this.f5100b = intent;
            this.f5101c = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5099a.a(this.f5100b, this.f5101c);
        }
    }

    interface c {
        void a();
    }

    static class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final e f5102a;

        d(e eVar) {
            this.f5102a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5102a.d();
        }
    }

    e(Context context) {
        this(context, null, null);
    }

    private void b() {
        if (this.f5094g.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    private boolean i(String str) {
        b();
        synchronized (this.f5095h) {
            try {
                Iterator it = this.f5095h.iterator();
                while (it.hasNext()) {
                    if (str.equals(((Intent) it.next()).getAction())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void l() {
        b();
        PowerManager.WakeLock b10 = n.b(this.f5088a, "ProcessCommand");
        try {
            b10.acquire();
            this.f5092e.r().b(new a());
        } finally {
            b10.release();
        }
    }

    public boolean a(Intent intent, int i10) {
        l c10 = l.c();
        String str = f5087k;
        c10.a(str, String.format("Adding command %s (%s)", intent, Integer.valueOf(i10)), new Throwable[0]);
        b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            l.c().h(str, "Unknown command. Ignoring", new Throwable[0]);
            return false;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && i("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        }
        intent.putExtra("KEY_START_ID", i10);
        synchronized (this.f5095h) {
            try {
                boolean z10 = !this.f5095h.isEmpty();
                this.f5095h.add(intent);
                if (!z10) {
                    l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    @Override // a1.b
    public void c(String str, boolean z10) {
        k(new b(this, androidx.work.impl.background.systemalarm.b.d(this.f5088a, str, z10), 0));
    }

    void d() {
        l c10 = l.c();
        String str = f5087k;
        c10.a(str, "Checking if commands are complete.", new Throwable[0]);
        b();
        synchronized (this.f5095h) {
            try {
                if (this.f5096i != null) {
                    l.c().a(str, String.format("Removing command %s", this.f5096i), new Throwable[0]);
                    if (!((Intent) this.f5095h.remove(0)).equals(this.f5096i)) {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                    this.f5096i = null;
                }
                k c11 = this.f5089b.c();
                if (!this.f5093f.o() && this.f5095h.isEmpty() && !c11.a()) {
                    l.c().a(str, "No more commands & intents.", new Throwable[0]);
                    c cVar = this.f5097j;
                    if (cVar != null) {
                        cVar.a();
                    }
                } else if (!this.f5095h.isEmpty()) {
                    l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    a1.d e() {
        return this.f5091d;
    }

    j1.a f() {
        return this.f5089b;
    }

    j g() {
        return this.f5092e;
    }

    r h() {
        return this.f5090c;
    }

    void j() {
        l.c().a(f5087k, "Destroying SystemAlarmDispatcher", new Throwable[0]);
        this.f5091d.i(this);
        this.f5090c.a();
        this.f5097j = null;
    }

    void k(Runnable runnable) {
        this.f5094g.post(runnable);
    }

    void m(c cVar) {
        if (this.f5097j != null) {
            l.c().b(f5087k, "A completion listener for SystemAlarmDispatcher already exists.", new Throwable[0]);
        } else {
            this.f5097j = cVar;
        }
    }

    e(Context context, a1.d dVar, j jVar) {
        Context applicationContext = context.getApplicationContext();
        this.f5088a = applicationContext;
        this.f5093f = new androidx.work.impl.background.systemalarm.b(applicationContext);
        this.f5090c = new r();
        jVar = jVar == null ? j.m(context) : jVar;
        this.f5092e = jVar;
        dVar = dVar == null ? jVar.o() : dVar;
        this.f5091d = dVar;
        this.f5089b = jVar.r();
        dVar.d(this);
        this.f5095h = new ArrayList();
        this.f5096i = null;
        this.f5094g = new Handler(Looper.getMainLooper());
    }
}
