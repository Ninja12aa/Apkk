package f3;

import B2.l;
import F2.C;
import Y2.P7;
import android.os.Bundle;
import android.os.SystemClock;
import g3.C1352b1;
import g3.C1361e1;
import g3.C1390o0;
import g3.C1396q0;
import g3.C1417y;
import g3.Q1;
import g3.T0;
import g3.T1;
import g3.X;
import h0.C1434e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: f3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1320a extends AbstractC1322c {

    /* renamed from: a, reason: collision with root package name */
    public final C1396q0 f8805a;

    /* renamed from: b, reason: collision with root package name */
    public final T0 f8806b;

    public C1320a(C1396q0 c1396q0) {
        C.h(c1396q0);
        this.f8805a = c1396q0;
        T0 t02 = c1396q0.f9720e0;
        C1396q0.h(t02);
        this.f8806b = t02;
    }

    @Override // g3.U0
    public final void zza(String str, String str2, Bundle bundle) {
        this.f8806b.G(str, str2, bundle);
    }

    @Override // g3.U0
    public final Map zzd(String str, String str2, boolean z2) {
        T0 t02 = this.f8806b;
        C1396q0 c1396q0 = (C1396q0) t02.f2277S;
        C1390o0 c1390o0 = c1396q0.f9714Y;
        C1396q0.i(c1390o0);
        boolean I5 = c1390o0.I();
        X x6 = c1396q0.f9713X;
        if (I5) {
            C1396q0.i(x6);
            x6.f9395X.a("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        if (I3.a.k()) {
            C1396q0.i(x6);
            x6.f9395X.a("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        C1390o0 c1390o02 = c1396q0.f9714Y;
        C1396q0.i(c1390o02);
        c1390o02.M(atomicReference, 5000L, "get user properties", new l(t02, atomicReference, str, str2, z2));
        List<Q1> list = (List) atomicReference.get();
        if (list == null) {
            C1396q0.i(x6);
            x6.f9395X.b(Boolean.valueOf(z2), "Timed out waiting for handle get user properties, includeInternal");
            return Collections.EMPTY_MAP;
        }
        C1434e c1434e = new C1434e(list.size());
        for (Q1 q12 : list) {
            Object a3 = q12.a();
            if (a3 != null) {
                c1434e.put(q12.f9292T, a3);
            }
        }
        return c1434e;
    }

    @Override // g3.U0
    public final String zzh() {
        C1361e1 c1361e1 = ((C1396q0) this.f8806b.f2277S).f9719d0;
        C1396q0.h(c1361e1);
        C1352b1 c1352b1 = c1361e1.f9531U;
        if (c1352b1 != null) {
            return c1352b1.f9445a;
        }
        return null;
    }

    @Override // g3.U0
    public final String zzi() {
        C1361e1 c1361e1 = ((C1396q0) this.f8806b.f2277S).f9719d0;
        C1396q0.h(c1361e1);
        C1352b1 c1352b1 = c1361e1.f9531U;
        if (c1352b1 != null) {
            return c1352b1.f9446b;
        }
        return null;
    }

    @Override // g3.U0
    public final String zzj() {
        return (String) this.f8806b.f9313Y.get();
    }

    @Override // g3.U0
    public final String zzk() {
        return this.f8806b.R();
    }

    @Override // g3.U0
    public final long zzl() {
        T1 t12 = this.f8805a.f9716a0;
        C1396q0.g(t12);
        return t12.A0();
    }

    @Override // g3.U0
    public final void zzm(String str) {
        C1396q0 c1396q0 = this.f8805a;
        C1417y c1417y = c1396q0.f9721f0;
        C1396q0.e(c1417y);
        c1396q0.f9718c0.getClass();
        c1417y.D(SystemClock.elapsedRealtime(), str);
    }

    @Override // g3.U0
    public final void zzn(String str) {
        C1396q0 c1396q0 = this.f8805a;
        C1417y c1417y = c1396q0.f9721f0;
        C1396q0.e(c1417y);
        c1396q0.f9718c0.getClass();
        c1417y.E(SystemClock.elapsedRealtime(), str);
    }

    @Override // g3.U0
    public final void zzo(Bundle bundle) {
        T0 t02 = this.f8806b;
        ((C1396q0) t02.f2277S).f9718c0.getClass();
        t02.P(bundle, System.currentTimeMillis());
    }

    @Override // g3.U0
    public final void zzp(String str, String str2, Bundle bundle) {
        T0 t02 = this.f8805a.f9720e0;
        C1396q0.h(t02);
        t02.Q(str, str2, bundle);
    }

    @Override // g3.U0
    public final List zzq(String str, String str2) {
        T0 t02 = this.f8806b;
        C1396q0 c1396q0 = (C1396q0) t02.f2277S;
        C1390o0 c1390o0 = c1396q0.f9714Y;
        C1396q0.i(c1390o0);
        boolean I5 = c1390o0.I();
        X x6 = c1396q0.f9713X;
        if (I5) {
            C1396q0.i(x6);
            x6.f9395X.a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        if (I3.a.k()) {
            C1396q0.i(x6);
            x6.f9395X.a("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        C1390o0 c1390o02 = c1396q0.f9714Y;
        C1396q0.i(c1390o02);
        c1390o02.M(atomicReference, 5000L, "get conditional user properties", new P7(t02, atomicReference, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return T1.w0(list);
        }
        C1396q0.i(x6);
        x6.f9395X.b(null, "Timed out waiting for get conditional user properties");
        return new ArrayList();
    }

    @Override // g3.U0
    public final int zzr(String str) {
        T0 t02 = this.f8806b;
        t02.getClass();
        C.e(str);
        ((C1396q0) t02.f2277S).getClass();
        return 25;
    }
}
