package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.repository.CollectionRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: CollectionViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.CollectionViewModel$getCategoriesMenu$1", f = "CollectionViewModel.kt", i = {}, l = {34, 36}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class CollectionViewModel$getCategoriesMenu$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ CollectionViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CollectionViewModel$getCategoriesMenu$1(CollectionViewModel collectionViewModel, Continuation<? super CollectionViewModel$getCategoriesMenu$1> continuation) {
        super(2, continuation);
        this.this$0 = collectionViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CollectionViewModel$getCategoriesMenu$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CollectionViewModel$getCategoriesMenu$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        Object showProgressBar;
        CollectionRepository collectionRepository;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            mutableStateFlow = this.this$0._state;
            mutableStateFlow2 = this.this$0._state;
            mutableStateFlow.setValue(CollectionState.copy$default((CollectionState) mutableStateFlow2.getValue(), null, null, null, e.getMessage(), false, 7, null));
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            showProgressBar = this.this$0.showProgressBar(this);
            if (showProgressBar == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                List list = (List) obj;
                mutableStateFlow3 = this.this$0._state;
                mutableStateFlow4 = this.this$0._state;
                mutableStateFlow3.setValue(CollectionState.copy$default((CollectionState) mutableStateFlow4.getValue(), null, list, null, null, false, 5, null));
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        collectionRepository = this.this$0.access;
        this.label = 2;
        obj = collectionRepository.getCategoriesMenu(this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        List list2 = (List) obj;
        mutableStateFlow3 = this.this$0._state;
        mutableStateFlow4 = this.this$0._state;
        mutableStateFlow3.setValue(CollectionState.copy$default((CollectionState) mutableStateFlow4.getValue(), null, list2, null, null, false, 5, null));
        return Unit.INSTANCE;
    }
}
