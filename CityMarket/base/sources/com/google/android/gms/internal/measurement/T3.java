package com.google.android.gms.internal.measurement;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class T3 implements S3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1951xc f17710a = new C1951xc(Y2.f17833c, 6);

    @Override // com.google.android.gms.internal.measurement.S3
    public final boolean zza() {
        return ((Boolean) f17710a.a(0, "measurement.test.boolean_flag", false).get()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.S3
    public final long zzb() {
        return ((Long) f17710a.b(1, "measurement.test.cached_long_flag", -1L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.S3
    public final double zzc() {
        Ub ub2;
        C1951xc c1951xc = f17710a;
        AtomicReferenceArray atomicReferenceArray = c1951xc.f18473a;
        Ub ub3 = (Ub) atomicReferenceArray.get(2);
        if (ub3 == null) {
            Ob ob2 = c1951xc.f18474b;
            ob2.getClass();
            Hb hb2 = new Hb("com.google.android.gms.measurement", "measurement.test.double_flag", ob2.f17619a, -3.0d);
            while (!atomicReferenceArray.compareAndSet(2, null, hb2)) {
                if (atomicReferenceArray.get(2) != null) {
                    ub2 = (Ub) atomicReferenceArray.get(2);
                    ub2.getClass();
                }
            }
            ub3 = hb2;
            ub2 = ub3;
        } else {
            ub2 = ub3;
        }
        return ((Double) ub2.get()).doubleValue();
    }

    @Override // com.google.android.gms.internal.measurement.S3
    public final long zzd() {
        return ((Long) f17710a.b(3, "measurement.test.int_flag", -2L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.S3
    public final long zze() {
        return ((Long) f17710a.b(4, "measurement.test.long_flag", -1L).get()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.S3
    public final String zzf() {
        return (String) f17710a.c(5, "measurement.test.string_flag", "---").get();
    }
}
