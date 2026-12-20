package com.google.android.gms.internal.mlkit_vision_barcode;

import sun.misc.Unsafe;

/* loaded from: classes.dex */
final class zzqy extends zzqz {
    zzqy(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqz
    public final byte zza(Object obj, long j10) {
        return this.zza.getByte(obj, j10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqz
    public final void zzb(Object obj, long j10, byte b10) {
        this.zza.putByte(obj, j10, b10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqz
    public final boolean zzc(Object obj, long j10) {
        return this.zza.getBoolean(obj, j10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqz
    public final void zzd(Object obj, long j10, boolean z10) {
        this.zza.putBoolean(obj, j10, z10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqz
    public final float zze(Object obj, long j10) {
        return this.zza.getFloat(obj, j10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqz
    public final void zzf(Object obj, long j10, float f10) {
        this.zza.putFloat(obj, j10, f10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqz
    public final double zzg(Object obj, long j10) {
        return this.zza.getDouble(obj, j10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqz
    public final void zzh(Object obj, long j10, double d10) {
        this.zza.putDouble(obj, j10, d10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqz
    public final boolean zzi() {
        if (!super.zzi()) {
            return false;
        }
        try {
            Class<?> cls = this.zza.getClass();
            Class<?> cls2 = Long.TYPE;
            cls.getMethod("getByte", Object.class, cls2);
            cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, cls2);
            cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, cls2);
            cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
            cls.getMethod("getDouble", Object.class, cls2);
            cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
            return true;
        } catch (Throwable th) {
            zzra.zzs(th);
            return false;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqz
    public final boolean zzj() {
        if (!super.zzj()) {
            return false;
        }
        try {
            Class<?> cls = this.zza.getClass();
            Class<?> cls2 = Long.TYPE;
            cls.getMethod("getByte", cls2);
            cls.getMethod("putByte", cls2, Byte.TYPE);
            cls.getMethod("getInt", cls2);
            cls.getMethod("putInt", cls2, Integer.TYPE);
            cls.getMethod("getLong", cls2);
            cls.getMethod("putLong", cls2, cls2);
            cls.getMethod("copyMemory", cls2, cls2, cls2);
            cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
            return true;
        } catch (Throwable th) {
            zzra.zzs(th);
            return false;
        }
    }
}
