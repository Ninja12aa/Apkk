package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;

/* loaded from: classes.dex */
class zzgp extends zzgo {
    protected final byte[] zza;

    zzgp(byte[] bArr) {
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.zzgr
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzgr) || zzc() != ((zzgr) obj).zzc()) {
            return false;
        }
        if (zzc() == 0) {
            return true;
        }
        if (!(obj instanceof zzgp)) {
            return obj.equals(this);
        }
        zzgp zzgpVar = (zzgp) obj;
        int zzm = zzm();
        int zzm2 = zzgpVar.zzm();
        if (zzm != 0 && zzm2 != 0 && zzm != zzm2) {
            return false;
        }
        int zzc = zzc();
        if (zzc > zzgpVar.zzc()) {
            int zzc2 = zzc();
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("Length too large: ");
            sb2.append(zzc);
            sb2.append(zzc2);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (zzc > zzgpVar.zzc()) {
            int zzc3 = zzgpVar.zzc();
            StringBuilder sb3 = new StringBuilder(59);
            sb3.append("Ran off end of other: 0, ");
            sb3.append(zzc);
            sb3.append(", ");
            sb3.append(zzc3);
            throw new IllegalArgumentException(sb3.toString());
        }
        byte[] bArr = this.zza;
        byte[] bArr2 = zzgpVar.zza;
        zzgpVar.zzd();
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

    @Override // com.google.android.gms.internal.measurement.zzgr
    public byte zza(int i10) {
        return this.zza[i10];
    }

    @Override // com.google.android.gms.internal.measurement.zzgr
    byte zzb(int i10) {
        return this.zza[i10];
    }

    @Override // com.google.android.gms.internal.measurement.zzgr
    public int zzc() {
        return this.zza.length;
    }

    protected int zzd() {
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.zzgr
    public final zzgr zze(int i10, int i11) {
        int zzn = zzgr.zzn(0, i11, zzc());
        return zzn == 0 ? zzgr.zzb : new zzgm(this.zza, 0, zzn);
    }

    @Override // com.google.android.gms.internal.measurement.zzgr
    final void zzf(zzgi zzgiVar) {
        ((zzgw) zzgiVar).zzp(this.zza, 0, zzc());
    }

    @Override // com.google.android.gms.internal.measurement.zzgr
    protected final String zzg(Charset charset) {
        return new String(this.zza, 0, zzc(), charset);
    }

    @Override // com.google.android.gms.internal.measurement.zzgr
    public final boolean zzh() {
        return zzkk.zzb(this.zza, 0, zzc());
    }

    @Override // com.google.android.gms.internal.measurement.zzgr
    protected final int zzi(int i10, int i11, int i12) {
        return zzhz.zzh(i10, this.zza, 0, i12);
    }
}
