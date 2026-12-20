package com.google.android.gms.internal.mlkit_vision_barcode;

import G7.c;
import G7.d;
import G7.e;
import androidx.camera.camera2.pipe.internal.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
final class zzlf implements d {
    static final zzlf zza = new zzlf();
    private static final c zzb = j.g(1, new c.b("inferenceCommonLogEvent"));
    private static final c zzc = j.g(2, new c.b("options"));
    private static final c zzd = j.g(3, new c.b("detectedBarcodeFormats"));
    private static final c zze = j.g(4, new c.b("detectedBarcodeValueTypes"));
    private static final c zzf = j.g(5, new c.b("imageInfo"));

    private zzlf() {
    }

    @Override // G7.a
    public final /* bridge */ /* synthetic */ void encode(Object obj, e eVar) {
        zzrr zzrrVar = (zzrr) obj;
        e eVar2 = eVar;
        eVar2.add(zzb, zzrrVar.zzd());
        eVar2.add(zzc, zzrrVar.zze());
        eVar2.add(zzd, zzrrVar.zza());
        eVar2.add(zze, zzrrVar.zzb());
        eVar2.add(zzf, zzrrVar.zzc());
    }
}
