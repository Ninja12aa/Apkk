package v2;

import android.accounts.Account;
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
import io.sentry.C1174q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import n.w0;
import t2.InterfaceC1708d;
import t2.InterfaceC1712h;
import t2.InterfaceC1713i;
import u.f0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: v2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1844f implements InterfaceC1708d {

    /* renamed from: x, reason: collision with root package name */
    public static final s2.d[] f13758x = new s2.d[0];

    /* renamed from: a, reason: collision with root package name */
    public volatile String f13759a;

    /* renamed from: b, reason: collision with root package name */
    public G1.p f13760b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f13761c;

    /* renamed from: d, reason: collision with root package name */
    public final C1838H f13762d;

    /* renamed from: e, reason: collision with root package name */
    public final y f13763e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f13764f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f13765g;

    /* renamed from: h, reason: collision with root package name */
    public u f13766h;

    /* renamed from: i, reason: collision with root package name */
    public InterfaceC1840b f13767i;
    public IInterface j;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f13768k;

    /* renamed from: l, reason: collision with root package name */
    public ServiceConnectionC1831A f13769l;

    /* renamed from: m, reason: collision with root package name */
    public int f13770m;

    /* renamed from: n, reason: collision with root package name */
    public final k f13771n;

    /* renamed from: o, reason: collision with root package name */
    public final k f13772o;

    /* renamed from: p, reason: collision with root package name */
    public final int f13773p;

    /* renamed from: q, reason: collision with root package name */
    public final String f13774q;

    /* renamed from: r, reason: collision with root package name */
    public volatile String f13775r;

    /* renamed from: s, reason: collision with root package name */
    public s2.b f13776s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13777t;

    /* renamed from: u, reason: collision with root package name */
    public volatile C1834D f13778u;

    /* renamed from: v, reason: collision with root package name */
    public final AtomicInteger f13779v;

    /* renamed from: w, reason: collision with root package name */
    public final Set f13780w;

    public AbstractC1844f(Context context, Looper looper, int i6, f0 f0Var, InterfaceC1712h interfaceC1712h, InterfaceC1713i interfaceC1713i, int i7) {
        C1838H a6 = C1838H.a(context);
        Object obj = s2.e.f12776c;
        v.g(interfaceC1712h);
        v.g(interfaceC1713i);
        k kVar = new k(interfaceC1712h);
        k kVar2 = new k(interfaceC1713i);
        String str = (String) f0Var.f13242Q;
        Object obj2 = s2.e.f12776c;
        this.f13759a = null;
        this.f13764f = new Object();
        this.f13765g = new Object();
        this.f13768k = new ArrayList();
        this.f13770m = 1;
        this.f13776s = null;
        this.f13777t = false;
        this.f13778u = null;
        this.f13779v = new AtomicInteger(0);
        v.h("Context must not be null", context);
        this.f13761c = context;
        v.h("Looper must not be null", looper);
        v.h("Supervisor must not be null", a6);
        this.f13762d = a6;
        this.f13763e = new y(this, looper);
        this.f13773p = i6;
        this.f13771n = kVar;
        this.f13772o = kVar2;
        this.f13774q = str;
        Set set = (Set) f0Var.f13240L;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.f13780w = set;
    }

    @Override // t2.InterfaceC1708d
    public final boolean a() {
        boolean z3;
        synchronized (this.f13764f) {
            if (this.f13770m == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        return z3;
    }

    @Override // t2.InterfaceC1708d
    public final void b(C1174q c1174q) {
        ((u2.t) c1174q.f10241H).f13566q.f13532n.post(new w0(4, c1174q));
    }

    @Override // t2.InterfaceC1708d
    public final Set c() {
        if (m()) {
            return this.f13780w;
        }
        return Collections.EMPTY_SET;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // t2.InterfaceC1708d
    public final void d(InterfaceC1845g interfaceC1845g, Set set) {
        String str;
        Bundle p6 = p();
        if (Build.VERSION.SDK_INT < 31) {
            str = this.f13775r;
        } else {
            str = this.f13775r;
        }
        String str2 = str;
        int i6 = this.f13773p;
        int i7 = s2.f.f12778a;
        Scope[] scopeArr = C1843e.h0;
        Bundle bundle = new Bundle();
        s2.d[] dVarArr = C1843e.f13743i0;
        C1843e c1843e = new C1843e(6, i6, i7, null, null, scopeArr, bundle, null, dVarArr, dVarArr, true, 0, false, str2);
        c1843e.f13747Q = this.f13761c.getPackageName();
        c1843e.f13750Z = p6;
        if (set != null) {
            c1843e.f13749Y = (Scope[]) set.toArray(new Scope[0]);
        }
        if (m()) {
            c1843e.f13751a0 = new Account("<<default account>>", "com.google");
            if (interfaceC1845g != 0) {
                c1843e.f13748X = ((H2.a) interfaceC1845g).f1415f;
            }
        }
        c1843e.f13752b0 = f13758x;
        c1843e.f13753c0 = o();
        if (v()) {
            c1843e.f13756f0 = true;
        }
        try {
            synchronized (this.f13765g) {
                try {
                    u uVar = this.f13766h;
                    if (uVar != null) {
                        uVar.c(new z(this, this.f13779v.get()), c1843e);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } finally {
                }
            }
        } catch (DeadObjectException e5) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e5);
            int i8 = this.f13779v.get();
            y yVar = this.f13763e;
            yVar.sendMessage(yVar.obtainMessage(6, i8, 3));
        } catch (RemoteException e6) {
            e = e6;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i9 = this.f13779v.get();
            C1832B c1832b = new C1832B(this, 8, null, null);
            y yVar2 = this.f13763e;
            yVar2.sendMessage(yVar2.obtainMessage(1, i9, -1, c1832b));
        } catch (SecurityException e7) {
            throw e7;
        } catch (RuntimeException e8) {
            e = e8;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i92 = this.f13779v.get();
            C1832B c1832b2 = new C1832B(this, 8, null, null);
            y yVar22 = this.f13763e;
            yVar22.sendMessage(yVar22.obtainMessage(1, i92, -1, c1832b2));
        }
    }

    @Override // t2.InterfaceC1708d
    public void e(String str) {
        this.f13759a = str;
        l();
    }

    @Override // t2.InterfaceC1708d
    public abstract int f();

    @Override // t2.InterfaceC1708d
    public final boolean g() {
        boolean z3;
        synchronized (this.f13764f) {
            int i6 = this.f13770m;
            z3 = true;
            if (i6 != 2 && i6 != 3) {
                z3 = false;
            }
        }
        return z3;
    }

    @Override // t2.InterfaceC1708d
    public final s2.d[] h() {
        C1834D c1834d = this.f13778u;
        if (c1834d == null) {
            return null;
        }
        return c1834d.f13710L;
    }

    @Override // t2.InterfaceC1708d
    public final void i() {
        if (a() && this.f13760b != null) {
        } else {
            throw new RuntimeException("Failed to connect when checking package");
        }
    }

    @Override // t2.InterfaceC1708d
    public final String j() {
        return this.f13759a;
    }

    @Override // t2.InterfaceC1708d
    public final void k(InterfaceC1840b interfaceC1840b) {
        this.f13767i = interfaceC1840b;
        x(2, null);
    }

    @Override // t2.InterfaceC1708d
    public final void l() {
        this.f13779v.incrementAndGet();
        ArrayList arrayList = this.f13768k;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i6 = 0; i6 < size; i6++) {
                    t tVar = (t) arrayList.get(i6);
                    synchronized (tVar) {
                        tVar.f13822a = null;
                    }
                }
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f13765g) {
            this.f13766h = null;
        }
        x(1, null);
    }

    @Override // t2.InterfaceC1708d
    public boolean m() {
        return false;
    }

    public abstract IInterface n(IBinder iBinder);

    public s2.d[] o() {
        return f13758x;
    }

    public Bundle p() {
        return new Bundle();
    }

    public final IInterface q() {
        IInterface iInterface;
        synchronized (this.f13764f) {
            try {
                if (this.f13770m != 5) {
                    if (a()) {
                        iInterface = this.j;
                        v.h("Client is connected but service is null", iInterface);
                    } else {
                        throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                    }
                } else {
                    throw new DeadObjectException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public abstract String r();

    public abstract String s();

    public boolean t() {
        if (f() >= 211700000) {
            return true;
        }
        return false;
    }

    public void u() {
        System.currentTimeMillis();
    }

    public boolean v() {
        return this instanceof A2.j;
    }

    public final /* synthetic */ boolean w(int i6, int i7, IInterface iInterface) {
        synchronized (this.f13764f) {
            try {
                if (this.f13770m != i6) {
                    return false;
                }
                x(i7, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void x(int i6, IInterface iInterface) {
        boolean z3;
        G1.p pVar;
        boolean z4 = false;
        if (i6 != 4) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (iInterface != null) {
            z4 = true;
        }
        if (z3 == z4) {
            synchronized (this.f13764f) {
                try {
                    this.f13770m = i6;
                    this.j = iInterface;
                    Bundle bundle = null;
                    if (i6 != 1) {
                        if (i6 != 2 && i6 != 3) {
                            if (i6 == 4) {
                                v.g(iInterface);
                                System.currentTimeMillis();
                            }
                        } else {
                            ServiceConnectionC1831A serviceConnectionC1831A = this.f13769l;
                            if (serviceConnectionC1831A != null && (pVar = this.f13760b) != null) {
                                String str = pVar.f1089c;
                                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 70 + "com.google.android.gms".length());
                                sb.append("Calling connect() while still connected, missing disconnect() for ");
                                sb.append(str);
                                sb.append(" on com.google.android.gms");
                                Log.e("GmsClient", sb.toString());
                                C1838H c1838h = this.f13762d;
                                String str2 = this.f13760b.f1089c;
                                v.g(str2);
                                this.f13760b.getClass();
                                if (this.f13774q == null) {
                                    this.f13761c.getClass();
                                }
                                boolean z6 = this.f13760b.f1088b;
                                c1838h.getClass();
                                c1838h.c(new C1835E(str2, z6), serviceConnectionC1831A);
                                this.f13779v.incrementAndGet();
                            }
                            ServiceConnectionC1831A serviceConnectionC1831A2 = new ServiceConnectionC1831A(this, this.f13779v.get());
                            this.f13769l = serviceConnectionC1831A2;
                            String s6 = s();
                            boolean t6 = t();
                            this.f13760b = new G1.p(2, s6, t6);
                            if (t6 && f() < 17895000) {
                                throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f13760b.f1089c)));
                            }
                            C1838H c1838h2 = this.f13762d;
                            String str3 = this.f13760b.f1089c;
                            v.g(str3);
                            this.f13760b.getClass();
                            String str4 = this.f13774q;
                            if (str4 == null) {
                                str4 = this.f13761c.getClass().getName();
                            }
                            s2.b b6 = c1838h2.b(new C1835E(str3, this.f13760b.f1088b), serviceConnectionC1831A2, str4);
                            if (!b6.b()) {
                                String str5 = this.f13760b.f1089c;
                                StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 34 + "com.google.android.gms".length());
                                sb2.append("unable to connect to service: ");
                                sb2.append(str5);
                                sb2.append(" on com.google.android.gms");
                                Log.w("GmsClient", sb2.toString());
                                int i7 = b6.f12765L;
                                if (i7 == -1) {
                                    i7 = 16;
                                }
                                if (b6.f12766M != null) {
                                    bundle = new Bundle();
                                    bundle.putParcelable("pendingIntent", b6.f12766M);
                                }
                                int i8 = this.f13779v.get();
                                C1833C c1833c = new C1833C(this, i7, bundle);
                                y yVar = this.f13763e;
                                yVar.sendMessage(yVar.obtainMessage(7, i8, -1, c1833c));
                            }
                        }
                    } else {
                        ServiceConnectionC1831A serviceConnectionC1831A3 = this.f13769l;
                        if (serviceConnectionC1831A3 != null) {
                            C1838H c1838h3 = this.f13762d;
                            String str6 = this.f13760b.f1089c;
                            v.g(str6);
                            this.f13760b.getClass();
                            if (this.f13774q == null) {
                                this.f13761c.getClass();
                            }
                            boolean z7 = this.f13760b.f1088b;
                            c1838h3.getClass();
                            c1838h3.c(new C1835E(str6, z7), serviceConnectionC1831A3);
                            this.f13769l = null;
                        }
                    }
                } finally {
                }
            }
            return;
        }
        throw new IllegalArgumentException();
    }
}
