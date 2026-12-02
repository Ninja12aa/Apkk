package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e0 implements zaca, zau {

    /* renamed from: b, reason: collision with root package name */
    private final Lock f7189b;

    /* renamed from: e, reason: collision with root package name */
    private final Condition f7190e;

    /* renamed from: f, reason: collision with root package name */
    private final Context f7191f;

    /* renamed from: g, reason: collision with root package name */
    private final com.google.android.gms.common.b f7192g;

    /* renamed from: h, reason: collision with root package name */
    private final d0 f7193h;

    /* renamed from: i, reason: collision with root package name */
    final Map f7194i;

    /* renamed from: k, reason: collision with root package name */
    final t1.c f7196k;

    /* renamed from: l, reason: collision with root package name */
    final Map f7197l;

    /* renamed from: m, reason: collision with root package name */
    final Api.a f7198m;

    /* renamed from: n, reason: collision with root package name */
    private volatile zabf f7199n;

    /* renamed from: p, reason: collision with root package name */
    int f7201p;

    /* renamed from: q, reason: collision with root package name */
    final b0 f7202q;

    /* renamed from: r, reason: collision with root package name */
    final zabz f7203r;

    /* renamed from: j, reason: collision with root package name */
    final Map f7195j = new HashMap();

    /* renamed from: o, reason: collision with root package name */
    private ConnectionResult f7200o = null;

    public e0(Context context, b0 b0Var, Lock lock, Looper looper, com.google.android.gms.common.b bVar, Map map, t1.c cVar, Map map2, Api.a aVar, ArrayList arrayList, zabz zabzVar) {
        this.f7191f = context;
        this.f7189b = lock;
        this.f7192g = bVar;
        this.f7194i = map;
        this.f7196k = cVar;
        this.f7197l = map2;
        this.f7198m = aVar;
        this.f7202q = b0Var;
        this.f7203r = zabzVar;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((r1.w) arrayList.get(i6)).a(this);
        }
        this.f7193h = new d0(this, looper);
        this.f7190e = lock.newCondition();
        this.f7199n = new x(this);
    }

    @Override // com.google.android.gms.common.api.internal.zau
    public final void O(ConnectionResult connectionResult, Api api, boolean z6) {
        this.f7189b.lock();
        try {
            this.f7199n.c(connectionResult, api, z6);
        } finally {
            this.f7189b.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final void a() {
        this.f7199n.b();
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final boolean b() {
        return this.f7199n instanceof l;
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final a c(a aVar) {
        aVar.m();
        return this.f7199n.g(aVar);
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final void d() {
        if (this.f7199n.f()) {
            this.f7195j.clear();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mState=").println(this.f7199n);
        for (Api api : this.f7197l.keySet()) {
            String valueOf = String.valueOf(str);
            printWriter.append((CharSequence) str).append((CharSequence) api.d()).println(":");
            ((Api.Client) t1.e.m((Api.Client) this.f7194i.get(api.b()))).l(valueOf.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void h() {
        this.f7189b.lock();
        try {
            this.f7202q.q();
            this.f7199n = new l(this);
            this.f7199n.e();
            this.f7190e.signalAll();
        } finally {
            this.f7189b.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void i() {
        e0 e0Var;
        this.f7189b.lock();
        try {
            e0Var = this;
            try {
                e0Var.f7199n = new w(e0Var, this.f7196k, this.f7197l, this.f7192g, this.f7198m, this.f7189b, this.f7191f);
                e0Var.f7199n.e();
                e0Var.f7190e.signalAll();
                e0Var.f7189b.unlock();
            } catch (Throwable th) {
                th = th;
                e0Var.f7189b.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            e0Var = this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void j(ConnectionResult connectionResult) {
        this.f7189b.lock();
        try {
            this.f7200o = connectionResult;
            this.f7199n = new x(this);
            this.f7199n.e();
            this.f7190e.signalAll();
        } finally {
            this.f7189b.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void k(c0 c0Var) {
        this.f7193h.sendMessage(this.f7193h.obtainMessage(1, c0Var));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void l(RuntimeException runtimeException) {
        this.f7193h.sendMessage(this.f7193h.obtainMessage(2, runtimeException));
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        this.f7189b.lock();
        try {
            this.f7199n.a(bundle);
        } finally {
            this.f7189b.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnectionSuspended(int i6) {
        this.f7189b.lock();
        try {
            this.f7199n.d(i6);
        } finally {
            this.f7189b.unlock();
        }
    }
}
