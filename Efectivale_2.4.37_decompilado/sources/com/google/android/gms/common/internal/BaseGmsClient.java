package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import t1.c0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class BaseGmsClient {
    private boolean A;
    private volatile zzk B;
    protected AtomicInteger C;

    /* renamed from: a, reason: collision with root package name */
    private int f7368a;

    /* renamed from: b, reason: collision with root package name */
    private long f7369b;

    /* renamed from: c, reason: collision with root package name */
    private long f7370c;

    /* renamed from: d, reason: collision with root package name */
    private int f7371d;

    /* renamed from: e, reason: collision with root package name */
    private long f7372e;

    /* renamed from: f, reason: collision with root package name */
    private volatile String f7373f;

    /* renamed from: g, reason: collision with root package name */
    x f7374g;

    /* renamed from: h, reason: collision with root package name */
    private final Context f7375h;

    /* renamed from: i, reason: collision with root package name */
    private final Looper f7376i;

    /* renamed from: j, reason: collision with root package name */
    private final c f7377j;

    /* renamed from: k, reason: collision with root package name */
    private final com.google.android.gms.common.b f7378k;

    /* renamed from: l, reason: collision with root package name */
    final Handler f7379l;

    /* renamed from: m, reason: collision with root package name */
    private final Object f7380m;

    /* renamed from: n, reason: collision with root package name */
    private final Object f7381n;

    /* renamed from: o, reason: collision with root package name */
    private IGmsServiceBroker f7382o;

    /* renamed from: p, reason: collision with root package name */
    protected ConnectionProgressReportCallbacks f7383p;

    /* renamed from: q, reason: collision with root package name */
    private IInterface f7384q;

    /* renamed from: r, reason: collision with root package name */
    private final ArrayList f7385r;

    /* renamed from: s, reason: collision with root package name */
    private o f7386s;

    /* renamed from: t, reason: collision with root package name */
    private int f7387t;

    /* renamed from: u, reason: collision with root package name */
    private final BaseConnectionCallbacks f7388u;

    /* renamed from: v, reason: collision with root package name */
    private final BaseOnConnectionFailedListener f7389v;

    /* renamed from: w, reason: collision with root package name */
    private final int f7390w;

    /* renamed from: x, reason: collision with root package name */
    private final String f7391x;

    /* renamed from: y, reason: collision with root package name */
    private volatile String f7392y;

    /* renamed from: z, reason: collision with root package name */
    private ConnectionResult f7393z;
    private static final Feature[] E = new Feature[0];
    public static final String[] D = {"service_esmobile", "service_googleme"};

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @KeepForSdk
    /* loaded from: classes.dex */
    public interface BaseConnectionCallbacks {
        void onConnected(Bundle bundle);

        void onConnectionSuspended(int i6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @KeepForSdk
    /* loaded from: classes.dex */
    public interface BaseOnConnectionFailedListener {
        void onConnectionFailed(ConnectionResult connectionResult);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @KeepForSdk
    /* loaded from: classes.dex */
    public interface ConnectionProgressReportCallbacks {
        void a(ConnectionResult connectionResult);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @KeepForSdk
    /* loaded from: classes.dex */
    public interface SignOutCallbacks {
        void a();
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    protected class a implements ConnectionProgressReportCallbacks {
        public a() {
        }

        @Override // com.google.android.gms.common.internal.BaseGmsClient.ConnectionProgressReportCallbacks
        public final void a(ConnectionResult connectionResult) {
            if (connectionResult.x0()) {
                BaseGmsClient baseGmsClient = BaseGmsClient.this;
                baseGmsClient.e(null, baseGmsClient.H());
            } else if (BaseGmsClient.this.f7389v != null) {
                BaseGmsClient.this.f7389v.onConnectionFailed(connectionResult);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BaseGmsClient(Context context, Looper looper, int i6, BaseConnectionCallbacks baseConnectionCallbacks, BaseOnConnectionFailedListener baseOnConnectionFailedListener, String str) {
        this(context, looper, r3, r4, i6, baseConnectionCallbacks, baseOnConnectionFailedListener, str);
        c a7 = c.a(context);
        com.google.android.gms.common.b h6 = com.google.android.gms.common.b.h();
        t1.e.m(baseConnectionCallbacks);
        t1.e.m(baseOnConnectionFailedListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void h0(BaseGmsClient baseGmsClient, zzk zzkVar) {
        RootTelemetryConfiguration y02;
        baseGmsClient.B = zzkVar;
        if (baseGmsClient.X()) {
            ConnectionTelemetryConfiguration connectionTelemetryConfiguration = zzkVar.f7495g;
            t1.f b7 = t1.f.b();
            if (connectionTelemetryConfiguration == null) {
                y02 = null;
            } else {
                y02 = connectionTelemetryConfiguration.y0();
            }
            b7.c(y02);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void i0(BaseGmsClient baseGmsClient, int i6) {
        int i7;
        int i8;
        synchronized (baseGmsClient.f7380m) {
            i7 = baseGmsClient.f7387t;
        }
        if (i7 == 3) {
            baseGmsClient.A = true;
            i8 = 5;
        } else {
            i8 = 4;
        }
        Handler handler = baseGmsClient.f7379l;
        handler.sendMessage(handler.obtainMessage(i8, baseGmsClient.C.get(), 16));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ boolean l0(BaseGmsClient baseGmsClient, int i6, int i7, IInterface iInterface) {
        synchronized (baseGmsClient.f7380m) {
            try {
                if (baseGmsClient.f7387t != i6) {
                    return false;
                }
                baseGmsClient.n0(i7, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ boolean m0(BaseGmsClient baseGmsClient) {
        if (baseGmsClient.A || TextUtils.isEmpty(baseGmsClient.J()) || TextUtils.isEmpty(baseGmsClient.G())) {
            return false;
        }
        try {
            Class.forName(baseGmsClient.J());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n0(int i6, IInterface iInterface) {
        boolean z6;
        boolean z7;
        x xVar;
        x xVar2;
        boolean z8 = false;
        if (i6 != 4) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (iInterface == null) {
            z7 = false;
        } else {
            z7 = true;
        }
        if (z6 == z7) {
            z8 = true;
        }
        t1.e.a(z8);
        synchronized (this.f7380m) {
            try {
                this.f7387t = i6;
                this.f7384q = iInterface;
                if (i6 != 1) {
                    if (i6 != 2 && i6 != 3) {
                        if (i6 == 4) {
                            t1.e.m(iInterface);
                            P(iInterface);
                        }
                    } else {
                        o oVar = this.f7386s;
                        if (oVar != null && (xVar2 = this.f7374g) != null) {
                            Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + xVar2.b() + " on " + xVar2.a());
                            c cVar = this.f7377j;
                            String b7 = this.f7374g.b();
                            t1.e.m(b7);
                            cVar.d(b7, this.f7374g.a(), 4225, oVar, c0(), this.f7374g.c());
                            this.C.incrementAndGet();
                        }
                        o oVar2 = new o(this, this.C.get());
                        this.f7386s = oVar2;
                        if (this.f7387t == 3 && G() != null) {
                            xVar = new x(D().getPackageName(), G(), true, 4225, false);
                        } else {
                            xVar = new x(L(), K(), false, 4225, N());
                        }
                        this.f7374g = xVar;
                        if (xVar.c() && o() < 17895000) {
                            throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f7374g.b())));
                        }
                        c cVar2 = this.f7377j;
                        String b8 = this.f7374g.b();
                        t1.e.m(b8);
                        if (!cVar2.e(new c0(b8, this.f7374g.a(), 4225, this.f7374g.c()), oVar2, c0(), B())) {
                            Log.w("GmsClient", "unable to connect to service: " + this.f7374g.b() + " on " + this.f7374g.a());
                            j0(16, null, this.C.get());
                        }
                    }
                } else {
                    o oVar3 = this.f7386s;
                    if (oVar3 != null) {
                        c cVar3 = this.f7377j;
                        String b9 = this.f7374g.b();
                        t1.e.m(b9);
                        cVar3.d(b9, this.f7374g.a(), 4225, oVar3, c0(), this.f7374g.c());
                        this.f7386s = null;
                    }
                }
            } finally {
            }
        }
    }

    public Feature[] A() {
        return E;
    }

    protected Executor B() {
        return null;
    }

    public Bundle C() {
        return null;
    }

    public final Context D() {
        return this.f7375h;
    }

    public int E() {
        return this.f7390w;
    }

    protected Bundle F() {
        return new Bundle();
    }

    protected String G() {
        return null;
    }

    protected Set H() {
        return Collections.EMPTY_SET;
    }

    public final IInterface I() {
        IInterface iInterface;
        synchronized (this.f7380m) {
            try {
                if (this.f7387t != 5) {
                    w();
                    iInterface = this.f7384q;
                    t1.e.n(iInterface, "Client is connected but service is null");
                } else {
                    throw new DeadObjectException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract String J();

    protected abstract String K();

    protected String L() {
        return "com.google.android.gms";
    }

    public ConnectionTelemetryConfiguration M() {
        zzk zzkVar = this.B;
        if (zzkVar == null) {
            return null;
        }
        return zzkVar.f7495g;
    }

    protected boolean N() {
        if (o() >= 211700000) {
            return true;
        }
        return false;
    }

    public boolean O() {
        if (this.B != null) {
            return true;
        }
        return false;
    }

    protected void P(IInterface iInterface) {
        this.f7370c = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void Q(ConnectionResult connectionResult) {
        this.f7371d = connectionResult.t0();
        this.f7372e = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void R(int i6) {
        this.f7368a = i6;
        this.f7369b = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void S(int i6, IBinder iBinder, Bundle bundle, int i7) {
        this.f7379l.sendMessage(this.f7379l.obtainMessage(1, i7, -1, new p(this, i6, iBinder, bundle)));
    }

    public boolean T() {
        return false;
    }

    public void U(String str) {
        this.f7392y = str;
    }

    public void V(int i6) {
        this.f7379l.sendMessage(this.f7379l.obtainMessage(6, this.C.get(), i6));
    }

    protected void W(ConnectionProgressReportCallbacks connectionProgressReportCallbacks, int i6, PendingIntent pendingIntent) {
        t1.e.n(connectionProgressReportCallbacks, "Connection progress callbacks cannot be null.");
        this.f7383p = connectionProgressReportCallbacks;
        this.f7379l.sendMessage(this.f7379l.obtainMessage(3, this.C.get(), i6, pendingIntent));
    }

    public boolean X() {
        return false;
    }

    public boolean a() {
        boolean z6;
        synchronized (this.f7380m) {
            if (this.f7387t == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
        }
        return z6;
    }

    public boolean c() {
        return false;
    }

    protected final String c0() {
        String str = this.f7391x;
        if (str == null) {
            return this.f7375h.getClass().getName();
        }
        return str;
    }

    public void e(IAccountAccessor iAccountAccessor, Set set) {
        Bundle F = F();
        String str = this.f7392y;
        int i6 = com.google.android.gms.common.b.f7319a;
        Scope[] scopeArr = GetServiceRequest.f7405r;
        Bundle bundle = new Bundle();
        int i7 = this.f7390w;
        Feature[] featureArr = GetServiceRequest.f7406s;
        GetServiceRequest getServiceRequest = new GetServiceRequest(6, i7, i6, null, null, scopeArr, bundle, null, featureArr, featureArr, true, 0, false, str);
        getServiceRequest.f7410g = this.f7375h.getPackageName();
        getServiceRequest.f7413j = F;
        if (set != null) {
            getServiceRequest.f7412i = (Scope[]) set.toArray(new Scope[0]);
        }
        if (t()) {
            Account z6 = z();
            if (z6 == null) {
                z6 = new Account("<<default account>>", "com.google");
            }
            getServiceRequest.f7414k = z6;
            if (iAccountAccessor != null) {
                getServiceRequest.f7411h = iAccountAccessor.asBinder();
            }
        } else if (T()) {
            getServiceRequest.f7414k = z();
        }
        getServiceRequest.f7415l = E;
        getServiceRequest.f7416m = A();
        if (X()) {
            getServiceRequest.f7419p = true;
        }
        try {
            synchronized (this.f7381n) {
                try {
                    IGmsServiceBroker iGmsServiceBroker = this.f7382o;
                    if (iGmsServiceBroker != null) {
                        iGmsServiceBroker.v(new n(this, this.C.get()), getServiceRequest);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } finally {
                }
            }
        } catch (DeadObjectException e6) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e6);
            V(3);
        } catch (RemoteException e7) {
            e = e7;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            S(8, null, null, this.C.get());
        } catch (SecurityException e8) {
            throw e8;
        } catch (RuntimeException e9) {
            e = e9;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            S(8, null, null, this.C.get());
        }
    }

    public void f(String str) {
        this.f7373f = str;
        j();
    }

    public boolean g() {
        boolean z6;
        synchronized (this.f7380m) {
            int i6 = this.f7387t;
            z6 = true;
            if (i6 != 2 && i6 != 3) {
                z6 = false;
            }
        }
        return z6;
    }

    public String h() {
        x xVar;
        if (a() && (xVar = this.f7374g) != null) {
            return xVar.a();
        }
        throw new RuntimeException("Failed to connect when checking package");
    }

    public void i(ConnectionProgressReportCallbacks connectionProgressReportCallbacks) {
        t1.e.n(connectionProgressReportCallbacks, "Connection progress callbacks cannot be null.");
        this.f7383p = connectionProgressReportCallbacks;
        n0(2, null);
    }

    public void j() {
        this.C.incrementAndGet();
        synchronized (this.f7385r) {
            try {
                int size = this.f7385r.size();
                for (int i6 = 0; i6 < size; i6++) {
                    ((m) this.f7385r.get(i6)).d();
                }
                this.f7385r.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f7381n) {
            this.f7382o = null;
        }
        n0(1, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void j0(int i6, Bundle bundle, int i7) {
        this.f7379l.sendMessage(this.f7379l.obtainMessage(7, i7, -1, new q(this, i6, null)));
    }

    public void k(SignOutCallbacks signOutCallbacks) {
        signOutCallbacks.a();
    }

    public void l(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int i6;
        IInterface iInterface;
        IGmsServiceBroker iGmsServiceBroker;
        synchronized (this.f7380m) {
            i6 = this.f7387t;
            iInterface = this.f7384q;
        }
        synchronized (this.f7381n) {
            iGmsServiceBroker = this.f7382o;
        }
        printWriter.append((CharSequence) str).append("mConnectState=");
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        if (i6 != 5) {
                            printWriter.print("UNKNOWN");
                        } else {
                            printWriter.print("DISCONNECTING");
                        }
                    } else {
                        printWriter.print("CONNECTED");
                    }
                } else {
                    printWriter.print("LOCAL_CONNECTING");
                }
            } else {
                printWriter.print("REMOTE_CONNECTING");
            }
        } else {
            printWriter.print("DISCONNECTED");
        }
        printWriter.append(" mService=");
        if (iInterface == null) {
            printWriter.append("null");
        } else {
            printWriter.append((CharSequence) J()).append("@").append((CharSequence) Integer.toHexString(System.identityHashCode(iInterface.asBinder())));
        }
        printWriter.append(" mServiceBroker=");
        if (iGmsServiceBroker == null) {
            printWriter.println("null");
        } else {
            printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(iGmsServiceBroker.asBinder())));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.f7370c > 0) {
            PrintWriter append = printWriter.append((CharSequence) str).append("lastConnectedTime=");
            long j6 = this.f7370c;
            append.println(j6 + " " + simpleDateFormat.format(new Date(j6)));
        }
        if (this.f7369b > 0) {
            printWriter.append((CharSequence) str).append("lastSuspendedCause=");
            int i7 = this.f7368a;
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 3) {
                        printWriter.append((CharSequence) String.valueOf(i7));
                    } else {
                        printWriter.append("CAUSE_DEAD_OBJECT_EXCEPTION");
                    }
                } else {
                    printWriter.append("CAUSE_NETWORK_LOST");
                }
            } else {
                printWriter.append("CAUSE_SERVICE_DISCONNECTED");
            }
            PrintWriter append2 = printWriter.append(" lastSuspendedTime=");
            long j7 = this.f7369b;
            append2.println(j7 + " " + simpleDateFormat.format(new Date(j7)));
        }
        if (this.f7372e > 0) {
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) q1.b.a(this.f7371d));
            PrintWriter append3 = printWriter.append(" lastFailedTime=");
            long j8 = this.f7372e;
            append3.println(j8 + " " + simpleDateFormat.format(new Date(j8)));
        }
    }

    public boolean m() {
        return true;
    }

    public abstract int o();

    public final Feature[] p() {
        zzk zzkVar = this.B;
        if (zzkVar == null) {
            return null;
        }
        return zzkVar.f7493e;
    }

    public String r() {
        return this.f7373f;
    }

    public Intent s() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    public boolean t() {
        return false;
    }

    public void v() {
        int j6 = this.f7378k.j(this.f7375h, o());
        if (j6 != 0) {
            n0(1, null);
            W(new a(), j6, null);
        } else {
            i(new a());
        }
    }

    protected final void w() {
        if (a()) {
        } else {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract IInterface x(IBinder iBinder);

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean y() {
        return false;
    }

    public Account z() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BaseGmsClient(Context context, Looper looper, c cVar, com.google.android.gms.common.b bVar, int i6, BaseConnectionCallbacks baseConnectionCallbacks, BaseOnConnectionFailedListener baseOnConnectionFailedListener, String str) {
        this.f7373f = null;
        this.f7380m = new Object();
        this.f7381n = new Object();
        this.f7385r = new ArrayList();
        this.f7387t = 1;
        this.f7393z = null;
        this.A = false;
        this.B = null;
        this.C = new AtomicInteger(0);
        t1.e.n(context, "Context must not be null");
        this.f7375h = context;
        t1.e.n(looper, "Looper must not be null");
        this.f7376i = looper;
        t1.e.n(cVar, "Supervisor must not be null");
        this.f7377j = cVar;
        t1.e.n(bVar, "API availability must not be null");
        this.f7378k = bVar;
        this.f7379l = new l(this, looper);
        this.f7390w = i6;
        this.f7388u = baseConnectionCallbacks;
        this.f7389v = baseOnConnectionFailedListener;
        this.f7391x = str;
    }
}
