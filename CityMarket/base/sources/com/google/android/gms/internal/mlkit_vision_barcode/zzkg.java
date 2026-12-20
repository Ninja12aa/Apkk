package com.google.android.gms.internal.mlkit_vision_barcode;

import G7.c;
import G7.d;
import G7.e;
import androidx.camera.camera2.pipe.internal.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
final class zzkg implements d {
    static final zzkg zza = new zzkg();
    private static final c zzb = j.g(1, new c.b("imageFormat"));
    private static final c zzc = j.g(2, new c.b("originalImageSize"));
    private static final c zzd = j.g(3, new c.b("compressedImageSize"));
    private static final c zze = j.g(4, new c.b("isOdmlImage"));

    private zzkg() {
    }

    @Override // G7.a
    public final /* bridge */ /* synthetic */ void encode(Object obj, e eVar) {
        zzqk zzqkVar = (zzqk) obj;
        e eVar2 = eVar;
        eVar2.add(zzb, zzqkVar.zza());
        eVar2.add(zzc, zzqkVar.zzb());
        eVar2.add(zzd, (Object) null);
        eVar2.add(zze, (Object) null);
    }
}
