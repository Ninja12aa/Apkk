package com.google.android.gms.internal.mlkit_common;

import com.google.mlkit.common.sdkinternal.LazyInstanceMap;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class y8 extends LazyInstanceMap {
    private y8() {
        throw null;
    }

    public /* synthetic */ y8(x8 x8Var) {
    }

    @Override // com.google.mlkit.common.sdkinternal.LazyInstanceMap
    public final /* bridge */ /* synthetic */ Object create(Object obj) {
        i8 i8Var = (i8) obj;
        MlKitContext mlKitContext = MlKitContext.getInstance();
        return new o8(mlKitContext.getApplicationContext(), (SharedPrefManager) mlKitContext.get(SharedPrefManager.class), new j8(MlKitContext.getInstance().getApplicationContext(), i8Var), i8Var.b());
    }
}
