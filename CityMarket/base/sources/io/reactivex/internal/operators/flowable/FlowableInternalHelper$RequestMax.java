package io.reactivex.internal.operators.flowable;

import Ic.f;
import Ue.c;

/* JADX INFO: loaded from: classes3.dex */
public enum FlowableInternalHelper$RequestMax implements f<c> {
    INSTANCE;

    @Override // Ic.f
    public void accept(c cVar) {
        cVar.request(Long.MAX_VALUE);
    }
}
