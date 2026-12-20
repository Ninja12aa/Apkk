package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2262g1 implements Y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zzhf f19245b;

    public C2262g1(InterfaceC2287l1 interfaceC2287l1, int i10, zzhf zzhfVar, boolean z10, boolean z11) {
        this.f19244a = i10;
        this.f19245b = zzhfVar;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return this.f19244a - ((C2262g1) obj).f19244a;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.Y0
    public final C2247d1 p(M1 m1, N1 n10) {
        C2247d1 c2247d1 = (C2247d1) m1;
        c2247d1.f((AbstractC2272i1) n10);
        return c2247d1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.Y0
    public final int zza() {
        return this.f19244a;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.Y0
    public final S1 zzc() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.Y0
    public final zzhf zzd() {
        return this.f19245b;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.Y0
    public final zzhg zze() {
        return this.f19245b.zza();
    }
}
