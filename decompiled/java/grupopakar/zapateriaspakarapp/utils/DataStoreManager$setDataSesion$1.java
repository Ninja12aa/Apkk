package com.grupopakar.zapateriaspakarapp.utils;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: DataStoreManager.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.utils.DataStoreManager", f = "DataStoreManager.kt", i = {}, l = {208, 209, 210, 211, 212, 213, 214, 215, 216}, m = "setDataSesion", n = {}, s = {})
/* loaded from: classes3.dex */
final class DataStoreManager$setDataSesion$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DataStoreManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DataStoreManager$setDataSesion$1(DataStoreManager dataStoreManager, Continuation<? super DataStoreManager$setDataSesion$1> continuation) {
        super(continuation);
        this.this$0 = dataStoreManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.setDataSesion(this);
    }
}
