package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.zaj;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.locks.Lock;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b0 extends GoogleApiClient implements zabz {

    /* renamed from: b, reason: collision with root package name */
    private final Lock f7135b;

    /* renamed from: c, reason: collision with root package name */
    private final t1.r f7136c;

    /* renamed from: e, reason: collision with root package name */
    private final int f7138e;

    /* renamed from: f, reason: collision with root package name */
    private final Context f7139f;

    /* renamed from: g, reason: collision with root package name */
    private final Looper f7140g;

    /* renamed from: i, reason: collision with root package name */
    private volatile boolean f7142i;

    /* renamed from: j, reason: collision with root package name */
    private long f7143j;

    /* renamed from: k, reason: collision with root package name */
    private long f7144k;

    /* renamed from: l, reason: collision with root package name */
    private final z f7145l;

    /* renamed from: m, reason: collision with root package name */
    private final com.google.android.gms.common.a f7146m;

    /* renamed from: n, reason: collision with root package name */
    r1.n f7147n;

    /* renamed from: o, reason: collision with root package name */
    final Map f7148o;

    /* renamed from: p, reason: collision with root package name */
    Set f7149p;

    /* renamed from: q, reason: collision with root package name */
    final t1.c f7150q;

    /* renamed from: r, reason: collision with root package name */
    final Map f7151r;

    /* renamed from: s, reason: collision with root package name */
    final Api.a f7152s;

    /* renamed from: t, reason: collision with root package name */
    private final c f7153t;

    /* renamed from: u, reason: collision with root package name */
    private final ArrayList f7154u;

    /* renamed from: v, reason: collision with root package name */
    private Integer f7155v;

    /* renamed from: w, reason: collision with root package name */
    Set f7156w;

    /* renamed from: x, reason: collision with root package name */
    final u0 f7157x;

    /* renamed from: y, reason: collision with root package name */
    private final zaj f7158y;

    /* renamed from: d, reason: collision with root package name */
    private zaca f7137d = null;

    /* renamed from: h, reason: collision with root package name */
    final Queue f7141h = new LinkedList();

    public b0(Context context, Lock lock, Looper looper, t1.c cVar, com.google.android.gms.common.a aVar, Api.a aVar2, Map map, List list, List list2, Map map2, int i6, int i7, ArrayList arrayList) {
        this.f7143j = true != a2.d.a() ? 120000L : 10000L;
        this.f7144k = 5000L;
        this.f7149p = new HashSet();
        this.f7153t = new c();
        this.f7155v = null;
        this.f7156w = null;
        y yVar = new y(this);
        this.f7158y = yVar;
        this.f7139f = context;
        this.f7135b = lock;
        this.f7136c = new t1.r(looper, yVar);
        this.f7140g = looper;
        this.f7145l = new z(this, looper);
        this.f7146m = aVar;
        this.f7138e = i6;
        if (i6 >= 0) {
            this.f7155v = Integer.valueOf(i7);
        }
        this.f7151r = map;
        this.f7148o = map2;
        this.f7154u = arrayList;
        this.f7157x = new u0();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f7136c.f((GoogleApiClient.ConnectionCallbacks) it.next());
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            this.f7136c.g((GoogleApiClient.OnConnectionFailedListener) it2.next());
        }
        this.f7150q = cVar;
        this.f7152s = aVar2;
    }

    public static int l(Iterable iterable, boolean z6) {
        Iterator it = iterable.iterator();
        boolean z7 = false;
        boolean z8 = false;
        while (it.hasNext()) {
            Api.Client client = (Api.Client) it.next();
            z7 |= client.t();
            z8 |= client.c();
        }
        if (z7) {
            if (z8 && z6) {
                return 2;
            }
            return 1;
        }
        return 3;
    }

    static String n(int i6) {
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    return "UNKNOWN";
                }
                return "SIGN_IN_MODE_NONE";
            }
            return "SIGN_IN_MODE_OPTIONAL";
        }
        return "SIGN_IN_MODE_REQUIRED";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void o(b0 b0Var) {
        b0Var.f7135b.lock();
        try {
            if (b0Var.f7142i) {
                b0Var.s();
            }
        } finally {
            b0Var.f7135b.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void p(b0 b0Var) {
        b0Var.f7135b.lock();
        try {
            if (b0Var.q()) {
                b0Var.s();
            }
        } finally {
            b0Var.f7135b.unlock();
        }
    }

    private final void r(int i6) {
        b0 b0Var;
        Integer num = this.f7155v;
        if (num == null) {
            this.f7155v = Integer.valueOf(i6);
        } else if (num.intValue() != i6) {
            throw new IllegalStateException("Cannot use sign-in mode: " + n(i6) + ". Mode was already set to " + n(this.f7155v.intValue()));
        }
        if (this.f7137d != null) {
            return;
        }
        boolean z6 = false;
        boolean z7 = false;
        for (Api.Client client : this.f7148o.values()) {
            z6 |= client.t();
            z7 |= client.c();
        }
        int intValue = this.f7155v.intValue();
        if (intValue != 1) {
            if (intValue != 2 || !z6) {
                b0Var = this;
            } else {
                this.f7137d = e.l(this.f7139f, this, this.f7135b, this.f7140g, this.f7146m, this.f7148o, this.f7150q, this.f7151r, this.f7152s, this.f7154u);
                return;
            }
        } else {
            b0Var = this;
            if (z6) {
                if (z7) {
                    throw new IllegalStateException("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                }
            } else {
                throw new IllegalStateException("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
            }
        }
        b0Var.f7137d = new e0(b0Var.f7139f, b0Var, b0Var.f7135b, b0Var.f7140g, b0Var.f7146m, b0Var.f7148o, b0Var.f7150q, b0Var.f7151r, b0Var.f7152s, b0Var.f7154u, this);
    }

    private final void s() {
        this.f7136c.b();
        ((zaca) t1.e.m(this.f7137d)).a();
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void a(Bundle bundle) {
        while (!this.f7141h.isEmpty()) {
            e((a) this.f7141h.remove());
        }
        this.f7136c.d(bundle);
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void b(int i6, boolean z6) {
        if (i6 == 1) {
            if (!z6 && !this.f7142i) {
                this.f7142i = true;
                if (this.f7147n == null && !a2.d.a()) {
                    try {
                        this.f7147n = this.f7146m.u(this.f7139f.getApplicationContext(), new a0(this));
                    } catch (SecurityException unused) {
                    }
                }
                z zVar = this.f7145l;
                zVar.sendMessageDelayed(zVar.obtainMessage(1), this.f7143j);
                z zVar2 = this.f7145l;
                zVar2.sendMessageDelayed(zVar2.obtainMessage(2), this.f7144k);
            }
            i6 = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) this.f7157x.f7282a.toArray(new BasePendingResult[0])) {
            basePendingResult.f(u0.f7281c);
        }
        this.f7136c.e(i6);
        this.f7136c.a();
        if (i6 == 2) {
            s();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void c(ConnectionResult connectionResult) {
        if (!this.f7146m.k(this.f7139f, connectionResult.t0())) {
            q();
        }
        if (!this.f7142i) {
            this.f7136c.c(connectionResult);
            this.f7136c.a();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void connect() {
        boolean z6;
        this.f7135b.lock();
        try {
            int i6 = 2;
            boolean z7 = false;
            if (this.f7138e >= 0) {
                if (this.f7155v != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                t1.e.r(z6, "Sign-in mode should have been set explicitly by auto-manage.");
            } else {
                Integer num = this.f7155v;
                if (num == null) {
                    this.f7155v = Integer.valueOf(l(this.f7148o.values(), false));
                } else if (num.intValue() == 2) {
                    throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
                }
            }
            int intValue = ((Integer) t1.e.m(this.f7155v)).intValue();
            this.f7135b.lock();
            try {
                if (intValue != 3 && intValue != 1) {
                    if (intValue != 2) {
                        i6 = intValue;
                        t1.e.b(z7, "Illegal sign-in mode: " + i6);
                        r(i6);
                        s();
                        this.f7135b.unlock();
                        return;
                    }
                } else {
                    i6 = intValue;
                }
                t1.e.b(z7, "Illegal sign-in mode: " + i6);
                r(i6);
                s();
                this.f7135b.unlock();
                return;
            } finally {
                this.f7135b.unlock();
            }
            z7 = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void d(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mContext=").println(this.f7139f);
        printWriter.append((CharSequence) str).append("mResuming=").print(this.f7142i);
        printWriter.append(" mWorkQueue.size()=").print(this.f7141h.size());
        printWriter.append(" mUnconsumedApiCalls.size()=").println(this.f7157x.f7282a.size());
        zaca zacaVar = this.f7137d;
        if (zacaVar != null) {
            zacaVar.e(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void disconnect() {
        Lock lock;
        this.f7135b.lock();
        try {
            this.f7157x.b();
            zaca zacaVar = this.f7137d;
            if (zacaVar != null) {
                zacaVar.d();
            }
            this.f7153t.c();
            for (a aVar : this.f7141h) {
                aVar.p(null);
                aVar.d();
            }
            this.f7141h.clear();
            if (this.f7137d == null) {
                lock = this.f7135b;
            } else {
                q();
                this.f7136c.a();
                lock = this.f7135b;
            }
            lock.unlock();
        } catch (Throwable th) {
            this.f7135b.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final a e(a aVar) {
        String str;
        Lock lock;
        Api r6 = aVar.r();
        boolean containsKey = this.f7148o.containsKey(aVar.s());
        if (r6 != null) {
            str = r6.d();
        } else {
            str = "the API";
        }
        t1.e.b(containsKey, "GoogleApiClient is not configured to use " + str + " required for this call.");
        this.f7135b.lock();
        try {
            zaca zacaVar = this.f7137d;
            if (zacaVar != null) {
                if (this.f7142i) {
                    this.f7141h.add(aVar);
                    while (!this.f7141h.isEmpty()) {
                        a aVar2 = (a) this.f7141h.remove();
                        this.f7157x.a(aVar2);
                        aVar2.a(Status.f7062k);
                    }
                    lock = this.f7135b;
                } else {
                    aVar = zacaVar.c(aVar);
                    lock = this.f7135b;
                }
                lock.unlock();
                return aVar;
            }
            throw new IllegalStateException("GoogleApiClient is not connected yet.");
        } catch (Throwable th) {
            this.f7135b.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final Api.Client f(Api.b bVar) {
        Api.Client client = (Api.Client) this.f7148o.get(bVar);
        t1.e.n(client, "Appropriate Api was not requested.");
        return client;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final Looper g() {
        return this.f7140g;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final boolean h() {
        zaca zacaVar = this.f7137d;
        if (zacaVar != null && zacaVar.b()) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void i(GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        this.f7136c.g(onConnectionFailedListener);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void j(GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        this.f7136c.h(onConnectionFailedListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String m() {
        StringWriter stringWriter = new StringWriter();
        d("", null, new PrintWriter(stringWriter), null);
        return stringWriter.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean q() {
        if (!this.f7142i) {
            return false;
        }
        this.f7142i = false;
        this.f7145l.removeMessages(2);
        this.f7145l.removeMessages(1);
        r1.n nVar = this.f7147n;
        if (nVar != null) {
            nVar.b();
            this.f7147n = null;
        }
        return true;
    }
}
