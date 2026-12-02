package com.easytrip.user.cases.gettokengoogle;

import androidx.lifecycle.MutableLiveData;
import com.easytrip.user.core.Constants;
import com.easytrip.user.core.datasource.gettokengoogle.GetTokenGoogleDatasource;
import com.easytrip.user.core.models.gettokengoogle.GetTokenGoogleRequest;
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
/* compiled from: GetTokenGoogleViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.cases.gettokengoogle.GetTokenGoogleViewModel$getTokenGoogle$1", f = "GetTokenGoogleViewModel.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class GetTokenGoogleViewModel$getTokenGoogle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ GetTokenGoogleViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetTokenGoogleViewModel$getTokenGoogle$1(GetTokenGoogleViewModel getTokenGoogleViewModel, Continuation<? super GetTokenGoogleViewModel$getTokenGoogle$1> continuation) {
        super(2, continuation);
        this.this$0 = getTokenGoogleViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GetTokenGoogleViewModel$getTokenGoogle$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GetTokenGoogleViewModel$getTokenGoogle$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GetTokenGoogleDatasource getTokenGoogleDatasource;
        String str;
        MutableLiveData mutableLiveData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            getTokenGoogleDatasource = this.this$0.getTokenGoogleDatasource;
            str = this.this$0.tokenServerAuth;
            this.label = 1;
            obj = getTokenGoogleDatasource.getTokenGoogle(new GetTokenGoogleRequest(Constants.GRANT_TYPE_GOOGLE_SERVICE, str, Constants.CLIENT_ID_GOOGLE_SERVICE, Constants.CLIENT_SECRET_GOOGLE_SERVICE, "https://easytrip.com.mx/login/google/callback"), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        mutableLiveData = this.this$0._getTokenGoogleResource;
        mutableLiveData.setValue(new Event((Resource) obj, null, 2, null));
        return Unit.INSTANCE;
    }
}
