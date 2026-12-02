package com.easytrip.user.core.datasource.addresses;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AddressesDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.addresses.AddressesDatasource", f = "AddressesDatasource.kt", i = {}, l = {20, 26}, m = "getAddresses", n = {}, s = {})
/* loaded from: classes3.dex */
public final class AddressesDatasource$getAddresses$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AddressesDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressesDatasource$getAddresses$1(AddressesDatasource addressesDatasource, Continuation<? super AddressesDatasource$getAddresses$1> continuation) {
        super(continuation);
        this.this$0 = addressesDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getAddresses(this);
    }
}
