package com.google.android.gms.internal.mlkit_vision_barcode;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class zzou {
    static final Charset zza = Charset.forName("UTF-8");
    static final Charset zzb = Charset.forName("ISO-8859-1");
    public static final byte[] zzc;
    public static final ByteBuffer zzd;
    public static final zznv zze;

    static {
        byte[] bArr = new byte[0];
        zzc = bArr;
        zzd = ByteBuffer.wrap(bArr);
        zznu zznuVar = new zznu(bArr, 0, 0, false, null);
        try {
            zznuVar.zza(0);
            zze = zznuVar;
        } catch (zzow e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    static <T> T zza(T t10) {
        t10.getClass();
        return t10;
    }

    static <T> T zzb(T t10, String str) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(str);
    }

    public static boolean zzc(byte[] bArr) {
        return zzrf.zza(bArr);
    }

    public static String zzd(byte[] bArr) {
        return new String(bArr, zza);
    }

    public static int zze(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    public static int zzf(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    public static int zzg(byte[] bArr) {
        int length = bArr.length;
        int zzh = zzh(length, bArr, 0, length);
        if (zzh == 0) {
            return 1;
        }
        return zzh;
    }

    static int zzh(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    static Object zzi(Object obj, Object obj2) {
        return ((zzpr) obj).zzo().zzc((zzpr) obj2).zzh();
    }
}
