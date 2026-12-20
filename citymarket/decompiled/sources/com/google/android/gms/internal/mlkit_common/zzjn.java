package com.google.android.gms.internal.mlkit_common;

import com.google.mlkit.common.sdkinternal.LazyInstanceMap;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;

/* loaded from: classes.dex */
final class zzjn extends LazyInstanceMap<zziu, zzjb> {
    private zzjn() {
    }

    @Override // com.google.mlkit.common.sdkinternal.LazyInstanceMap
    protected final /* bridge */ /* synthetic */ zzjb create(zziu zziuVar) {
        zziu zziuVar2 = zziuVar;
        MlKitContext mlKitContext = MlKitContext.getInstance();
        return new zzjb(mlKitContext.getApplicationContext(), (SharedPrefManager) mlKitContext.get(SharedPrefManager.class), new zziv(MlKitContext.getInstance().getApplicationContext(), zziuVar2), zziuVar2.zza());
    }

    /* synthetic */ zzjn(zzjm zzjmVar) {
    }
}
