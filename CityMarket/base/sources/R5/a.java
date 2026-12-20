package R5;

import S5.C1078f;
import S5.C1178s3;
import S5.E0;
import S5.N2;
import S5.R4;
import S5.RunnableC1172r4;
import S5.RunnableC1179s4;
import S5.u6;
import S5.z6;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.measurement.C1574b7;
import com.google.android.gms.internal.measurement.C1693i7;
import com.google.android.gms.internal.measurement.V6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1178s3 f6486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final R4 f6487b;

    public a(@NonNull C1178s3 c1178s3) {
        super(null);
        C3247p.h(c1178s3);
        this.f6486a = c1178s3;
        R4 r10 = c1178s3.f7587m;
        C1178s3.l(r10);
        this.f6487b = r10;
    }

    @Override // S5.S4
    public final String a() {
        C1693i7 c1693i7 = this.f6487b.f7124a.f7586l;
        C1178s3.l(c1693i7);
        C1574b7 c1574b7 = c1693i7.f18066c;
        if (c1574b7 != null) {
            return c1574b7.f17902b;
        }
        return null;
    }

    @Override // S5.S4
    public final void b(String str, String str2, Bundle bundle) {
        R4 r10 = this.f6487b;
        C1178s3 c1178s3 = r10.f7124a;
        c1178s3.f7585k.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        c1178s3.f7585k.getClass();
        r10.p(str, str2, bundle, true, true, jCurrentTimeMillis, SystemClock.elapsedRealtime());
    }

    @Override // S5.S4
    public final void c(Bundle bundle) {
        R4 r10 = this.f6487b;
        r10.f7124a.f7585k.getClass();
        r10.x(bundle, System.currentTimeMillis());
    }

    @Override // S5.S4
    public final long d() {
        z6 z6Var = this.f6486a.f7583i;
        C1178s3.k(z6Var);
        return z6Var.j0();
    }

    @Override // S5.S4
    public final String e() {
        return this.f6487b.z();
    }

    @Override // S5.S4
    public final void f(String str) {
        C1178s3 c1178s3 = this.f6486a;
        E0 e10 = c1178s3.f7588n;
        C1178s3.j(e10);
        c1178s3.f7585k.getClass();
        e10.i(SystemClock.elapsedRealtime(), str);
    }

    @Override // S5.S4
    public final void g(String str) {
        C1178s3 c1178s3 = this.f6486a;
        E0 e10 = c1178s3.f7588n;
        C1178s3.j(e10);
        c1178s3.f7585k.getClass();
        e10.h(SystemClock.elapsedRealtime(), str);
    }

    @Override // S5.S4
    public final void h(String str, String str2, Bundle bundle) {
        R4 r10 = this.f6486a.f7587m;
        C1178s3.l(r10);
        r10.y(str, str2, bundle);
    }

    @Override // S5.S4
    public final String i() {
        return (String) this.f6487b.f7065g.get();
    }

    @Override // S5.S4
    public final List j(String str, String str2) {
        R4 r10 = this.f6487b;
        C1178s3 c1178s3 = r10.f7124a;
        V6 v10 = c1178s3.f7581g;
        C1178s3.m(v10);
        boolean zN = v10.n();
        N2 n10 = c1178s3.f7580f;
        if (zN) {
            C1178s3.m(n10);
            n10.f6995f.a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        if (C1078f.a()) {
            C1178s3.m(n10);
            n10.f6995f.a("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        V6 v11 = c1178s3.f7581g;
        C1178s3.m(v11);
        v11.r(atomicReference, 5000L, "get conditional user properties", new RunnableC1172r4(r10, atomicReference, null, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return z6.d0(list);
        }
        C1178s3.m(n10);
        n10.f6995f.b(null, "Timed out waiting for get conditional user properties");
        return new ArrayList();
    }

    @Override // S5.S4
    public final int k(String str) {
        R4 r10 = this.f6487b;
        r10.getClass();
        C3247p.e(str);
        r10.f7124a.getClass();
        return 25;
    }

    @Override // S5.S4
    public final Map l(String str, String str2, boolean z10) {
        R4 r10 = this.f6487b;
        C1178s3 c1178s3 = r10.f7124a;
        V6 v10 = c1178s3.f7581g;
        C1178s3.m(v10);
        boolean zN = v10.n();
        N2 n10 = c1178s3.f7580f;
        if (zN) {
            C1178s3.m(n10);
            n10.f6995f.a("Cannot get user properties from analytics worker thread");
            return Collections.emptyMap();
        }
        if (C1078f.a()) {
            C1178s3.m(n10);
            n10.f6995f.a("Cannot get user properties from main thread");
            return Collections.emptyMap();
        }
        AtomicReference atomicReference = new AtomicReference();
        V6 v11 = c1178s3.f7581g;
        C1178s3.m(v11);
        v11.r(atomicReference, 5000L, "get user properties", new RunnableC1179s4(r10, atomicReference, null, str, str2, z10));
        List<u6> list = (List) atomicReference.get();
        if (list == null) {
            C1178s3.m(n10);
            n10.f6995f.b(Boolean.valueOf(z10), "Timed out waiting for handle get user properties, includeInternal");
            return Collections.emptyMap();
        }
        p080f0.a aVar = new p080f0.a(list.size());
        for (u6 u6Var : list) {
            Object objZza = u6Var.zza();
            if (objZza != null) {
                aVar.put(u6Var.f7652b, objZza);
            }
        }
        return aVar;
    }

    @Override // S5.S4
    public final String zzh() {
        C1693i7 c1693i7 = this.f6487b.f7124a.f7586l;
        C1178s3.l(c1693i7);
        C1574b7 c1574b7 = c1693i7.f18066c;
        if (c1574b7 != null) {
            return c1574b7.f17901a;
        }
        return null;
    }
}
