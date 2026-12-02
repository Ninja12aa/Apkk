package com.easytrip.user.core.datasource.addresses;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CreateAdresseDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.addresses.CreateAdresseDatasource", f = "CreateAdresseDatasource.kt", i = {0}, l = {28, 41}, m = "createAddress", n = {"this"}, s = {"L$0"})
/* loaded from: classes3.dex */
public final class CreateAdresseDatasource$createAddress$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CreateAdresseDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateAdresseDatasource$createAddress$1(CreateAdresseDatasource createAdresseDatasource, Continuation<? super CreateAdresseDatasource$createAddress$1> continuation) {
        super(continuation);
        this.this$0 = createAdresseDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.createAddress(null, null, null, null, null, null, null, this);
    }
}
