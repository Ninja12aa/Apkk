package com.easytrip.user.core.datasource.corporateAccountUpdate;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CorporateAccountDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.corporateAccountUpdate.CorporateAccountDatasource", f = "CorporateAccountDatasource.kt", i = {0}, l = {22, 29}, m = "updateCorporateAccount", n = {"this"}, s = {"L$0"})
/* loaded from: classes3.dex */
public final class CorporateAccountDatasource$updateCorporateAccount$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CorporateAccountDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CorporateAccountDatasource$updateCorporateAccount$1(CorporateAccountDatasource corporateAccountDatasource, Continuation<? super CorporateAccountDatasource$updateCorporateAccount$1> continuation) {
        super(continuation);
        this.this$0 = corporateAccountDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.updateCorporateAccount(null, this);
    }
}
