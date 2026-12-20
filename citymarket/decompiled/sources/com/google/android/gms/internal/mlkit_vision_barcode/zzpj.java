package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: classes.dex */
final class zzpj implements zzqd {
    private static final zzpp zzb = new zzph();
    private final zzpp zza;

    public zzpj() {
        zzpp zzppVar;
        zzpp[] zzppVarArr = new zzpp[2];
        zzppVarArr[0] = zzoj.zza();
        try {
            zzppVar = (zzpp) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            zzppVar = zzb;
        }
        zzppVarArr[1] = zzppVar;
        zzpi zzpiVar = new zzpi(zzppVarArr);
        zzou.zzb(zzpiVar, "messageInfoFactory");
        this.zza = zzpiVar;
    }

    private static boolean zzb(zzpo zzpoVar) {
        return zzpoVar.zzc() == 1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqd
    public final <T> zzqc<T> zza(Class<T> cls) {
        zzpw zza;
        zzpf zzc;
        zzqp<?, ?> zzB;
        zzoc<?> zzocVar;
        zzpm zza2;
        zzqp<?, ?> zzA;
        zzoc<?> zzb2;
        zzqe.zza(cls);
        zzpo zzc2 = this.zza.zzc(cls);
        if (zzc2.zza()) {
            if (zzon.class.isAssignableFrom(cls)) {
                zzA = zzqe.zzC();
                zzb2 = zzoe.zza();
            } else {
                zzA = zzqe.zzA();
                zzb2 = zzoe.zzb();
            }
            return zzpv.zzf(zzA, zzb2, zzc2.zzb());
        }
        if (zzon.class.isAssignableFrom(cls)) {
            boolean zzb3 = zzb(zzc2);
            zza = zzpx.zzb();
            zzc = zzpf.zzd();
            zzB = zzqe.zzC();
            zzocVar = zzb3 ? zzoe.zza() : null;
            zza2 = zzpn.zzb();
        } else {
            boolean zzb4 = zzb(zzc2);
            zza = zzpx.zza();
            zzc = zzpf.zzc();
            if (zzb4) {
                zzB = zzqe.zzA();
                zzocVar = zzoe.zzb();
            } else {
                zzB = zzqe.zzB();
                zzocVar = null;
            }
            zza2 = zzpn.zza();
        }
        return zzpu.zzf(cls, zzc2, zza, zzc, zzB, zzocVar, zza2);
    }
}
