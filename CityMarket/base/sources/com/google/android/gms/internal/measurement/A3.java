package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class A3 implements InterfaceC1976z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Eb f17272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Eb f17273b;

    static {
        Ob ob2 = Y2.f17833c;
        f17272a = ob2.a("measurement.service.store_null_safelist", true);
        f17273b = ob2.a("measurement.service.store_safelist", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1976z3
    public final boolean zzb() {
        return ((Boolean) f17272a.get()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1976z3
    public final boolean zzc() {
        return ((Boolean) f17273b.get()).booleanValue();
    }
}
