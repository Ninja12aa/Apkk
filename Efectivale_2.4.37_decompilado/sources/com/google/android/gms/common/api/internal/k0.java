package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.ListenerHolder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class k0 implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener, zau {

    /* renamed from: e */
    private final Api.Client f7228e;

    /* renamed from: f */
    private final r1.b f7229f;

    /* renamed from: g */
    private final h f7230g;

    /* renamed from: j */
    private final int f7233j;

    /* renamed from: k */
    private final r1.s f7234k;

    /* renamed from: l */
    private boolean f7235l;

    /* renamed from: p */
    final /* synthetic */ b f7239p;

    /* renamed from: b */
    private final Queue f7227b = new LinkedList();

    /* renamed from: h */
    private final Set f7231h = new HashSet();

    /* renamed from: i */
    private final Map f7232i = new HashMap();

    /* renamed from: m */
    private final List f7236m = new ArrayList();

    /* renamed from: n */
    private ConnectionResult f7237n = null;

    /* renamed from: o */
    private int f7238o = 0;

    public k0(b bVar, com.google.android.gms.common.api.a aVar) {
        Handler handler;
        Context context;
        Handler handler2;
        this.f7239p = bVar;
        handler = bVar.f7133n;
        Api.Client i6 = aVar.i(handler.getLooper(), this);
        this.f7228e = i6;
        this.f7229f = aVar.e();
        this.f7230g = new h();
        this.f7233j = aVar.h();
        if (i6.t()) {
            context = bVar.f7124e;
            handler2 = bVar.f7133n;
            this.f7234k = aVar.j(context, handler2);
            return;
        }
        this.f7234k = null;
    }

    private final Feature b(Feature[] featureArr) {
        if (featureArr != null && featureArr.length != 0) {
            Feature[] p6 = this.f7228e.p();
            if (p6 == null) {
                p6 = new Feature[0];
            }
            k.a aVar = new k.a(p6.length);
            for (Feature feature : p6) {
                aVar.put(feature.t0(), Long.valueOf(feature.u0()));
            }
            for (Feature feature2 : featureArr) {
                Long l6 = (Long) aVar.get(feature2.t0());
                if (l6 == null || l6.longValue() < feature2.u0()) {
                    return feature2;
                }
            }
        }
        return null;
    }

    private final void c(ConnectionResult connectionResult) {
        Iterator it = this.f7231h.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.a.a(it.next());
            if (t1.d.a(connectionResult, ConnectionResult.f7021h)) {
                this.f7228e.h();
            }
            throw null;
        }
        this.f7231h.clear();
    }

    public final void d(Status status) {
        Handler handler;
        handler = this.f7239p.f7133n;
        t1.e.d(handler);
        e(status, null, false);
    }

    private final void e(Status status, Exception exc, boolean z6) {
        Handler handler;
        boolean z7;
        handler = this.f7239p.f7133n;
        t1.e.d(handler);
        boolean z8 = true;
        if (status != null) {
            z7 = false;
        } else {
            z7 = true;
        }
        if (exc != null) {
            z8 = false;
        }
        if (z7 != z8) {
            Iterator it = this.f7227b.iterator();
            while (it.hasNext()) {
                y0 y0Var = (y0) it.next();
                if (!z6 || y0Var.f7313a == 2) {
                    if (status != null) {
                        y0Var.a(status);
                    } else {
                        y0Var.b(exc);
                    }
                    it.remove();
                }
            }
            return;
        }
        throw new IllegalArgumentException("Status XOR exception should be null");
    }

    private final void f() {
        ArrayList arrayList = new ArrayList(this.f7227b);
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            y0 y0Var = (y0) arrayList.get(i6);
            if (this.f7228e.a()) {
                if (l(y0Var)) {
                    this.f7227b.remove(y0Var);
                }
            } else {
                return;
            }
        }
    }

    public final void g() {
        z();
        c(ConnectionResult.f7021h);
        k();
        Iterator it = this.f7232i.values().iterator();
        if (!it.hasNext()) {
            f();
            i();
        } else {
            android.support.v4.media.session.a.a(it.next());
            throw null;
        }
    }

    public final void h(int i6) {
        Handler handler;
        Handler handler2;
        Handler handler3;
        Handler handler4;
        t1.s sVar;
        z();
        this.f7235l = true;
        this.f7230g.e(i6, this.f7228e.r());
        b bVar = this.f7239p;
        handler = bVar.f7133n;
        handler2 = bVar.f7133n;
        handler.sendMessageDelayed(Message.obtain(handler2, 9, this.f7229f), 5000L);
        b bVar2 = this.f7239p;
        handler3 = bVar2.f7133n;
        handler4 = bVar2.f7133n;
        handler3.sendMessageDelayed(Message.obtain(handler4, 11, this.f7229f), 120000L);
        sVar = this.f7239p.f7126g;
        sVar.c();
        Iterator it = this.f7232i.values().iterator();
        if (!it.hasNext()) {
            return;
        }
        android.support.v4.media.session.a.a(it.next());
        throw null;
    }

    private final void i() {
        Handler handler;
        Handler handler2;
        Handler handler3;
        long j6;
        handler = this.f7239p.f7133n;
        handler.removeMessages(12, this.f7229f);
        b bVar = this.f7239p;
        handler2 = bVar.f7133n;
        handler3 = bVar.f7133n;
        Message obtainMessage = handler3.obtainMessage(12, this.f7229f);
        j6 = this.f7239p.f7120a;
        handler2.sendMessageDelayed(obtainMessage, j6);
    }

    private final void j(y0 y0Var) {
        y0Var.d(this.f7230g, I());
        try {
            y0Var.c(this);
        } catch (DeadObjectException unused) {
            onConnectionSuspended(1);
            this.f7228e.f("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    private final void k() {
        Handler handler;
        Handler handler2;
        if (this.f7235l) {
            handler = this.f7239p.f7133n;
            handler.removeMessages(11, this.f7229f);
            handler2 = this.f7239p.f7133n;
            handler2.removeMessages(9, this.f7229f);
            this.f7235l = false;
        }
    }

    private final boolean l(y0 y0Var) {
        boolean z6;
        Handler handler;
        Handler handler2;
        Handler handler3;
        Handler handler4;
        Handler handler5;
        Handler handler6;
        Handler handler7;
        if (!(y0Var instanceof r1.o)) {
            j(y0Var);
            return true;
        }
        r1.o oVar = (r1.o) y0Var;
        Feature b7 = b(oVar.g(this));
        if (b7 == null) {
            j(y0Var);
            return true;
        }
        Log.w("GoogleApiManager", this.f7228e.getClass().getName() + " could not execute call because it requires feature (" + b7.t0() + ", " + b7.u0() + ").");
        z6 = this.f7239p.f7134o;
        if (z6 && oVar.f(this)) {
            l0 l0Var = new l0(this.f7229f, b7, null);
            int indexOf = this.f7236m.indexOf(l0Var);
            if (indexOf >= 0) {
                l0 l0Var2 = (l0) this.f7236m.get(indexOf);
                handler5 = this.f7239p.f7133n;
                handler5.removeMessages(15, l0Var2);
                b bVar = this.f7239p;
                handler6 = bVar.f7133n;
                handler7 = bVar.f7133n;
                handler6.sendMessageDelayed(Message.obtain(handler7, 15, l0Var2), 5000L);
                return false;
            }
            this.f7236m.add(l0Var);
            b bVar2 = this.f7239p;
            handler = bVar2.f7133n;
            handler2 = bVar2.f7133n;
            handler.sendMessageDelayed(Message.obtain(handler2, 15, l0Var), 5000L);
            b bVar3 = this.f7239p;
            handler3 = bVar3.f7133n;
            handler4 = bVar3.f7133n;
            handler3.sendMessageDelayed(Message.obtain(handler4, 16, l0Var), 120000L);
            ConnectionResult connectionResult = new ConnectionResult(2, null);
            if (!m(connectionResult)) {
                this.f7239p.e(connectionResult, this.f7233j);
                return false;
            }
            return false;
        }
        oVar.b(new q1.d(b7));
        return true;
    }

    private final boolean m(ConnectionResult connectionResult) {
        Object obj;
        i iVar;
        Set set;
        i iVar2;
        obj = b.f7118r;
        synchronized (obj) {
            try {
                b bVar = this.f7239p;
                iVar = bVar.f7130k;
                if (iVar != null) {
                    set = bVar.f7131l;
                    if (set.contains(this.f7229f)) {
                        iVar2 = this.f7239p.f7130k;
                        iVar2.s(connectionResult, this.f7233j);
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final boolean n(boolean z6) {
        Handler handler;
        handler = this.f7239p.f7133n;
        t1.e.d(handler);
        if (!this.f7228e.a() || this.f7232i.size() != 0) {
            return false;
        }
        if (this.f7230g.g()) {
            if (z6) {
                i();
            }
            return false;
        }
        this.f7228e.f("Timing out service connection.");
        return true;
    }

    public static /* bridge */ /* synthetic */ r1.b s(k0 k0Var) {
        return k0Var.f7229f;
    }

    public static /* bridge */ /* synthetic */ void u(k0 k0Var, Status status) {
        k0Var.d(status);
    }

    public static /* bridge */ /* synthetic */ void x(k0 k0Var, l0 l0Var) {
        if (k0Var.f7236m.contains(l0Var) && !k0Var.f7235l) {
            if (!k0Var.f7228e.a()) {
                k0Var.A();
            } else {
                k0Var.f();
            }
        }
    }

    public static /* bridge */ /* synthetic */ void y(k0 k0Var, l0 l0Var) {
        Handler handler;
        Handler handler2;
        Feature feature;
        Feature[] g6;
        if (k0Var.f7236m.remove(l0Var)) {
            handler = k0Var.f7239p.f7133n;
            handler.removeMessages(15, l0Var);
            handler2 = k0Var.f7239p.f7133n;
            handler2.removeMessages(16, l0Var);
            feature = l0Var.f7243b;
            ArrayList arrayList = new ArrayList(k0Var.f7227b.size());
            for (y0 y0Var : k0Var.f7227b) {
                if ((y0Var instanceof r1.o) && (g6 = ((r1.o) y0Var).g(k0Var)) != null && a2.b.c(g6, feature)) {
                    arrayList.add(y0Var);
                }
            }
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                y0 y0Var2 = (y0) arrayList.get(i6);
                k0Var.f7227b.remove(y0Var2);
                y0Var2.b(new q1.d(feature));
            }
        }
    }

    public final void A() {
        Handler handler;
        t1.s sVar;
        Context context;
        handler = this.f7239p.f7133n;
        t1.e.d(handler);
        if (!this.f7228e.a() && !this.f7228e.g()) {
            try {
                b bVar = this.f7239p;
                sVar = bVar.f7126g;
                context = bVar.f7124e;
                int b7 = sVar.b(context, this.f7228e);
                if (b7 != 0) {
                    ConnectionResult connectionResult = new ConnectionResult(b7, null);
                    Log.w("GoogleApiManager", "The service for " + this.f7228e.getClass().getName() + " is not available: " + connectionResult.toString());
                    D(connectionResult, null);
                    return;
                }
                b bVar2 = this.f7239p;
                Api.Client client = this.f7228e;
                n0 n0Var = new n0(bVar2, client, this.f7229f);
                if (client.t()) {
                    ((r1.s) t1.e.m(this.f7234k)).G0(n0Var);
                }
                try {
                    this.f7228e.i(n0Var);
                } catch (SecurityException e6) {
                    D(new ConnectionResult(10), e6);
                }
            } catch (IllegalStateException e7) {
                D(new ConnectionResult(10), e7);
            }
        }
    }

    public final void B(y0 y0Var) {
        Handler handler;
        handler = this.f7239p.f7133n;
        t1.e.d(handler);
        if (this.f7228e.a()) {
            if (l(y0Var)) {
                i();
                return;
            } else {
                this.f7227b.add(y0Var);
                return;
            }
        }
        this.f7227b.add(y0Var);
        ConnectionResult connectionResult = this.f7237n;
        if (connectionResult != null && connectionResult.w0()) {
            D(this.f7237n, null);
        } else {
            A();
        }
    }

    public final void C() {
        this.f7238o++;
    }

    public final void D(ConnectionResult connectionResult, Exception exc) {
        Handler handler;
        t1.s sVar;
        boolean z6;
        Status f6;
        Status f7;
        Status f8;
        Handler handler2;
        Handler handler3;
        Handler handler4;
        Status status;
        Handler handler5;
        Handler handler6;
        handler = this.f7239p.f7133n;
        t1.e.d(handler);
        r1.s sVar2 = this.f7234k;
        if (sVar2 != null) {
            sVar2.H0();
        }
        z();
        sVar = this.f7239p.f7126g;
        sVar.c();
        c(connectionResult);
        if ((this.f7228e instanceof v1.e) && connectionResult.t0() != 24) {
            this.f7239p.f7121b = true;
            b bVar = this.f7239p;
            handler5 = bVar.f7133n;
            handler6 = bVar.f7133n;
            handler5.sendMessageDelayed(handler6.obtainMessage(19), 300000L);
        }
        if (connectionResult.t0() == 4) {
            status = b.f7117q;
            d(status);
            return;
        }
        if (this.f7227b.isEmpty()) {
            this.f7237n = connectionResult;
            return;
        }
        if (exc != null) {
            handler4 = this.f7239p.f7133n;
            t1.e.d(handler4);
            e(null, exc, false);
            return;
        }
        z6 = this.f7239p.f7134o;
        if (z6) {
            f7 = b.f(this.f7229f, connectionResult);
            e(f7, null, true);
            if (!this.f7227b.isEmpty() && !m(connectionResult) && !this.f7239p.e(connectionResult, this.f7233j)) {
                if (connectionResult.t0() == 18) {
                    this.f7235l = true;
                }
                if (!this.f7235l) {
                    f8 = b.f(this.f7229f, connectionResult);
                    d(f8);
                    return;
                } else {
                    b bVar2 = this.f7239p;
                    handler2 = bVar2.f7133n;
                    handler3 = bVar2.f7133n;
                    handler2.sendMessageDelayed(Message.obtain(handler3, 9, this.f7229f), 5000L);
                    return;
                }
            }
            return;
        }
        f6 = b.f(this.f7229f, connectionResult);
        d(f6);
    }

    public final void E(ConnectionResult connectionResult) {
        Handler handler;
        handler = this.f7239p.f7133n;
        t1.e.d(handler);
        Api.Client client = this.f7228e;
        client.f("onSignInFailed for " + client.getClass().getName() + " with " + String.valueOf(connectionResult));
        D(connectionResult, null);
    }

    public final void F() {
        Handler handler;
        handler = this.f7239p.f7133n;
        t1.e.d(handler);
        if (this.f7235l) {
            A();
        }
    }

    public final void G() {
        Handler handler;
        handler = this.f7239p.f7133n;
        t1.e.d(handler);
        d(b.f7116p);
        this.f7230g.f();
        for (ListenerHolder.a aVar : (ListenerHolder.a[]) this.f7232i.keySet().toArray(new ListenerHolder.a[0])) {
            B(new x0(aVar, new com.google.android.gms.tasks.d()));
        }
        c(new ConnectionResult(4));
        if (this.f7228e.a()) {
            this.f7228e.k(new j0(this));
        }
    }

    public final void H() {
        Handler handler;
        com.google.android.gms.common.a aVar;
        Context context;
        Status status;
        handler = this.f7239p.f7133n;
        t1.e.d(handler);
        if (this.f7235l) {
            k();
            b bVar = this.f7239p;
            aVar = bVar.f7125f;
            context = bVar.f7124e;
            if (aVar.i(context) == 18) {
                status = new Status(21, "Connection timed out waiting for Google Play services update to complete.");
            } else {
                status = new Status(22, "API failed to connect while resuming due to an unknown error.");
            }
            d(status);
            this.f7228e.f("Timing out connection while resuming.");
        }
    }

    public final boolean I() {
        return this.f7228e.t();
    }

    @Override // com.google.android.gms.common.api.internal.zau
    public final void O(ConnectionResult connectionResult, Api api, boolean z6) {
        throw null;
    }

    public final boolean a() {
        return n(true);
    }

    public final int o() {
        return this.f7233j;
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        Handler handler;
        Handler handler2;
        Looper myLooper = Looper.myLooper();
        handler = this.f7239p.f7133n;
        if (myLooper != handler.getLooper()) {
            handler2 = this.f7239p.f7133n;
            handler2.post(new g0(this));
        } else {
            g();
        }
    }

    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        D(connectionResult, null);
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnectionSuspended(int i6) {
        Handler handler;
        Handler handler2;
        Looper myLooper = Looper.myLooper();
        handler = this.f7239p.f7133n;
        if (myLooper != handler.getLooper()) {
            handler2 = this.f7239p.f7133n;
            handler2.post(new h0(this, i6));
        } else {
            h(i6);
        }
    }

    public final int p() {
        return this.f7238o;
    }

    public final Api.Client r() {
        return this.f7228e;
    }

    public final Map t() {
        return this.f7232i;
    }

    public final void z() {
        Handler handler;
        handler = this.f7239p.f7133n;
        t1.e.d(handler);
        this.f7237n = null;
    }
}
