package com.google.android.libraries.places.internal;

import java.nio.charset.Charset;

/* loaded from: classes2.dex */
class zzacm extends zzacl {
    protected final byte[] zza;

    zzacm(byte[] bArr) {
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.android.libraries.places.internal.zzacp
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzacp) || zzd() != ((zzacp) obj).zzd()) {
            return false;
        }
        if (zzd() == 0) {
            return true;
        }
        if (!(obj instanceof zzacm)) {
            return obj.equals(this);
        }
        zzacm zzacmVar = (zzacm) obj;
        int zzk = zzk();
        int zzk2 = zzacmVar.zzk();
        if (zzk != 0 && zzk2 != 0 && zzk != zzk2) {
            return false;
        }
        int zzd = zzd();
        if (zzd > zzacmVar.zzd()) {
            int zzd2 = zzd();
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("Length too large: ");
            sb2.append(zzd);
            sb2.append(zzd2);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (zzd > zzacmVar.zzd()) {
            int zzd3 = zzacmVar.zzd();
            StringBuilder sb3 = new StringBuilder(59);
            sb3.append("Ran off end of other: 0, ");
            sb3.append(zzd);
            sb3.append(", ");
            sb3.append(zzd3);
            throw new IllegalArgumentException(sb3.toString());
        }
        byte[] bArr = this.zza;
        byte[] bArr2 = zzacmVar.zza;
        zzacmVar.zzc();
        int i10 = 0;
        int i11 = 0;
        while (i10 < zzd) {
            if (bArr[i10] != bArr2[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    @Override // com.google.android.libraries.places.internal.zzacp
    public byte zza(int i10) {
        return this.zza[i10];
    }

    @Override // com.google.android.libraries.places.internal.zzacp
    byte zzb(int i10) {
        return this.zza[i10];
    }

    protected int zzc() {
        return 0;
    }

    @Override // com.google.android.libraries.places.internal.zzacp
    public int zzd() {
        return this.zza.length;
    }

    @Override // com.google.android.libraries.places.internal.zzacp
    protected final int zze(int i10, int i11, int i12) {
        return zzads.zzd(i10, this.zza, 0, i12);
    }

    @Override // com.google.android.libraries.places.internal.zzacp
    public final zzacp zzf(int i10, int i11) {
        zzacp.zzj(0, i11, zzd());
        return i11 == 0 ? zzacp.zzb : new zzacj(this.zza, 0, i11);
    }

    @Override // com.google.android.libraries.places.internal.zzacp
    protected final String zzg(Charset charset) {
        return new String(this.zza, 0, zzd(), charset);
    }

    @Override // com.google.android.libraries.places.internal.zzacp
    final void zzh(zzacf zzacfVar) {
        ((zzacu) zzacfVar).zzc(this.zza, 0, zzd());
    }

    @Override // com.google.android.libraries.places.internal.zzacp
    public final boolean zzi() {
        return zzagh.zze(this.zza, 0, zzd());
    }
}
