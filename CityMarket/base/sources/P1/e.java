package P1;

import N1.C;
import N1.InterfaceC0917e;
import N1.q;
import N1.v;
import V1.k;
import W1.o;
import W1.s;
import W1.z;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.l;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: SystemAlarmDispatcher.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements InterfaceC0917e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f5899j = l.g("SystemAlarmDispatcher");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X1.a f5901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f5902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f5903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C f5904e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final P1.b f5905f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f5906g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Intent f5907h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SystemAlarmService f5908i;

    /* JADX INFO: compiled from: SystemAlarmDispatcher.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            X1.b.a aVar;
            c cVar;
            synchronized (e.this.f5906g) {
                e eVar = e.this;
                eVar.f5907h = (Intent) eVar.f5906g.get(0);
            }
            Intent intent = e.this.f5907h;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = e.this.f5907h.getIntExtra("KEY_START_ID", 0);
                l lVarE = l.e();
                String str = e.f5899j;
                lVarE.a(str, "Processing command " + e.this.f5907h + ", " + intExtra);
                PowerManager.WakeLock wakeLockA = s.a(e.this.f5900a, action + " (" + intExtra + ")");
                try {
                    l.e().a(str, "Acquiring operation wake lock (" + action + ") " + wakeLockA);
                    wakeLockA.acquire();
                    e eVar2 = e.this;
                    eVar2.f5905f.a(eVar2, eVar2.f5907h, intExtra);
                    l.e().a(str, "Releasing operation wake lock (" + action + ") " + wakeLockA);
                    wakeLockA.release();
                    e eVar3 = e.this;
                    aVar = ((X1.b) eVar3.f5901b).f9329c;
                    cVar = new c(eVar3);
                } catch (Throwable th) {
                    try {
                        l lVarE2 = l.e();
                        String str2 = e.f5899j;
                        lVarE2.d(str2, "Unexpected error in onHandleIntent", th);
                        l.e().a(str2, "Releasing operation wake lock (" + action + ") " + wakeLockA);
                        wakeLockA.release();
                        e eVar4 = e.this;
                        aVar = ((X1.b) eVar4.f5901b).f9329c;
                        cVar = new c(eVar4);
                    } catch (Throwable th2) {
                        l.e().a(e.f5899j, "Releasing operation wake lock (" + action + ") " + wakeLockA);
                        wakeLockA.release();
                        e eVar5 = e.this;
                        ((X1.b) eVar5.f5901b).f9329c.execute(new c(eVar5));
                        throw th2;
                    }
                }
                aVar.execute(cVar);
            }
        }
    }

    /* JADX INFO: compiled from: SystemAlarmDispatcher.java */
    public static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f5910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Intent f5911b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f5912c;

        public b(@NonNull e eVar, @NonNull Intent intent, int i10) {
            this.f5910a = eVar;
            this.f5911b = intent;
            this.f5912c = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f5910a.a(this.f5912c, this.f5911b);
        }
    }

    /* JADX INFO: compiled from: SystemAlarmDispatcher.java */
    public static class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f5913a;

        public c(@NonNull e eVar) {
            this.f5913a = eVar;
        }

        /* JADX WARN: Code duplicated, block: B:32:0x008c A[Catch: all -> 0x0046, TryCatch #0 {all -> 0x0046, blocks: (B:4:0x0018, B:6:0x001c, B:8:0x0042, B:11:0x0048, B:12:0x004f, B:13:0x0050, B:14:0x005a, B:18:0x0064, B:20:0x006c, B:21:0x006e, B:25:0x0078, B:27:0x0085, B:35:0x0097, B:31:0x008b, B:32:0x008c, B:34:0x0094, B:39:0x009b, B:22:0x006f, B:23:0x0075, B:15:0x005b, B:16:0x0061), top: B:42:0x0018, inners: #1, #2 }] */
        /* JADX WARN: Code duplicated, block: B:34:0x0094 A[Catch: all -> 0x0046, TryCatch #0 {all -> 0x0046, blocks: (B:4:0x0018, B:6:0x001c, B:8:0x0042, B:11:0x0048, B:12:0x004f, B:13:0x0050, B:14:0x005a, B:18:0x0064, B:20:0x006c, B:21:0x006e, B:25:0x0078, B:27:0x0085, B:35:0x0097, B:31:0x008b, B:32:0x008c, B:34:0x0094, B:39:0x009b, B:22:0x006f, B:23:0x0075, B:15:0x005b, B:16:0x0061), top: B:42:0x0018, inners: #1, #2 }] */
        @Override // java.lang.Runnable
        public final void run() {
            boolean zIsEmpty;
            boolean zIsEmpty2;
            e eVar = this.f5913a;
            eVar.getClass();
            l lVarE = l.e();
            String str = e.f5899j;
            lVarE.a(str, "Checking if commands are complete.");
            e.c();
            synchronized (eVar.f5906g) {
                try {
                    if (eVar.f5907h != null) {
                        l.e().a(str, "Removing command " + eVar.f5907h);
                        if (!((Intent) eVar.f5906g.remove(0)).equals(eVar.f5907h)) {
                            throw new IllegalStateException("Dequeue-d command is not the first.");
                        }
                        eVar.f5907h = null;
                    }
                    o oVar = ((X1.b) eVar.f5901b).f9327a;
                    P1.b bVar = eVar.f5905f;
                    synchronized (bVar.f5879c) {
                        zIsEmpty = bVar.f5878b.isEmpty();
                    }
                    if (zIsEmpty && eVar.f5906g.isEmpty()) {
                        synchronized (oVar.f8766d) {
                            zIsEmpty2 = oVar.f8763a.isEmpty();
                        }
                        if (zIsEmpty2) {
                            l.e().a(str, "No more commands & intents.");
                            SystemAlarmService systemAlarmService = eVar.f5908i;
                            if (systemAlarmService != null) {
                                systemAlarmService.a();
                            }
                        } else if (!eVar.f5906g.isEmpty()) {
                            eVar.d();
                        }
                    } else if (!eVar.f5906g.isEmpty()) {
                        eVar.d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public e(@NonNull Context context) {
        this(context, null, null);
    }

    public e(@NonNull Context context, q qVar, C c10) {
        Context applicationContext = context.getApplicationContext();
        this.f5900a = applicationContext;
        this.f5905f = new P1.b(applicationContext, new v());
        c10 = c10 == null ? C.b(context) : c10;
        this.f5904e = c10;
        this.f5902c = new z(c10.f4882b.f16048e);
        qVar = qVar == null ? c10.f4886f : qVar;
        this.f5903d = qVar;
        this.f5901b = c10.f4884d;
        qVar.a(this);
        this.f5906g = new ArrayList();
        this.f5907h = null;
    }

    public static void c() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    public final void a(int i10, @NonNull Intent intent) {
        l lVarE = l.e();
        String str = f5899j;
        lVarE.a(str, "Adding command " + intent + " (" + i10 + ")");
        c();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            l.e().h(str, "Unknown command. Ignoring");
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            c();
            synchronized (this.f5906g) {
                try {
                    Iterator it = this.f5906g.iterator();
                    while (it.hasNext()) {
                        if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) it.next()).getAction())) {
                            return;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        intent.putExtra("KEY_START_ID", i10);
        synchronized (this.f5906g) {
            try {
                boolean zIsEmpty = this.f5906g.isEmpty();
                this.f5906g.add(intent);
                if (zIsEmpty) {
                    d();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // N1.InterfaceC0917e
    public final void b(@NonNull k kVar, boolean z10) {
        X1.b.a aVar = ((X1.b) this.f5901b).f9329c;
        String str = P1.b.f5876e;
        Intent intent = new Intent(this.f5900a, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z10);
        P1.b.d(intent, kVar);
        aVar.execute(new b(this, intent, 0));
    }

    public final void d() {
        c();
        PowerManager.WakeLock wakeLockA = s.a(this.f5900a, "ProcessCommand");
        try {
            wakeLockA.acquire();
            this.f5904e.f4884d.a(new a());
        } finally {
            wakeLockA.release();
        }
    }
}
