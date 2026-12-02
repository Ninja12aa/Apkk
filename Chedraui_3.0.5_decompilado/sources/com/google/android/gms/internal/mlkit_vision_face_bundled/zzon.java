package com.google.android.gms.internal.mlkit_vision_face_bundled;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzon implements zzpi {
    private static final zzot zza = new zzol();
    private final zzot zzb;

    public zzon() {
        zzot zzotVar;
        zzot[] zzotVarArr = new zzot[2];
        zzotVarArr[0] = zznl.zza();
        try {
            zzotVar = (zzot) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            zzotVar = zza;
        }
        zzotVarArr[1] = zzotVar;
        zzom zzomVar = new zzom(zzotVarArr);
        zzny.zzf(zzomVar, "messageInfoFactory");
        this.zzb = zzomVar;
    }

    private static boolean zzb(zzos zzosVar) {
        return zzosVar.zzc() == 1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzpi
    public final <T> zzph<T> zza(Class<T> cls) {
        zzpj.zzG(cls);
        zzos zzb = this.zzb.zzb(cls);
        if (!zzb.zzb()) {
            if (zzns.class.isAssignableFrom(cls)) {
                if (zzb(zzb)) {
                    return zzoy.zzk(cls, zzb, zzpc.zzb(), zzoj.zzd(), zzpj.zzB(), zzng.zzb(), zzor.zzb());
                }
                return zzoy.zzk(cls, zzb, zzpc.zzb(), zzoj.zzd(), zzpj.zzB(), null, zzor.zzb());
            }
            if (zzb(zzb)) {
                return zzoy.zzk(cls, zzb, zzpc.zza(), zzoj.zzc(), zzpj.zzz(), zzng.zza(), zzor.zza());
            }
            return zzoy.zzk(cls, zzb, zzpc.zza(), zzoj.zzc(), zzpj.zzA(), null, zzor.zza());
        }
        if (zzns.class.isAssignableFrom(cls)) {
            return zzoz.zzc(zzpj.zzB(), zzng.zzb(), zzb.zza());
        }
        return zzoz.zzc(zzpj.zzz(), zzng.zza(), zzb.zza());
    }
}
