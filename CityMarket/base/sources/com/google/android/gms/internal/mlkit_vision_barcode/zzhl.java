package com.google.android.gms.internal.mlkit_vision_barcode;

import G7.c;
import G7.d;
import G7.e;
import androidx.camera.camera2.pipe.internal.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
final class zzhl implements d {
    static final zzhl zza = new zzhl();
    private static final c zzb = j.g(1, new c.b("errorCode"));
    private static final c zzc = j.g(2, new c.b("hasResult"));
    private static final c zzd = j.g(3, new c.b("isColdCall"));
    private static final c zze = j.g(4, new c.b("imageInfo"));
    private static final c zzf = j.g(5, new c.b("options"));
    private static final c zzg = j.g(6, new c.b("detectedBarcodeFormats"));
    private static final c zzh = j.g(7, new c.b("detectedBarcodeValueTypes"));

    private zzhl() {
    }

    @Override // G7.a
    public final /* bridge */ /* synthetic */ void encode(Object obj, e eVar) {
        zzft zzftVar = (zzft) obj;
        e eVar2 = eVar;
        eVar2.add(zzb, zzftVar.zzc());
        eVar2.add(zzc, (Object) null);
        eVar2.add(zzd, zzftVar.zze());
        eVar2.add(zze, (Object) null);
        eVar2.add(zzf, zzftVar.zzd());
        eVar2.add(zzg, zzftVar.zza());
        eVar2.add(zzh, zzftVar.zzb());
    }
}
