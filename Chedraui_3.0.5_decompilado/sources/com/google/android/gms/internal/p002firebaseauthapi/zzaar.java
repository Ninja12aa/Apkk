package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzaar implements zzabm {
    private static final zzaax zza = new zzaap();
    private final zzaax zzb;

    public zzaar() {
        zzaax zzaaxVar;
        zzaax[] zzaaxVarArr = new zzaax[2];
        zzaaxVarArr[0] = zzzr.zza();
        try {
            zzaaxVar = (zzaax) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            zzaaxVar = zza;
        }
        zzaaxVarArr[1] = zzaaxVar;
        zzaaq zzaaqVar = new zzaaq(zzaaxVarArr);
        zzaac.zzf(zzaaqVar, "messageInfoFactory");
        this.zzb = zzaaqVar;
    }

    private static boolean zzb(zzaaw zzaawVar) {
        return zzaawVar.zzc() == 1;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabm
    public final <T> zzabl<T> zza(Class<T> cls) {
        zzabn.zzG(cls);
        zzaaw zzb = this.zzb.zzb(cls);
        if (!zzb.zzb()) {
            if (zzzw.class.isAssignableFrom(cls)) {
                if (zzb(zzb)) {
                    return zzabc.zzl(cls, zzb, zzabf.zzb(), zzaan.zze(), zzabn.zzB(), zzzm.zzb(), zzaav.zzb());
                }
                return zzabc.zzl(cls, zzb, zzabf.zzb(), zzaan.zze(), zzabn.zzB(), null, zzaav.zzb());
            }
            if (zzb(zzb)) {
                return zzabc.zzl(cls, zzb, zzabf.zza(), zzaan.zzd(), zzabn.zzz(), zzzm.zza(), zzaav.zza());
            }
            return zzabc.zzl(cls, zzb, zzabf.zza(), zzaan.zzd(), zzabn.zzA(), null, zzaav.zza());
        }
        if (zzzw.class.isAssignableFrom(cls)) {
            return zzabd.zzc(zzabn.zzB(), zzzm.zzb(), zzb.zza());
        }
        return zzabd.zzc(zzabn.zzz(), zzzm.zza(), zzb.zza());
    }
}
