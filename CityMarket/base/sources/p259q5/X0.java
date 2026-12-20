package p259q5;

import F5.e;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import p227o5.C3125b;
import p227o5.C3129f;
import p243p5.a;
import p275r5.C3236e;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class X0 implements InterfaceC3208n0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f35040e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final T f35041f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final X f35042g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final X f35043h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Map f35044i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a.f f35046k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Bundle f35047l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Lock f35051p;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Set f35045j = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C3125b f35048m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C3125b f35049n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f35050o = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f35052q = 0;

    private X0(Context context, T t10, Lock lock, Looper looper, C3129f c3129f, Map map, Map map2, C3236e c3236e, a.AbstractC0435a abstractC0435a, a.f fVar, ArrayList arrayList, ArrayList arrayList2, Map map3, Map map4) {
        this.f35040e = context;
        this.f35041f = t10;
        this.f35051p = lock;
        this.f35046k = fVar;
        this.f35042g = new X(context, t10, lock, looper, c3129f, map2, null, map4, null, arrayList2, new V0(this, null));
        this.f35043h = new X(context, t10, lock, looper, c3129f, map, c3236e, map3, abstractC0435a, arrayList, new W0(this, null));
        p080f0.a aVar = new p080f0.a();
        Iterator it = map2.keySet().iterator();
        while (it.hasNext()) {
            aVar.put((a.c) it.next(), this.f35042g);
        }
        Iterator it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            aVar.put((a.c) it2.next(), this.f35043h);
        }
        this.f35044i = Collections.unmodifiableMap(aVar);
    }

    public static X0 i(Context context, T t10, Lock lock, Looper looper, C3129f c3129f, Map map, C3236e c3236e, Map map2, a.AbstractC0435a abstractC0435a, ArrayList arrayList) {
        p080f0.a aVar = new p080f0.a();
        p080f0.a aVar2 = new p080f0.a();
        for (Map.Entry entry : map.entrySet()) {
            a.f fVar = (a.f) entry.getValue();
            fVar.getClass();
            if (fVar.q()) {
                aVar.put((a.c) entry.getKey(), fVar);
            } else {
                aVar2.put((a.c) entry.getKey(), fVar);
            }
        }
        C3247p.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !aVar.isEmpty());
        p080f0.a aVar3 = new p080f0.a();
        p080f0.a aVar4 = new p080f0.a();
        for (a aVar5 : map2.keySet()) {
            a.g gVar = aVar5.f34405b;
            if (aVar.containsKey(gVar)) {
                aVar3.put(aVar5, (Boolean) map2.get(aVar5));
            } else {
                if (!aVar2.containsKey(gVar)) {
                    throw new IllegalStateException("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                }
                aVar4.put(aVar5, (Boolean) map2.get(aVar5));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            U0 u10 = (U0) arrayList.get(i10);
            a aVar6 = u10.f35018e;
            if (aVar3.containsKey(aVar6)) {
                arrayList2.add(u10);
            } else {
                if (!aVar4.containsKey(aVar6)) {
                    throw new IllegalStateException("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                }
                arrayList3.add(u10);
            }
        }
        return new X0(context, t10, lock, looper, c3129f, aVar, aVar2, c3236e, abstractC0435a, null, arrayList2, arrayList3, aVar3, aVar4);
    }

    @Override // p259q5.InterfaceC3208n0
    public final void a() {
        this.f35052q = 2;
        this.f35050o = false;
        this.f35049n = null;
        this.f35048m = null;
        this.f35042g.a();
        this.f35043h.a();
    }

    @Override // p259q5.InterfaceC3208n0
    public final com.google.android.gms.common.api.internal.a b(@NonNull com.google.android.gms.common.api.internal.a aVar) {
        PendingIntent activity;
        X x10 = (X) this.f35044i.get(aVar.f17136k);
        C3247p.i(x10, "GoogleApiClient is not configured to use the API required for this call.");
        if (!x10.equals(this.f35043h)) {
            X x11 = this.f35042g;
            x11.getClass();
            aVar.h();
            return x11.f35035o.b(aVar);
        }
        C3125b c3125b = this.f35049n;
        if (c3125b == null || c3125b.f33888b != 4) {
            X x12 = this.f35043h;
            x12.getClass();
            aVar.h();
            return x12.f35035o.b(aVar);
        }
        a.f fVar = this.f35046k;
        if (fVar == null) {
            activity = null;
        } else {
            activity = PendingIntent.getActivity(this.f35040e, System.identityHashCode(this.f35041f), fVar.p(), e.f2001a | 134217728);
        }
        aVar.k(new Status(4, (String) null, activity));
        return aVar;
    }

    @Override // p259q5.InterfaceC3208n0
    public final C3125b c(@NonNull TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // p259q5.InterfaceC3208n0
    public final void d() {
        this.f35049n = null;
        this.f35048m = null;
        this.f35052q = 0;
        this.f35042g.d();
        this.f35043h.d();
        h();
    }

    @Override // p259q5.InterfaceC3208n0
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.f35043h.e(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.f35042g.e(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override // p259q5.InterfaceC3208n0
    public final C3125b f() {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    @Override // p259q5.InterfaceC3208n0
    public final boolean g() {
        this.f35051p.lock();
        try {
            boolean z10 = false;
            if (this.f35042g.f35035o instanceof C) {
                if (this.f35043h.f35035o instanceof C) {
                    z10 = true;
                } else {
                    C3125b c3125b = this.f35049n;
                    if ((c3125b != null && c3125b.f33888b == 4) || this.f35052q == 1) {
                        z10 = true;
                    }
                }
            }
            return z10;
        } finally {
            this.f35051p.unlock();
        }
    }

    public final void h() {
        Set set = this.f35045j;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((r) it.next()).onComplete();
        }
        set.clear();
    }

    public final void j() {
        C3125b c3125b;
        C3125b c3125b2;
        C3125b c3125b3;
        C3125b c3125b4 = this.f35048m;
        boolean z10 = c3125b4 != null && c3125b4.v();
        X x10 = this.f35042g;
        if (!z10) {
            C3125b c3125b5 = this.f35048m;
            X x11 = this.f35043h;
            if (c3125b5 != null && (c3125b2 = this.f35049n) != null && c3125b2.v()) {
                x11.d();
                C3125b c3125b6 = this.f35048m;
                C3247p.h(c3125b6);
                k(c3125b6);
                return;
            }
            C3125b c3125b7 = this.f35048m;
            if (c3125b7 == null || (c3125b = this.f35049n) == null) {
                return;
            }
            if (x11.f35037q < x10.f35037q) {
                c3125b7 = c3125b;
            }
            k(c3125b7);
            return;
        }
        C3125b c3125b8 = this.f35049n;
        if (!(c3125b8 != null && c3125b8.v()) && ((c3125b3 = this.f35049n) == null || c3125b3.f33888b != 4)) {
            if (c3125b3 != null) {
                if (this.f35052q == 1) {
                    h();
                    return;
                } else {
                    k(c3125b3);
                    x10.d();
                    return;
                }
            }
            return;
        }
        int i10 = this.f35052q;
        if (i10 == 1) {
            h();
        } else if (i10 != 2) {
            Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
        } else {
            T t10 = this.f35041f;
            C3247p.h(t10);
            t10.b(this.f35047l);
            h();
        }
        this.f35052q = 0;
    }

    public final void k(C3125b c3125b) {
        int i10 = this.f35052q;
        if (i10 == 1) {
            h();
        } else if (i10 != 2) {
            Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
        } else {
            this.f35041f.a(c3125b);
            h();
        }
        this.f35052q = 0;
    }
}
