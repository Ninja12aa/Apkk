package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
final class zzio implements zzji {
    private static final zziu zzb = new zzim();
    private final zziu zza;

    public zzio() {
        zziu zziuVar;
        zziu[] zziuVarArr = new zziu[2];
        zziuVarArr[0] = zzhm.zza();
        try {
            zziuVar = (zziu) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            zziuVar = zzb;
        }
        zziuVarArr[1] = zziuVar;
        zzin zzinVar = new zzin(zziuVarArr);
        zzhz.zzb(zzinVar, "messageInfoFactory");
        this.zza = zzinVar;
    }

    private static boolean zzb(zzit zzitVar) {
        return zzitVar.zzc() == 1;
    }

    @Override // com.google.android.gms.internal.measurement.zzji
    public final <T> zzjh<T> zza(Class<T> cls) {
        zzjb zza;
        zzik zzc;
        zzjv<?, ?> zzB;
        zzhe<?> zzheVar;
        zzir zza2;
        zzjv<?, ?> zzA;
        zzhe<?> zzb2;
        zzjj.zza(cls);
        zzit zzc2 = this.zza.zzc(cls);
        if (zzc2.zza()) {
            if (zzhr.class.isAssignableFrom(cls)) {
                zzA = zzjj.zzC();
                zzb2 = zzhg.zza();
            } else {
                zzA = zzjj.zzA();
                zzb2 = zzhg.zzb();
            }
            return zzja.zzf(zzA, zzb2, zzc2.zzb());
        }
        if (zzhr.class.isAssignableFrom(cls)) {
            boolean zzb3 = zzb(zzc2);
            zza = zzjc.zzb();
            zzc = zzik.zzd();
            zzB = zzjj.zzC();
            zzheVar = zzb3 ? zzhg.zza() : null;
            zza2 = zzis.zzb();
        } else {
            boolean zzb4 = zzb(zzc2);
            zza = zzjc.zza();
            zzc = zzik.zzc();
            if (zzb4) {
                zzB = zzjj.zzA();
                zzheVar = zzhg.zzb();
            } else {
                zzB = zzjj.zzB();
                zzheVar = null;
            }
            zza2 = zzis.zza();
        }
        return zziz.zzk(cls, zzc2, zza, zzc, zzB, zzheVar, zza2);
    }
}
