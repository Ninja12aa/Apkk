package com.google.android.gms.internal.clearcut;

import com.google.common.base.Ascii;
import com.medallia.digital.mobilesdk.j3;
import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class zzbn extends zzba {
    private static final Logger logger = Logger.getLogger(zzbn.class.getName());
    private static final boolean zzfy = zzfd.zzed();
    zzbp zzfz;

    static class zza extends zzbn {
        private final byte[] buffer;
        private final int limit;
        private final int offset;
        private int position;

        zza(byte[] bArr, int i10, int i11) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i12 = i10 + i11;
            if ((i10 | i11 | (bArr.length - i12)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            this.buffer = bArr;
            this.offset = i10;
            this.position = i10;
            this.limit = i12;
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public void flush() {
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void write(byte[] bArr, int i10, int i11) {
            try {
                System.arraycopy(bArr, i10, this.buffer, this.position, i11);
                this.position += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), Integer.valueOf(i11)), e10);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(byte b10) {
            try {
                byte[] bArr = this.buffer;
                int i10 = this.position;
                this.position = i10 + 1;
                bArr[i10] = b10;
            } catch (IndexOutOfBoundsException e10) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e10);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final int zzag() {
            return this.limit - this.position;
        }

        public final int zzai() {
            return this.position - this.offset;
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(int i10, int i11) {
            zzo((i10 << 3) | i11);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzc(int i10, int i11) {
            zzb(i10, 0);
            zzn(i11);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzd(int i10, int i11) {
            zzb(i10, 0);
            zzo(i11);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzf(int i10, int i11) {
            zzb(i10, 5);
            zzq(i11);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzg(String str) {
            int i10 = this.position;
            try {
                int zzt = zzbn.zzt(str.length() * 3);
                int zzt2 = zzbn.zzt(str.length());
                if (zzt2 != zzt) {
                    zzo(zzff.zza(str));
                    this.position = zzff.zza(str, this.buffer, this.position, zzag());
                    return;
                }
                int i11 = i10 + zzt2;
                this.position = i11;
                int zza = zzff.zza(str, this.buffer, i11, zzag());
                this.position = i10;
                zzo((zza - i10) - zzt2);
                this.position = zza;
            } catch (zzfi e10) {
                this.position = i10;
                zza(str, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new zzc(e11);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzn(int i10) {
            if (i10 >= 0) {
                zzo(i10);
            } else {
                zzb(i10);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzo(int i10) {
            if (zzbn.zzfy && zzag() >= 10) {
                while ((i10 & (-128)) != 0) {
                    byte[] bArr = this.buffer;
                    int i11 = this.position;
                    this.position = i11 + 1;
                    zzfd.zza(bArr, i11, (byte) ((i10 & j3.f23712d) | 128));
                    i10 >>>= 7;
                }
                byte[] bArr2 = this.buffer;
                int i12 = this.position;
                this.position = i12 + 1;
                zzfd.zza(bArr2, i12, (byte) i10);
                return;
            }
            while ((i10 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.buffer;
                    int i13 = this.position;
                    this.position = i13 + 1;
                    bArr3[i13] = (byte) ((i10 & j3.f23712d) | 128);
                    i10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e10);
                }
            }
            byte[] bArr4 = this.buffer;
            int i14 = this.position;
            this.position = i14 + 1;
            bArr4[i14] = (byte) i10;
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzq(int i10) {
            try {
                byte[] bArr = this.buffer;
                int i11 = this.position;
                bArr[i11] = (byte) i10;
                bArr[i11 + 1] = (byte) (i10 >> 8);
                bArr[i11 + 2] = (byte) (i10 >> 16);
                this.position = i11 + 4;
                bArr[i11 + 3] = i10 >> Ascii.CAN;
            } catch (IndexOutOfBoundsException e10) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e10);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(int i10, long j10) {
            zzb(i10, 0);
            zzb(j10);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(int i10, zzbb zzbbVar) {
            zzb(1, 3);
            zzd(2, i10);
            zza(3, zzbbVar);
            zzb(1, 4);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzc(int i10, long j10) {
            zzb(i10, 1);
            zzd(j10);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzd(long j10) {
            try {
                byte[] bArr = this.buffer;
                int i10 = this.position;
                bArr[i10] = (byte) j10;
                bArr[i10 + 1] = (byte) (j10 >> 8);
                bArr[i10 + 2] = (byte) (j10 >> 16);
                bArr[i10 + 3] = (byte) (j10 >> 24);
                bArr[i10 + 4] = (byte) (j10 >> 32);
                bArr[i10 + 5] = (byte) (j10 >> 40);
                bArr[i10 + 6] = (byte) (j10 >> 48);
                this.position = i10 + 8;
                bArr[i10 + 7] = (byte) (j10 >> 56);
            } catch (IndexOutOfBoundsException e10) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e10);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(int i10, zzbb zzbbVar) {
            zzb(i10, 2);
            zza(zzbbVar);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(int i10, zzdo zzdoVar) {
            zzb(1, 3);
            zzd(2, i10);
            zza(3, zzdoVar);
            zzb(1, 4);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzd(byte[] bArr, int i10, int i11) {
            zzo(i11);
            write(bArr, 0, i11);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(int i10, zzdo zzdoVar) {
            zzb(i10, 2);
            zzb(zzdoVar);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(int i10, boolean z10) {
            zzb(i10, 0);
            zza(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        final void zza(int i10, zzdo zzdoVar, zzef zzefVar) {
            zzb(i10, 2);
            zzas zzasVar = (zzas) zzdoVar;
            int zzs = zzasVar.zzs();
            if (zzs == -1) {
                zzs = zzefVar.zzm(zzasVar);
                zzasVar.zzf(zzs);
            }
            zzo(zzs);
            zzefVar.zza(zzdoVar, this.zzfz);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(long j10) {
            if (zzbn.zzfy && zzag() >= 10) {
                while ((j10 & (-128)) != 0) {
                    byte[] bArr = this.buffer;
                    int i10 = this.position;
                    this.position = i10 + 1;
                    zzfd.zza(bArr, i10, (byte) ((((int) j10) & j3.f23712d) | 128));
                    j10 >>>= 7;
                }
                byte[] bArr2 = this.buffer;
                int i11 = this.position;
                this.position = i11 + 1;
                zzfd.zza(bArr2, i11, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.buffer;
                    int i12 = this.position;
                    this.position = i12 + 1;
                    bArr3[i12] = (byte) ((((int) j10) & j3.f23712d) | 128);
                    j10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e10);
                }
            }
            byte[] bArr4 = this.buffer;
            int i13 = this.position;
            this.position = i13 + 1;
            bArr4[i13] = (byte) j10;
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(int i10, String str) {
            zzb(i10, 2);
            zzg(str);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(zzdo zzdoVar) {
            zzo(zzdoVar.zzas());
            zzdoVar.zzb(this);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(zzbb zzbbVar) {
            zzo(zzbbVar.size());
            zzbbVar.zza(this);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        final void zza(zzdo zzdoVar, zzef zzefVar) {
            zzas zzasVar = (zzas) zzdoVar;
            int zzs = zzasVar.zzs();
            if (zzs == -1) {
                zzs = zzefVar.zzm(zzasVar);
                zzasVar.zzf(zzs);
            }
            zzo(zzs);
            zzefVar.zza(zzdoVar, this.zzfz);
        }

        @Override // com.google.android.gms.internal.clearcut.zzba
        public final void zza(byte[] bArr, int i10, int i11) {
            write(bArr, i10, i11);
        }
    }

    static final class zzb extends zza {
        private final ByteBuffer zzga;
        private int zzgb;

        zzb(ByteBuffer byteBuffer) {
            super(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            this.zzga = byteBuffer;
            this.zzgb = byteBuffer.position();
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn.zza, com.google.android.gms.internal.clearcut.zzbn
        public final void flush() {
            this.zzga.position(this.zzgb + zzai());
        }
    }

    public static class zzc extends IOException {
        zzc() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        zzc(String str) {
            super(r3.length() != 0 ? "CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(r3) : new String("CodedOutputStream was writing to a flat byte array and ran out of space.: "));
            String valueOf = String.valueOf(str);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        zzc(String str, Throwable th) {
            super(r3.length() != 0 ? "CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(r3) : new String("CodedOutputStream was writing to a flat byte array and ran out of space.: "), th);
            String valueOf = String.valueOf(str);
        }

        zzc(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }
    }

    static final class zzd extends zzbn {
        private final int zzgb;
        private final ByteBuffer zzgc;
        private final ByteBuffer zzgd;

        zzd(ByteBuffer byteBuffer) {
            super();
            this.zzgc = byteBuffer;
            this.zzgd = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            this.zzgb = byteBuffer.position();
        }

        private final void zzi(String str) {
            try {
                zzff.zza(str, this.zzgd);
            } catch (IndexOutOfBoundsException e10) {
                throw new zzc(e10);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void flush() {
            this.zzgc.position(this.zzgd.position());
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void write(byte[] bArr, int i10, int i11) {
            try {
                this.zzgd.put(bArr, i10, i11);
            } catch (IndexOutOfBoundsException e10) {
                throw new zzc(e10);
            } catch (BufferOverflowException e11) {
                throw new zzc(e11);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(byte b10) {
            try {
                this.zzgd.put(b10);
            } catch (BufferOverflowException e10) {
                throw new zzc(e10);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final int zzag() {
            return this.zzgd.remaining();
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(int i10, int i11) {
            zzo((i10 << 3) | i11);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzc(int i10, int i11) {
            zzb(i10, 0);
            zzn(i11);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzd(int i10, int i11) {
            zzb(i10, 0);
            zzo(i11);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzf(int i10, int i11) {
            zzb(i10, 5);
            zzq(i11);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzg(String str) {
            int position = this.zzgd.position();
            try {
                int zzt = zzbn.zzt(str.length() * 3);
                int zzt2 = zzbn.zzt(str.length());
                if (zzt2 != zzt) {
                    zzo(zzff.zza(str));
                    zzi(str);
                    return;
                }
                int position2 = this.zzgd.position() + zzt2;
                this.zzgd.position(position2);
                zzi(str);
                int position3 = this.zzgd.position();
                this.zzgd.position(position);
                zzo(position3 - position2);
                this.zzgd.position(position3);
            } catch (zzfi e10) {
                this.zzgd.position(position);
                zza(str, e10);
            } catch (IllegalArgumentException e11) {
                throw new zzc(e11);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzn(int i10) {
            if (i10 >= 0) {
                zzo(i10);
            } else {
                zzb(i10);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzo(int i10) {
            while ((i10 & (-128)) != 0) {
                try {
                    this.zzgd.put((byte) ((i10 & j3.f23712d) | 128));
                    i10 >>>= 7;
                } catch (BufferOverflowException e10) {
                    throw new zzc(e10);
                }
            }
            this.zzgd.put((byte) i10);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzq(int i10) {
            try {
                this.zzgd.putInt(i10);
            } catch (BufferOverflowException e10) {
                throw new zzc(e10);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(int i10, long j10) {
            zzb(i10, 0);
            zzb(j10);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(int i10, zzbb zzbbVar) {
            zzb(1, 3);
            zzd(2, i10);
            zza(3, zzbbVar);
            zzb(1, 4);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzc(int i10, long j10) {
            zzb(i10, 1);
            zzd(j10);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzd(long j10) {
            try {
                this.zzgd.putLong(j10);
            } catch (BufferOverflowException e10) {
                throw new zzc(e10);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(int i10, zzbb zzbbVar) {
            zzb(i10, 2);
            zza(zzbbVar);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(int i10, zzdo zzdoVar) {
            zzb(1, 3);
            zzd(2, i10);
            zza(3, zzdoVar);
            zzb(1, 4);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzd(byte[] bArr, int i10, int i11) {
            zzo(i11);
            write(bArr, 0, i11);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(int i10, zzdo zzdoVar) {
            zzb(i10, 2);
            zzb(zzdoVar);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(int i10, boolean z10) {
            zzb(i10, 0);
            zza(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        final void zza(int i10, zzdo zzdoVar, zzef zzefVar) {
            zzb(i10, 2);
            zza(zzdoVar, zzefVar);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(long j10) {
            while (((-128) & j10) != 0) {
                try {
                    this.zzgd.put((byte) ((((int) j10) & j3.f23712d) | 128));
                    j10 >>>= 7;
                } catch (BufferOverflowException e10) {
                    throw new zzc(e10);
                }
            }
            this.zzgd.put((byte) j10);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(int i10, String str) {
            zzb(i10, 2);
            zzg(str);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(zzdo zzdoVar) {
            zzo(zzdoVar.zzas());
            zzdoVar.zzb(this);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(zzbb zzbbVar) {
            zzo(zzbbVar.size());
            zzbbVar.zza(this);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        final void zza(zzdo zzdoVar, zzef zzefVar) {
            zzas zzasVar = (zzas) zzdoVar;
            int zzs = zzasVar.zzs();
            if (zzs == -1) {
                zzs = zzefVar.zzm(zzasVar);
                zzasVar.zzf(zzs);
            }
            zzo(zzs);
            zzefVar.zza(zzdoVar, this.zzfz);
        }

        @Override // com.google.android.gms.internal.clearcut.zzba
        public final void zza(byte[] bArr, int i10, int i11) {
            write(bArr, i10, i11);
        }
    }

    static final class zze extends zzbn {
        private final ByteBuffer zzgc;
        private final ByteBuffer zzgd;
        private final long zzge;
        private final long zzgf;
        private final long zzgg;
        private final long zzgh;
        private long zzgi;

        zze(ByteBuffer byteBuffer) {
            super();
            this.zzgc = byteBuffer;
            this.zzgd = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            long zzb = zzfd.zzb(byteBuffer);
            this.zzge = zzb;
            long position = byteBuffer.position() + zzb;
            this.zzgf = position;
            long limit = zzb + byteBuffer.limit();
            this.zzgg = limit;
            this.zzgh = limit - 10;
            this.zzgi = position;
        }

        private final void zzk(long j10) {
            this.zzgd.position((int) (j10 - this.zzge));
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void flush() {
            this.zzgc.position((int) (this.zzgi - this.zzge));
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void write(byte[] bArr, int i10, int i11) {
            if (bArr != null && i10 >= 0 && i11 >= 0 && bArr.length - i11 >= i10) {
                long j10 = i11;
                long j11 = this.zzgg - j10;
                long j12 = this.zzgi;
                if (j11 >= j12) {
                    zzfd.zza(bArr, i10, j12, j10);
                    this.zzgi += j10;
                    return;
                }
            }
            if (bArr != null) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.zzgi), Long.valueOf(this.zzgg), Integer.valueOf(i11)));
            }
            throw new NullPointerException("value");
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(byte b10) {
            long j10 = this.zzgi;
            if (j10 >= this.zzgg) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.zzgi), Long.valueOf(this.zzgg), 1));
            }
            this.zzgi = 1 + j10;
            zzfd.zza(j10, b10);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final int zzag() {
            return (int) (this.zzgg - this.zzgi);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(int i10, int i11) {
            zzo((i10 << 3) | i11);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzc(int i10, int i11) {
            zzb(i10, 0);
            zzn(i11);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzd(int i10, int i11) {
            zzb(i10, 0);
            zzo(i11);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzf(int i10, int i11) {
            zzb(i10, 5);
            zzq(i11);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzg(String str) {
            long j10 = this.zzgi;
            try {
                int zzt = zzbn.zzt(str.length() * 3);
                int zzt2 = zzbn.zzt(str.length());
                if (zzt2 != zzt) {
                    int zza = zzff.zza(str);
                    zzo(zza);
                    zzk(this.zzgi);
                    zzff.zza(str, this.zzgd);
                    this.zzgi += zza;
                    return;
                }
                int i10 = ((int) (this.zzgi - this.zzge)) + zzt2;
                this.zzgd.position(i10);
                zzff.zza(str, this.zzgd);
                int position = this.zzgd.position() - i10;
                zzo(position);
                this.zzgi += position;
            } catch (zzfi e10) {
                this.zzgi = j10;
                zzk(j10);
                zza(str, e10);
            } catch (IllegalArgumentException e11) {
                throw new zzc(e11);
            } catch (IndexOutOfBoundsException e12) {
                throw new zzc(e12);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzn(int i10) {
            if (i10 >= 0) {
                zzo(i10);
            } else {
                zzb(i10);
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzo(int i10) {
            long j10;
            if (this.zzgi <= this.zzgh) {
                while ((i10 & (-128)) != 0) {
                    long j11 = this.zzgi;
                    this.zzgi = j11 + 1;
                    zzfd.zza(j11, (byte) ((i10 & j3.f23712d) | 128));
                    i10 >>>= 7;
                }
                j10 = this.zzgi;
            } else {
                while (true) {
                    j10 = this.zzgi;
                    if (j10 >= this.zzgg) {
                        throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.zzgi), Long.valueOf(this.zzgg), 1));
                    }
                    if ((i10 & (-128)) == 0) {
                        break;
                    }
                    this.zzgi = j10 + 1;
                    zzfd.zza(j10, (byte) ((i10 & j3.f23712d) | 128));
                    i10 >>>= 7;
                }
            }
            this.zzgi = 1 + j10;
            zzfd.zza(j10, (byte) i10);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzq(int i10) {
            this.zzgd.putInt((int) (this.zzgi - this.zzge), i10);
            this.zzgi += 4;
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(int i10, long j10) {
            zzb(i10, 0);
            zzb(j10);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(int i10, zzbb zzbbVar) {
            zzb(1, 3);
            zzd(2, i10);
            zza(3, zzbbVar);
            zzb(1, 4);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzc(int i10, long j10) {
            zzb(i10, 1);
            zzd(j10);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzd(long j10) {
            this.zzgd.putLong((int) (this.zzgi - this.zzge), j10);
            this.zzgi += 8;
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(int i10, zzbb zzbbVar) {
            zzb(i10, 2);
            zza(zzbbVar);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(int i10, zzdo zzdoVar) {
            zzb(1, 3);
            zzd(2, i10);
            zza(3, zzdoVar);
            zzb(1, 4);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzd(byte[] bArr, int i10, int i11) {
            zzo(i11);
            write(bArr, 0, i11);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(int i10, zzdo zzdoVar) {
            zzb(i10, 2);
            zzb(zzdoVar);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(int i10, boolean z10) {
            zzb(i10, 0);
            zza(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        final void zza(int i10, zzdo zzdoVar, zzef zzefVar) {
            zzb(i10, 2);
            zza(zzdoVar, zzefVar);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(long j10) {
            long j11;
            if (this.zzgi <= this.zzgh) {
                while (true) {
                    long j12 = j10 & (-128);
                    j11 = this.zzgi;
                    if (j12 == 0) {
                        break;
                    }
                    this.zzgi = j11 + 1;
                    zzfd.zza(j11, (byte) ((((int) j10) & j3.f23712d) | 128));
                    j10 >>>= 7;
                }
            } else {
                while (true) {
                    j11 = this.zzgi;
                    if (j11 >= this.zzgg) {
                        throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.zzgi), Long.valueOf(this.zzgg), 1));
                    }
                    if ((j10 & (-128)) == 0) {
                        break;
                    }
                    this.zzgi = j11 + 1;
                    zzfd.zza(j11, (byte) ((((int) j10) & j3.f23712d) | 128));
                    j10 >>>= 7;
                }
            }
            this.zzgi = 1 + j11;
            zzfd.zza(j11, (byte) j10);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(int i10, String str) {
            zzb(i10, 2);
            zzg(str);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zzb(zzdo zzdoVar) {
            zzo(zzdoVar.zzas());
            zzdoVar.zzb(this);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        public final void zza(zzbb zzbbVar) {
            zzo(zzbbVar.size());
            zzbbVar.zza(this);
        }

        @Override // com.google.android.gms.internal.clearcut.zzbn
        final void zza(zzdo zzdoVar, zzef zzefVar) {
            zzas zzasVar = (zzas) zzdoVar;
            int zzs = zzasVar.zzs();
            if (zzs == -1) {
                zzs = zzefVar.zzm(zzasVar);
                zzasVar.zzf(zzs);
            }
            zzo(zzs);
            zzefVar.zza(zzdoVar, this.zzfz);
        }

        @Override // com.google.android.gms.internal.clearcut.zzba
        public final void zza(byte[] bArr, int i10, int i11) {
            write(bArr, i10, i11);
        }
    }

    private zzbn() {
    }

    public static int zza(int i10, zzcv zzcvVar) {
        int zzr = zzr(i10);
        int zzas = zzcvVar.zzas();
        return zzr + zzt(zzas) + zzas;
    }

    public static int zzb(double d10) {
        return 8;
    }

    public static int zzc(int i10, zzbb zzbbVar) {
        int zzr = zzr(i10);
        int size = zzbbVar.size();
        return zzr + zzt(size) + size;
    }

    public static int zzd(int i10, long j10) {
        return zzr(i10) + zzf(j10);
    }

    public static int zze(int i10, long j10) {
        return zzr(i10) + zzf(j10);
    }

    public static int zzf(int i10, long j10) {
        return zzr(i10) + zzf(zzj(j10));
    }

    public static int zzg(int i10, int i11) {
        return zzr(i10) + zzs(i11);
    }

    public static int zzh(int i10, int i11) {
        return zzr(i10) + zzt(i11);
    }

    public static int zzi(int i10, int i11) {
        return zzr(i10) + zzt(zzy(i11));
    }

    public static int zzj(int i10, int i11) {
        return zzr(i10) + 4;
    }

    public static int zzk(int i10, int i11) {
        return zzr(i10) + 4;
    }

    public static int zzl(int i10, int i11) {
        return zzr(i10) + zzs(i11);
    }

    public static int zzr(int i10) {
        return zzt(i10 << 3);
    }

    public static int zzs(int i10) {
        if (i10 >= 0) {
            return zzt(i10);
        }
        return 10;
    }

    public static int zzt(int i10) {
        if ((i10 & (-128)) == 0) {
            return 1;
        }
        if ((i10 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i10) == 0) {
            return 3;
        }
        return (i10 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int zzu(int i10) {
        return zzt(zzy(i10));
    }

    public static int zzv(int i10) {
        return 4;
    }

    public static int zzw(int i10) {
        return 4;
    }

    public static int zzx(int i10) {
        return zzs(i10);
    }

    private static int zzy(int i10) {
        return (i10 >> 31) ^ (i10 << 1);
    }

    @Deprecated
    public static int zzz(int i10) {
        return zzt(i10);
    }

    public abstract void flush();

    public abstract void write(byte[] bArr, int i10, int i11);

    public abstract void zza(byte b10);

    public abstract void zza(int i10, long j10);

    public abstract void zza(int i10, zzbb zzbbVar);

    public abstract void zza(int i10, zzdo zzdoVar);

    abstract void zza(int i10, zzdo zzdoVar, zzef zzefVar);

    public abstract void zza(int i10, String str);

    public abstract void zza(zzbb zzbbVar);

    abstract void zza(zzdo zzdoVar, zzef zzefVar);

    public abstract int zzag();

    public abstract void zzb(int i10, int i11);

    public abstract void zzb(int i10, zzbb zzbbVar);

    public abstract void zzb(int i10, zzdo zzdoVar);

    public abstract void zzb(int i10, boolean z10);

    public abstract void zzb(long j10);

    public abstract void zzb(zzdo zzdoVar);

    public abstract void zzc(int i10, int i11);

    public abstract void zzc(int i10, long j10);

    public abstract void zzd(int i10, int i11);

    public abstract void zzd(long j10);

    abstract void zzd(byte[] bArr, int i10, int i11);

    public abstract void zzf(int i10, int i11);

    public abstract void zzg(String str);

    public abstract void zzn(int i10);

    public abstract void zzo(int i10);

    public final void zzp(int i10) {
        zzo(zzy(i10));
    }

    public abstract void zzq(int i10);

    public static int zza(zzcv zzcvVar) {
        int zzas = zzcvVar.zzas();
        return zzt(zzas) + zzas;
    }

    public static int zzb(float f10) {
        return 4;
    }

    public static int zzc(int i10, zzdo zzdoVar) {
        return zzr(i10) + zzc(zzdoVar);
    }

    public static int zzd(int i10, zzbb zzbbVar) {
        return (zzr(1) << 1) + zzh(2, i10) + zzc(3, zzbbVar);
    }

    public static int zze(long j10) {
        return zzf(j10);
    }

    public static int zzf(long j10) {
        int i10;
        if (((-128) & j10) == 0) {
            return 1;
        }
        if (j10 < 0) {
            return 10;
        }
        if (((-34359738368L) & j10) != 0) {
            j10 >>>= 28;
            i10 = 6;
        } else {
            i10 = 2;
        }
        if (((-2097152) & j10) != 0) {
            i10 += 2;
            j10 >>>= 14;
        }
        return (j10 & (-16384)) != 0 ? i10 + 1 : i10;
    }

    public static int zzg(int i10, long j10) {
        return zzr(i10) + 8;
    }

    public static int zzh(int i10, long j10) {
        return zzr(i10) + 8;
    }

    public static int zzi(long j10) {
        return 8;
    }

    private static long zzj(long j10) {
        return (j10 >> 63) ^ (j10 << 1);
    }

    public static zzbn zza(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            return new zzb(byteBuffer);
        }
        if (!byteBuffer.isDirect() || byteBuffer.isReadOnly()) {
            throw new IllegalArgumentException("ByteBuffer is read-only");
        }
        return zzfd.zzee() ? new zze(byteBuffer) : new zzd(byteBuffer);
    }

    public static int zzb(int i10, double d10) {
        return zzr(i10) + 8;
    }

    @Deprecated
    static int zzc(int i10, zzdo zzdoVar, zzef zzefVar) {
        int zzr = zzr(i10) << 1;
        zzas zzasVar = (zzas) zzdoVar;
        int zzs = zzasVar.zzs();
        if (zzs == -1) {
            zzs = zzefVar.zzm(zzasVar);
            zzasVar.zzf(zzs);
        }
        return zzr + zzs;
    }

    public static int zzd(int i10, zzdo zzdoVar) {
        return (zzr(1) << 1) + zzh(2, i10) + zzc(3, zzdoVar);
    }

    public static int zzg(long j10) {
        return zzf(zzj(j10));
    }

    public static int zzh(long j10) {
        return 8;
    }

    public final void zze(int i10, int i11) {
        zzd(i10, zzy(i11));
    }

    public static int zzb(int i10, float f10) {
        return zzr(i10) + 4;
    }

    public static int zzc(int i10, boolean z10) {
        return zzr(i10) + 1;
    }

    @Deprecated
    public static int zzd(zzdo zzdoVar) {
        return zzdoVar.zzas();
    }

    public static int zzh(String str) {
        int length;
        try {
            length = zzff.zza(str);
        } catch (zzfi unused) {
            length = str.getBytes(zzci.UTF_8).length;
        }
        return zzt(length) + length;
    }

    public final void zza(double d10) {
        zzd(Double.doubleToRawLongBits(d10));
    }

    public static int zzb(int i10, zzcv zzcvVar) {
        return (zzr(1) << 1) + zzh(2, i10) + zza(3, zzcvVar);
    }

    public static int zzc(zzdo zzdoVar) {
        int zzas = zzdoVar.zzas();
        return zzt(zzas) + zzas;
    }

    public static int zzd(byte[] bArr) {
        int length = bArr.length;
        return zzt(length) + length;
    }

    public final void zza(float f10) {
        zzq(Float.floatToRawIntBits(f10));
    }

    static int zzb(int i10, zzdo zzdoVar, zzef zzefVar) {
        return zzr(i10) + zzb(zzdoVar, zzefVar);
    }

    public static zzbn zzc(byte[] bArr) {
        return new zza(bArr, 0, bArr.length);
    }

    public final void zza(int i10, double d10) {
        zzc(i10, Double.doubleToRawLongBits(d10));
    }

    public static int zzb(int i10, String str) {
        return zzr(i10) + zzh(str);
    }

    public final void zza(int i10, float f10) {
        zzf(i10, Float.floatToRawIntBits(f10));
    }

    public final void zzc(long j10) {
        zzb(zzj(j10));
    }

    public static int zzb(zzbb zzbbVar) {
        int size = zzbbVar.size();
        return zzt(size) + size;
    }

    final void zza(String str, zzfi zzfiVar) {
        logger.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzfiVar);
        byte[] bytes = str.getBytes(zzci.UTF_8);
        try {
            zzo(bytes.length);
            zza(bytes, 0, bytes.length);
        } catch (zzc e10) {
            throw e10;
        } catch (IndexOutOfBoundsException e11) {
            throw new zzc(e11);
        }
    }

    static int zzb(zzdo zzdoVar, zzef zzefVar) {
        zzas zzasVar = (zzas) zzdoVar;
        int zzs = zzasVar.zzs();
        if (zzs == -1) {
            zzs = zzefVar.zzm(zzasVar);
            zzasVar.zzf(zzs);
        }
        return zzt(zzs) + zzs;
    }

    public final void zza(boolean z10) {
        zza(z10 ? (byte) 1 : (byte) 0);
    }

    public static int zzb(boolean z10) {
        return 1;
    }

    public final void zzb(int i10, long j10) {
        zza(i10, zzj(j10));
    }
}
