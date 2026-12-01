package com.grupopakar.zapateriaspakarapp.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: PurchaseRegistrationRepository.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.repository.PurchaseRegistrationRepository", f = "PurchaseRegistrationRepository.kt", i = {0, 0, 1, 1, 1, 1, 1, 2, 2, 2}, l = {22, 30, 26}, m = "addAppreciation", n = {"idOrder", "valoration", "idOrder", "response", "$this$body$iv", "valoration", "$i$f$body", "idOrder", "response", "valoration"}, s = {"L$0", "I$0", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "I$0"})
/* loaded from: classes3.dex */
final class PurchaseRegistrationRepository$addAppreciation$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PurchaseRegistrationRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PurchaseRegistrationRepository$addAppreciation$1(PurchaseRegistrationRepository purchaseRegistrationRepository, Continuation<? super PurchaseRegistrationRepository$addAppreciation$1> continuation) {
        super(continuation);
        this.this$0 = purchaseRegistrationRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.addAppreciation(null, 0, this);
    }
}
