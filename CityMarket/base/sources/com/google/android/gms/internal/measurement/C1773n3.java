package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1773n3 implements InterfaceC1756m3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lb f18174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Eb f18175b;

    static {
        Ob ob2 = Y2.f17833c;
        f18174a = new Lb("com.google.android.gms.measurement", "45831073", ob2.f17619a, "");
        f18175b = ob2.a("45831072", false);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1756m3
    public final String zzb() {
        return (String) f18174a.get();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1756m3
    public final boolean zzc() {
        return ((Boolean) f18175b.get()).booleanValue();
    }
}
