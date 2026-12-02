package com.easytrip.user.cases.activeNewTag;

import androidx.lifecycle.MutableLiveData;
import com.easytrip.user.core.data.ReviewAppManager;
import com.easytrip.user.core.datasource.activeNewTag.ActiveNewTagDatasource;
import com.easytrip.user.core.models.ActiveNewTagRequest;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.nimbusds.jose.shaded.ow2asm.Opcodes;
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
/* compiled from: ActiveNewTagViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.cases.activeNewTag.ActiveNewTagViewModel$activeNewTag$1", f = "ActiveNewTagViewModel.kt", i = {}, l = {Opcodes.L2F}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class ActiveNewTagViewModel$activeNewTag$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ActiveNewTagViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActiveNewTagViewModel$activeNewTag$1(ActiveNewTagViewModel activeNewTagViewModel, Continuation<? super ActiveNewTagViewModel$activeNewTag$1> continuation) {
        super(2, continuation);
        this.this$0 = activeNewTagViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ActiveNewTagViewModel$activeNewTag$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ActiveNewTagViewModel$activeNewTag$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ActiveNewTagDatasource activeNewTagDatasource;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        MutableLiveData mutableLiveData;
        ReviewAppManager reviewAppManager;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            activeNewTagDatasource = this.this$0.activeNewTagDatasource;
            str = this.this$0.vehicleAlias;
            str2 = this.this$0.tagPan;
            str3 = this.this$0.categoryCar;
            str4 = this.this$0.vehicleMake;
            str5 = this.this$0.vehicleModel;
            str6 = this.this$0.vehicleColor;
            str7 = this.this$0.vehiclePlate;
            this.label = 1;
            obj = activeNewTagDatasource.activeTag(new ActiveNewTagRequest(str, str2, str3, str4, str5, str6, str7), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Resource resource = (Resource) obj;
        mutableLiveData = this.this$0._activeNewTagResource;
        mutableLiveData.setValue(new Event(resource, null, 2, null));
        if (resource.getStatus() == Status.SUCCESS) {
            reviewAppManager = this.this$0.reviewAppManager;
            reviewAppManager.persistCounteReview(1);
        }
        return Unit.INSTANCE;
    }
}
