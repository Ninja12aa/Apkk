package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public abstract class zzjk extends zzhq {
    private static Map<Object, zzjk> zzc = new ConcurrentHashMap();
    private int zzd = -1;
    protected zzme zzb = zzme.zzc();

    /* loaded from: classes.dex */
    protected static class zza extends zzhr {
        public zza(zzjk zzjkVar) {
        }
    }

    /* loaded from: classes.dex */
    public static class zzf extends zziy {
    }

    private final int zza() {
        return zzlh.zza().zza(this).zzb(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract Object zza(int i, Object obj, Object obj2);

    private final int zzb(zzll zzllVar) {
        if (zzllVar == null) {
            return zzlh.zza().zza(this).zza(this);
        }
        return zzllVar.zza(this);
    }

    /* loaded from: classes.dex */
    public static abstract class zzb extends zzhp {
        protected zzjk zza;
        private final zzjk zzb;

        @Override // com.google.android.gms.internal.measurement.zzhp
        public final /* synthetic */ zzhp zza(byte[] bArr, int i, int i2) {
            return zzb(bArr, 0, i2, zzix.zza);
        }

        @Override // com.google.android.gms.internal.measurement.zzhp
        public final /* synthetic */ zzhp zza(byte[] bArr, int i, int i2, zzix zzixVar) {
            return zzb(bArr, 0, i2, zzixVar);
        }

        public final zzb zza(zzjk zzjkVar) {
            if (this.zzb.equals(zzjkVar)) {
                return this;
            }
            if (!this.zza.zzcn()) {
                zzal();
            }
            zza(this.zza, zzjkVar);
            return this;
        }

        private final zzb zzb(byte[] bArr, int i, int i2, zzix zzixVar) {
            if (!this.zza.zzcn()) {
                zzal();
            }
            try {
                zzlh.zza().zza(this.zza).zza(this.zza, bArr, 0, i2, new zzhv(zzixVar));
                return this;
            } catch (zzjs e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
            } catch (IndexOutOfBoundsException unused) {
                throw zzjs.zzh();
            }
        }

        /* renamed from: zzag, reason: merged with bridge method [inline-methods] */
        public final zzjk zzai() {
            zzjk zzjkVar = (zzjk) zzaj();
            if (zzjk.zza(zzjkVar, true)) {
                return zzjkVar;
            }
            throw new zzmc(zzjkVar);
        }

        @Override // com.google.android.gms.internal.measurement.zzks
        /* renamed from: zzah, reason: merged with bridge method [inline-methods] */
        public zzjk zzaj() {
            if (!this.zza.zzcn()) {
                return this.zza;
            }
            this.zza.zzck();
            return this.zza;
        }

        @Override // com.google.android.gms.internal.measurement.zzhp
        public /* synthetic */ Object clone() {
            zzb zzbVar = (zzb) this.zzb.zza(zze.zze, (Object) null, (Object) null);
            zzbVar.zza = (zzjk) zzaj();
            return zzbVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public zzb(zzjk zzjkVar) {
            this.zzb = zzjkVar;
            if (zzjkVar.zzcn()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.zza = zzjkVar.zzcd();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public final void zzak() {
            if (this.zza.zzcn()) {
                return;
            }
            zzal();
        }

        protected void zzal() {
            zzjk zzcd = this.zzb.zzcd();
            zza(zzcd, this.zza);
            this.zza = zzcd;
        }

        private static void zza(Object obj, Object obj2) {
            zzlh.zza().zza(obj).zza(obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzhq
    final int zzbx() {
        return this.zzd & Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.measurement.zzkt
    public final int zzca() {
        return zza((zzll) null);
    }

    /* loaded from: classes.dex */
    public enum zze {
        public static final int zza = 1;
        public static final int zzb = 2;
        public static final int zzc = 3;
        public static final int zzd = 4;
        public static final int zze = 5;
        public static final int zzf = 6;
        public static final int zzg = 7;
        private static final /* synthetic */ int[] zzh = {1, 2, 3, 4, 5, 6, 7};

        public static int[] zza() {
            return (int[]) zzh.clone();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzhq
    final int zza(zzll zzllVar) {
        if (zzcn()) {
            int zzb2 = zzb(zzllVar);
            if (zzb2 >= 0) {
                return zzb2;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + zzb2);
        }
        if (zzbx() != Integer.MAX_VALUE) {
            return zzbx();
        }
        int zzb3 = zzb(zzllVar);
        zzc(zzb3);
        return zzb3;
    }

    public int hashCode() {
        if (zzcn()) {
            return zza();
        }
        if (this.zza == 0) {
            this.zza = zza();
        }
        return this.zza;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final zzb zzcb() {
        return (zzb) zza(zze.zze, (Object) null, (Object) null);
    }

    public final zzb zzcc() {
        return ((zzb) zza(zze.zze, (Object) null, (Object) null)).zza(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzjk zza(Class cls) {
        zzjk zzjkVar = zzc.get(cls);
        if (zzjkVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzjkVar = zzc.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zzjkVar == null) {
            zzjkVar = (zzjk) ((zzjk) zzmg.zza(cls)).zza(zze.zzf, (Object) null, (Object) null);
            if (zzjkVar == null) {
                throw new IllegalStateException();
            }
            zzc.put(cls, zzjkVar);
        }
        return zzjkVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzjk zzcd() {
        return (zzjk) zza(zze.zzd, (Object) null, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static zzjr zzce() {
        return zzjn.zzd();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static zzjq zzcf() {
        return zzke.zzd();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static zzjq zza(zzjq zzjqVar) {
        int size = zzjqVar.size();
        return zzjqVar.zza(size == 0 ? 10 : size << 1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static zzjt zzcg() {
        return zzlg.zzd();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static zzjt zza(zzjt zzjtVar) {
        int size = zzjtVar.size();
        return zzjtVar.zza(size == 0 ? 10 : size << 1);
    }

    @Override // com.google.android.gms.internal.measurement.zzkt
    public final /* synthetic */ zzks zzch() {
        return (zzb) zza(zze.zze, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.measurement.zzkv
    public final /* synthetic */ zzkt zzcj() {
        return (zzjk) zza(zze.zzf, (Object) null, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object zza(Method method, Object obj, Object... objArr) {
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
    public static Object zza(zzkt zzktVar, String str, Object[] objArr) {
        return new zzlj(zzktVar, str, objArr);
    }

    public String toString() {
        return zzku.zza(this, super.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzck() {
        zzlh.zza().zza(this).zzc(this);
        zzcl();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzcl() {
        this.zzd &= Integer.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void zza(Class cls, zzjk zzjkVar) {
        zzjkVar.zzcl();
        zzc.put(cls, zzjkVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzhq
    final void zzc(int i) {
        if (i < 0) {
            throw new IllegalStateException("serialized size must be non-negative, was " + i);
        }
        this.zzd = (i & Integer.MAX_VALUE) | (this.zzd & Integer.MIN_VALUE);
    }

    @Override // com.google.android.gms.internal.measurement.zzkt
    public final void zza(zzit zzitVar) {
        zzlh.zza().zza(this).zza((Object) this, (zzna) zziw.zza(zzitVar));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return zzlh.zza().zza(this).zzb(this, (zzjk) obj);
        }
        return false;
    }

    protected static final boolean zza(zzjk zzjkVar, boolean z) {
        byte byteValue = ((Byte) zzjkVar.zza(zze.zza, (Object) null, (Object) null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean zzd = zzlh.zza().zza(zzjkVar).zzd(zzjkVar);
        if (z) {
            zzjkVar.zza(zze.zzb, zzd ? zzjkVar : null, (Object) null);
        }
        return zzd;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzcn() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }
}
