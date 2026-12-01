package com.grupopakar.zapateriaspakarapp;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: SharedConfiguration.android.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.SharedConfiguration_androidKt", f = "SharedConfiguration.android.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {199, 201, 206, 209}, m = "subscripeTopicFirebase", n = {"dataStoreManager", "context", "idUser", "dataStoreManager", "context", "idUser", "token", "dataStoreManager", "context", "idUser", "token", "tokenFireBaseGuardado", "dataStoreManager", "context", "idUser", "token", "tokenFireBaseGuardado"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: classes3.dex */
final class SharedConfiguration_androidKt$subscripeTopicFirebase$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;

    SharedConfiguration_androidKt$subscripeTopicFirebase$1(Continuation<? super SharedConfiguration_androidKt$subscripeTopicFirebase$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return SharedConfiguration_androidKt.subscripeTopicFirebase(null, null, null, this);
    }
}
