package com.easytrip.user.core.datasource.addresses;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: EditAddressesDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.addresses.EditAddressesDatasource", f = "EditAddressesDatasource.kt", i = {0}, l = {29, 43}, m = "updateAddress", n = {"this"}, s = {"L$0"})
/* loaded from: classes3.dex */
public final class EditAddressesDatasource$updateAddress$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EditAddressesDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditAddressesDatasource$updateAddress$1(EditAddressesDatasource editAddressesDatasource, Continuation<? super EditAddressesDatasource$updateAddress$1> continuation) {
        super(continuation);
        this.this$0 = editAddressesDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.updateAddress(null, null, null, null, null, null, null, null, this);
    }
}
