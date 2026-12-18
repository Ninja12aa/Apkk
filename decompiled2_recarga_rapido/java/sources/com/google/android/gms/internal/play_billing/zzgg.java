package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.zzgc;
import com.google.android.gms.internal.play_billing.zzgg;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
public abstract class zzgg<MessageType extends zzgg<MessageType, BuilderType>, BuilderType extends zzgc<MessageType, BuilderType>> extends zzer<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected zzim zzc = zzim.zzc();

    public static void zzB(Class cls, zzgg zzggVar) {
        zzggVar.zzA();
        zzb.put(cls, zzggVar);
    }

    public static /* bridge */ /* synthetic */ boolean zzE(zzgg zzggVar, boolean z) {
        return zzc(zzggVar, false);
    }

    private final int zza(zzhw zzhwVar) {
        return zzht.zza().zzb(getClass()).zza(this);
    }

    private static zzgg zzb(zzgg zzggVar, byte[] bArr, int i, int i2, zzft zzftVar) throws zzgs {
        if (i2 == 0) {
            return zzggVar;
        }
        zzgg zzs = zzggVar.zzs();
        try {
            zzhw zzb2 = zzht.zza().zzb(zzs.getClass());
            zzb2.zzh(zzs, bArr, 0, i2, new zzeu(zzftVar));
            zzb2.zzf(zzs);
            return zzs;
        } catch (zzgs e) {
            throw e;
        } catch (zzik e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzgs) {
                throw ((zzgs) e3.getCause());
            }
            throw new zzgs(e3);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzgs("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public static final boolean zzc(zzgg zzggVar, boolean z) {
        byte byteValue = ((Byte) zzggVar.zzd(1, null, null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean zzk = zzht.zza().zzb(zzggVar.getClass()).zzk(zzggVar);
        if (z) {
            zzggVar.zzd(2, true != zzk ? null : zzggVar, null);
        }
        return zzk;
    }

    public static zzgg zzr(Class cls) {
        Map map = zzb;
        zzgg zzggVar = (zzgg) map.get(cls);
        if (zzggVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzggVar = (zzgg) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zzggVar == null) {
            zzggVar = (zzgg) ((zzgg) zzis.zze(cls)).zzd(6, null, null);
            if (zzggVar == null) {
                throw new IllegalStateException();
            }
            map.put(cls, zzggVar);
        }
        return zzggVar;
    }

    public static zzgg zzt(zzgg zzggVar, byte[] bArr) throws zzgs {
        int length = bArr.length;
        int i = zzft.zzb;
        int i2 = zzet.zza;
        zzgg zzb2 = zzb(zzggVar, bArr, 0, length, zzft.zza);
        if (zzb2 == null || zzc(zzb2, true)) {
            return zzb2;
        }
        throw new zzik(zzb2).zza();
    }

    public static zzgk zzu() {
        return zzgh.zzf();
    }

    public static zzgl zzv() {
        return zzhu.zze();
    }

    public static Object zzx(Method method, Object obj, Object... objArr) {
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

    public static Object zzy(zzhm zzhmVar, String str, Object[] objArr) {
        return new zzhv(zzhmVar, str, objArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzht.zza().zzb(getClass()).zzj(this, (zzgg) obj);
    }

    public final int hashCode() {
        if (zzF()) {
            return zzm();
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int zzm = zzm();
        this.zza = zzm;
        return zzm;
    }

    public final String toString() {
        return zzho.zza(this, super.toString());
    }

    public final void zzA() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final void zzC(int i) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.play_billing.zzhm
    public final void zzD(zzfo zzfoVar) throws IOException {
        zzht.zza().zzb(getClass()).zzi(this, zzfp.zza(zzfoVar));
    }

    public final boolean zzF() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public abstract Object zzd(int i, Object obj, Object obj2);

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.zzer
    public final int zzi(zzhw zzhwVar) {
        if (zzF()) {
            int zza = zzhwVar.zza(this);
            if (zza >= 0) {
                return zza;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + zza);
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int zza2 = zzhwVar.zza(this);
        if (zza2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | zza2;
            return zza2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + zza2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhn
    public final /* synthetic */ zzhm zzl() {
        return (zzgg) zzd(6, null, null);
    }

    final int zzm() {
        return zzht.zza().zzb(getClass()).zzb(this);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhn
    public final boolean zzo() {
        return zzc(this, true);
    }

    public final zzgc zzp() {
        return (zzgc) zzd(5, null, null);
    }

    public final zzgc zzq() {
        zzgc zzgcVar = (zzgc) zzd(5, null, null);
        zzgcVar.zzh(this);
        return zzgcVar;
    }

    public final zzgg zzs() {
        return (zzgg) zzd(4, null, null);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhm
    public final /* synthetic */ zzhl zzw() {
        return (zzgc) zzd(5, null, null);
    }

    public final void zzz() {
        zzht.zza().zzb(getClass()).zzf(this);
        zzA();
    }

    @Override // com.google.android.gms.internal.play_billing.zzhm
    public final int zzn() {
        int i;
        if (zzF()) {
            i = zza(null);
            if (i < 0) {
                throw new IllegalStateException("serialized size must be non-negative, was " + i);
            }
        } else {
            i = this.zzd & Integer.MAX_VALUE;
            if (i == Integer.MAX_VALUE) {
                i = zza(null);
                if (i >= 0) {
                    this.zzd = (this.zzd & Integer.MIN_VALUE) | i;
                } else {
                    throw new IllegalStateException("serialized size must be non-negative, was " + i);
                }
            }
        }
        return i;
    }
}
