package com.google.android.gms.internal.measurement;

import androidx.datastore.preferences.protobuf.C0630m;

/* loaded from: classes.dex */
public final class G0 implements N0 {

    /* renamed from: a, reason: collision with root package name */
    public final M f6840a;

    /* renamed from: b, reason: collision with root package name */
    public final C0833g0 f6841b;

    public G0(C0833g0 c0833g0, M m6) {
        C0833g0 c0833g02 = AbstractC0793c0.f7264a;
        this.f6841b = c0833g0;
        this.f6840a = m6;
    }

    @Override // com.google.android.gms.internal.measurement.N0
    public final void a(Object obj, byte[] bArr, int i5, int i6, P p6) {
        AbstractC0863j0 abstractC0863j0 = (AbstractC0863j0) obj;
        if (abstractC0863j0.zzc == T0.f7121f) {
            abstractC0863j0.zzc = T0.a();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.android.gms.internal.measurement.N0
    public final void b(Object obj, Object obj2) {
        O0.b(obj, obj2);
    }

    @Override // com.google.android.gms.internal.measurement.N0
    public final int c(AbstractC0863j0 abstractC0863j0) {
        T0 t02 = abstractC0863j0.zzc;
        int i5 = t02.f7125d;
        if (i5 != -1) {
            return i5;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < t02.f7122a; i7++) {
            int i8 = t02.f7123b[i7] >>> 3;
            U u3 = (U) t02.f7124c[i7];
            int p6 = AbstractC0773a0.p(8);
            int p7 = AbstractC0773a0.p(i8) + AbstractC0773a0.p(16);
            int p8 = AbstractC0773a0.p(24);
            int b2 = u3.b();
            i6 += p6 + p6 + p7 + android.support.v4.media.session.a.e(b2, b2, p8);
        }
        t02.f7125d = i6;
        return i6;
    }

    @Override // com.google.android.gms.internal.measurement.N0
    public final void d(Object obj, P2 p22) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.android.gms.internal.measurement.N0
    public final void e(Object obj, C0630m c0630m, C0783b0 c0783b0) {
        this.f6841b.getClass();
        C0833g0.f(obj);
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.android.gms.internal.measurement.N0
    public final boolean f(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.android.gms.internal.measurement.N0
    public final void g(Object obj) {
        this.f6841b.getClass();
        T0 t02 = ((AbstractC0863j0) obj).zzc;
        if (t02.f7126e) {
            t02.f7126e = false;
        }
        C0833g0 c0833g0 = AbstractC0793c0.f7264a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.android.gms.internal.measurement.N0
    public final boolean h(AbstractC0863j0 abstractC0863j0, AbstractC0863j0 abstractC0863j02) {
        return abstractC0863j0.zzc.equals(abstractC0863j02.zzc);
    }

    @Override // com.google.android.gms.internal.measurement.N0
    public final int i(AbstractC0863j0 abstractC0863j0) {
        return abstractC0863j0.zzc.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.N0
    public final AbstractC0863j0 zza() {
        M m6 = this.f6840a;
        return m6 instanceof AbstractC0863j0 ? ((AbstractC0863j0) m6).i() : ((AbstractC0843h0) ((AbstractC0863j0) m6).s(5)).g();
    }
}
