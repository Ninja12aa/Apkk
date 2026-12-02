package com.easytrip.user.cases.personalAccountUpdate;

import androidx.lifecycle.MutableLiveData;
import com.easytrip.user.core.datasource.personalAccountUpdate.PersonalAccountUpdateDatasource;
import com.easytrip.user.core.models.PersonalAccountUpdateRequest;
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
/* compiled from: PersonalAccountUpdateViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.cases.personalAccountUpdate.PersonalAccountUpdateViewModel$updatePersonalAccount$1", f = "PersonalAccountUpdateViewModel.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class PersonalAccountUpdateViewModel$updatePersonalAccount$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PersonalAccountUpdateViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PersonalAccountUpdateViewModel$updatePersonalAccount$1(PersonalAccountUpdateViewModel personalAccountUpdateViewModel, Continuation<? super PersonalAccountUpdateViewModel$updatePersonalAccount$1> continuation) {
        super(2, continuation);
        this.this$0 = personalAccountUpdateViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PersonalAccountUpdateViewModel$updatePersonalAccount$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PersonalAccountUpdateViewModel$updatePersonalAccount$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PersonalAccountUpdateDatasource personalAccountUpdateDatasource;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        MutableLiveData mutableLiveData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            personalAccountUpdateDatasource = this.this$0.personalAccountUpdateDatasource;
            str = this.this$0.firstName;
            str2 = this.this$0.lastName;
            str3 = this.this$0.birthday;
            str4 = this.this$0.gender;
            str5 = this.this$0.phone;
            this.label = 1;
            obj = personalAccountUpdateDatasource.personalAccountUpdateDatasource(new PersonalAccountUpdateRequest(str, str2, str5, str4, str3), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        mutableLiveData = this.this$0._personalAccountResource;
        mutableLiveData.setValue(new Event((Resource) obj, null, 2, null));
        return Unit.INSTANCE;
    }
}
