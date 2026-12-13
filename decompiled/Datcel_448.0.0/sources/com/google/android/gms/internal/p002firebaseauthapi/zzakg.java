package com.google.android.gms.internal.p002firebaseauthapi;

import U4.e;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class zzakg extends zzajm {
    private static final Logger zza = Logger.getLogger(zzakg.class.getName());
    private static final boolean zzb = zzanp.zzc();
    zzakj zze;

    public static abstract class zza extends zzakg {
        final byte[] zza;
        final int zzb;
        int zzc;
        int zzd;

        public zza(int i9) {
            super();
            if (i9 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i9, 20)];
            this.zza = bArr;
            this.zzb = bArr.length;
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final int zza() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }

        public final void zzb(int i9) {
            if (!zzakg.zzb) {
                while ((i9 & (-128)) != 0) {
                    byte[] bArr = this.zza;
                    int i10 = this.zzc;
                    this.zzc = i10 + 1;
                    bArr[i10] = (byte) (i9 | 128);
                    this.zzd++;
                    i9 >>>= 7;
                }
                byte[] bArr2 = this.zza;
                int i11 = this.zzc;
                this.zzc = i11 + 1;
                bArr2[i11] = (byte) i9;
                this.zzd++;
                return;
            }
            long j9 = this.zzc;
            while ((i9 & (-128)) != 0) {
                byte[] bArr3 = this.zza;
                int i12 = this.zzc;
                this.zzc = i12 + 1;
                zzanp.zza(bArr3, i12, (byte) (i9 | 128));
                i9 >>>= 7;
            }
            byte[] bArr4 = this.zza;
            int i13 = this.zzc;
            this.zzc = i13 + 1;
            zzanp.zza(bArr4, i13, (byte) i9);
            this.zzd += (int) (this.zzc - j9);
        }

        public final void zza(byte b9) {
            int i9 = this.zzc;
            this.zza[i9] = b9;
            this.zzc = i9 + 1;
            this.zzd++;
        }

        public final void zza(int i9) {
            int i10 = this.zzc;
            byte[] bArr = this.zza;
            bArr[i10] = (byte) i9;
            bArr[i10 + 1] = (byte) (i9 >> 8);
            bArr[i10 + 2] = (byte) (i9 >> 16);
            bArr[i10 + 3] = i9 >> 24;
            this.zzc = i10 + 4;
            this.zzd += 4;
        }

        public final void zzb(long j9) {
            if (zzakg.zzb) {
                long j10 = this.zzc;
                while ((j9 & (-128)) != 0) {
                    byte[] bArr = this.zza;
                    int i9 = this.zzc;
                    this.zzc = i9 + 1;
                    zzanp.zza(bArr, i9, (byte) (((int) j9) | 128));
                    j9 >>>= 7;
                }
                byte[] bArr2 = this.zza;
                int i10 = this.zzc;
                this.zzc = i10 + 1;
                zzanp.zza(bArr2, i10, (byte) j9);
                this.zzd += (int) (this.zzc - j10);
                return;
            }
            while ((j9 & (-128)) != 0) {
                byte[] bArr3 = this.zza;
                int i11 = this.zzc;
                this.zzc = i11 + 1;
                bArr3[i11] = (byte) (((int) j9) | 128);
                this.zzd++;
                j9 >>>= 7;
            }
            byte[] bArr4 = this.zza;
            int i12 = this.zzc;
            this.zzc = i12 + 1;
            bArr4[i12] = (byte) j9;
            this.zzd++;
        }

        public final void zza(long j9) {
            int i9 = this.zzc;
            byte[] bArr = this.zza;
            bArr[i9] = (byte) j9;
            bArr[i9 + 1] = (byte) (j9 >> 8);
            bArr[i9 + 2] = (byte) (j9 >> 16);
            bArr[i9 + 3] = (byte) (j9 >> 24);
            bArr[i9 + 4] = (byte) (j9 >> 32);
            bArr[i9 + 5] = (byte) (j9 >> 40);
            bArr[i9 + 6] = (byte) (j9 >> 48);
            bArr[i9 + 7] = (byte) (j9 >> 56);
            this.zzc = i9 + 8;
            this.zzd += 8;
        }

        public final void zza(int i9, int i10) {
            zzb((i9 << 3) | i10);
        }
    }

    public static class zzb extends IOException {
        public zzb() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        public zzb(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }

        private zzb(String str, Throwable th) {
            super(e.h("CodedOutputStream was writing to a flat byte array and ran out of space.: ", str), th);
        }

        public zzb(int i9, int i10, int i11, Throwable th) {
            this(i9, i10, i11, th);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        private zzb(long j9, long j10, int i9, Throwable th) {
            this("Pos: " + j9 + ", limit: " + j10 + ", len: " + i9, th);
            Locale locale = Locale.US;
        }
    }

    public static class zzc extends zzakg {
        private final byte[] zza;
        private final int zzb;
        private int zzc;

        public zzc(byte[] bArr, int i9, int i10) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            if (((bArr.length - i10) | i10) < 0) {
                Locale locale = Locale.US;
                throw new IllegalArgumentException(e.f("Array range is invalid. Buffer.length=", bArr.length, i10, ", offset=0, length="));
            }
            this.zza = bArr;
            this.zzc = 0;
            this.zzb = i10;
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final int zza() {
            return this.zzb - this.zzc;
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzb(byte b9) {
            int i9 = this.zzc;
            try {
                int i10 = i9 + 1;
                try {
                    this.zza[i9] = b9;
                    this.zzc = i10;
                } catch (IndexOutOfBoundsException e9) {
                    e = e9;
                    i9 = i10;
                    throw new zzb(i9, this.zzb, 1, (Throwable) e);
                }
            } catch (IndexOutOfBoundsException e10) {
                e = e10;
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzc() {
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzd(int i9, zzajp zzajpVar) {
            zzk(1, 3);
            zzl(2, i9);
            zzc(3, zzajpVar);
            zzk(1, 4);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzf(int i9, long j9) {
            zzk(i9, 1);
            zzh(j9);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzh(int i9, int i10) {
            zzk(i9, 5);
            zzk(i10);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzi(int i9, int i10) {
            zzk(i9, 0);
            zzl(i10);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzj(long j9) {
            int i9;
            int i10;
            int i11 = this.zzc;
            if (!zzakg.zzb || zza() < 10) {
                while ((j9 & (-128)) != 0) {
                    try {
                        i10 = i11 + 1;
                    } catch (IndexOutOfBoundsException e9) {
                        e = e9;
                    }
                    try {
                        this.zza[i11] = (byte) (((int) j9) | 128);
                        j9 >>>= 7;
                        i11 = i10;
                    } catch (IndexOutOfBoundsException e10) {
                        e = e10;
                        i11 = i10;
                        throw new zzb(i11, this.zzb, 1, (Throwable) e);
                    }
                }
                i9 = i11 + 1;
                try {
                    this.zza[i11] = (byte) j9;
                } catch (IndexOutOfBoundsException e11) {
                    e = e11;
                    i11 = i9;
                    throw new zzb(i11, this.zzb, 1, (Throwable) e);
                }
            } else {
                while ((j9 & (-128)) != 0) {
                    zzanp.zza(this.zza, i11, (byte) (((int) j9) | 128));
                    j9 >>>= 7;
                    i11++;
                }
                i9 = i11 + 1;
                zzanp.zza(this.zza, i11, (byte) j9);
            }
            this.zzc = i9;
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzk(int i9) {
            int i10 = this.zzc;
            try {
                byte[] bArr = this.zza;
                bArr[i10] = (byte) i9;
                bArr[i10 + 1] = (byte) (i9 >> 8);
                bArr[i10 + 2] = (byte) (i9 >> 16);
                bArr[i10 + 3] = i9 >> 24;
                this.zzc = i10 + 4;
            } catch (IndexOutOfBoundsException e9) {
                throw new zzb(i10, this.zzb, 4, (Throwable) e9);
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzl(int i9) {
            if (i9 >= 0) {
                zzn(i9);
            } else {
                zzj(i9);
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzn(int i9) {
            int i10;
            int i11 = this.zzc;
            while ((i9 & (-128)) != 0) {
                try {
                    i10 = i11 + 1;
                    try {
                        this.zza[i11] = (byte) (i9 | 128);
                        i9 >>>= 7;
                        i11 = i10;
                    } catch (IndexOutOfBoundsException e9) {
                        e = e9;
                        i11 = i10;
                        throw new zzb(i11, this.zzb, 1, (Throwable) e);
                    }
                } catch (IndexOutOfBoundsException e10) {
                    e = e10;
                    throw new zzb(i11, this.zzb, 1, (Throwable) e);
                }
            }
            i10 = i11 + 1;
            this.zza[i11] = (byte) i9;
            this.zzc = i10;
        }

        private final void zzc(byte[] bArr, int i9, int i10) {
            try {
                System.arraycopy(bArr, i9, this.zza, this.zzc, i10);
                this.zzc += i10;
            } catch (IndexOutOfBoundsException e9) {
                throw new zzb(this.zzc, this.zzb, i10, (Throwable) e9);
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajm
        public final void zza(byte[] bArr, int i9, int i10) {
            zzc(bArr, i9, i10);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzh(long j9) {
            int i9 = this.zzc;
            try {
                byte[] bArr = this.zza;
                bArr[i9] = (byte) j9;
                bArr[i9 + 1] = (byte) (j9 >> 8);
                bArr[i9 + 2] = (byte) (j9 >> 16);
                bArr[i9 + 3] = (byte) (j9 >> 24);
                bArr[i9 + 4] = (byte) (j9 >> 32);
                bArr[i9 + 5] = (byte) (j9 >> 40);
                bArr[i9 + 6] = (byte) (j9 >> 48);
                bArr[i9 + 7] = (byte) (j9 >> 56);
                this.zzc = i9 + 8;
            } catch (IndexOutOfBoundsException e9) {
                throw new zzb(i9, this.zzb, 8, (Throwable) e9);
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzl(int i9, int i10) {
            zzk(i9, 0);
            zzn(i10);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzb(int i9, boolean z8) {
            zzk(i9, 0);
            zzb(z8 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzc(int i9, zzajp zzajpVar) {
            zzk(i9, 2);
            zzb(zzajpVar);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzb(byte[] bArr, int i9, int i10) {
            zzn(i10);
            zzc(bArr, 0, i10);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzc(int i9, zzamc zzamcVar, zzamv zzamvVar) {
            zzk(i9, 2);
            zzn(((zzajf) zzamcVar).zza(zzamvVar));
            zzamvVar.zza((zzamv) zzamcVar, (zzaof) this.zze);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzk(int i9, int i10) {
            zzn((i9 << 3) | i10);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzb(zzajp zzajpVar) {
            zzn(zzajpVar.zzb());
            zzajpVar.zza(this);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzc(zzamc zzamcVar) {
            zzn(zzamcVar.zzl());
            zzamcVar.zza(this);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzb(zzamc zzamcVar, zzamv zzamvVar) {
            zzn(((zzajf) zzamcVar).zza(zzamvVar));
            zzamvVar.zza((zzamv) zzamcVar, (zzaof) this.zze);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzb(int i9, zzamc zzamcVar) {
            zzk(1, 3);
            zzl(2, i9);
            zzk(3, 2);
            zzc(zzamcVar);
            zzk(1, 4);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzh(int i9, long j9) {
            zzk(i9, 0);
            zzj(j9);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzb(int i9, String str) {
            zzk(i9, 2);
            zzb(str);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzb(String str) {
            int i9 = this.zzc;
            try {
                int zzj = zzakg.zzj(str.length() * 3);
                int zzj2 = zzakg.zzj(str.length());
                if (zzj2 == zzj) {
                    int i10 = i9 + zzj2;
                    this.zzc = i10;
                    int zza = zzant.zza(str, this.zza, i10, zza());
                    this.zzc = i9;
                    zzn((zza - i9) - zzj2);
                    this.zzc = zza;
                    return;
                }
                zzn(zzant.zza(str));
                this.zzc = zzant.zza(str, this.zza, this.zzc, zza());
            } catch (zzanx e9) {
                this.zzc = i9;
                zza(str, e9);
            } catch (IndexOutOfBoundsException e10) {
                throw new zzb(e10);
            }
        }
    }

    public static int zza(double d4) {
        return 8;
    }

    public static int zzb(int i9, int i10) {
        return zzg(i10) + zzj(i9 << 3);
    }

    public static int zzc(long j9) {
        return 8;
    }

    public static int zzd(int i9) {
        return 4;
    }

    public static int zze(long j9) {
        return 8;
    }

    public static int zzf(int i9) {
        if (i9 > 4096) {
            return 4096;
        }
        return i9;
    }

    public static int zzg(int i9) {
        return 4;
    }

    public static int zzh(int i9) {
        return zzj(zza(i9));
    }

    public static int zzi(int i9) {
        return zzj(i9 << 3);
    }

    public static int zzj(int i9) {
        return (352 - (Integer.numberOfLeadingZeros(i9) * 9)) >>> 6;
    }

    public abstract int zza();

    public abstract void zzb(byte b9);

    public abstract void zzb(int i9, zzamc zzamcVar);

    public abstract void zzb(int i9, String str);

    public abstract void zzb(int i9, boolean z8);

    public abstract void zzb(zzajp zzajpVar);

    public abstract void zzb(zzamc zzamcVar, zzamv zzamvVar);

    public abstract void zzb(String str);

    public abstract void zzb(byte[] bArr, int i9, int i10);

    public abstract void zzc();

    public abstract void zzc(int i9, zzajp zzajpVar);

    public abstract void zzc(int i9, zzamc zzamcVar, zzamv zzamvVar);

    public abstract void zzc(zzamc zzamcVar);

    public abstract void zzd(int i9, zzajp zzajpVar);

    public abstract void zzf(int i9, long j9);

    public abstract void zzh(int i9, int i10);

    public abstract void zzh(int i9, long j9);

    public abstract void zzh(long j9);

    public abstract void zzi(int i9, int i10);

    public abstract void zzj(long j9);

    public abstract void zzk(int i9);

    public abstract void zzk(int i9, int i10);

    public abstract void zzl(int i9);

    public abstract void zzl(int i9, int i10);

    public final void zzm(int i9) {
        zzn(zza(i9));
    }

    public abstract void zzn(int i9);

    public static final class zzd extends zza {
        private final OutputStream zzf;

        public zzd(OutputStream outputStream, int i9) {
            super(i9);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.zzf = outputStream;
        }

        private final void zze() {
            this.zzf.write(this.zza, 0, this.zzc);
            this.zzc = 0;
        }

        private final void zzo(int i9) {
            if (this.zzb - this.zzc < i9) {
                zze();
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajm
        public final void zza(byte[] bArr, int i9, int i10) {
            zzc(bArr, i9, i10);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzb(byte b9) {
            if (this.zzc == this.zzb) {
                zze();
            }
            zza(b9);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzc() {
            if (this.zzc > 0) {
                zze();
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzd(int i9, zzajp zzajpVar) {
            zzk(1, 3);
            zzl(2, i9);
            zzc(3, zzajpVar);
            zzk(1, 4);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzf(int i9, long j9) {
            zzo(18);
            zza(i9, 1);
            zza(j9);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzh(int i9, int i10) {
            zzo(14);
            zza(i9, 5);
            zza(i10);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzi(int i9, int i10) {
            zzo(20);
            zza(i9, 0);
            if (i10 >= 0) {
                zzb(i10);
            } else {
                zzb(i10);
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzj(long j9) {
            zzo(10);
            zzb(j9);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzk(int i9) {
            zzo(4);
            zza(i9);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzl(int i9) {
            if (i9 >= 0) {
                zzn(i9);
            } else {
                zzj(i9);
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzn(int i9) {
            zzo(5);
            zzb(i9);
        }

        private final void zzc(byte[] bArr, int i9, int i10) {
            int i11 = this.zzb;
            int i12 = this.zzc;
            if (i11 - i12 >= i10) {
                System.arraycopy(bArr, i9, this.zza, i12, i10);
                this.zzc += i10;
            } else {
                int i13 = i11 - i12;
                System.arraycopy(bArr, i9, this.zza, i12, i13);
                int i14 = i9 + i13;
                i10 -= i13;
                this.zzc = this.zzb;
                this.zzd += i13;
                zze();
                if (i10 <= this.zzb) {
                    System.arraycopy(bArr, i14, this.zza, 0, i10);
                    this.zzc = i10;
                } else {
                    this.zzf.write(bArr, i14, i10);
                }
            }
            this.zzd += i10;
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzk(int i9, int i10) {
            zzn((i9 << 3) | i10);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzl(int i9, int i10) {
            zzo(20);
            zza(i9, 0);
            zzb(i10);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzb(int i9, boolean z8) {
            zzo(11);
            zza(i9, 0);
            zza(z8 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzh(long j9) {
            zzo(8);
            zza(j9);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzh(int i9, long j9) {
            zzo(20);
            zza(i9, 0);
            zzb(j9);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzb(byte[] bArr, int i9, int i10) {
            zzn(i10);
            zzc(bArr, 0, i10);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzb(zzajp zzajpVar) {
            zzn(zzajpVar.zzb());
            zzajpVar.zza(this);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzb(zzamc zzamcVar, zzamv zzamvVar) {
            zzn(((zzajf) zzamcVar).zza(zzamvVar));
            zzamvVar.zza((zzamv) zzamcVar, (zzaof) this.zze);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzb(int i9, zzamc zzamcVar) {
            zzk(1, 3);
            zzl(2, i9);
            zzk(3, 2);
            zzc(zzamcVar);
            zzk(1, 4);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzc(int i9, zzajp zzajpVar) {
            zzk(i9, 2);
            zzb(zzajpVar);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzc(int i9, zzamc zzamcVar, zzamv zzamvVar) {
            zzk(i9, 2);
            zzb(zzamcVar, zzamvVar);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzb(int i9, String str) {
            zzk(i9, 2);
            zzb(str);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzc(zzamc zzamcVar) {
            zzn(zzamcVar.zzl());
            zzamcVar.zza(this);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakg
        public final void zzb(String str) {
            int zza;
            try {
                int length = str.length() * 3;
                int zzj = zzakg.zzj(length);
                int i9 = zzj + length;
                int i10 = this.zzb;
                if (i9 > i10) {
                    byte[] bArr = new byte[length];
                    int zza2 = zzant.zza(str, bArr, 0, length);
                    zzn(zza2);
                    zza(bArr, 0, zza2);
                    return;
                }
                if (i9 > i10 - this.zzc) {
                    zze();
                }
                int zzj2 = zzakg.zzj(str.length());
                int i11 = this.zzc;
                try {
                    if (zzj2 == zzj) {
                        int i12 = i11 + zzj2;
                        this.zzc = i12;
                        int zza3 = zzant.zza(str, this.zza, i12, this.zzb - i12);
                        this.zzc = i11;
                        zza = (zza3 - i11) - zzj2;
                        zzb(zza);
                        this.zzc = zza3;
                    } else {
                        zza = zzant.zza(str);
                        zzb(zza);
                        this.zzc = zzant.zza(str, this.zza, this.zzc, zza);
                    }
                    this.zzd += zza;
                } catch (zzanx e9) {
                    this.zzd -= this.zzc - i11;
                    this.zzc = i11;
                    throw e9;
                } catch (ArrayIndexOutOfBoundsException e10) {
                    throw new zzb(e10);
                }
            } catch (zzanx e11) {
                zza(str, e11);
            }
        }
    }

    private zzakg() {
    }

    public static int zza(float f9) {
        return 4;
    }

    public static int zzc(int i9) {
        return zzg(i9);
    }

    public static int zze(int i9) {
        return zzg(i9);
    }

    public static int zzf(int i9, int i10) {
        return zzj(zza(i10)) + zzj(i9 << 3);
    }

    public static int zzg(int i9, int i10) {
        return zzj(i10) + zzj(i9 << 3);
    }

    public final void zzi(long j9) {
        zzj(zza(j9));
    }

    public final void zzj(int i9, int i10) {
        zzl(i9, zza(i10));
    }

    private static int zza(int i9) {
        return (i9 >> 31) ^ (i9 << 1);
    }

    public static int zzb(int i9, long j9) {
        return zzg(j9) + zzj(i9 << 3);
    }

    public static int zzc(int i9, int i10) {
        return zzj(i9 << 3) + 4;
    }

    public static int zzd(int i9, int i10) {
        return zzg(i10) + zzj(i9 << 3);
    }

    public static int zze(int i9, int i10) {
        return zzj(i9 << 3) + 4;
    }

    public static int zza(boolean z8) {
        return 1;
    }

    public static int zzc(int i9, long j9) {
        return zzj(i9 << 3) + 8;
    }

    public static int zze(int i9, long j9) {
        return zzg(j9) + zzj(i9 << 3);
    }

    public static int zzf(long j9) {
        return zzg(zza(j9));
    }

    public static int zzg(long j9) {
        return (640 - (Long.numberOfLeadingZeros(j9) * 9)) >>> 6;
    }

    private static long zza(long j9) {
        return (j9 >> 63) ^ (j9 << 1);
    }

    public static int zzb(int i9, zzalk zzalkVar) {
        int zzj = zzj(i9 << 3);
        int zza2 = zzalkVar.zza();
        return zzj(zza2) + zza2 + zzj;
    }

    public static int zzd(long j9) {
        return zzg(j9);
    }

    public final void zzg(int i9, long j9) {
        zzh(i9, zza(j9));
    }

    public static int zza(int i9, boolean z8) {
        return zzj(i9 << 3) + 1;
    }

    public static int zzd(int i9, long j9) {
        return zzg(zza(j9)) + zzj(i9 << 3);
    }

    public static int zza(byte[] bArr) {
        int length = bArr.length;
        return zzj(length) + length;
    }

    public static int zzb(int i9, zzamc zzamcVar, zzamv zzamvVar) {
        return zza(zzamcVar, zzamvVar) + zzj(i9 << 3);
    }

    public static int zza(int i9, zzajp zzajpVar) {
        int zzj = zzj(i9 << 3);
        int zzb2 = zzajpVar.zzb();
        return zzj(zzb2) + zzb2 + zzj;
    }

    public static int zzb(zzamc zzamcVar) {
        int zzl = zzamcVar.zzl();
        return zzj(zzl) + zzl;
    }

    public static int zza(zzajp zzajpVar) {
        int zzb2 = zzajpVar.zzb();
        return zzj(zzb2) + zzb2;
    }

    public static int zzb(int i9, zzajp zzajpVar) {
        return zza(3, zzajpVar) + zzg(2, i9) + (zzj(8) << 1);
    }

    public static int zza(int i9, double d4) {
        return zzj(i9 << 3) + 8;
    }

    public static int zza(int i9, long j9) {
        return zzj(i9 << 3) + 8;
    }

    public static zzakg zzb(byte[] bArr) {
        return new zzc(bArr, 0, bArr.length);
    }

    public static int zza(int i9, float f9) {
        return zzj(i9 << 3) + 4;
    }

    @Deprecated
    public static int zza(int i9, zzamc zzamcVar, zzamv zzamvVar) {
        return ((zzajf) zzamcVar).zza(zzamvVar) + (zzj(i9 << 3) << 1);
    }

    public final void zzb() {
        if (zza() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    @Deprecated
    public static int zza(zzamc zzamcVar) {
        return zzamcVar.zzl();
    }

    public final void zzb(boolean z8) {
        zzb(z8 ? (byte) 1 : (byte) 0);
    }

    public static int zza(int i9, zzalk zzalkVar) {
        return zzb(3, zzalkVar) + zzg(2, i9) + (zzj(8) << 1);
    }

    public final void zzb(int i9, double d4) {
        zzf(i9, Double.doubleToRawLongBits(d4));
    }

    public final void zzb(double d4) {
        zzh(Double.doubleToRawLongBits(d4));
    }

    public final void zzb(int i9, float f9) {
        zzh(i9, Float.floatToRawIntBits(f9));
    }

    public static int zza(zzalk zzalkVar) {
        int zza2 = zzalkVar.zza();
        return zzj(zza2) + zza2;
    }

    public final void zzb(float f9) {
        zzk(Float.floatToRawIntBits(f9));
    }

    public static int zza(int i9, zzamc zzamcVar) {
        return zzb(zzamcVar) + zzj(24) + zzg(2, i9) + (zzj(8) << 1);
    }

    public static int zza(zzamc zzamcVar, zzamv zzamvVar) {
        int zza2 = ((zzajf) zzamcVar).zza(zzamvVar);
        return zzj(zza2) + zza2;
    }

    public static int zza(int i9, String str) {
        return zza(str) + zzj(i9 << 3);
    }

    public static int zza(String str) {
        int length;
        try {
            length = zzant.zza(str);
        } catch (zzanx unused) {
            length = str.getBytes(zzalb.zza).length;
        }
        return zzj(length) + length;
    }

    public static zzakg zza(OutputStream outputStream, int i9) {
        return new zzd(outputStream, i9);
    }

    public final void zza(String str, zzanx zzanxVar) {
        zza.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzanxVar);
        byte[] bytes = str.getBytes(zzalb.zza);
        try {
            zzn(bytes.length);
            zza(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e9) {
            throw new zzb(e9);
        }
    }
}
