package com.google.android.gms.common.api.internal;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.TelemetryLoggingClient;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class b implements Handler.Callback {

    /* renamed from: p, reason: collision with root package name */
    public static final Status f7116p = new Status(4, "Sign-out occurred while this API call was in progress.");

    /* renamed from: q, reason: collision with root package name */
    private static final Status f7117q = new Status(4, "The user must be signed in to make this API call.");

    /* renamed from: r, reason: collision with root package name */
    private static final Object f7118r = new Object();

    /* renamed from: s, reason: collision with root package name */
    private static b f7119s;

    /* renamed from: c, reason: collision with root package name */
    private TelemetryData f7122c;

    /* renamed from: d, reason: collision with root package name */
    private TelemetryLoggingClient f7123d;

    /* renamed from: e, reason: collision with root package name */
    private final Context f7124e;

    /* renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.common.a f7125f;

    /* renamed from: g, reason: collision with root package name */
    private final t1.s f7126g;

    /* renamed from: n, reason: collision with root package name */
    private final Handler f7133n;

    /* renamed from: o, reason: collision with root package name */
    private volatile boolean f7134o;

    /* renamed from: a, reason: collision with root package name */
    private long f7120a = 10000;

    /* renamed from: b, reason: collision with root package name */
    private boolean f7121b = false;

    /* renamed from: h, reason: collision with root package name */
    private final AtomicInteger f7127h = new AtomicInteger(1);

    /* renamed from: i, reason: collision with root package name */
    private final AtomicInteger f7128i = new AtomicInteger(0);

    /* renamed from: j, reason: collision with root package name */
    private final Map f7129j = new ConcurrentHashMap(5, 0.75f, 1);

    /* renamed from: k, reason: collision with root package name */
    private i f7130k = null;

    /* renamed from: l, reason: collision with root package name */
    private final Set f7131l = new k.b();

    /* renamed from: m, reason: collision with root package name */
    private final Set f7132m = new k.b();

    private b(Context context, Looper looper, com.google.android.gms.common.a aVar) {
        this.f7134o = true;
        this.f7124e = context;
        f2.l lVar = new f2.l(looper, this);
        this.f7133n = lVar;
        this.f7125f = aVar;
        this.f7126g = new t1.s(aVar);
        if (a2.h.a(context)) {
            this.f7134o = false;
        }
        lVar.sendMessage(lVar.obtainMessage(6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Status f(r1.b bVar, ConnectionResult connectionResult) {
        return new Status(connectionResult, "API: " + bVar.b() + " is not available on this device. Connection failed with: " + String.valueOf(connectionResult));
    }

    private final k0 g(com.google.android.gms.common.api.a aVar) {
        r1.b e6 = aVar.e();
        k0 k0Var = (k0) this.f7129j.get(e6);
        if (k0Var == null) {
            k0Var = new k0(this, aVar);
            this.f7129j.put(e6, k0Var);
        }
        if (k0Var.I()) {
            this.f7132m.add(e6);
        }
        k0Var.A();
        return k0Var;
    }

    private final TelemetryLoggingClient h() {
        if (this.f7123d == null) {
            this.f7123d = t1.h.a(this.f7124e);
        }
        return this.f7123d;
    }

    private final void i() {
        TelemetryData telemetryData = this.f7122c;
        if (telemetryData != null) {
            if (telemetryData.t0() > 0 || d()) {
                h().a(telemetryData);
            }
            this.f7122c = null;
        }
    }

    private final void j(com.google.android.gms.tasks.d dVar, int i6, com.google.android.gms.common.api.a aVar) {
        p0 b7;
        if (i6 != 0 && (b7 = p0.b(this, i6, aVar.e())) != null) {
            com.google.android.gms.tasks.c a7 = dVar.a();
            final Handler handler = this.f7133n;
            handler.getClass();
            a7.c(new Executor() { // from class: r1.j
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    handler.post(runnable);
                }
            }, b7);
        }
    }

    public static b t(Context context) {
        b bVar;
        synchronized (f7118r) {
            try {
                if (f7119s == null) {
                    f7119s = new b(context.getApplicationContext(), com.google.android.gms.common.internal.c.b().getLooper(), com.google.android.gms.common.a.p());
                }
                bVar = f7119s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    public final void A(com.google.android.gms.common.api.a aVar, int i6, d dVar, com.google.android.gms.tasks.d dVar2, StatusExceptionMapper statusExceptionMapper) {
        j(dVar2, dVar.d(), aVar);
        w0 w0Var = new w0(i6, dVar, dVar2, statusExceptionMapper);
        Handler handler = this.f7133n;
        handler.sendMessage(handler.obtainMessage(4, new r1.p(w0Var, this.f7128i.get(), aVar)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void B(MethodInvocation methodInvocation, int i6, long j6, int i7) {
        Handler handler = this.f7133n;
        handler.sendMessage(handler.obtainMessage(18, new q0(methodInvocation, i6, j6, i7)));
    }

    public final void C(ConnectionResult connectionResult, int i6) {
        if (!e(connectionResult, i6)) {
            Handler handler = this.f7133n;
            handler.sendMessage(handler.obtainMessage(5, i6, 0, connectionResult));
        }
    }

    public final void D() {
        Handler handler = this.f7133n;
        handler.sendMessage(handler.obtainMessage(3));
    }

    public final void E(com.google.android.gms.common.api.a aVar) {
        Handler handler = this.f7133n;
        handler.sendMessage(handler.obtainMessage(7, aVar));
    }

    public final void a(i iVar) {
        synchronized (f7118r) {
            try {
                if (this.f7130k != iVar) {
                    this.f7130k = iVar;
                    this.f7131l.clear();
                }
                this.f7131l.addAll(iVar.t());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b(i iVar) {
        synchronized (f7118r) {
            try {
                if (this.f7130k == iVar) {
                    this.f7130k = null;
                    this.f7131l.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean d() {
        if (this.f7121b) {
            return false;
        }
        RootTelemetryConfiguration a7 = t1.f.b().a();
        if (a7 != null && !a7.v0()) {
            return false;
        }
        int a8 = this.f7126g.a(this.f7124e, 203400000);
        if (a8 != -1 && a8 != 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean e(ConnectionResult connectionResult, int i6) {
        return this.f7125f.z(this.f7124e, connectionResult, i6);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        r1.b bVar;
        r1.b bVar2;
        r1.b bVar3;
        r1.b bVar4;
        int i6 = message.what;
        long j6 = 300000;
        k0 k0Var = null;
        switch (i6) {
            case 1:
                if (true == ((Boolean) message.obj).booleanValue()) {
                    j6 = 10000;
                }
                this.f7120a = j6;
                this.f7133n.removeMessages(12);
                for (r1.b bVar5 : this.f7129j.keySet()) {
                    Handler handler = this.f7133n;
                    handler.sendMessageDelayed(handler.obtainMessage(12, bVar5), this.f7120a);
                }
                return true;
            case 2:
                android.support.v4.media.session.a.a(message.obj);
                throw null;
            case 3:
                for (k0 k0Var2 : this.f7129j.values()) {
                    k0Var2.z();
                    k0Var2.A();
                }
                return true;
            case 4:
            case 8:
            case 13:
                r1.p pVar = (r1.p) message.obj;
                k0 k0Var3 = (k0) this.f7129j.get(pVar.f14504c.e());
                if (k0Var3 == null) {
                    k0Var3 = g(pVar.f14504c);
                }
                if (k0Var3.I() && this.f7128i.get() != pVar.f14503b) {
                    pVar.f14502a.a(f7116p);
                    k0Var3.G();
                } else {
                    k0Var3.B(pVar.f14502a);
                }
                return true;
            case 5:
                int i7 = message.arg1;
                ConnectionResult connectionResult = (ConnectionResult) message.obj;
                Iterator it = this.f7129j.values().iterator();
                while (true) {
                    if (it.hasNext()) {
                        k0 k0Var4 = (k0) it.next();
                        if (k0Var4.o() == i7) {
                            k0Var = k0Var4;
                        }
                    }
                }
                if (k0Var != null) {
                    if (connectionResult.t0() == 13) {
                        k0.u(k0Var, new Status(17, "Error resolution was canceled by the user, original error message: " + this.f7125f.g(connectionResult.t0()) + ": " + connectionResult.u0()));
                    } else {
                        k0.u(k0Var, f(k0.s(k0Var), connectionResult));
                    }
                } else {
                    Log.wtf("GoogleApiManager", "Could not find API instance " + i7 + " while trying to fail enqueued calls.", new Exception());
                }
                return true;
            case 6:
                if (this.f7124e.getApplicationContext() instanceof Application) {
                    BackgroundDetector.c((Application) this.f7124e.getApplicationContext());
                    BackgroundDetector.b().a(new f0(this));
                    if (!BackgroundDetector.b().e(true)) {
                        this.f7120a = 300000L;
                    }
                }
                return true;
            case 7:
                g((com.google.android.gms.common.api.a) message.obj);
                return true;
            case 9:
                if (this.f7129j.containsKey(message.obj)) {
                    ((k0) this.f7129j.get(message.obj)).F();
                }
                return true;
            case 10:
                Iterator it2 = this.f7132m.iterator();
                while (it2.hasNext()) {
                    k0 k0Var5 = (k0) this.f7129j.remove((r1.b) it2.next());
                    if (k0Var5 != null) {
                        k0Var5.G();
                    }
                }
                this.f7132m.clear();
                return true;
            case 11:
                if (this.f7129j.containsKey(message.obj)) {
                    ((k0) this.f7129j.get(message.obj)).H();
                }
                return true;
            case 12:
                if (this.f7129j.containsKey(message.obj)) {
                    ((k0) this.f7129j.get(message.obj)).a();
                }
                return true;
            case 14:
                android.support.v4.media.session.a.a(message.obj);
                throw null;
            case 15:
                l0 l0Var = (l0) message.obj;
                Map map = this.f7129j;
                bVar = l0Var.f7242a;
                if (map.containsKey(bVar)) {
                    Map map2 = this.f7129j;
                    bVar2 = l0Var.f7242a;
                    k0.x((k0) map2.get(bVar2), l0Var);
                }
                return true;
            case 16:
                l0 l0Var2 = (l0) message.obj;
                Map map3 = this.f7129j;
                bVar3 = l0Var2.f7242a;
                if (map3.containsKey(bVar3)) {
                    Map map4 = this.f7129j;
                    bVar4 = l0Var2.f7242a;
                    k0.y((k0) map4.get(bVar4), l0Var2);
                }
                return true;
            case 17:
                i();
                return true;
            case 18:
                q0 q0Var = (q0) message.obj;
                if (q0Var.f7270c == 0) {
                    h().a(new TelemetryData(q0Var.f7269b, Arrays.asList(q0Var.f7268a)));
                } else {
                    TelemetryData telemetryData = this.f7122c;
                    if (telemetryData != null) {
                        List u02 = telemetryData.u0();
                        if (telemetryData.t0() == q0Var.f7269b && (u02 == null || u02.size() < q0Var.f7271d)) {
                            this.f7122c.v0(q0Var.f7268a);
                        } else {
                            this.f7133n.removeMessages(17);
                            i();
                        }
                    }
                    if (this.f7122c == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(q0Var.f7268a);
                        this.f7122c = new TelemetryData(q0Var.f7269b, arrayList);
                        Handler handler2 = this.f7133n;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), q0Var.f7270c);
                    }
                }
                return true;
            case 19:
                this.f7121b = false;
                return true;
            default:
                Log.w("GoogleApiManager", "Unknown message id: " + i6);
                return false;
        }
    }

    public final int k() {
        return this.f7127h.getAndIncrement();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final k0 s(r1.b bVar) {
        return (k0) this.f7129j.get(bVar);
    }

    public final void z(com.google.android.gms.common.api.a aVar, int i6, a aVar2) {
        v0 v0Var = new v0(i6, aVar2);
        Handler handler = this.f7133n;
        handler.sendMessage(handler.obtainMessage(4, new r1.p(v0Var, this.f7128i.get(), aVar)));
    }
}
