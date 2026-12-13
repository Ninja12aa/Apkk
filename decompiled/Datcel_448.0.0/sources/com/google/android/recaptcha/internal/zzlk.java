package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
final class zzlk extends zzln {
    private final byte[] zzb;
    private final int zzc;
    private int zzd;

    public zzlk(byte[] bArr, int i9, int i10) {
        super(null);
        int length = bArr.length;
        if (((length - i10) | i10) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i10)));
        }
        this.zzb = bArr;
        this.zzd = 0;
        this.zzc = i10;
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final int zza() {
        return this.zzc - this.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzb(byte b9) {
        try {
            byte[] bArr = this.zzb;
            int i9 = this.zzd;
            this.zzd = i9 + 1;
            bArr[i9] = b9;
        } catch (IndexOutOfBoundsException e9) {
            throw new zzll(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e9);
        }
    }

    public final void zzc(byte[] bArr, int i9, int i10) {
        try {
            System.arraycopy(bArr, 0, this.zzb, this.zzd, i10);
            this.zzd += i10;
        } catch (IndexOutOfBoundsException e9) {
            throw new zzll(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), Integer.valueOf(i10)), e9);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzd(int i9, boolean z8) {
        zzt(i9 << 3);
        zzb(z8 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zze(int i9, zzle zzleVar) {
        zzt((i9 << 3) | 2);
        zzt(zzleVar.zzd());
        zzleVar.zzh(this);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzf(int i9, int i10) {
        zzt((i9 << 3) | 5);
        zzg(i10);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzg(int i9) {
        try {
            byte[] bArr = this.zzb;
            int i10 = this.zzd;
            int i11 = i10 + 1;
            this.zzd = i11;
            bArr[i10] = (byte) (i9 & 255);
            int i12 = i10 + 2;
            this.zzd = i12;
            bArr[i11] = (byte) ((i9 >> 8) & 255);
            int i13 = i10 + 3;
            this.zzd = i13;
            bArr[i12] = (byte) ((i9 >> 16) & 255);
            this.zzd = i10 + 4;
            bArr[i13] = (byte) ((i9 >> 24) & 255);
        } catch (IndexOutOfBoundsException e9) {
            throw new zzll(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e9);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzh(int i9, long j9) {
        zzt((i9 << 3) | 1);
        zzi(j9);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzi(long j9) {
        try {
            byte[] bArr = this.zzb;
            int i9 = this.zzd;
            int i10 = i9 + 1;
            this.zzd = i10;
            bArr[i9] = (byte) (((int) j9) & 255);
            int i11 = i9 + 2;
            this.zzd = i11;
            bArr[i10] = (byte) (((int) (j9 >> 8)) & 255);
            int i12 = i9 + 3;
            this.zzd = i12;
            bArr[i11] = (byte) (((int) (j9 >> 16)) & 255);
            int i13 = i9 + 4;
            this.zzd = i13;
            bArr[i12] = (byte) (((int) (j9 >> 24)) & 255);
            int i14 = i9 + 5;
            this.zzd = i14;
            bArr[i13] = (byte) (((int) (j9 >> 32)) & 255);
            int i15 = i9 + 6;
            this.zzd = i15;
            bArr[i14] = (byte) (((int) (j9 >> 40)) & 255);
            int i16 = i9 + 7;
            this.zzd = i16;
            bArr[i15] = (byte) (((int) (j9 >> 48)) & 255);
            this.zzd = i9 + 8;
            bArr[i16] = (byte) (((int) (j9 >> 56)) & 255);
        } catch (IndexOutOfBoundsException e9) {
            throw new zzll(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e9);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzj(int i9, int i10) {
        zzt(i9 << 3);
        zzk(i10);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzk(int i9) {
        if (i9 >= 0) {
            zzt(i9);
        } else {
            zzv(i9);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzl(byte[] bArr, int i9, int i10) {
        zzc(bArr, 0, i10);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzm(int i9, zzoi zzoiVar, zzow zzowVar) {
        zzt((i9 << 3) | 2);
        zzt(((zzko) zzoiVar).zza(zzowVar));
        zzowVar.zzj(zzoiVar, this.zza);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzn(int i9, zzoi zzoiVar) {
        zzt(11);
        zzs(2, i9);
        zzt(26);
        zzt(zzoiVar.zzo());
        zzoiVar.zze(this);
        zzt(12);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzo(int i9, zzle zzleVar) {
        zzt(11);
        zzs(2, i9);
        zze(3, zzleVar);
        zzt(12);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzp(int i9, String str) {
        zzt((i9 << 3) | 2);
        zzq(str);
    }

    public final void zzq(String str) {
        int i9 = this.zzd;
        try {
            int zzA = zzln.zzA(str.length() * 3);
            int zzA2 = zzln.zzA(str.length());
            if (zzA2 != zzA) {
                zzt(zzpv.zzc(str));
                byte[] bArr = this.zzb;
                int i10 = this.zzd;
                this.zzd = zzpv.zzb(str, bArr, i10, this.zzc - i10);
                return;
            }
            int i11 = i9 + zzA2;
            this.zzd = i11;
            int zzb = zzpv.zzb(str, this.zzb, i11, this.zzc - i11);
            this.zzd = i9;
            zzt((zzb - i9) - zzA2);
            this.zzd = zzb;
        } catch (zzpu e9) {
            this.zzd = i9;
            zzD(str, e9);
        } catch (IndexOutOfBoundsException e10) {
            throw new zzll(e10);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzr(int i9, int i10) {
        zzt((i9 << 3) | i10);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzs(int i9, int i10) {
        zzt(i9 << 3);
        zzt(i10);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzt(int i9) {
        while ((i9 & (-128)) != 0) {
            try {
                byte[] bArr = this.zzb;
                int i10 = this.zzd;
                this.zzd = i10 + 1;
                bArr[i10] = (byte) ((i9 | 128) & 255);
                i9 >>>= 7;
            } catch (IndexOutOfBoundsException e9) {
                throw new zzll(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e9);
            }
        }
        byte[] bArr2 = this.zzb;
        int i11 = this.zzd;
        this.zzd = i11 + 1;
        bArr2[i11] = (byte) i9;
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzu(int i9, long j9) {
        zzt(i9 << 3);
        zzv(j9);
    }

    @Override // com.google.android.recaptcha.internal.zzln
    public final void zzv(long j9) {
        boolean z8;
        z8 = zzln.zzc;
        if (!z8 || this.zzc - this.zzd < 10) {
            while ((j9 & (-128)) != 0) {
                try {
                    byte[] bArr = this.zzb;
                    int i9 = this.zzd;
                    this.zzd = i9 + 1;
                    bArr[i9] = (byte) ((((int) j9) | 128) & 255);
                    j9 >>>= 7;
                } catch (IndexOutOfBoundsException e9) {
                    throw new zzll(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e9);
                }
            }
            byte[] bArr2 = this.zzb;
            int i10 = this.zzd;
            this.zzd = i10 + 1;
            bArr2[i10] = (byte) j9;
            return;
        }
        while (true) {
            int i11 = (int) j9;
            if ((j9 & (-128)) == 0) {
                byte[] bArr3 = this.zzb;
                int i12 = this.zzd;
                this.zzd = i12 + 1;
                zzps.zzn(bArr3, i12, (byte) i11);
                return;
            }
            byte[] bArr4 = this.zzb;
            int i13 = this.zzd;
            this.zzd = i13 + 1;
            zzps.zzn(bArr4, i13, (byte) ((i11 | 128) & 255));
            j9 >>>= 7;
        }
    }
}
