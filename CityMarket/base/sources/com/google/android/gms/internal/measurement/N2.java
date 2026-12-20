package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class N2 extends L2 {
    public static final M2 i(Object obj) {
        O1 o10 = (O1) obj;
        M2 m10 = o10.zzc;
        if (m10 != M2.f17560f) {
            return m10;
        }
        M2 m2A = M2.a();
        o10.zzc = m2A;
        return m2A;
    }

    @Override // com.google.android.gms.internal.measurement.L2
    public final void a(int i10, long j10, Object obj) {
        ((M2) obj).f(i10 << 3, Long.valueOf(j10));
    }

    @Override // com.google.android.gms.internal.measurement.L2
    public final /* bridge */ /* synthetic */ void b(Object obj, int i10, int i11) {
        ((M2) obj).f((i10 << 3) | 5, Integer.valueOf(i11));
    }

    @Override // com.google.android.gms.internal.measurement.L2
    public final /* bridge */ /* synthetic */ void c(int i10, long j10, Object obj) {
        ((M2) obj).f((i10 << 3) | 1, Long.valueOf(j10));
    }

    @Override // com.google.android.gms.internal.measurement.L2
    public final /* synthetic */ void d(Object obj, int i10, AbstractC1754m1 abstractC1754m1) {
        ((M2) obj).f((i10 << 3) | 2, abstractC1754m1);
    }

    @Override // com.google.android.gms.internal.measurement.L2
    public final /* bridge */ /* synthetic */ void e(int i10, Object obj, Object obj2) {
        ((M2) obj).f((i10 << 3) | 3, (M2) obj2);
    }

    @Override // com.google.android.gms.internal.measurement.L2
    public final /* synthetic */ M2 f() {
        return M2.a();
    }

    @Override // com.google.android.gms.internal.measurement.L2
    public final /* synthetic */ M2 g(Object obj) {
        M2 m10 = (M2) obj;
        m10.c();
        return m10;
    }
}
