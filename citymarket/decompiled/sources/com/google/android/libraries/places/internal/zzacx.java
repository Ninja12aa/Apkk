package com.google.android.libraries.places.internal;

import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes2.dex */
public abstract class zzacx extends zzacf {
    private static final Logger zzb = Logger.getLogger(zzacx.class.getName());
    private static final boolean zzc = zzagd.zzx();
    zzacy zza;

    private zzacx() {
    }

    public static int zzA(int i10) {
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

    public static int zzB(long j10) {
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

    public static zzacx zzC(byte[] bArr) {
        return new zzacu(bArr, 0, bArr.length);
    }

    public static int zzt(zzacp zzacpVar) {
        int zzd = zzacpVar.zzd();
        return zzA(zzd) + zzd;
    }

    @Deprecated
    static int zzu(int i10, zzaer zzaerVar, zzafc zzafcVar) {
        int zzA = zzA(i10 << 3);
        int i11 = zzA + zzA;
        zzacc zzaccVar = (zzacc) zzaerVar;
        int zzr = zzaccVar.zzr();
        if (zzr == -1) {
            zzr = zzafcVar.zza(zzaccVar);
            zzaccVar.zzu(zzr);
        }
        return i11 + zzr;
    }

    public static int zzv(int i10) {
        if (i10 >= 0) {
            return zzA(i10);
        }
        return 10;
    }

    public static int zzw(zzadx zzadxVar) {
        int zza = zzadxVar.zza();
        return zzA(zza) + zza;
    }

    static int zzx(zzaer zzaerVar, zzafc zzafcVar) {
        zzacc zzaccVar = (zzacc) zzaerVar;
        int zzr = zzaccVar.zzr();
        if (zzr == -1) {
            zzr = zzafcVar.zza(zzaccVar);
            zzaccVar.zzu(zzr);
        }
        return zzA(zzr) + zzr;
    }

    public static int zzy(String str) {
        int length;
        try {
            length = zzagh.zzc(str);
        } catch (zzagg unused) {
            length = str.getBytes(zzads.zzb).length;
        }
        return zzA(length) + length;
    }

    public static int zzz(int i10) {
        return zzA(i10 << 3);
    }

    public final void zzD() {
        if (zza() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void zzE(String str, zzagg zzaggVar) {
        zzb.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzaggVar);
        byte[] bytes = str.getBytes(zzads.zzb);
        try {
            int length = bytes.length;
            zzq(length);
            zzl(bytes, 0, length);
        } catch (zzacv e10) {
            throw e10;
        } catch (IndexOutOfBoundsException e11) {
            throw new zzacv(e11);
        }
    }

    public abstract int zza();

    public abstract void zzb(byte b10);

    public abstract void zzd(int i10, boolean z10);

    public abstract void zze(int i10, zzacp zzacpVar);

    public abstract void zzf(int i10, int i11);

    public abstract void zzg(int i10);

    public abstract void zzh(int i10, long j10);

    public abstract void zzi(long j10);

    public abstract void zzj(int i10, int i11);

    public abstract void zzk(int i10);

    public abstract void zzl(byte[] bArr, int i10, int i11);

    public abstract void zzm(int i10, String str);

    public abstract void zzo(int i10, int i11);

    public abstract void zzp(int i10, int i11);

    public abstract void zzq(int i10);

    public abstract void zzr(int i10, long j10);

    public abstract void zzs(long j10);

    /* synthetic */ zzacx(zzacw zzacwVar) {
    }
}
