package com.google.android.gms.internal.mlkit_vision_face_bundled;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzpk extends zzpr {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzpk(int i) {
        super(i, null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzpr
    public final void zza() {
        if (!zzj()) {
            for (int i = 0; i < zzb(); i++) {
                Map.Entry zzg = zzg(i);
                ((zznh) zzg.getKey()).zze();
                zzg.setValue(Collections.unmodifiableList((List) zzg.getValue()));
            }
            for (Map.Entry entry : zzc()) {
                ((zznh) entry.getKey()).zze();
                entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
            }
        }
        super.zza();
    }
}
