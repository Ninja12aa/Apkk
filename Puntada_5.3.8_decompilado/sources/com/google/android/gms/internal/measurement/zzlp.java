package com.google.android.gms.internal.measurement;

import androidx.camera.camera2.internal.Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
final class zzlp extends zzlm {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzlp() {
        super();
    }

    @Override // com.google.android.gms.internal.measurement.zzlm
    public final void zzd() {
        if (!zze()) {
            if (zza() > 0) {
                Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0.m(zza(0).getKey());
                throw null;
            }
            Iterator it = zzb().iterator();
            if (it.hasNext()) {
                Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0.m(((Map.Entry) it.next()).getKey());
                throw null;
            }
        }
        super.zzd();
    }
}
