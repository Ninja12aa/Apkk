package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class zzmw {
    final Unsafe zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzmw(Unsafe unsafe) {
        this.zza = unsafe;
    }

    public abstract double zza(Object obj, long j6);

    public abstract float zzb(Object obj, long j6);

    public abstract void zzc(Object obj, long j6, boolean z6);

    public abstract void zzd(Object obj, long j6, byte b7);

    public abstract void zze(Object obj, long j6, double d6);

    public abstract void zzf(Object obj, long j6, float f6);

    public abstract boolean zzg(Object obj, long j6);

    public final int zzh(Class cls) {
        return this.zza.arrayBaseOffset(cls);
    }

    public final int zzi(Class cls) {
        return this.zza.arrayIndexScale(cls);
    }

    public final int zzj(Object obj, long j6) {
        return this.zza.getInt(obj, j6);
    }

    public final long zzk(Object obj, long j6) {
        return this.zza.getLong(obj, j6);
    }

    public final long zzl(Field field) {
        return this.zza.objectFieldOffset(field);
    }

    public final Object zzm(Object obj, long j6) {
        return this.zza.getObject(obj, j6);
    }

    public final void zzn(Object obj, long j6, int i6) {
        this.zza.putInt(obj, j6, i6);
    }

    public final void zzo(Object obj, long j6, long j7) {
        this.zza.putLong(obj, j6, j7);
    }

    public final void zzp(Object obj, long j6, Object obj2) {
        this.zza.putObject(obj, j6, obj2);
    }
}
