package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzka;
import com.google.android.gms.internal.measurement.zzke;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class zzke<MessageType extends zzke<MessageType, BuilderType>, BuilderType extends zzka<MessageType, BuilderType>> extends zzin<MessageType, BuilderType> {
    private static final Map zza = new ConcurrentHashMap();
    protected zzmo zzc = zzmo.zzc();
    protected int zzd = -1;

    /* JADX INFO: Access modifiers changed from: protected */
    public static zzkj zzbA() {
        return zzkf.zzf();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static zzkk zzbB() {
        return zzla.zzf();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static zzkk zzbC(zzkk zzkkVar) {
        int i6;
        int size = zzkkVar.size();
        if (size == 0) {
            i6 = 10;
        } else {
            i6 = size + size;
        }
        return zzkkVar.zzd(i6);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static zzkl zzbD() {
        return zzlu.zze();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static zzkl zzbE(zzkl zzklVar) {
        int i6;
        int size = zzklVar.size();
        if (size == 0) {
            i6 = 10;
        } else {
            i6 = size + size;
        }
        return zzklVar.zzd(i6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object zzbH(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e6) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e6);
        } catch (InvocationTargetException e7) {
            Throwable cause = e7.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static Object zzbI(zzll zzllVar, String str, Object[] objArr) {
        return new zzlv(zzllVar, str, objArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void zzbJ(Class cls, zzke zzkeVar) {
        zza.put(cls, zzkeVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzke zzbz(Class cls) {
        Map map = zza;
        zzke zzkeVar = (zzke) map.get(cls);
        if (zzkeVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzkeVar = (zzke) map.get(cls);
            } catch (ClassNotFoundException e6) {
                throw new IllegalStateException("Class initialization cannot fail.", e6);
            }
        }
        if (zzkeVar == null) {
            zzke zzkeVar2 = (zzke) ((zzke) zzmx.zze(cls)).zzl(6, null, null);
            if (zzkeVar2 != null) {
                map.put(cls, zzkeVar2);
                return zzkeVar2;
            }
            throw new IllegalStateException();
        }
        return zzkeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzlt.zza().zzb(getClass()).zzj(this, (zzke) obj);
    }

    public final int hashCode() {
        int i6 = this.zzb;
        if (i6 != 0) {
            return i6;
        }
        int zzb = zzlt.zza().zzb(getClass()).zzb(this);
        this.zzb = zzb;
        return zzb;
    }

    public final String toString() {
        return zzln.zza(this, super.toString());
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    public final /* synthetic */ zzlk zzbF() {
        return (zzka) zzl(5, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    public final /* synthetic */ zzlk zzbG() {
        zzka zzkaVar = (zzka) zzl(5, null, null);
        zzkaVar.zzaC(this);
        return zzkaVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    public final void zzbK(zzjl zzjlVar) {
        zzlt.zza().zzb(getClass()).zzi(this, zzjm.zza(zzjlVar));
    }

    @Override // com.google.android.gms.internal.measurement.zzlm
    public final /* synthetic */ zzll zzbO() {
        return (zzke) zzl(6, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzin
    public final int zzbr() {
        return this.zzd;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzin
    public final void zzbu(int i6) {
        this.zzd = i6;
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    public final int zzbw() {
        int i6 = this.zzd;
        if (i6 == -1) {
            int zza2 = zzlt.zza().zzb(getClass()).zza(this);
            this.zzd = zza2;
            return zza2;
        }
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final zzka zzbx() {
        return (zzka) zzl(5, null, null);
    }

    public final zzka zzby() {
        zzka zzkaVar = (zzka) zzl(5, null, null);
        zzkaVar.zzaC(this);
        return zzkaVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract Object zzl(int i6, Object obj, Object obj2);
}
