package com.grupopakar.zapateriaspakarapp.repository;

import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: BagRepository.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.repository.BagRepository", f = "BagRepository.kt", i = {0, 0, 1, 1, 1, 1, 1, 2, 2, 2}, l = {RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH, 235, 69}, m = "payNowStore", n = {"bagDTO", "idStore", "bagDTO", "idStore", "response", "$this$body$iv", "$i$f$body", "bagDTO", "idStore", "response"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2"})
/* loaded from: classes3.dex */
final class BagRepository$payNowStore$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BagRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BagRepository$payNowStore$1(BagRepository bagRepository, Continuation<? super BagRepository$payNowStore$1> continuation) {
        super(continuation);
        this.this$0 = bagRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.payNowStore(null, null, this);
    }
}
