package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1639f4 implements InterfaceC1622e4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Eb f18002a = Y2.f17833c.a("measurement.session_stitching_token_enabled", false);

    @Override // com.google.android.gms.internal.measurement.InterfaceC1622e4
    public final boolean zzb() {
        return ((Boolean) f18002a.get()).booleanValue();
    }
}
