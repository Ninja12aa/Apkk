package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Status;
import j$.util.DesugarCollections;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.Lock;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e implements zaca {

    /* renamed from: b, reason: collision with root package name */
    private final Context f7175b;

    /* renamed from: e, reason: collision with root package name */
    private final b0 f7176e;

    /* renamed from: f, reason: collision with root package name */
    private final Looper f7177f;

    /* renamed from: g, reason: collision with root package name */
    private final e0 f7178g;

    /* renamed from: h, reason: collision with root package name */
    private final e0 f7179h;

    /* renamed from: i, reason: collision with root package name */
    private final Map f7180i;

    /* renamed from: k, reason: collision with root package name */
    private final Api.Client f7182k;

    /* renamed from: l, reason: collision with root package name */
    private Bundle f7183l;

    /* renamed from: p, reason: collision with root package name */
    private final Lock f7187p;

    /* renamed from: j, reason: collision with root package name */
    private final Set f7181j = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: m, reason: collision with root package name */
    private ConnectionResult f7184m = null;

    /* renamed from: n, reason: collision with root package name */
    private ConnectionResult f7185n = null;

    /* renamed from: o, reason: collision with root package name */
    private boolean f7186o = false;

    /* renamed from: q, reason: collision with root package name */
    private int f7188q = 0;

    /* JADX WARN: Multi-variable type inference failed */
    private e(Context context, b0 b0Var, Lock lock, Looper looper, com.google.android.gms.common.b bVar, Map map, Map map2, t1.c cVar, Api.a aVar, Api.Client client, ArrayList arrayList, ArrayList arrayList2, Map map3, Map map4) {
        this.f7175b = context;
        this.f7176e = b0Var;
        this.f7187p = lock;
        this.f7177f = looper;
        this.f7182k = client;
        this.f7178g = new e0(context, b0Var, lock, looper, bVar, map2, null, map4, null, arrayList2, new h1(this, null));
        this.f7179h = new e0(context, b0Var, lock, looper, bVar, map, cVar, map3, aVar, arrayList, new i1(this, 0 == true ? 1 : 0));
        k.a aVar2 = new k.a();
        Iterator it = map2.keySet().iterator();
        while (it.hasNext()) {
            aVar2.put((Api.b) it.next(), this.f7178g);
        }
        Iterator it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            aVar2.put((Api.b) it2.next(), this.f7179h);
        }
        this.f7180i = DesugarCollections.unmodifiableMap(aVar2);
    }

    private final void f(ConnectionResult connectionResult) {
        int i6 = this.f7188q;
        if (i6 != 1) {
            if (i6 != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.f7188q = 0;
            }
            this.f7176e.c(connectionResult);
        }
        g();
        this.f7188q = 0;
    }

    private final void g() {
        Iterator it = this.f7181j.iterator();
        while (it.hasNext()) {
            ((SignInConnectionListener) it.next()).onComplete();
        }
        this.f7181j.clear();
    }

    private final boolean h() {
        ConnectionResult connectionResult = this.f7185n;
        if (connectionResult != null && connectionResult.t0() == 4) {
            return true;
        }
        return false;
    }

    private final boolean i(a aVar) {
        e0 e0Var = (e0) this.f7180i.get(aVar.s());
        t1.e.n(e0Var, "GoogleApiClient is not configured to use the API required for this call.");
        return e0Var.equals(this.f7179h);
    }

    private static boolean j(ConnectionResult connectionResult) {
        if (connectionResult != null && connectionResult.x0()) {
            return true;
        }
        return false;
    }

    public static e l(Context context, b0 b0Var, Lock lock, Looper looper, com.google.android.gms.common.b bVar, Map map, t1.c cVar, Map map2, Api.a aVar, ArrayList arrayList) {
        k.a aVar2 = new k.a();
        k.a aVar3 = new k.a();
        Api.Client client = null;
        for (Map.Entry entry : map.entrySet()) {
            Api.Client client2 = (Api.Client) entry.getValue();
            if (true == client2.c()) {
                client = client2;
            }
            if (client2.t()) {
                aVar2.put((Api.b) entry.getKey(), client2);
            } else {
                aVar3.put((Api.b) entry.getKey(), client2);
            }
        }
        t1.e.r(!aVar2.isEmpty(), "CompositeGoogleApiClient should not be used without any APIs that require sign-in.");
        k.a aVar4 = new k.a();
        k.a aVar5 = new k.a();
        for (Api api : map2.keySet()) {
            Api.b b7 = api.b();
            if (aVar2.containsKey(b7)) {
                aVar4.put(api, (Boolean) map2.get(api));
            } else if (aVar3.containsKey(b7)) {
                aVar5.put(api, (Boolean) map2.get(api));
            } else {
                throw new IllegalStateException("Each API in the isOptionalMap must have a corresponding client in the clients map.");
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            r1.w wVar = (r1.w) arrayList.get(i6);
            if (aVar4.containsKey(wVar.f14516b)) {
                arrayList2.add(wVar);
            } else if (aVar5.containsKey(wVar.f14516b)) {
                arrayList3.add(wVar);
            } else {
                throw new IllegalStateException("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
            }
        }
        return new e(context, b0Var, lock, looper, bVar, aVar2, aVar3, cVar, aVar, client, arrayList2, arrayList3, aVar4, aVar5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void s(e eVar, int i6, boolean z6) {
        eVar.f7176e.b(i6, z6);
        eVar.f7185n = null;
        eVar.f7184m = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void t(e eVar, Bundle bundle) {
        Bundle bundle2 = eVar.f7183l;
        if (bundle2 == null) {
            eVar.f7183l = bundle;
        } else if (bundle != null) {
            bundle2.putAll(bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void u(e eVar) {
        ConnectionResult connectionResult;
        if (j(eVar.f7184m)) {
            if (!j(eVar.f7185n) && !eVar.h()) {
                ConnectionResult connectionResult2 = eVar.f7185n;
                if (connectionResult2 != null) {
                    if (eVar.f7188q == 1) {
                        eVar.g();
                        return;
                    } else {
                        eVar.f(connectionResult2);
                        eVar.f7178g.d();
                        return;
                    }
                }
                return;
            }
            int i6 = eVar.f7188q;
            if (i6 != 1) {
                if (i6 != 2) {
                    Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                    eVar.f7188q = 0;
                    return;
                }
                ((b0) t1.e.m(eVar.f7176e)).a(eVar.f7183l);
            }
            eVar.g();
            eVar.f7188q = 0;
            return;
        }
        if (eVar.f7184m != null && j(eVar.f7185n)) {
            eVar.f7179h.d();
            eVar.f((ConnectionResult) t1.e.m(eVar.f7184m));
            return;
        }
        ConnectionResult connectionResult3 = eVar.f7184m;
        if (connectionResult3 != null && (connectionResult = eVar.f7185n) != null) {
            if (eVar.f7179h.f7201p < eVar.f7178g.f7201p) {
                connectionResult3 = connectionResult;
            }
            eVar.f(connectionResult3);
        }
    }

    private final PendingIntent w() {
        if (this.f7182k == null) {
            return null;
        }
        return PendingIntent.getActivity(this.f7175b, System.identityHashCode(this.f7176e), this.f7182k.s(), f2.h.f11770a | 134217728);
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final void a() {
        this.f7188q = 2;
        this.f7186o = false;
        this.f7185n = null;
        this.f7184m = null;
        this.f7178g.a();
        this.f7179h.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        if (r3.f7188q == 1) goto L11;
     */
    @Override // com.google.android.gms.common.api.internal.zaca
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b() {
        this.f7187p.lock();
        try {
            boolean z6 = false;
            if (this.f7178g.b()) {
                if (!this.f7179h.b() && !h()) {
                }
                z6 = true;
            }
            return z6;
        } finally {
            this.f7187p.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final a c(a aVar) {
        if (i(aVar)) {
            if (h()) {
                aVar.a(new Status(4, (String) null, w()));
                return aVar;
            }
            return this.f7179h.c(aVar);
        }
        return this.f7178g.c(aVar);
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final void d() {
        this.f7185n = null;
        this.f7184m = null;
        this.f7188q = 0;
        this.f7178g.d();
        this.f7179h.d();
        g();
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.f7179h.e(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.f7178g.e(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
    }
}
