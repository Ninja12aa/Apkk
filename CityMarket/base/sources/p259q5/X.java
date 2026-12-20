package p259q5;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import p227o5.C3125b;
import p227o5.C3129f;
import p243p5.a;
import p243p5.h;
import p275r5.C3236e;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class X implements InterfaceC3208n0, h.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lock f35025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Condition f35026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f35027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C3129f f35028h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final W f35029i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Map f35030j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C3236e f35032l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Map f35033m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a.AbstractC0435a f35034n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile U f35035o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f35037q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final T f35038r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final InterfaceC3206m0 f35039s;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f35031k = new HashMap();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public C3125b f35036p = null;

    public X(Context context, T t10, Lock lock, Looper looper, C3129f c3129f, Map map, C3236e c3236e, Map map2, a.AbstractC0435a abstractC0435a, ArrayList arrayList, InterfaceC3206m0 interfaceC3206m0) {
        this.f35027g = context;
        this.f35025e = lock;
        this.f35028h = c3129f;
        this.f35030j = map;
        this.f35032l = c3236e;
        this.f35033m = map2;
        this.f35034n = abstractC0435a;
        this.f35038r = t10;
        this.f35039s = interfaceC3206m0;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((U0) arrayList.get(i10)).f35020g = this;
        }
        this.f35029i = new W(this, looper);
        this.f35026f = lock.newCondition();
        this.f35035o = new O(this);
    }

    @Override // p259q5.InterfaceC3189e
    public final void M3(Bundle bundle) {
        this.f35025e.lock();
        try {
            this.f35035o.e(bundle);
        } finally {
            this.f35025e.unlock();
        }
    }

    @Override // p259q5.InterfaceC3208n0
    public final void a() {
        this.f35035o.a();
    }

    @Override // p259q5.InterfaceC3208n0
    public final com.google.android.gms.common.api.internal.a b(@NonNull com.google.android.gms.common.api.internal.a aVar) {
        aVar.h();
        return this.f35035o.b(aVar);
    }

    @Override // p259q5.InterfaceC3208n0
    public final C3125b c(TimeUnit timeUnit) {
        a();
        long nanos = timeUnit.toNanos(10L);
        while (this.f35035o instanceof N) {
            if (nanos <= 0) {
                d();
                return new C3125b(14, null);
            }
            try {
                nanos = this.f35026f.awaitNanos(nanos);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return new C3125b(15, null);
            }
            Thread.currentThread().interrupt();
            return new C3125b(15, null);
        }
        if (this.f35035o instanceof C) {
            return C3125b.f33886f;
        }
        C3125b c3125b = this.f35036p;
        return c3125b != null ? c3125b : new C3125b(13, null);
    }

    @Override // p259q5.InterfaceC3208n0
    public final void d() {
        if (this.f35035o.c()) {
            this.f35031k.clear();
        }
    }

    @Override // p259q5.InterfaceC3208n0
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mState=").println(this.f35035o);
        for (a aVar : this.f35033m.keySet()) {
            String strValueOf = String.valueOf(str);
            printWriter.append((CharSequence) str).append((CharSequence) aVar.f34406c).println(":");
            a.f fVar = (a.f) this.f35030j.get(aVar.f34405b);
            C3247p.h(fVar);
            fVar.g(strValueOf.concat("  "), printWriter);
        }
    }

    @Override // p259q5.InterfaceC3208n0
    public final C3125b f() {
        a();
        while (this.f35035o instanceof N) {
            try {
                this.f35026f.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return new C3125b(15, null);
            }
        }
        if (this.f35035o instanceof C) {
            return C3125b.f33886f;
        }
        C3125b c3125b = this.f35036p;
        return c3125b != null ? c3125b : new C3125b(13, null);
    }

    @Override // p259q5.InterfaceC3208n0
    public final boolean g() {
        return this.f35035o instanceof C;
    }

    public final void h(C3125b c3125b) {
        this.f35025e.lock();
        try {
            this.f35036p = c3125b;
            this.f35035o = new O(this);
            this.f35035o.d();
            this.f35026f.signalAll();
        } finally {
            this.f35025e.unlock();
        }
    }

    @Override // p259q5.InterfaceC3189e
    public final void onConnectionSuspended(int i10) {
        this.f35025e.lock();
        try {
            this.f35035o.g(i10);
        } finally {
            this.f35025e.unlock();
        }
    }
}
