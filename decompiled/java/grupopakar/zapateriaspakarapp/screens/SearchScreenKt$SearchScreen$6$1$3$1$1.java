package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.viewmodel.ListProductViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SearchScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.SearchScreenKt$SearchScreen$6$1$3$1$1", f = "SearchScreen.kt", i = {}, l = {124}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class SearchScreenKt$SearchScreen$6$1$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ DataStoreManager $dataStoreManager;
    final /* synthetic */ ListProductViewModel $listProductViewModel;
    final /* synthetic */ MutableState<String> $query$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SearchScreenKt$SearchScreen$6$1$3$1$1(ListProductViewModel listProductViewModel, DataStoreManager dataStoreManager, MutableState<String> mutableState, Continuation<? super SearchScreenKt$SearchScreen$6$1$3$1$1> continuation) {
        super(2, continuation);
        this.$listProductViewModel = listProductViewModel;
        this.$dataStoreManager = dataStoreManager;
        this.$query$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchScreenKt$SearchScreen$6$1$3$1$1(this.$listProductViewModel, this.$dataStoreManager, this.$query$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SearchScreenKt$SearchScreen$6$1$3$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String SearchScreen$lambda$7;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ListProductViewModel listProductViewModel = this.$listProductViewModel;
            DataStoreManager dataStoreManager = this.$dataStoreManager;
            SearchScreen$lambda$7 = SearchScreenKt.SearchScreen$lambda$7(this.$query$delegate);
            this.label = 1;
            if (listProductViewModel.saveHistorySearch(dataStoreManager, SearchScreen$lambda$7, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.$query$delegate.setValue("");
        return Unit.INSTANCE;
    }
}
