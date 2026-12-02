package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
