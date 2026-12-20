package com.google.android.gms.internal.mlkit_vision_barcode;

import com.medallia.digital.mobilesdk.j3;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
final class zzra {
    static final long zza;
    static final boolean zzb;
    private static final Unsafe zzc;
    private static final Class<?> zzd;
    private static final boolean zze;
    private static final boolean zzf;
    private static final zzqz zzg;
    private static final boolean zzh;
    private static final boolean zzi;

    static {
        Unsafe zzr = zzr();
        zzc = zzr;
        zzd = zznf.zzb();
        boolean zzE = zzE(Long.TYPE);
        zze = zzE;
        boolean zzE2 = zzE(Integer.TYPE);
        zzf = zzE2;
        zzqz zzqzVar = null;
        if (zzr != null) {
            if (!zznf.zza()) {
                zzqzVar = new zzqy(zzr);
            } else if (zzE) {
                zzqzVar = new zzqx(zzr);
            } else if (zzE2) {
                zzqzVar = new zzqw(zzr);
            }
        }
        zzg = zzqzVar;
        zzh = zzqzVar == null ? false : zzqzVar.zzj();
        zzi = zzqzVar == null ? false : zzqzVar.zzi();
        zza = zzC(byte[].class);
        zzC(boolean[].class);
        zzD(boolean[].class);
        zzC(int[].class);
        zzD(int[].class);
        zzC(long[].class);
        zzD(long[].class);
        zzC(float[].class);
        zzD(float[].class);
        zzC(double[].class);
        zzD(double[].class);
        zzC(Object[].class);
        zzD(Object[].class);
        Field zzF = zzF();
        if (zzF != null && zzqzVar != null) {
            zzqzVar.zzk(zzF);
        }
        zzb = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private zzra() {
    }

    private static int zzC(Class<?> cls) {
        if (zzi) {
            return zzg.zzl(cls);
        }
        return -1;
    }

    private static int zzD(Class<?> cls) {
        if (zzi) {
            return zzg.zzm(cls);
        }
        return -1;
    }

    private static boolean zzE(Class<?> cls) {
        if (!zznf.zza()) {
            return false;
        }
        try {
            Class<?> cls2 = zzd;
            Class<?> cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class<?> cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Field zzF() {
        Field zzG;
        if (zznf.zza() && (zzG = zzG(Buffer.class, "effectiveDirectAddress")) != null) {
            return zzG;
        }
        Field zzG2 = zzG(Buffer.class, "address");
        if (zzG2 == null || zzG2.getType() != Long.TYPE) {
            return null;
        }
        return zzG2;
    }

    private static Field zzG(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte zzH(Object obj, long j10) {
        return (byte) ((zzg.zzn(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & j3.f23711c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte zzI(Object obj, long j10) {
        return (byte) ((zzg.zzn(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & j3.f23711c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzJ(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        zzqz zzqzVar = zzg;
        int zzn = zzqzVar.zzn(obj, j11);
        int i10 = ((~((int) j10)) & 3) << 3;
        zzqzVar.zzo(obj, j11, ((255 & b10) << i10) | (zzn & (~(j3.f23711c << i10))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzK(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        zzqz zzqzVar = zzg;
        int i10 = (((int) j10) & 3) << 3;
        zzqzVar.zzo(obj, j11, ((255 & b10) << i10) | (zzqzVar.zzn(obj, j11) & (~(j3.f23711c << i10))));
    }

    static boolean zza() {
        return zzi;
    }

    static boolean zzb() {
        return zzh;
    }

    static <T> T zzc(Class<T> cls) {
        try {
            return (T) zzc.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    static int zzd(Object obj, long j10) {
        return zzg.zzn(obj, j10);
    }

    static void zze(Object obj, long j10, int i10) {
        zzg.zzo(obj, j10, i10);
    }

    static long zzf(Object obj, long j10) {
        return zzg.zzp(obj, j10);
    }

    static void zzg(Object obj, long j10, long j11) {
        zzg.zzq(obj, j10, j11);
    }

    static boolean zzh(Object obj, long j10) {
        return zzg.zzc(obj, j10);
    }

    static void zzi(Object obj, long j10, boolean z10) {
        zzg.zzd(obj, j10, z10);
    }

    static float zzj(Object obj, long j10) {
        return zzg.zze(obj, j10);
    }

    static void zzk(Object obj, long j10, float f10) {
        zzg.zzf(obj, j10, f10);
    }

    static double zzl(Object obj, long j10) {
        return zzg.zzg(obj, j10);
    }

    static void zzm(Object obj, long j10, double d10) {
        zzg.zzh(obj, j10, d10);
    }

    static Object zzn(Object obj, long j10) {
        return zzg.zzr(obj, j10);
    }

    static void zzo(Object obj, long j10, Object obj2) {
        zzg.zzs(obj, j10, obj2);
    }

    static byte zzp(byte[] bArr, long j10) {
        return zzg.zza(bArr, zza + j10);
    }

    static void zzq(byte[] bArr, long j10, byte b10) {
        zzg.zzb(bArr, zza + j10, b10);
    }

    static Unsafe zzr() {
        try {
            return (Unsafe) AccessController.doPrivileged(new zzqv());
        } catch (Throwable unused) {
            return null;
        }
    }

    static /* synthetic */ void zzs(Throwable th) {
        Logger logger = Logger.getLogger(zzra.class.getName());
        Level level = Level.WARNING;
        String valueOf = String.valueOf(th);
        StringBuilder sb2 = new StringBuilder(valueOf.length() + 71);
        sb2.append("platform method missing - proto runtime falling back to safer methods: ");
        sb2.append(valueOf);
        logger.logp(level, "com.google.protobuf.UnsafeUtil", "logMissingMethod", sb2.toString());
    }

    static /* synthetic */ boolean zzy(Object obj, long j10) {
        return zzH(obj, j10) != 0;
    }

    static /* synthetic */ boolean zzz(Object obj, long j10) {
        return zzI(obj, j10) != 0;
    }
}
