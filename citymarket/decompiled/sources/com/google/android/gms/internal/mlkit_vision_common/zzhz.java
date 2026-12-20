package com.google.android.gms.internal.mlkit_vision_common;

import android.os.SystemClock;

/* loaded from: classes.dex */
public final class zzhz {
    public static void zza(zzhm zzhmVar, final int i10, final int i11, long j10, final int i12, final int i13, final int i14, final int i15) {
        final long elapsedRealtime = SystemClock.elapsedRealtime() - j10;
        zzhmVar.zza(new zzhk(i10, i11, i14, i12, i13, elapsedRealtime, i15) { // from class: com.google.android.gms.internal.mlkit_vision_common.zzhy
            private final int zza;
            private final int zzb;
            private final int zzc;
            private final int zzd;
            private final int zze;
            private final long zzf;
            private final int zzg;

            {
                this.zza = i10;
                this.zzb = i11;
                this.zzc = i14;
                this.zzd = i12;
                this.zze = i13;
                this.zzf = elapsedRealtime;
                this.zzg = i15;
            }

            @Override // com.google.android.gms.internal.mlkit_vision_common.zzhk
            public final zzhn zza() {
                int i16 = this.zza;
                int i17 = this.zzb;
                int i18 = this.zzc;
                int i19 = this.zzd;
                int i20 = this.zze;
                long j11 = this.zzf;
                int i21 = this.zzg;
                zzfj zzfjVar = new zzfj();
                zzfjVar.zzc(i16 != -1 ? i16 != 35 ? i16 != 842094169 ? i16 != 16 ? i16 != 17 ? zzff.UNKNOWN_FORMAT : zzff.NV21 : zzff.NV16 : zzff.YV12 : zzff.YUV_420_888 : zzff.BITMAP);
                zzfjVar.zzb(i17 != 1 ? i17 != 2 ? i17 != 3 ? i17 != 4 ? zzfk.ANDROID_MEDIA_IMAGE : zzfk.FILEPATH : zzfk.BYTEBUFFER : zzfk.BYTEARRAY : zzfk.BITMAP);
                zzfjVar.zzd(Integer.valueOf(i18));
                zzfjVar.zzf(Integer.valueOf(i19));
                zzfjVar.zze(Integer.valueOf(i20));
                zzfjVar.zza(Long.valueOf(j11));
                zzfjVar.zzg(Integer.valueOf(i21));
                zzfl zzh = zzfjVar.zzh();
                zzfr zzfrVar = new zzfr();
                zzfrVar.zzc(zzh);
                return zzhn.zzc(zzfrVar);
            }
        }, zzfp.INPUT_IMAGE_CONSTRUCTION);
    }
}
