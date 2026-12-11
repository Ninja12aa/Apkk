package F2;

import android.accounts.Account;
import android.content.AttributionSource;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: F2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0129e {

    /* renamed from: y, reason: collision with root package name */
    public static final C2.d[] f1532y = new C2.d[0];

    /* renamed from: b, reason: collision with root package name */
    public P f1534b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f1535c;

    /* renamed from: d, reason: collision with root package name */
    public final O f1536d;

    /* renamed from: e, reason: collision with root package name */
    public final C2.g f1537e;

    /* renamed from: f, reason: collision with root package name */
    public final F f1538f;

    /* renamed from: i, reason: collision with root package name */
    public y f1541i;
    public InterfaceC0128d j;

    /* renamed from: k, reason: collision with root package name */
    public IInterface f1542k;

    /* renamed from: m, reason: collision with root package name */
    public H f1544m;

    /* renamed from: o, reason: collision with root package name */
    public final InterfaceC0126b f1546o;

    /* renamed from: p, reason: collision with root package name */
    public final InterfaceC0127c f1547p;

    /* renamed from: q, reason: collision with root package name */
    public final int f1548q;

    /* renamed from: r, reason: collision with root package name */
    public final String f1549r;

    /* renamed from: s, reason: collision with root package name */
    public volatile String f1550s;

    /* renamed from: t, reason: collision with root package name */
    public volatile J3.c f1551t;

    /* renamed from: a, reason: collision with root package name */
    public volatile String f1533a = null;

    /* renamed from: g, reason: collision with root package name */
    public final Object f1539g = new Object();

    /* renamed from: h, reason: collision with root package name */
    public final Object f1540h = new Object();

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f1543l = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    public int f1545n = 1;

    /* renamed from: u, reason: collision with root package name */
    public C2.b f1552u = null;

    /* renamed from: v, reason: collision with root package name */
    public boolean f1553v = false;

    /* renamed from: w, reason: collision with root package name */
    public volatile K f1554w = null;

    /* renamed from: x, reason: collision with root package name */
    public final AtomicInteger f1555x = new AtomicInteger(0);

    public AbstractC0129e(Context context, Looper looper, O o6, C2.g gVar, int i5, InterfaceC0126b interfaceC0126b, InterfaceC0127c interfaceC0127c, String str) {
        C.i(context, "Context must not be null");
        this.f1535c = context;
        C.i(looper, "Looper must not be null");
        C.i(o6, "Supervisor must not be null");
        this.f1536d = o6;
        C.i(gVar, "API availability must not be null");
        this.f1537e = gVar;
        this.f1538f = new F(this, looper);
        this.f1548q = i5;
        this.f1546o = interfaceC0126b;
        this.f1547p = interfaceC0127c;
        this.f1549r = str;
    }

    public abstract int a();

    public boolean b() {
        return false;
    }

    public final void c() {
        int c6 = this.f1537e.c(this.f1535c, a());
        if (c6 == 0) {
            this.j = new C0139o(this);
            w(2, null);
            return;
        }
        w(1, null);
        this.j = new C0139o(this);
        int i5 = this.f1555x.get();
        F f6 = this.f1538f;
        f6.sendMessage(f6.obtainMessage(3, i5, c6, null));
    }

    public abstract IInterface d(IBinder iBinder);

    public final void e() {
        this.f1555x.incrementAndGet();
        ArrayList arrayList = this.f1543l;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    x xVar = (x) arrayList.get(i5);
                    synchronized (xVar) {
                        xVar.f1625a = null;
                    }
                }
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f1540h) {
            this.f1541i = null;
        }
        w(1, null);
    }

    public final void f(String str) {
        this.f1533a = str;
        e();
    }

    public Account g() {
        return null;
    }

    public C2.d[] h() {
        return f1532y;
    }

    public final C2.d[] i() {
        K k6 = this.f1554w;
        if (k6 == null) {
            return null;
        }
        return k6.f1505T;
    }

    public Executor j() {
        return null;
    }

    public Bundle k() {
        return new Bundle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(InterfaceC0134j interfaceC0134j, Set set) {
        String attributionTag;
        String attributionTag2;
        Bundle k6 = k();
        if (Build.VERSION.SDK_INT < 31) {
            attributionTag2 = this.f1550s;
        } else if (this.f1551t == null) {
            attributionTag2 = this.f1550s;
        } else {
            AttributionSource attributionSource = (AttributionSource) this.f1551t.f2167T;
            if (attributionSource == null) {
                attributionTag2 = this.f1550s;
            } else {
                attributionTag = attributionSource.getAttributionTag();
                attributionTag2 = attributionTag == null ? this.f1550s : attributionSource.getAttributionTag();
            }
        }
        String str = attributionTag2;
        int i5 = this.f1548q;
        int i6 = C2.g.f821a;
        Scope[] scopeArr = C0132h.f1564g0;
        Bundle bundle = new Bundle();
        C2.d[] dVarArr = C0132h.f1565h0;
        C0132h c0132h = new C0132h(6, i5, i6, null, null, scopeArr, bundle, null, dVarArr, dVarArr, true, 0, false, str);
        c0132h.f1569V = this.f1535c.getPackageName();
        c0132h.f1572Y = k6;
        if (set != null) {
            c0132h.f1571X = (Scope[]) set.toArray(new Scope[0]);
        }
        if (b()) {
            Account g2 = g();
            if (g2 == null) {
                g2 = new Account("<<default account>>", "com.google");
            }
            c0132h.f1573Z = g2;
            if (interfaceC0134j != 0) {
                c0132h.f1570W = ((R2.a) interfaceC0134j).f2990d;
            }
        }
        c0132h.f1574a0 = f1532y;
        c0132h.f1575b0 = h();
        if (u()) {
            c0132h.f1578e0 = true;
        }
        try {
            synchronized (this.f1540h) {
                try {
                    y yVar = this.f1541i;
                    if (yVar != null) {
                        yVar.d(new G(this, this.f1555x.get()), c0132h);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (DeadObjectException e6) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e6);
            int i7 = this.f1555x.get();
            F f6 = this.f1538f;
            f6.sendMessage(f6.obtainMessage(6, i7, 3));
        } catch (RemoteException e7) {
            e = e7;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i8 = this.f1555x.get();
            I i9 = new I(this, 8, null, null);
            F f7 = this.f1538f;
            f7.sendMessage(f7.obtainMessage(1, i8, -1, i9));
        } catch (SecurityException e8) {
            throw e8;
        } catch (RuntimeException e9) {
            e = e9;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i82 = this.f1555x.get();
            I i92 = new I(this, 8, null, null);
            F f72 = this.f1538f;
            f72.sendMessage(f72.obtainMessage(1, i82, -1, i92));
        }
    }

    public Set m() {
        return Collections.EMPTY_SET;
    }

    public final IInterface n() {
        IInterface iInterface;
        synchronized (this.f1539g) {
            try {
                if (this.f1545n == 5) {
                    throw new DeadObjectException();
                }
                if (!r()) {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
                iInterface = this.f1542k;
                C.i(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public abstract String o();

    public abstract String p();

    public boolean q() {
        return a() >= 211700000;
    }

    public final boolean r() {
        boolean z2;
        synchronized (this.f1539g) {
            z2 = this.f1545n == 4;
        }
        return z2;
    }

    public final boolean s() {
        boolean z2;
        synchronized (this.f1539g) {
            int i5 = this.f1545n;
            z2 = true;
            if (i5 != 2 && i5 != 3) {
                z2 = false;
            }
        }
        return z2;
    }

    public void t() {
        System.currentTimeMillis();
    }

    public boolean u() {
        return this instanceof J2.g;
    }

    public final /* synthetic */ boolean v(int i5, int i6, IInterface iInterface) {
        synchronized (this.f1539g) {
            try {
                if (this.f1545n != i5) {
                    return false;
                }
                w(i6, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void w(int i5, IInterface iInterface) {
        P p6;
        C.a((i5 == 4) == (iInterface != null));
        synchronized (this.f1539g) {
            try {
                this.f1545n = i5;
                this.f1542k = iInterface;
                Bundle bundle = null;
                if (i5 == 1) {
                    H h6 = this.f1544m;
                    if (h6 != null) {
                        O o6 = this.f1536d;
                        String str = this.f1534b.f1529b;
                        C.h(str);
                        this.f1534b.getClass();
                        if (this.f1549r == null) {
                            this.f1535c.getClass();
                        }
                        o6.c(str, h6, this.f1534b.f1530c);
                        this.f1544m = null;
                    }
                } else if (i5 == 2 || i5 == 3) {
                    H h7 = this.f1544m;
                    if (h7 != null && (p6 = this.f1534b) != null) {
                        String str2 = p6.f1529b;
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 70 + "com.google.android.gms".length());
                        sb.append("Calling connect() while still connected, missing disconnect() for ");
                        sb.append(str2);
                        sb.append(" on com.google.android.gms");
                        Log.e("GmsClient", sb.toString());
                        O o7 = this.f1536d;
                        String str3 = this.f1534b.f1529b;
                        C.h(str3);
                        this.f1534b.getClass();
                        if (this.f1549r == null) {
                            this.f1535c.getClass();
                        }
                        o7.c(str3, h7, this.f1534b.f1530c);
                        this.f1555x.incrementAndGet();
                    }
                    H h8 = new H(this, this.f1555x.get());
                    this.f1544m = h8;
                    String p7 = p();
                    boolean q2 = q();
                    this.f1534b = new P(0, p7, q2);
                    if (q2 && a() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f1534b.f1529b)));
                    }
                    O o8 = this.f1536d;
                    String str4 = this.f1534b.f1529b;
                    C.h(str4);
                    this.f1534b.getClass();
                    String str5 = this.f1549r;
                    if (str5 == null) {
                        str5 = this.f1535c.getClass().getName();
                    }
                    C2.b b2 = o8.b(new L(str4, this.f1534b.f1530c), h8, str5, j());
                    if (!(b2.f807T == 0)) {
                        String str6 = this.f1534b.f1529b;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 34 + "com.google.android.gms".length());
                        sb2.append("unable to connect to service: ");
                        sb2.append(str6);
                        sb2.append(" on com.google.android.gms");
                        Log.w("GmsClient", sb2.toString());
                        int i6 = b2.f807T;
                        if (i6 == -1) {
                            i6 = 16;
                        }
                        if (b2.f808U != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", b2.f808U);
                        }
                        int i7 = this.f1555x.get();
                        J j = new J(this, i6, bundle);
                        F f6 = this.f1538f;
                        f6.sendMessage(f6.obtainMessage(7, i7, -1, j));
                    }
                } else if (i5 == 4) {
                    C.h(iInterface);
                    System.currentTimeMillis();
                }
            } finally {
            }
        }
    }
}
