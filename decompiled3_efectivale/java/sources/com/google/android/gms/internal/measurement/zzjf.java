package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class zzjf extends zzjh {
    private final byte[] zzb;
    private int zzc;
    private int zzd;
    private int zze;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzjf(byte[] bArr, int i6, int i7, boolean z6, zzje zzjeVar) {
        super(null);
        this.zze = Integer.MAX_VALUE;
        this.zzb = bArr;
        this.zzc = 0;
    }

    public final int zza(int i6) {
        int i7 = this.zze;
        this.zze = 0;
        int i8 = this.zzc + this.zzd;
        this.zzc = i8;
        if (i8 > 0) {
            this.zzd = i8;
            this.zzc = 0;
            return i7;
        }
        this.zzd = 0;
        return i7;
    }
}
