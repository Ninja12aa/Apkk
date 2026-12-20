package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class X1 implements K1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N1 f19206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f19208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19209d;

    public X1(N1 n10, String str, Object[] objArr) {
        this.f19206a = n10;
        this.f19207b = str;
        this.f19208c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f19209d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 1;
        int i12 = 13;
        while (true) {
            int i13 = i11 + 1;
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 < 55296) {
                this.f19209d = i10 | (cCharAt2 << i12);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i11 = i13;
            }
        }
    }

    public final String a() {
        return this.f19207b;
    }

    public final Object[] b() {
        return this.f19208c;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K1
    public final N1 zza() {
        return this.f19206a;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K1
    public final boolean zzb() {
        return (this.f19209d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.K1
    public final int zzc() {
        int i10 = this.f19209d;
        if ((i10 & 1) != 0) {
            return 1;
        }
        return (i10 & 4) == 4 ? 3 : 2;
    }
}
