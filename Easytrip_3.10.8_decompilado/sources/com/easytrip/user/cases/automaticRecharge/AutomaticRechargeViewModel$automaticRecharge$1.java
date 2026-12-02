package com.easytrip.user.cases.automaticRecharge;

import androidx.lifecycle.MutableLiveData;
import com.easytrip.user.core.datasource.automaticRecharge.AutomaticRechargesDatasource;
import com.easytrip.user.core.models.automaticRecharge.AutomaticRechargeRequest;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutomaticRechargeViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.cases.automaticRecharge.AutomaticRechargeViewModel$automaticRecharge$1", f = "AutomaticRechargeViewModel.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class AutomaticRechargeViewModel$automaticRecharge$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AutomaticRechargeViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutomaticRechargeViewModel$automaticRecharge$1(AutomaticRechargeViewModel automaticRechargeViewModel, Continuation<? super AutomaticRechargeViewModel$automaticRecharge$1> continuation) {
        super(2, continuation);
        this.this$0 = automaticRechargeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AutomaticRechargeViewModel$automaticRecharge$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AutomaticRechargeViewModel$automaticRecharge$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AutomaticRechargesDatasource automaticRechargesDatasource;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String convertNullableStringToDoubleAutomaticRecharge;
        String str6;
        String str7;
        String convertToDoubleAutomaticRecharge;
        MutableLiveData mutableLiveData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            automaticRechargesDatasource = this.this$0.automaticRechargesDatasource;
            str = this.this$0.type;
            str2 = this.this$0.period;
            str3 = this.this$0.weekDay;
            str4 = this.this$0.monthDay;
            AutomaticRechargeViewModel automaticRechargeViewModel = this.this$0;
            str5 = automaticRechargeViewModel.minBalance;
            convertNullableStringToDoubleAutomaticRecharge = automaticRechargeViewModel.convertNullableStringToDoubleAutomaticRecharge(str5);
            str6 = this.this$0.cardID;
            AutomaticRechargeViewModel automaticRechargeViewModel2 = this.this$0;
            str7 = automaticRechargeViewModel2.amount;
            convertToDoubleAutomaticRecharge = automaticRechargeViewModel2.convertToDoubleAutomaticRecharge(str7);
            this.label = 1;
            obj = automaticRechargesDatasource.automaticRecharge(new AutomaticRechargeRequest(str, str2, str3, str4, convertNullableStringToDoubleAutomaticRecharge, str6, convertToDoubleAutomaticRecharge), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        mutableLiveData = this.this$0._automaticRechargeResource;
        mutableLiveData.setValue(new Event((Resource) obj, null, 2, null));
        return Unit.INSTANCE;
    }
}
