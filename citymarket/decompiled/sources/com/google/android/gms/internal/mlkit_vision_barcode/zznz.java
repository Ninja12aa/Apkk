package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class zznz extends zzng {
    private static final Logger zzb = Logger.getLogger(zznz.class.getName());
    private static final boolean zzc = zzra.zza();
    zzoa zza;

    private zznz() {
    }

    public static int zzA(zzns zznsVar) {
        int zzc2 = zznsVar.zzc();
        return zzw(zzc2) + zzc2;
    }

    static int zzB(zzpr zzprVar, zzqc zzqcVar) {
        zznd zzndVar = (zznd) zzprVar;
        int zzd = zzndVar.zzd();
        if (zzd == -1) {
            zzd = zzqcVar.zzd(zzndVar);
            zzndVar.zze(zzd);
        }
        return zzw(zzd) + zzd;
    }

    public static int zzC(int i10) {
        return (i10 >> 31) ^ (i10 + i10);
    }

    public static long zzD(long j10) {
        return (j10 >> 63) ^ (j10 + j10);
    }

    @Deprecated
    static int zzG(int i10, zzpr zzprVar, zzqc zzqcVar) {
        int zzw = zzw(i10 << 3);
        int i11 = zzw + zzw;
        zznd zzndVar = (zznd) zzprVar;
        int zzd = zzndVar.zzd();
        if (zzd == -1) {
            zzd = zzqcVar.zzd(zzndVar);
            zzndVar.zze(zzd);
        }
        return i11 + zzd;
    }

    public static zznz zzt(byte[] bArr) {
        return new zznx(bArr, 0, bArr.length);
    }

    public static int zzu(int i10) {
        return zzw(i10 << 3);
    }

    public static int zzv(int i10) {
        if (i10 >= 0) {
            return zzw(i10);
        }
        return 10;
    }

    public static int zzw(int i10) {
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

    public static int zzx(long j10) {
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

    public static int zzy(String str) {
        int length;
        try {
            length = zzrf.zzc(str);
        } catch (zzrd unused) {
            length = str.getBytes(zzou.zza).length;
        }
        return zzw(length) + length;
    }

    public static int zzz(zzoz zzozVar) {
        int zza = zzozVar.zza();
        return zzw(zza) + zza;
    }

    public final void zzE() {
        if (zzs() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void zzF(String str, zzrd zzrdVar) {
        zzb.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzrdVar);
        byte[] bytes = str.getBytes(zzou.zza);
        try {
            int length = bytes.length;
            zzl(length);
            zzq(bytes, 0, length);
        } catch (zzny e10) {
            throw e10;
        } catch (IndexOutOfBoundsException e11) {
            throw new zzny(e11);
        }
    }

    public abstract void zza(int i10, int i11);

    public abstract void zzb(int i10, int i11);

    public abstract void zzc(int i10, int i11);

    public abstract void zzd(int i10, int i11);

    public abstract void zze(int i10, long j10);

    public abstract void zzf(int i10, long j10);

    public abstract void zzg(int i10, boolean z10);

    public abstract void zzh(int i10, String str);

    public abstract void zzi(int i10, zzns zznsVar);

    public abstract void zzj(byte b10);

    public abstract void zzk(int i10);

    public abstract void zzl(int i10);

    public abstract void zzm(int i10);

    public abstract void zzn(long j10);

    public abstract void zzo(long j10);

    public abstract void zzq(byte[] bArr, int i10, int i11);

    public abstract int zzs();

    /* synthetic */ zznz(zznw zznwVar) {
    }
}
