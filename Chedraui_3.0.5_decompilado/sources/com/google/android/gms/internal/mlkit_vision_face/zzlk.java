package com.google.android.gms.internal.mlkit_vision_face;

import com.google.mlkit.common.sdkinternal.LazyInstanceMap;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;

/* compiled from: com.google.android.gms:play-services-mlkit-face-detection@@16.2.0 */
/* loaded from: classes.dex */
final class zzlk extends LazyInstanceMap<zzkt, zzla> {
    private zzlk() {
    }

    @Override // com.google.mlkit.common.sdkinternal.LazyInstanceMap
    protected final /* bridge */ /* synthetic */ zzla create(zzkt zzktVar) {
        zzkt zzktVar2 = zzktVar;
        MlKitContext mlKitContext = MlKitContext.getInstance();
        return new zzla(mlKitContext.getApplicationContext(), (SharedPrefManager) mlKitContext.get(SharedPrefManager.class), new zzku(MlKitContext.getInstance().getApplicationContext(), zzktVar2), zzktVar2.zzb());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzlk(zzlj zzljVar) {
    }
}
