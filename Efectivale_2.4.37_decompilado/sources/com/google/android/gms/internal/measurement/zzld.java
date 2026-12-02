package com.google.android.gms.internal.measurement;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class zzld implements zzlx {
    private static final zzlj zza = new zzlb();
    private final zzlj zzb;

    public zzld() {
        zzlj zzljVar;
        zzjz zza2 = zzjz.zza();
        try {
            zzljVar = (zzlj) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            zzljVar = zza;
        }
        zzlc zzlcVar = new zzlc(zza2, zzljVar);
        zzkm.zzf(zzlcVar, "messageInfoFactory");
        this.zzb = zzlcVar;
    }

    private static boolean zzb(zzli zzliVar) {
        if (zzliVar.zzc() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzlx
    public final zzlw zza(Class cls) {
        zzly.zzG(cls);
        zzli zzb = this.zzb.zzb(cls);
        if (zzb.zzb()) {
            if (zzke.class.isAssignableFrom(cls)) {
                return zzlp.zzc(zzly.zzB(), zzjt.zzb(), zzb.zza());
            }
            return zzlp.zzc(zzly.zzz(), zzjt.zza(), zzb.zza());
        }
        if (zzke.class.isAssignableFrom(cls)) {
            if (zzb(zzb)) {
                return zzlo.zzl(cls, zzb, zzlr.zzb(), zzkz.zzd(), zzly.zzB(), zzjt.zzb(), zzlh.zzb());
            }
            return zzlo.zzl(cls, zzb, zzlr.zzb(), zzkz.zzd(), zzly.zzB(), null, zzlh.zzb());
        }
        if (zzb(zzb)) {
            return zzlo.zzl(cls, zzb, zzlr.zza(), zzkz.zzc(), zzly.zzz(), zzjt.zza(), zzlh.zza());
        }
        return zzlo.zzl(cls, zzb, zzlr.zza(), zzkz.zzc(), zzly.zzA(), null, zzlh.zza());
    }
}
