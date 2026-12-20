package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1588c4 implements InterfaceC1571b4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Eb f17932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Eb f17933b;

    static {
        Ob ob2 = Y2.f17833c;
        f17932a = ob2.a("45831662", false);
        f17933b = ob2.a("45788520", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1571b4
    public final boolean zza() {
        return ((Boolean) f17932a.get()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1571b4
    public final boolean zzb() {
        return ((Boolean) f17933b.get()).booleanValue();
    }
}
