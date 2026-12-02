package com.google.android.gms.internal.mlkit_vision_face_bundled;

import com.google.android.gms.internal.mlkit_vision_face_bundled.zznm;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzns;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public abstract class zzns<MessageType extends zzns<MessageType, BuilderType>, BuilderType extends zznm<MessageType, BuilderType>> extends zzma<MessageType, BuilderType> {
    private static final Map<Object, zzns<?, ?>> zzb = new ConcurrentHashMap();
    protected zzpw zzc = zzpw.zzc();
    protected int zzd = -1;

    /* JADX INFO: Access modifiers changed from: protected */
    public static <E> zznx<E> zzA() {
        return zzpf.zze();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object zzB(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static Object zzC(zzov zzovVar, String str, Object[] objArr) {
        return new zzpg(zzovVar, str, objArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <T extends zzns> void zzD(Class<T> cls, T t) {
        zzb.put(cls, t);
    }

    public static <ContainingType extends zzov, Type> zznq<ContainingType, Type> zzw(ContainingType containingtype, zzov zzovVar, zznv zznvVar, int i, zzql zzqlVar, boolean z, Class cls) {
        return new zznq<>(containingtype, Collections.emptyList(), zzovVar, new zznp(null, 202056002, zzqlVar, true, false), cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T extends zzns> T zzx(Class<T> cls) {
        Map<Object, zzns<?, ?>> map = zzb;
        zzns<?, ?> zznsVar = map.get(cls);
        if (zznsVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zznsVar = map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zznsVar == null) {
            zznsVar = (zzns) ((zzns) zzqf.zze(cls)).zzh(6, null, null);
            if (zznsVar == null) {
                throw new IllegalStateException();
            }
            map.put(cls, zznsVar);
        }
        return zznsVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <T extends zzns<T, ?>> T zzy(T t, byte[] bArr, zznd zzndVar) throws zzoa {
        T t2 = (T) zzz(t, bArr, 0, bArr.length, zzndVar);
        if (t2 == null || t2.zzu()) {
            return t2;
        }
        zzoa zzoaVar = new zzoa(new zzpu(t2).getMessage());
        zzoaVar.zzf(t2);
        throw zzoaVar;
    }

    static <T extends zzns<T, ?>> T zzz(T t, byte[] bArr, int i, int i2, zznd zzndVar) throws zzoa {
        T t2 = (T) t.zzh(4, null, null);
        try {
            zzph zzb2 = zzpe.zza().zzb(t2.getClass());
            zzb2.zzh(t2, bArr, 0, i2, new zzme(zzndVar));
            zzb2.zzf(t2);
            if (t2.zza == 0) {
                return t2;
            }
            throw new RuntimeException();
        } catch (zzoa e) {
            e.zzf(t2);
            throw e;
        } catch (IOException e2) {
            if (e2.getCause() instanceof zzoa) {
                throw ((zzoa) e2.getCause());
            }
            zzoa zzoaVar = new zzoa(e2);
            zzoaVar.zzf(t2);
            throw zzoaVar;
        } catch (IndexOutOfBoundsException unused) {
            zzoa zzg = zzoa.zzg();
            zzg.zzf(t2);
            throw zzg;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return zzpe.zza().zzb(getClass()).zzi(this, (zzns) obj);
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int zzb2 = zzpe.zza().zzb(getClass()).zzb(this);
        this.zza = zzb2;
        return zzb2;
    }

    public final String toString() {
        return zzox.zza(this, super.toString());
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzov
    public final /* bridge */ /* synthetic */ zzou zzG() {
        return (zznm) zzh(5, null, null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzov
    public final /* bridge */ /* synthetic */ zzou zzH() {
        zznm zznmVar = (zznm) zzh(5, null, null);
        zznmVar.zzo(this);
        return zznmVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzov
    public final void zzI(zzmy zzmyVar) throws IOException {
        zzpe.zza().zzb(getClass()).zzm(this, zzmz.zza(zzmyVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract Object zzh(int i, Object obj, Object obj2);

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzma
    public final int zzp() {
        return this.zzd;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzma
    public final void zzr(int i) {
        this.zzd = i;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzow
    public final /* bridge */ /* synthetic */ zzov zzs() {
        return (zzns) zzh(6, null, null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzov
    public final int zzt() {
        int i = this.zzd;
        if (i != -1) {
            return i;
        }
        int zza = zzpe.zza().zzb(getClass()).zza(this);
        this.zzd = zza;
        return zza;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final <MessageType extends zzns<MessageType, BuilderType>, BuilderType extends zznm<MessageType, BuilderType>> BuilderType zzv() {
        return (BuilderType) zzh(5, null, null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzow
    public final boolean zzu() {
        Boolean bool = Boolean.TRUE;
        byte byteValue = ((Byte) zzh(1, null, null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean zzj = zzpe.zza().zzb(getClass()).zzj(this);
        zzh(2, true != zzj ? null : this, null);
        return zzj;
    }
}
