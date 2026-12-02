package com.easytrip.user.cases.billAutomatic;

import androidx.lifecycle.MutableLiveData;
import com.easytrip.user.core.datasource.billAutomatic.BillAutomaticDatasource;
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
/* compiled from: BillAutomaticDesactiveViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.cases.billAutomatic.BillAutomaticDesactiveViewModel$desactiveBillAutomatic$1", f = "BillAutomaticDesactiveViewModel.kt", i = {}, l = {25}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class BillAutomaticDesactiveViewModel$desactiveBillAutomatic$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ BillAutomaticDesactiveViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BillAutomaticDesactiveViewModel$desactiveBillAutomatic$1(BillAutomaticDesactiveViewModel billAutomaticDesactiveViewModel, Continuation<? super BillAutomaticDesactiveViewModel$desactiveBillAutomatic$1> continuation) {
        super(2, continuation);
        this.this$0 = billAutomaticDesactiveViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BillAutomaticDesactiveViewModel$desactiveBillAutomatic$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BillAutomaticDesactiveViewModel$desactiveBillAutomatic$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BillAutomaticDatasource billAutomaticDatasource;
        MutableLiveData mutableLiveData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            billAutomaticDatasource = this.this$0.billAutomaticDatasource;
            this.label = 1;
            obj = billAutomaticDatasource.deleteBillAutomatic(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        mutableLiveData = this.this$0._billAutomaticDeleteResource;
        mutableLiveData.setValue(new Event((Resource) obj, null, 2, null));
        return Unit.INSTANCE;
    }
}
