package com.google.android.gms.internal.measurement;

import j$.util.DesugarCollections;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class zzlz extends zzmj {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzlz(int i6) {
        super(i6, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzmj
    public final void zza() {
        if (!zzj()) {
            for (int i6 = 0; i6 < zzb(); i6++) {
                Map.Entry zzg = zzg(i6);
                if (((zzju) zzg.getKey()).zzc()) {
                    zzg.setValue(DesugarCollections.unmodifiableList((List) zzg.getValue()));
                }
            }
            for (Map.Entry entry : zzc()) {
                if (((zzju) entry.getKey()).zzc()) {
                    entry.setValue(DesugarCollections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.zza();
    }
}
