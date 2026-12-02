package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.signin.internal.zak;
import com.google.android.gms.signin.zae;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.locks.Lock;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class w implements zabf {

    /* renamed from: a, reason: collision with root package name */
    private final e0 f7286a;

    /* renamed from: b, reason: collision with root package name */
    private final Lock f7287b;

    /* renamed from: c, reason: collision with root package name */
    private final Context f7288c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.common.b f7289d;

    /* renamed from: e, reason: collision with root package name */
    private ConnectionResult f7290e;

    /* renamed from: f, reason: collision with root package name */
    private int f7291f;

    /* renamed from: h, reason: collision with root package name */
    private int f7293h;

    /* renamed from: k, reason: collision with root package name */
    private zae f7296k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f7297l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f7298m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f7299n;

    /* renamed from: o, reason: collision with root package name */
    private IAccountAccessor f7300o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f7301p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f7302q;

    /* renamed from: r, reason: collision with root package name */
    private final t1.c f7303r;

    /* renamed from: s, reason: collision with root package name */
    private final Map f7304s;

    /* renamed from: t, reason: collision with root package name */
    private final Api.a f7305t;

    /* renamed from: g, reason: collision with root package name */
    private int f7292g = 0;

    /* renamed from: i, reason: collision with root package name */
    private final Bundle f7294i = new Bundle();

    /* renamed from: j, reason: collision with root package name */
    private final Set f7295j = new HashSet();

    /* renamed from: u, reason: collision with root package name */
    private final ArrayList f7306u = new ArrayList();

    public w(e0 e0Var, t1.c cVar, Map map, com.google.android.gms.common.b bVar, Api.a aVar, Lock lock, Context context) {
        this.f7286a = e0Var;
        this.f7303r = cVar;
        this.f7304s = map;
        this.f7289d = bVar;
        this.f7305t = aVar;
        this.f7287b = lock;
        this.f7288c = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void A(w wVar, zak zakVar) {
        if (!wVar.n(0)) {
            return;
        }
        ConnectionResult t02 = zakVar.t0();
        if (t02.x0()) {
            zav zavVar = (zav) t1.e.m(zakVar.u0());
            ConnectionResult t03 = zavVar.t0();
            if (!t03.x0()) {
                String valueOf = String.valueOf(t03);
                Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                wVar.k(t03);
                return;
            }
            wVar.f7299n = true;
            wVar.f7300o = (IAccountAccessor) t1.e.m(zavVar.u0());
            wVar.f7301p = zavVar.v0();
            wVar.f7302q = zavVar.w0();
            wVar.m();
            return;
        }
        if (wVar.p(t02)) {
            wVar.h();
            wVar.m();
        } else {
            wVar.k(t02);
        }
    }

    private final void I() {
        ArrayList arrayList = this.f7306u;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((Future) arrayList.get(i6)).cancel(true);
        }
        this.f7306u.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        this.f7298m = false;
        this.f7286a.f7202q.f7149p = Collections.EMPTY_SET;
        for (Api.b bVar : this.f7295j) {
            if (!this.f7286a.f7195j.containsKey(bVar)) {
                this.f7286a.f7195j.put(bVar, new ConnectionResult(17, null));
            }
        }
    }

    private final void i(boolean z6) {
        zae zaeVar = this.f7296k;
        if (zaeVar != null) {
            if (zaeVar.a() && z6) {
                zaeVar.b();
            }
            zaeVar.j();
            this.f7300o = null;
        }
    }

    private final void j() {
        Bundle bundle;
        this.f7286a.h();
        r1.i.a().execute(new m(this));
        zae zaeVar = this.f7296k;
        if (zaeVar != null) {
            if (this.f7301p) {
                zaeVar.q((IAccountAccessor) t1.e.m(this.f7300o), this.f7302q);
            }
            i(false);
        }
        Iterator it = this.f7286a.f7195j.keySet().iterator();
        while (it.hasNext()) {
            ((Api.Client) t1.e.m((Api.Client) this.f7286a.f7194i.get((Api.b) it.next()))).j();
        }
        if (this.f7294i.isEmpty()) {
            bundle = null;
        } else {
            bundle = this.f7294i;
        }
        this.f7286a.f7203r.a(bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k(ConnectionResult connectionResult) {
        I();
        i(!connectionResult.w0());
        this.f7286a.j(connectionResult);
        this.f7286a.f7203r.c(connectionResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(ConnectionResult connectionResult, Api api, boolean z6) {
        int b7 = api.c().b();
        if ((!z6 || connectionResult.w0() || this.f7289d.c(connectionResult.t0()) != null) && (this.f7290e == null || b7 < this.f7291f)) {
            this.f7290e = connectionResult;
            this.f7291f = b7;
        }
        this.f7286a.f7195j.put(api.b(), connectionResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        if (this.f7293h == 0) {
            if (!this.f7298m || this.f7299n) {
                ArrayList arrayList = new ArrayList();
                this.f7292g = 1;
                this.f7293h = this.f7286a.f7194i.size();
                for (Api.b bVar : this.f7286a.f7194i.keySet()) {
                    if (this.f7286a.f7195j.containsKey(bVar)) {
                        if (o()) {
                            j();
                        }
                    } else {
                        arrayList.add((Api.Client) this.f7286a.f7194i.get(bVar));
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.f7306u.add(r1.i.a().submit(new r(this, arrayList)));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean n(int i6) {
        if (this.f7292g != i6) {
            Log.w("GACConnecting", this.f7286a.f7202q.m());
            Log.w("GACConnecting", "Unexpected callback in ".concat(toString()));
            Log.w("GACConnecting", "mRemainingConnections=" + this.f7293h);
            Log.e("GACConnecting", "GoogleApiClient connecting is in step " + q(this.f7292g) + " but received callback for step " + q(i6), new Exception());
            k(new ConnectionResult(8, null));
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean o() {
        int i6 = this.f7293h - 1;
        this.f7293h = i6;
        if (i6 > 0) {
            return false;
        }
        if (i6 < 0) {
            Log.w("GACConnecting", this.f7286a.f7202q.m());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            k(new ConnectionResult(8, null));
            return false;
        }
        ConnectionResult connectionResult = this.f7290e;
        if (connectionResult != null) {
            this.f7286a.f7201p = this.f7291f;
            k(connectionResult);
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean p(ConnectionResult connectionResult) {
        if (this.f7297l && !connectionResult.w0()) {
            return true;
        }
        return false;
    }

    private static final String q(int i6) {
        if (i6 != 0) {
            return "STEP_GETTING_REMOTE_SERVICE";
        }
        return "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ Set x(w wVar) {
        t1.c cVar = wVar.f7303r;
        if (cVar == null) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet(cVar.e());
        Map i6 = wVar.f7303r.i();
        for (Api api : i6.keySet()) {
            if (!wVar.f7286a.f7195j.containsKey(api.b())) {
                android.support.v4.media.session.a.a(i6.get(api));
                throw null;
            }
        }
        return hashSet;
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void a(Bundle bundle) {
        if (n(1)) {
            if (bundle != null) {
                this.f7294i.putAll(bundle);
            }
            if (o()) {
                j();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void c(ConnectionResult connectionResult, Api api, boolean z6) {
        if (n(1)) {
            l(connectionResult, api, z6);
            if (o()) {
                j();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void d(int i6) {
        k(new ConnectionResult(8, null));
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [com.google.android.gms.common.api.Api$Client, com.google.android.gms.signin.zae] */
    @Override // com.google.android.gms.common.api.internal.zabf
    public final void e() {
        boolean z6;
        this.f7286a.f7195j.clear();
        this.f7298m = false;
        r1.g gVar = null;
        this.f7290e = null;
        this.f7292g = 0;
        this.f7297l = true;
        this.f7299n = false;
        this.f7301p = false;
        HashMap hashMap = new HashMap();
        boolean z7 = false;
        for (Api api : this.f7304s.keySet()) {
            Api.Client client = (Api.Client) t1.e.m((Api.Client) this.f7286a.f7194i.get(api.b()));
            if (api.c().b() == 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            z7 |= z6;
            boolean booleanValue = ((Boolean) this.f7304s.get(api)).booleanValue();
            if (client.t()) {
                this.f7298m = true;
                if (booleanValue) {
                    this.f7295j.add(api.b());
                } else {
                    this.f7297l = false;
                }
            }
            hashMap.put(client, new n(this, api, booleanValue));
        }
        if (z7) {
            this.f7298m = false;
        }
        if (this.f7298m) {
            t1.e.m(this.f7303r);
            t1.e.m(this.f7305t);
            this.f7303r.j(Integer.valueOf(System.identityHashCode(this.f7286a.f7202q)));
            u uVar = new u(this, gVar);
            Api.a aVar = this.f7305t;
            Context context = this.f7288c;
            Looper g6 = this.f7286a.f7202q.g();
            t1.c cVar = this.f7303r;
            this.f7296k = aVar.c(context, g6, cVar, cVar.f(), uVar, uVar);
        }
        this.f7293h = this.f7286a.f7194i.size();
        this.f7306u.add(r1.i.a().submit(new q(this, hashMap)));
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final boolean f() {
        I();
        i(true);
        this.f7286a.j(null);
        return true;
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final a g(a aVar) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void b() {
    }
}
