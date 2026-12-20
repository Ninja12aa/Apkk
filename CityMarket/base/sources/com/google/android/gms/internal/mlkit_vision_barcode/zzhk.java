package com.google.android.gms.internal.mlkit_vision_barcode;

import G7.c;
import G7.d;
import G7.e;
import androidx.camera.camera2.pipe.internal.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
final class zzhk implements d {
    static final zzhk zza = new zzhk();
    private static final c zzb = j.g(1, new c.b("logEventKey"));
    private static final c zzc = j.g(2, new c.b("eventCount"));
    private static final c zzd = j.g(3, new c.b("inferenceDurationStats"));

    private zzhk() {
    }

    @Override // G7.a
    public final /* bridge */ /* synthetic */ void encode(Object obj, e eVar) {
        zzfv zzfvVar = (zzfv) obj;
        e eVar2 = eVar;
        eVar2.add(zzb, zzfvVar.zza());
        eVar2.add(zzc, zzfvVar.zzc());
        eVar2.add(zzd, zzfvVar.zzb());
    }
}
