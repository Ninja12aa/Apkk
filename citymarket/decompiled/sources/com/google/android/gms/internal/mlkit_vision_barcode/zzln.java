package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.mlkit.common.sdkinternal.LazyInstanceMap;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;

/* loaded from: classes.dex */
final class zzln extends LazyInstanceMap<zzkv, zzld> {
    private zzln() {
    }

    @Override // com.google.mlkit.common.sdkinternal.LazyInstanceMap
    protected final /* bridge */ /* synthetic */ zzld create(zzkv zzkvVar) {
        zzkv zzkvVar2 = zzkvVar;
        MlKitContext mlKitContext = MlKitContext.getInstance();
        return new zzld(mlKitContext.getApplicationContext(), (SharedPrefManager) mlKitContext.get(SharedPrefManager.class), new zzkw(MlKitContext.getInstance().getApplicationContext(), zzkvVar2), zzkvVar2.zza());
    }

    /* synthetic */ zzln(zzlm zzlmVar) {
    }
}
