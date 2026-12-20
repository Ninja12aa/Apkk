package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.internal.mlkit_vision_barcode.zzok;
import com.google.android.gms.internal.mlkit_vision_barcode.zzon;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public abstract class zzon<MessageType extends zzon<MessageType, BuilderType>, BuilderType extends zzok<MessageType, BuilderType>> extends zznd<MessageType, BuilderType> {
    private static final Map<Object, zzon<?, ?>> zzb = new ConcurrentHashMap();
    protected zzqq zzc = zzqq.zza();
    protected int zzd = -1;

    static <T extends zzon> T zzh(Class<T> cls) {
        Map<Object, zzon<?, ?>> map = zzb;
        zzon<?, ?> zzonVar = map.get(cls);
        if (zzonVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzonVar = map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (zzonVar == null) {
            zzonVar = (zzon) ((zzon) zzra.zzc(cls)).zzb(6, null, null);
            if (zzonVar == null) {
                throw new IllegalStateException();
            }
            map.put(cls, zzonVar);
        }
        return zzonVar;
    }

    protected static <T extends zzon> void zzj(Class<T> cls, T t10) {
        zzb.put(cls, t10);
    }

    protected static Object zzk(zzpr zzprVar, String str, Object[] objArr) {
        return new zzqb(zzprVar, str, objArr);
    }

    static Object zzl(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static zzos zzm() {
        return zzoi.zzd();
    }

    protected static <E> zzot<E> zzn() {
        return zzqa.zzd();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return zzpz.zza().zzb(getClass()).zza(this, (zzon) obj);
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.zza;
        if (i10 != 0) {
            return i10;
        }
        int zzb2 = zzpz.zza().zzb(getClass()).zzb(this);
        this.zza = zzb2;
        return zzb2;
    }

    public final String toString() {
        return zzpt.zza(this, super.toString());
    }

    protected abstract Object zzb(int i10, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zznd
    final int zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zznd
    final void zze(int i10) {
        this.zzd = i10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzpr
    public final void zzf(zznz zznzVar) {
        zzpz.zza().zzb(getClass()).zzh(this, zzoa.zza(zznzVar));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzpr
    public final int zzg() {
        int i10 = this.zzd;
        if (i10 != -1) {
            return i10;
        }
        int zzd = zzpz.zza().zzb(getClass()).zzd(this);
        this.zzd = zzd;
        return zzd;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzps
    public final /* bridge */ /* synthetic */ zzpr zzi() {
        return (zzon) zzb(6, null, null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzpr
    public final /* bridge */ /* synthetic */ zzpq zzo() {
        zzok zzokVar = (zzok) zzb(5, null, null);
        zzokVar.zzg(this);
        return zzokVar;
    }
}
