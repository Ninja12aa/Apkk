package com.google.android.gms.internal.mlkit_vision_barcode;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
abstract class zzqz {
    final Unsafe zza;

    zzqz(Unsafe unsafe) {
        this.zza = unsafe;
    }

    public abstract byte zza(Object obj, long j10);

    public abstract void zzb(Object obj, long j10, byte b10);

    public abstract boolean zzc(Object obj, long j10);

    public abstract void zzd(Object obj, long j10, boolean z10);

    public abstract float zze(Object obj, long j10);

    public abstract void zzf(Object obj, long j10, float f10);

    public abstract double zzg(Object obj, long j10);

    public abstract void zzh(Object obj, long j10, double d10);

    public boolean zzi() {
        Unsafe unsafe = this.zza;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                cls.getMethod("arrayIndexScale", Class.class);
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getInt", Object.class, cls2);
                cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
                cls.getMethod("getLong", Object.class, cls2);
                cls.getMethod("putLong", Object.class, cls2, cls2);
                cls.getMethod("getObject", Object.class, cls2);
                cls.getMethod("putObject", Object.class, cls2, Object.class);
                return true;
            } catch (Throwable th) {
                zzra.zzs(th);
            }
        }
        return false;
    }

    public boolean zzj() {
        Field zzF;
        Unsafe unsafe = this.zza;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                zzF = zzra.zzF();
                return zzF != null;
            } catch (Throwable th) {
                zzra.zzs(th);
            }
        }
        return false;
    }

    public final long zzk(Field field) {
        return this.zza.objectFieldOffset(field);
    }

    public final int zzl(Class<?> cls) {
        return this.zza.arrayBaseOffset(cls);
    }

    public final int zzm(Class<?> cls) {
        return this.zza.arrayIndexScale(cls);
    }

    public final int zzn(Object obj, long j10) {
        return this.zza.getInt(obj, j10);
    }

    public final void zzo(Object obj, long j10, int i10) {
        this.zza.putInt(obj, j10, i10);
    }

    public final long zzp(Object obj, long j10) {
        return this.zza.getLong(obj, j10);
    }

    public final void zzq(Object obj, long j10, long j11) {
        this.zza.putLong(obj, j10, j11);
    }

    public final Object zzr(Object obj, long j10) {
        return this.zza.getObject(obj, j10);
    }

    public final void zzs(Object obj, long j10, Object obj2) {
        this.zza.putObject(obj, j10, obj2);
    }
}
