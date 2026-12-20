package com.google.android.gms.internal.mlkit_vision_barcode;

import G7.c;
import G7.d;
import G7.e;
import androidx.camera.camera2.pipe.internal.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
final class zzoe implements d {
    static final zzoe zza = new zzoe();
    private static final c zzb = j.g(1, new c.b("appName"));
    private static final c zzc = j.g(2, new c.b("sessionId"));
    private static final c zzd = j.g(3, new c.b("startZoomLevel"));
    private static final c zze = j.g(4, new c.b("endZoomLevel"));
    private static final c zzf = j.g(5, new c.b("durationMs"));
    private static final c zzg = j.g(6, new c.b("predictedArea"));

    private zzoe() {
    }

    @Override // G7.a
    public final /* bridge */ /* synthetic */ void encode(Object obj, e eVar) {
        zzut zzutVar = (zzut) obj;
        e eVar2 = eVar;
        eVar2.add(zzb, zzutVar.zze());
        eVar2.add(zzc, zzutVar.zzf());
        eVar2.add(zzd, zzutVar.zzc());
        eVar2.add(zze, zzutVar.zzb());
        eVar2.add(zzf, zzutVar.zzd());
        eVar2.add(zzg, zzutVar.zza());
    }
}
