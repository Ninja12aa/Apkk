package com.google.android.gms.internal.mlkit_vision_barcode;

import G7.c;
import G7.d;
import G7.e;
import androidx.camera.camera2.pipe.internal.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
final class zzlg implements d {
    static final zzlg zza = new zzlg();
    private static final c zzb = j.g(1, new c.b("errorCode"));

    private zzlg() {
    }

    @Override // G7.a
    public final /* bridge */ /* synthetic */ void encode(Object obj, e eVar) {
        eVar.add(zzb, ((zzru) obj).zza());
    }
}
