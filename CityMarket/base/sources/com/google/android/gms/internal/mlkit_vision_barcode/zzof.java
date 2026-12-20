package com.google.android.gms.internal.mlkit_vision_barcode;

import G7.c;
import G7.d;
import G7.e;
import androidx.camera.camera2.pipe.internal.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
final class zzof implements d {
    static final zzof zza = new zzof();
    private static final c zzb = j.g(1, new c.b("xMin"));
    private static final c zzc = j.g(2, new c.b("yMin"));
    private static final c zzd = j.g(3, new c.b("xMax"));
    private static final c zze = j.g(4, new c.b("yMax"));
    private static final c zzf = j.g(5, new c.b("confidenceScore"));

    private zzof() {
    }

    @Override // G7.a
    public final /* bridge */ /* synthetic */ void encode(Object obj, e eVar) {
        zzur zzurVar = (zzur) obj;
        e eVar2 = eVar;
        eVar2.add(zzb, zzurVar.zzc());
        eVar2.add(zzc, zzurVar.zze());
        eVar2.add(zzd, zzurVar.zzb());
        eVar2.add(zze, zzurVar.zzd());
        eVar2.add(zzf, zzurVar.zza());
    }
}
