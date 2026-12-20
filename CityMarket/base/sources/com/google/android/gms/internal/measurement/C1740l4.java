package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1740l4 implements InterfaceC1723k4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Eb f18132a = Y2.f17833c.a("measurement.integration.disable_firebase_instance_id", false);

    @Override // com.google.android.gms.internal.measurement.InterfaceC1723k4
    public final boolean zzb() {
        return ((Boolean) f18132a.get()).booleanValue();
    }
}
