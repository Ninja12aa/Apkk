package com.google.android.gms.internal.measurement;

import com.medallia.digital.mobilesdk.j3;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
final class zzkf {
    static final long zza;
    static final boolean zzb;
    private static final Unsafe zzc;
    private static final Class<?> zzd;
    private static final boolean zze;
    private static final boolean zzf;
    private static final zzke zzg;
    private static final boolean zzh;
    private static final boolean zzi;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0136  */
    static {
        Unsafe unsafe;
        boolean z10;
        zzke zzkeVar;
        Unsafe unsafe2;
        boolean z11;
        Field zzB;
        zzke zzkeVar2;
        Unsafe zzq = zzq();
        zzc = zzq;
        zzd = zzge.zza();
        Class<?> cls = Long.TYPE;
        boolean zzr = zzr(cls);
        zze = zzr;
        boolean zzr2 = zzr(Integer.TYPE);
        zzf = zzr2;
        zzke zzkeVar3 = null;
        if (zzq != null) {
            if (zzr) {
                zzkeVar3 = new zzkd(zzq);
            } else if (zzr2) {
                zzkeVar3 = new zzkc(zzq);
            }
        }
        zzg = zzkeVar3;
        if (zzkeVar3 != null && (unsafe = zzkeVar3.zza) != null) {
            try {
                Class<?> cls2 = unsafe.getClass();
                cls2.getMethod("objectFieldOffset", Field.class);
                cls2.getMethod("getLong", Object.class, cls);
            } catch (Throwable th) {
                zzs(th);
            }
            if (zzB() != null) {
                z10 = true;
                zzh = z10;
                zzkeVar = zzg;
                if (zzkeVar != null && (unsafe2 = zzkeVar.zza) != null) {
                    try {
                        Class<?> cls3 = unsafe2.getClass();
                        cls3.getMethod("objectFieldOffset", Field.class);
                        cls3.getMethod("arrayBaseOffset", Class.class);
                        cls3.getMethod("arrayIndexScale", Class.class);
                        Class<?> cls4 = Long.TYPE;
                        cls3.getMethod("getInt", Object.class, cls4);
                        cls3.getMethod("putInt", Object.class, cls4, Integer.TYPE);
                        cls3.getMethod("getLong", Object.class, cls4);
                        cls3.getMethod("putLong", Object.class, cls4, cls4);
                        cls3.getMethod("getObject", Object.class, cls4);
                        cls3.getMethod("putObject", Object.class, cls4, Object.class);
                        z11 = true;
                    } catch (Throwable th2) {
                        zzs(th2);
                    }
                    zzi = z11;
                    zza = zzz(byte[].class);
                    zzz(boolean[].class);
                    zzA(boolean[].class);
                    zzz(int[].class);
                    zzA(int[].class);
                    zzz(long[].class);
                    zzA(long[].class);
                    zzz(float[].class);
                    zzA(float[].class);
                    zzz(double[].class);
                    zzA(double[].class);
                    zzz(Object[].class);
                    zzA(Object[].class);
                    zzB = zzB();
                    if (zzB != null && (zzkeVar2 = zzg) != null) {
                        zzkeVar2.zzh(zzB);
                    }
                    zzb = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
                }
                z11 = false;
                zzi = z11;
                zza = zzz(byte[].class);
                zzz(boolean[].class);
                zzA(boolean[].class);
                zzz(int[].class);
                zzA(int[].class);
                zzz(long[].class);
                zzA(long[].class);
                zzz(float[].class);
                zzA(float[].class);
                zzz(double[].class);
                zzA(double[].class);
                zzz(Object[].class);
                zzA(Object[].class);
                zzB = zzB();
                if (zzB != null) {
                    zzkeVar2.zzh(zzB);
                }
                zzb = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
            }
        }
        z10 = false;
        zzh = z10;
        zzkeVar = zzg;
        if (zzkeVar != null) {
            Class<?> cls32 = unsafe2.getClass();
            cls32.getMethod("objectFieldOffset", Field.class);
            cls32.getMethod("arrayBaseOffset", Class.class);
            cls32.getMethod("arrayIndexScale", Class.class);
            Class<?> cls42 = Long.TYPE;
            cls32.getMethod("getInt", Object.class, cls42);
            cls32.getMethod("putInt", Object.class, cls42, Integer.TYPE);
            cls32.getMethod("getLong", Object.class, cls42);
            cls32.getMethod("putLong", Object.class, cls42, cls42);
            cls32.getMethod("getObject", Object.class, cls42);
            cls32.getMethod("putObject", Object.class, cls42, Object.class);
            z11 = true;
            zzi = z11;
            zza = zzz(byte[].class);
            zzz(boolean[].class);
            zzA(boolean[].class);
            zzz(int[].class);
            zzA(int[].class);
            zzz(long[].class);
            zzA(long[].class);
            zzz(float[].class);
            zzA(float[].class);
            zzz(double[].class);
            zzA(double[].class);
            zzz(Object[].class);
            zzA(Object[].class);
            zzB = zzB();
            if (zzB != null) {
            }
            zzb = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
        }
        z11 = false;
        zzi = z11;
        zza = zzz(byte[].class);
        zzz(boolean[].class);
        zzA(boolean[].class);
        zzz(int[].class);
        zzA(int[].class);
        zzz(long[].class);
        zzA(long[].class);
        zzz(float[].class);
        zzA(float[].class);
        zzz(double[].class);
        zzA(double[].class);
        zzz(Object[].class);
        zzA(Object[].class);
        zzB = zzB();
        if (zzB != null) {
        }
        zzb = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private zzkf() {
    }

    private static int zzA(Class<?> cls) {
        if (zzi) {
            return zzg.zzj(cls);
        }
        return -1;
    }

    private static Field zzB() {
        int i10 = zzge.zza;
        Field zzC = zzC(Buffer.class, "effectiveDirectAddress");
        if (zzC != null) {
            return zzC;
        }
        Field zzC2 = zzC(Buffer.class, "address");
        if (zzC2 == null || zzC2.getType() != Long.TYPE) {
            return null;
        }
        return zzC2;
    }

    private static Field zzC(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzD(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        zzke zzkeVar = zzg;
        int zzk = zzkeVar.zzk(obj, j11);
        int i10 = ((~((int) j10)) & 3) << 3;
        zzkeVar.zzl(obj, j11, ((255 & b10) << i10) | (zzk & (~(j3.f23711c << i10))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzE(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        zzke zzkeVar = zzg;
        int i10 = (((int) j10) & 3) << 3;
        zzkeVar.zzl(obj, j11, ((255 & b10) << i10) | (zzkeVar.zzk(obj, j11) & (~(j3.f23711c << i10))));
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
        return zzg.zzk(obj, j10);
    }

    static void zze(Object obj, long j10, int i10) {
        zzg.zzl(obj, j10, i10);
    }

    static long zzf(Object obj, long j10) {
        return zzg.zzm(obj, j10);
    }

    static void zzg(Object obj, long j10, long j11) {
        zzg.zzn(obj, j10, j11);
    }

    static boolean zzh(Object obj, long j10) {
        return zzg.zzb(obj, j10);
    }

    static void zzi(Object obj, long j10, boolean z10) {
        zzg.zzc(obj, j10, z10);
    }

    static float zzj(Object obj, long j10) {
        return zzg.zzd(obj, j10);
    }

    static void zzk(Object obj, long j10, float f10) {
        zzg.zze(obj, j10, f10);
    }

    static double zzl(Object obj, long j10) {
        return zzg.zzf(obj, j10);
    }

    static void zzm(Object obj, long j10, double d10) {
        zzg.zzg(obj, j10, d10);
    }

    static Object zzn(Object obj, long j10) {
        return zzg.zzo(obj, j10);
    }

    static void zzo(Object obj, long j10, Object obj2) {
        zzg.zzp(obj, j10, obj2);
    }

    static void zzp(byte[] bArr, long j10, byte b10) {
        zzg.zza(bArr, zza + j10, b10);
    }

    static Unsafe zzq() {
        try {
            return (Unsafe) AccessController.doPrivileged(new zzkb());
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean zzr(Class<?> cls) {
        int i10 = zzge.zza;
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

    static /* synthetic */ void zzs(Throwable th) {
        Logger logger = Logger.getLogger(zzkf.class.getName());
        Level level = Level.WARNING;
        String valueOf = String.valueOf(th);
        StringBuilder sb2 = new StringBuilder(valueOf.length() + 71);
        sb2.append("platform method missing - proto runtime falling back to safer methods: ");
        sb2.append(valueOf);
        logger.logp(level, "com.google.protobuf.UnsafeUtil", "logMissingMethod", sb2.toString());
    }

    static /* synthetic */ boolean zzv(Object obj, long j10) {
        return ((byte) ((zzg.zzk(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & j3.f23711c)) != 0;
    }

    static /* synthetic */ boolean zzw(Object obj, long j10) {
        return ((byte) ((zzg.zzk(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & j3.f23711c)) != 0;
    }

    private static int zzz(Class<?> cls) {
        if (zzi) {
            return zzg.zzi(cls);
        }
        return -1;
    }
}
