package com.google.android.gms.internal.mlkit_vision_barcode;

import java.nio.charset.Charset;

/* loaded from: classes.dex */
class zznq extends zznp {
    protected final byte[] zza;

    zznq(byte[] bArr) {
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzns
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzns) || zzc() != ((zzns) obj).zzc()) {
            return false;
        }
        if (zzc() == 0) {
            return true;
        }
        if (!(obj instanceof zznq)) {
            return obj.equals(this);
        }
        zznq zznqVar = (zznq) obj;
        int zzm = zzm();
        int zzm2 = zznqVar.zzm();
        if (zzm != 0 && zzm2 != 0 && zzm != zzm2) {
            return false;
        }
        int zzc = zzc();
        if (zzc > zznqVar.zzc()) {
            int zzc2 = zzc();
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("Length too large: ");
            sb2.append(zzc);
            sb2.append(zzc2);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (zzc > zznqVar.zzc()) {
            int zzc3 = zznqVar.zzc();
            StringBuilder sb3 = new StringBuilder(59);
            sb3.append("Ran off end of other: 0, ");
            sb3.append(zzc);
            sb3.append(", ");
            sb3.append(zzc3);
            throw new IllegalArgumentException(sb3.toString());
        }
        byte[] bArr = this.zza;
        byte[] bArr2 = zznqVar.zza;
        zznqVar.zzd();
        int i10 = 0;
        int i11 = 0;
        while (i10 < zzc) {
            if (bArr[i10] != bArr2[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzns
    public byte zza(int i10) {
        return this.zza[i10];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzns
    byte zzb(int i10) {
        return this.zza[i10];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzns
    public int zzc() {
        return this.zza.length;
    }

    protected int zzd() {
        return 0;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzns
    public final zzns zze(int i10, int i11) {
        zzns.zzn(0, i11, zzc());
        return i11 == 0 ? zzns.zzb : new zznl(this.zza, 0, i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzns
    final void zzf(zzng zzngVar) {
        ((zznx) zzngVar).zzp(this.zza, 0, zzc());
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzns
    protected final String zzg(Charset charset) {
        return new String(this.zza, 0, zzc(), charset);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzns
    public final boolean zzh() {
        return zzrf.zzb(this.zza, 0, zzc());
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzns
    protected final int zzi(int i10, int i11, int i12) {
        return zzou.zzh(i10, this.zza, 0, i12);
    }
}
