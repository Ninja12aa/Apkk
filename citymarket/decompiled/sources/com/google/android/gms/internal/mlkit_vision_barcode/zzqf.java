package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class zzqf extends zzqm {
    zzqf(int i10) {
        super(i10, null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzqm
    public final void zza() {
        if (!zzb()) {
            for (int i10 = 0; i10 < zzc(); i10++) {
                Map.Entry zzd = zzd(i10);
                if (((zzof) zzd.getKey()).zzc()) {
                    zzd.setValue(Collections.unmodifiableList((List) zzd.getValue()));
                }
            }
            for (Map.Entry entry : zze()) {
                if (((zzof) entry.getKey()).zzc()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.zza();
    }
}
