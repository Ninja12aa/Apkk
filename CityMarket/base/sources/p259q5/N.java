package p259q5;

import T5.f;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.datastore.preferences.protobuf.C1443e;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.locks.Lock;
import p227o5.C3125b;
import p227o5.C3129f;
import p243p5.a;
import p275r5.C3236e;
import p275r5.C3247p;
import p275r5.InterfaceC3242k;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class N implements U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X f34954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lock f34955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f34956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3129f f34957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C3125b f34958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34959f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f34961h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f34964k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f34965l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f34966m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f34967n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public InterfaceC3242k f34968o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f34969p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f34970q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C3236e f34971r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Map f34972s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final a.AbstractC0435a f34973t;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f34960g = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Bundle f34962i = new Bundle();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashSet f34963j = new HashSet();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ArrayList f34974u = new ArrayList();

    public N(X x10, C3236e c3236e, Map map, C3129f c3129f, a.AbstractC0435a abstractC0435a, Lock lock, Context context) {
        this.f34954a = x10;
        this.f34971r = c3236e;
        this.f34972s = map;
        this.f34957d = c3129f;
        this.f34973t = abstractC0435a;
        this.f34955b = lock;
        this.f34956c = context;
    }

    @Override // p259q5.U
    public final void a() {
    }

    @Override // p259q5.U
    public final com.google.android.gms.common.api.internal.a b(com.google.android.gms.common.api.internal.a aVar) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // p259q5.U
    public final boolean c() {
        ArrayList arrayList = this.f34974u;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((Future) arrayList.get(i10)).cancel(true);
        }
        arrayList.clear();
        m(true);
        this.f34954a.h(null);
        return true;
    }

    @Override // p259q5.U
    public final void d() {
        Map map;
        X x10 = this.f34954a;
        x10.f35031k.clear();
        this.f34966m = false;
        byte[] bArr = null;
        this.f34958e = null;
        this.f34960g = 0;
        this.f34965l = true;
        this.f34967n = false;
        this.f34969p = false;
        HashMap map2 = new HashMap();
        Map map3 = this.f34972s;
        Iterator it = map3.keySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            map = x10.f35030j;
            if (!zHasNext) {
                break;
            }
            a aVar = (a) it.next();
            a.f fVar = (a.f) map.get(aVar.f34405b);
            C3247p.h(fVar);
            aVar.f34404a.getClass();
            boolean zBooleanValue = ((Boolean) map3.get(aVar)).booleanValue();
            if (fVar.q()) {
                this.f34966m = true;
                if (zBooleanValue) {
                    this.f34963j.add(aVar.f34405b);
                } else {
                    this.f34965l = false;
                }
            }
            map2.put(fVar, new E(this, aVar, zBooleanValue));
        }
        if (this.f34966m) {
            C3236e c3236e = this.f34971r;
            C3247p.h(c3236e);
            a.AbstractC0435a abstractC0435a = this.f34973t;
            C3247p.h(abstractC0435a);
            T t10 = x10.f35038r;
            c3236e.f35560h = Integer.valueOf(System.identityHashCode(t10));
            L l9 = new L(this, bArr);
            this.f34964k = (f) abstractC0435a.b(this.f34956c, t10.f34999g, c3236e, c3236e.f35559g, l9, l9);
        }
        this.f34961h = map.size();
        this.f34974u.add(Y.f35053a.submit(new H(this, map2)));
    }

    @Override // p259q5.U
    public final void e(Bundle bundle) {
        if (n(1)) {
            if (bundle != null) {
                this.f34962i.putAll(bundle);
            }
            if (o()) {
                i();
            }
        }
    }

    @Override // p259q5.U
    public final void f(C3125b c3125b, a aVar, boolean z10) {
        if (n(1)) {
            j(c3125b, aVar, z10);
            if (o()) {
                i();
            }
        }
    }

    @Override // p259q5.U
    public final void g(int i10) {
        l(new C3125b(8, null));
    }

    public final void h() {
        if (this.f34961h != 0) {
            return;
        }
        if (!this.f34966m || this.f34967n) {
            ArrayList arrayList = new ArrayList();
            this.f34960g = 1;
            X x10 = this.f34954a;
            Map map = x10.f35030j;
            this.f34961h = map.size();
            for (a.c cVar : map.keySet()) {
                if (!x10.f35031k.containsKey(cVar)) {
                    arrayList.add((a.f) map.get(cVar));
                } else if (o()) {
                    i();
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            this.f34974u.add(Y.f35053a.submit(new I(this, arrayList)));
        }
    }

    public final void i() {
        X x10 = this.f34954a;
        x10.f35025e.lock();
        try {
            x10.f35038r.j();
            x10.f35035o = new C(x10);
            x10.f35035o.d();
            x10.f35026f.signalAll();
            x10.f35025e.unlock();
            Y.f35053a.execute(new D(this));
            f fVar = this.f34964k;
            if (fVar != null) {
                if (this.f34969p) {
                    InterfaceC3242k interfaceC3242k = this.f34968o;
                    C3247p.h(interfaceC3242k);
                    fVar.i(interfaceC3242k, this.f34970q);
                }
                m(false);
            }
            Iterator it = x10.f35031k.keySet().iterator();
            while (it.hasNext()) {
                a.f fVar2 = (a.f) x10.f35030j.get((a.c) it.next());
                C3247p.h(fVar2);
                fVar2.disconnect();
            }
            Bundle bundle = this.f34962i;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            x10.f35039s.b(bundle);
        } catch (Throwable th) {
            x10.f35025e.unlock();
            throw th;
        }
    }

    public final void j(C3125b c3125b, a aVar, boolean z10) {
        aVar.f34404a.getClass();
        if ((!z10 || c3125b.t() || this.f34957d.b(null, c3125b.f33888b, null) != null) && (this.f34958e == null || Integer.MAX_VALUE < this.f34959f)) {
            this.f34958e = c3125b;
            this.f34959f = Integer.MAX_VALUE;
        }
        this.f34954a.f35031k.put(aVar.f34405b, c3125b);
    }

    public final void k() {
        this.f34966m = false;
        X x10 = this.f34954a;
        x10.f35038r.f35008p = Collections.emptySet();
        for (a.c cVar : this.f34963j) {
            HashMap map = x10.f35031k;
            if (!map.containsKey(cVar)) {
                map.put(cVar, new C3125b(17, null));
            }
        }
    }

    public final void l(C3125b c3125b) {
        ArrayList arrayList = this.f34974u;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((Future) arrayList.get(i10)).cancel(true);
        }
        arrayList.clear();
        m(!c3125b.t());
        X x10 = this.f34954a;
        x10.h(c3125b);
        x10.f35039s.a(c3125b);
    }

    public final void m(boolean z10) {
        f fVar = this.f34964k;
        if (fVar != null) {
            if (fVar.isConnected() && z10) {
                fVar.e();
            }
            fVar.disconnect();
            C3247p.h(this.f34971r);
            this.f34968o = null;
        }
    }

    public final boolean n(int i10) {
        if (this.f34960g == i10) {
            return true;
        }
        T t10 = this.f34954a.f35038r;
        t10.getClass();
        StringWriter stringWriter = new StringWriter();
        t10.i("", null, new PrintWriter(stringWriter), null);
        Log.w("GACConnecting", stringWriter.toString());
        Log.w("GACConnecting", "Unexpected callback in ".concat(toString()));
        int i11 = this.f34961h;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 22);
        sb2.append("mRemainingConnections=");
        sb2.append(i11);
        Log.w("GACConnecting", sb2.toString());
        String str = this.f34960g != 0 ? "STEP_GETTING_REMOTE_SERVICE" : "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
        String str2 = i10 != 0 ? "STEP_GETTING_REMOTE_SERVICE" : "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
        Log.e("GACConnecting", C1443e.o(new StringBuilder(str2.length() + str.length() + 70), "GoogleApiClient connecting is in step ", str, " but received callback for step ", str2), new Exception());
        l(new C3125b(8, null));
        return false;
    }

    public final boolean o() {
        int i10 = this.f34961h - 1;
        this.f34961h = i10;
        if (i10 > 0) {
            return false;
        }
        X x10 = this.f34954a;
        if (i10 >= 0) {
            C3125b c3125b = this.f34958e;
            if (c3125b == null) {
                return true;
            }
            x10.f35037q = this.f34959f;
            l(c3125b);
            return false;
        }
        T t10 = x10.f35038r;
        t10.getClass();
        StringWriter stringWriter = new StringWriter();
        t10.i("", null, new PrintWriter(stringWriter), null);
        Log.w("GACConnecting", stringWriter.toString());
        Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
        l(new C3125b(8, null));
        return false;
    }
}
