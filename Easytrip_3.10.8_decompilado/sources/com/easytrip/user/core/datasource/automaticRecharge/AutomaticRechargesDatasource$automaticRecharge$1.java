package com.easytrip.user.core.datasource.automaticRecharge;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutomaticRechargesDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.automaticRecharge.AutomaticRechargesDatasource", f = "AutomaticRechargesDatasource.kt", i = {0}, l = {23, 30}, m = "automaticRecharge", n = {"this"}, s = {"L$0"})
/* loaded from: classes3.dex */
public final class AutomaticRechargesDatasource$automaticRecharge$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AutomaticRechargesDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutomaticRechargesDatasource$automaticRecharge$1(AutomaticRechargesDatasource automaticRechargesDatasource, Continuation<? super AutomaticRechargesDatasource$automaticRecharge$1> continuation) {
        super(continuation);
        this.this$0 = automaticRechargesDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.automaticRecharge(null, this);
    }
}
