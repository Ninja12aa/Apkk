package com.google.android.gms.internal.mlkit_vision_barcode;

import G7.c;
import G7.d;
import G7.e;
import androidx.camera.camera2.pipe.internal.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
final class zzkk implements d {
    static final zzkk zza = new zzkk();
    private static final c zzb = j.g(1, new c.b("durationMs"));
    private static final c zzc = j.g(2, new c.b("errorCode"));
    private static final c zzd = j.g(3, new c.b("isColdCall"));
    private static final c zze = j.g(4, new c.b("autoManageModelOnBackground"));
    private static final c zzf = j.g(5, new c.b("autoManageModelOnLowMemory"));
    private static final c zzg = j.g(6, new c.b("isNnApiEnabled"));
    private static final c zzh = j.g(7, new c.b("eventsCount"));
    private static final c zzi = j.g(8, new c.b("otherErrors"));
    private static final c zzj = j.g(9, new c.b("remoteConfigValueForAcceleration"));
    private static final c zzk = j.g(10, new c.b("isAccelerated"));

    private zzkk() {
    }

    @Override // G7.a
    public final /* bridge */ /* synthetic */ void encode(Object obj, e eVar) {
        zzqq zzqqVar = (zzqq) obj;
        e eVar2 = eVar;
        eVar2.add(zzb, zzqqVar.zze());
        eVar2.add(zzc, zzqqVar.zza());
        eVar2.add(zzd, zzqqVar.zzd());
        eVar2.add(zze, zzqqVar.zzb());
        eVar2.add(zzf, zzqqVar.zzc());
        eVar2.add(zzg, (Object) null);
        eVar2.add(zzh, (Object) null);
        eVar2.add(zzi, (Object) null);
        eVar2.add(zzj, (Object) null);
        eVar2.add(zzk, (Object) null);
    }
}
