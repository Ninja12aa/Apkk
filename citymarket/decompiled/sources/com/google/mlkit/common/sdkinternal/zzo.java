package com.google.mlkit.common.sdkinternal;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;

/* loaded from: classes2.dex */
final /* synthetic */ class zzo implements ComponentFactory {
    static final ComponentFactory zza = new zzo();

    private zzo() {
    }

    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        return SharedPrefManager.zzc(componentContainer);
    }
}
