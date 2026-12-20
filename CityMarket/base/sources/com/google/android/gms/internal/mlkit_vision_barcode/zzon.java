package com.google.android.gms.internal.mlkit_vision_barcode;

import G7.c;
import G7.d;
import G7.e;
import androidx.camera.camera2.pipe.internal.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
final class zzon implements d {
    static final zzon zza = new zzon();
    private static final c zzb = j.g(1, new c.b("appId"));
    private static final c zzc = j.g(2, new c.b("appVersion"));
    private static final c zzd = j.g(3, new c.b("firebaseProjectId"));
    private static final c zze = j.g(4, new c.b("mlSdkVersion"));
    private static final c zzf = j.g(5, new c.b("tfliteSchemaVersion"));
    private static final c zzg = j.g(6, new c.b("gcmSenderId"));
    private static final c zzh = j.g(7, new c.b("apiKey"));
    private static final c zzi = j.g(8, new c.b("languages"));
    private static final c zzj = j.g(9, new c.b("mlSdkInstanceId"));
    private static final c zzk = j.g(10, new c.b("isClearcutClient"));
    private static final c zzl = j.g(11, new c.b("isStandaloneMlkit"));
    private static final c zzm = j.g(12, new c.b("isJsonLogging"));
    private static final c zzn = j.g(13, new c.b("buildLevel"));
    private static final c zzo = j.g(14, new c.b("optionalModuleVersion"));

    private zzon() {
    }

    @Override // G7.a
    public final /* bridge */ /* synthetic */ void encode(Object obj, e eVar) {
        zzvd zzvdVar = (zzvd) obj;
        e eVar2 = eVar;
        eVar2.add(zzb, zzvdVar.zzg());
        eVar2.add(zzc, zzvdVar.zzh());
        eVar2.add(zzd, (Object) null);
        eVar2.add(zze, zzvdVar.zzj());
        eVar2.add(zzf, zzvdVar.zzk());
        eVar2.add(zzg, (Object) null);
        eVar2.add(zzh, (Object) null);
        eVar2.add(zzi, zzvdVar.zza());
        eVar2.add(zzj, zzvdVar.zzi());
        eVar2.add(zzk, zzvdVar.zzb());
        eVar2.add(zzl, zzvdVar.zzd());
        eVar2.add(zzm, zzvdVar.zzc());
        eVar2.add(zzn, zzvdVar.zze());
        eVar2.add(zzo, zzvdVar.zzf());
    }
}
