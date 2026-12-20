package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class G3 implements F3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Eb f17423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Eb f17424b;

    static {
        Ob ob2 = Y2.f17833c;
        f17423a = ob2.a("45808752", false);
        f17424b = ob2.a("45776567", false);
    }

    @Override // com.google.android.gms.internal.measurement.F3
    public final boolean zza() {
        return ((Boolean) f17423a.get()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.F3
    public final boolean zzb() {
        return ((Boolean) f17424b.get()).booleanValue();
    }
}
