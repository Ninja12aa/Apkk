package com.google.android.gms.internal.measurement;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class zzji extends zzjl {
    private final byte[] zzb;
    private final int zzc;
    private int zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzji(byte[] bArr, int i6, int i7) {
        super(null);
        if (bArr != null) {
            int length = bArr.length;
            if (((length - i7) | i7) >= 0) {
                this.zzb = bArr;
                this.zzd = 0;
                this.zzc = i7;
                return;
            }
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i7)));
        }
        throw new NullPointerException("buffer");
    }

    @Override // com.google.android.gms.internal.measurement.zzjl
    public final int zza() {
        return this.zzc - this.zzd;
    }

    @Override // com.google.android.gms.internal.measurement.zzjl
    public final void zzb(byte b7) {
        try {
            byte[] bArr = this.zzb;
            int i6 = this.zzd;
            this.zzd = i6 + 1;
            bArr[i6] = b7;
        } catch (IndexOutOfBoundsException e6) {
            throw new zzjj(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e6);
        }
    }

    public final void zzc(byte[] bArr, int i6, int i7) {
        try {
            System.arraycopy(bArr, 0, this.zzb, this.zzd, i7);
            this.zzd += i7;
        } catch (IndexOutOfBoundsException e6) {
            throw new zzjj(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), Integer.valueOf(i7)), e6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjl
    public final void zzd(int i6, boolean z6) {
        zzq(i6 << 3);
        zzb(z6 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.measurement.zzjl
    public final void zze(int i6, zzjd zzjdVar) {
        zzq((i6 << 3) | 2);
        zzq(zzjdVar.zzd());
        zzjdVar.zzh(this);
    }

    @Override // com.google.android.gms.internal.measurement.zzjl
    public final void zzf(int i6, int i7) {
        zzq((i6 << 3) | 5);
        zzg(i7);
    }

    @Override // com.google.android.gms.internal.measurement.zzjl
    public final void zzg(int i6) {
        try {
            byte[] bArr = this.zzb;
            int i7 = this.zzd;
            int i8 = i7 + 1;
            this.zzd = i8;
            bArr[i7] = (byte) (i6 & 255);
            int i9 = i7 + 2;
            this.zzd = i9;
            bArr[i8] = (byte) ((i6 >> 8) & 255);
            int i10 = i7 + 3;
            this.zzd = i10;
            bArr[i9] = (byte) ((i6 >> 16) & 255);
            this.zzd = i7 + 4;
            bArr[i10] = (byte) ((i6 >> 24) & 255);
        } catch (IndexOutOfBoundsException e6) {
            throw new zzjj(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjl
    public final void zzh(int i6, long j6) {
        zzq((i6 << 3) | 1);
        zzi(j6);
    }

    @Override // com.google.android.gms.internal.measurement.zzjl
    public final void zzi(long j6) {
        try {
            byte[] bArr = this.zzb;
            int i6 = this.zzd;
            int i7 = i6 + 1;
            this.zzd = i7;
            bArr[i6] = (byte) (((int) j6) & 255);
            int i8 = i6 + 2;
            this.zzd = i8;
            bArr[i7] = (byte) (((int) (j6 >> 8)) & 255);
            int i9 = i6 + 3;
            this.zzd = i9;
            bArr[i8] = (byte) (((int) (j6 >> 16)) & 255);
            int i10 = i6 + 4;
            this.zzd = i10;
            bArr[i9] = (byte) (((int) (j6 >> 24)) & 255);
            int i11 = i6 + 5;
            this.zzd = i11;
            bArr[i10] = (byte) (((int) (j6 >> 32)) & 255);
            int i12 = i6 + 6;
            this.zzd = i12;
            bArr[i11] = (byte) (((int) (j6 >> 40)) & 255);
            int i13 = i6 + 7;
            this.zzd = i13;
            bArr[i12] = (byte) (((int) (j6 >> 48)) & 255);
            this.zzd = i6 + 8;
            bArr[i13] = (byte) (((int) (j6 >> 56)) & 255);
        } catch (IndexOutOfBoundsException e6) {
            throw new zzjj(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjl
    public final void zzj(int i6, int i7) {
        zzq(i6 << 3);
        zzk(i7);
    }

    @Override // com.google.android.gms.internal.measurement.zzjl
    public final void zzk(int i6) {
        if (i6 >= 0) {
            zzq(i6);
        } else {
            zzs(i6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjl
    public final void zzl(byte[] bArr, int i6, int i7) {
        zzc(bArr, 0, i7);
    }

    @Override // com.google.android.gms.internal.measurement.zzjl
    public final void zzm(int i6, String str) {
        zzq((i6 << 3) | 2);
        zzn(str);
    }

    public final void zzn(String str) {
        int i6 = this.zzd;
        try {
            int zzA = zzjl.zzA(str.length() * 3);
            int zzA2 = zzjl.zzA(str.length());
            if (zzA2 == zzA) {
                int i7 = i6 + zzA2;
                this.zzd = i7;
                int zzb = zznc.zzb(str, this.zzb, i7, this.zzc - i7);
                this.zzd = i6;
                zzq((zzb - i6) - zzA2);
                this.zzd = zzb;
                return;
            }
            zzq(zznc.zzc(str));
            byte[] bArr = this.zzb;
            int i8 = this.zzd;
            this.zzd = zznc.zzb(str, bArr, i8, this.zzc - i8);
        } catch (zznb e6) {
            this.zzd = i6;
            zzE(str, e6);
        } catch (IndexOutOfBoundsException e7) {
            throw new zzjj(e7);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjl
    public final void zzo(int i6, int i7) {
        zzq((i6 << 3) | i7);
    }

    @Override // com.google.android.gms.internal.measurement.zzjl
    public final void zzp(int i6, int i7) {
        zzq(i6 << 3);
        zzq(i7);
    }

    @Override // com.google.android.gms.internal.measurement.zzjl
    public final void zzq(int i6) {
        while ((i6 & (-128)) != 0) {
            try {
                byte[] bArr = this.zzb;
                int i7 = this.zzd;
                this.zzd = i7 + 1;
                bArr[i7] = (byte) ((i6 & 127) | 128);
                i6 >>>= 7;
            } catch (IndexOutOfBoundsException e6) {
                throw new zzjj(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e6);
            }
        }
        byte[] bArr2 = this.zzb;
        int i8 = this.zzd;
        this.zzd = i8 + 1;
        bArr2[i8] = (byte) i6;
    }

    @Override // com.google.android.gms.internal.measurement.zzjl
    public final void zzr(int i6, long j6) {
        zzq(i6 << 3);
        zzs(j6);
    }

    @Override // com.google.android.gms.internal.measurement.zzjl
    public final void zzs(long j6) {
        boolean z6;
        z6 = zzjl.zzc;
        if (z6 && this.zzc - this.zzd >= 10) {
            while ((j6 & (-128)) != 0) {
                byte[] bArr = this.zzb;
                int i6 = this.zzd;
                this.zzd = i6 + 1;
                zzmx.zzn(bArr, i6, (byte) ((((int) j6) & 127) | 128));
                j6 >>>= 7;
            }
            byte[] bArr2 = this.zzb;
            int i7 = this.zzd;
            this.zzd = i7 + 1;
            zzmx.zzn(bArr2, i7, (byte) j6);
            return;
        }
        while ((j6 & (-128)) != 0) {
            try {
                byte[] bArr3 = this.zzb;
                int i8 = this.zzd;
                this.zzd = i8 + 1;
                bArr3[i8] = (byte) ((((int) j6) & 127) | 128);
                j6 >>>= 7;
            } catch (IndexOutOfBoundsException e6) {
                throw new zzjj(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e6);
            }
        }
        byte[] bArr4 = this.zzb;
        int i9 = this.zzd;
        this.zzd = i9 + 1;
        bArr4[i9] = (byte) j6;
    }
}
