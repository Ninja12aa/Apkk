package com.google.android.gms.internal.measurement;

import com.medallia.digital.mobilesdk.j3;

/* loaded from: classes.dex */
final class zzgw extends zzgy {
    private final byte[] zzb;
    private final int zzc;
    private int zzd;

    zzgw(byte[] bArr, int i10, int i11) {
        super(null);
        int length = bArr.length;
        if (((length - i11) | i11) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i11)));
        }
        this.zzb = bArr;
        this.zzd = 0;
        this.zzc = i11;
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    public final void zza(int i10, int i11) {
        zzl((i10 << 3) | i11);
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    public final void zzb(int i10, int i11) {
        zzl(i10 << 3);
        zzk(i11);
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    public final void zzc(int i10, int i11) {
        zzl(i10 << 3);
        zzl(i11);
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    public final void zzd(int i10, int i11) {
        zzl((i10 << 3) | 5);
        zzm(i11);
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    public final void zze(int i10, long j10) {
        zzl(i10 << 3);
        zzn(j10);
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    public final void zzf(int i10, long j10) {
        zzl((i10 << 3) | 1);
        zzo(j10);
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    public final void zzg(int i10, boolean z10) {
        zzl(i10 << 3);
        zzj(z10 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    public final void zzh(int i10, String str) {
        zzl((i10 << 3) | 2);
        zzr(str);
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    public final void zzi(int i10, zzgr zzgrVar) {
        zzl((i10 << 3) | 2);
        zzl(zzgrVar.zzc());
        zzgrVar.zzf(this);
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    public final void zzj(byte b10) {
        try {
            byte[] bArr = this.zzb;
            int i10 = this.zzd;
            this.zzd = i10 + 1;
            bArr[i10] = b10;
        } catch (IndexOutOfBoundsException e10) {
            throw new zzgx(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    public final void zzk(int i10) {
        if (i10 >= 0) {
            zzl(i10);
        } else {
            zzn(i10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    public final void zzl(int i10) {
        boolean z10;
        z10 = zzgy.zzc;
        if (z10) {
            int i11 = zzge.zza;
        }
        while ((i10 & (-128)) != 0) {
            try {
                byte[] bArr = this.zzb;
                int i12 = this.zzd;
                this.zzd = i12 + 1;
                bArr[i12] = (byte) ((i10 & j3.f23712d) | 128);
                i10 >>>= 7;
            } catch (IndexOutOfBoundsException e10) {
                throw new zzgx(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e10);
            }
        }
        byte[] bArr2 = this.zzb;
        int i13 = this.zzd;
        this.zzd = i13 + 1;
        bArr2[i13] = (byte) i10;
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    public final void zzm(int i10) {
        try {
            byte[] bArr = this.zzb;
            int i11 = this.zzd;
            bArr[i11] = (byte) (i10 & j3.f23711c);
            bArr[i11 + 1] = (byte) ((i10 >> 8) & j3.f23711c);
            bArr[i11 + 2] = (byte) ((i10 >> 16) & j3.f23711c);
            this.zzd = i11 + 4;
            bArr[i11 + 3] = (byte) ((i10 >> 24) & j3.f23711c);
        } catch (IndexOutOfBoundsException e10) {
            throw new zzgx(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    public final void zzn(long j10) {
        boolean z10;
        z10 = zzgy.zzc;
        if (z10 && this.zzc - this.zzd >= 10) {
            while ((j10 & (-128)) != 0) {
                byte[] bArr = this.zzb;
                int i10 = this.zzd;
                this.zzd = i10 + 1;
                zzkf.zzp(bArr, i10, (byte) ((((int) j10) & j3.f23712d) | 128));
                j10 >>>= 7;
            }
            byte[] bArr2 = this.zzb;
            int i11 = this.zzd;
            this.zzd = i11 + 1;
            zzkf.zzp(bArr2, i11, (byte) j10);
            return;
        }
        while ((j10 & (-128)) != 0) {
            try {
                byte[] bArr3 = this.zzb;
                int i12 = this.zzd;
                this.zzd = i12 + 1;
                bArr3[i12] = (byte) ((((int) j10) & j3.f23712d) | 128);
                j10 >>>= 7;
            } catch (IndexOutOfBoundsException e10) {
                throw new zzgx(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e10);
            }
        }
        byte[] bArr4 = this.zzb;
        int i13 = this.zzd;
        this.zzd = i13 + 1;
        bArr4[i13] = (byte) j10;
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    public final void zzo(long j10) {
        try {
            byte[] bArr = this.zzb;
            int i10 = this.zzd;
            bArr[i10] = (byte) (((int) j10) & j3.f23711c);
            bArr[i10 + 1] = (byte) (((int) (j10 >> 8)) & j3.f23711c);
            bArr[i10 + 2] = (byte) (((int) (j10 >> 16)) & j3.f23711c);
            bArr[i10 + 3] = (byte) (((int) (j10 >> 24)) & j3.f23711c);
            bArr[i10 + 4] = (byte) (((int) (j10 >> 32)) & j3.f23711c);
            bArr[i10 + 5] = (byte) (((int) (j10 >> 40)) & j3.f23711c);
            bArr[i10 + 6] = (byte) (((int) (j10 >> 48)) & j3.f23711c);
            this.zzd = i10 + 8;
            bArr[i10 + 7] = (byte) (((int) (j10 >> 56)) & j3.f23711c);
        } catch (IndexOutOfBoundsException e10) {
            throw new zzgx(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e10);
        }
    }

    public final void zzp(byte[] bArr, int i10, int i11) {
        try {
            System.arraycopy(bArr, 0, this.zzb, this.zzd, i11);
            this.zzd += i11;
        } catch (IndexOutOfBoundsException e10) {
            throw new zzgx(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), Integer.valueOf(i11)), e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    public final void zzq(byte[] bArr, int i10, int i11) {
        zzp(bArr, 0, i11);
    }

    public final void zzr(String str) {
        int i10 = this.zzd;
        try {
            int zzw = zzgy.zzw(str.length() * 3);
            int zzw2 = zzgy.zzw(str.length());
            if (zzw2 != zzw) {
                zzl(zzkk.zzc(str));
                byte[] bArr = this.zzb;
                int i11 = this.zzd;
                this.zzd = zzkk.zzd(str, bArr, i11, this.zzc - i11);
                return;
            }
            int i12 = i10 + zzw2;
            this.zzd = i12;
            int zzd = zzkk.zzd(str, this.zzb, i12, this.zzc - i12);
            this.zzd = i10;
            zzl((zzd - i10) - zzw2);
            this.zzd = zzd;
        } catch (zzkj e10) {
            this.zzd = i10;
            zzD(str, e10);
        } catch (IndexOutOfBoundsException e11) {
            throw new zzgx(e11);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    public final int zzs() {
        return this.zzc - this.zzd;
    }
}
