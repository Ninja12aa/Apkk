package com.google.android.gms.internal.mlkit_vision_face_bundled;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public abstract class zzmy extends zzmh {
    private static final Logger zzb = Logger.getLogger(zzmy.class.getName());
    private static final boolean zzc = zzqf.zzx();
    zzmz zza;

    private zzmy() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzmy(zzmv zzmvVar) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzA(zzov zzovVar, zzph zzphVar) {
        zzma zzmaVar = (zzma) zzovVar;
        int zzp = zzmaVar.zzp();
        if (zzp == -1) {
            zzp = zzphVar.zza(zzmaVar);
            zzmaVar.zzr(zzp);
        }
        return zzD(zzp) + zzp;
    }

    public static int zzB(String str) {
        int length;
        try {
            length = zzqk.zzc(str);
        } catch (zzqj unused) {
            length = str.getBytes(zzny.zza).length;
        }
        return zzD(length) + length;
    }

    public static int zzC(int i) {
        return zzD(i << 3);
    }

    public static int zzD(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int zzE(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i = 6;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    public static zzmy zzF(byte[] bArr) {
        return new zzmw(bArr, 0, bArr.length);
    }

    public static int zzt(byte[] bArr) {
        int length = bArr.length;
        return zzD(length) + length;
    }

    public static int zzu(zzmr zzmrVar) {
        int zzd = zzmrVar.zzd();
        return zzD(zzd) + zzd;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    public static int zzv(int i, zzov zzovVar, zzph zzphVar) {
        int zzD = zzD(i << 3);
        int i2 = zzD + zzD;
        zzma zzmaVar = (zzma) zzovVar;
        int zzp = zzmaVar.zzp();
        if (zzp == -1) {
            zzp = zzphVar.zza(zzmaVar);
            zzmaVar.zzr(zzp);
        }
        return i2 + zzp;
    }

    @Deprecated
    public static int zzw(zzov zzovVar) {
        return zzovVar.zzt();
    }

    public static int zzx(int i) {
        if (i >= 0) {
            return zzD(i);
        }
        return 10;
    }

    public static int zzy(zzod zzodVar) {
        int zza = zzodVar.zza();
        return zzD(zza) + zza;
    }

    public static int zzz(zzov zzovVar) {
        int zzt = zzovVar.zzt();
        return zzD(zzt) + zzt;
    }

    public final void zzG() {
        if (zza() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzH(String str, zzqj zzqjVar) throws IOException {
        zzb.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzqjVar);
        byte[] bytes = str.getBytes(zzny.zza);
        try {
            int length = bytes.length;
            zzq(length);
            zzl(bytes, 0, length);
        } catch (zzmx e) {
            throw e;
        } catch (IndexOutOfBoundsException e2) {
            throw new zzmx(e2);
        }
    }

    public abstract int zza();

    public abstract void zzb(byte b) throws IOException;

    public abstract void zzd(int i, boolean z) throws IOException;

    public abstract void zze(int i, zzmr zzmrVar) throws IOException;

    public abstract void zzf(int i, int i2) throws IOException;

    public abstract void zzg(int i) throws IOException;

    public abstract void zzh(int i, long j) throws IOException;

    public abstract void zzi(long j) throws IOException;

    public abstract void zzj(int i, int i2) throws IOException;

    public abstract void zzk(int i) throws IOException;

    public abstract void zzl(byte[] bArr, int i, int i2) throws IOException;

    public abstract void zzm(int i, String str) throws IOException;

    public abstract void zzo(int i, int i2) throws IOException;

    public abstract void zzp(int i, int i2) throws IOException;

    public abstract void zzq(int i) throws IOException;

    public abstract void zzr(int i, long j) throws IOException;

    public abstract void zzs(long j) throws IOException;
}
