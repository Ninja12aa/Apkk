package com.google.android.gms.internal.mlkit_vision_barcode;

import G7.c;
import G7.d;
import G7.e;
import androidx.camera.camera2.pipe.internal.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
final class zzka implements d {
    static final zzka zza = new zzka();
    private static final c zzb = j.g(1, new c.b("maxMs"));
    private static final c zzc = j.g(2, new c.b("minMs"));
    private static final c zzd = j.g(3, new c.b("avgMs"));
    private static final c zze = j.g(4, new c.b("firstQuartileMs"));
    private static final c zzf = j.g(5, new c.b("medianMs"));
    private static final c zzg = j.g(6, new c.b("thirdQuartileMs"));

    private zzka() {
    }

    @Override // G7.a
    public final /* bridge */ /* synthetic */ void encode(Object obj, e eVar) {
        zzqd zzqdVar = (zzqd) obj;
        e eVar2 = eVar;
        eVar2.add(zzb, zzqdVar.zzc());
        eVar2.add(zzc, zzqdVar.zze());
        eVar2.add(zzd, zzqdVar.zza());
        eVar2.add(zze, zzqdVar.zzb());
        eVar2.add(zzf, zzqdVar.zzd());
        eVar2.add(zzg, zzqdVar.zzf());
    }
}
