package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.repository.ListProductsRepository;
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

/* compiled from: ListProductViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.ListProductViewModel$getProductsNews$1", f = "ListProductViewModel.kt", i = {}, l = {119, 121}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class ListProductViewModel$getProductsNews$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $idUser;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    int label;
    final /* synthetic */ ListProductViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ListProductViewModel$getProductsNews$1(ListProductViewModel listProductViewModel, String str, NavigationViewModel navigationViewModel, Continuation<? super ListProductViewModel$getProductsNews$1> continuation) {
        super(2, continuation);
        this.this$0 = listProductViewModel;
        this.$idUser = str;
        this.$navigationViewModel = navigationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ListProductViewModel$getProductsNews$1(this.this$0, this.$idUser, this.$navigationViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ListProductViewModel$getProductsNews$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object showProgressBar;
        ListProductsRepository listProductsRepository;
        Object productsNews;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        LisProductState copy;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            this.$navigationViewModel.showMessage(String.valueOf(e.getMessage()), SnackbarType.ERROR);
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
                productsNews = obj;
                List list = (List) productsNews;
                mutableStateFlow = this.this$0._state;
                mutableStateFlow2 = this.this$0._state;
                copy = r3.copy((r35 & 1) != 0 ? r3.products : null, (r35 & 2) != 0 ? r3.productsN : null, (r35 & 4) != 0 ? r3.productOptions : null, (r35 & 8) != 0 ? r3.productsSearch : null, (r35 & 16) != 0 ? r3.productsTop : null, (r35 & 32) != 0 ? r3.productsNews : list, (r35 & 64) != 0 ? r3.productsOffer : null, (r35 & 128) != 0 ? r3.productsPreferences : null, (r35 & 256) != 0 ? r3.countSearch : 0, (r35 & 512) != 0 ? r3.noMoreResults : false, (r35 & 1024) != 0 ? r3.lastSearchQuery : null, (r35 & 2048) != 0 ? r3.historySearch : null, (r35 & 4096) != 0 ? r3.logout : false, (r35 & 8192) != 0 ? r3.progressBar : false, (r35 & 16384) != 0 ? r3.emptyMessage : null, (r35 & 32768) != 0 ? r3.versionApp : null, (r35 & 65536) != 0 ? ((LisProductState) mutableStateFlow2.getValue()).addBagBoolean : false);
                mutableStateFlow.setValue(copy);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        listProductsRepository = this.this$0.access;
        this.label = 2;
        productsNews = listProductsRepository.getProductsNews(this.$idUser, this);
        if (productsNews == coroutine_suspended) {
            return coroutine_suspended;
        }
        List list2 = (List) productsNews;
        mutableStateFlow = this.this$0._state;
        mutableStateFlow2 = this.this$0._state;
        copy = r3.copy((r35 & 1) != 0 ? r3.products : null, (r35 & 2) != 0 ? r3.productsN : null, (r35 & 4) != 0 ? r3.productOptions : null, (r35 & 8) != 0 ? r3.productsSearch : null, (r35 & 16) != 0 ? r3.productsTop : null, (r35 & 32) != 0 ? r3.productsNews : list2, (r35 & 64) != 0 ? r3.productsOffer : null, (r35 & 128) != 0 ? r3.productsPreferences : null, (r35 & 256) != 0 ? r3.countSearch : 0, (r35 & 512) != 0 ? r3.noMoreResults : false, (r35 & 1024) != 0 ? r3.lastSearchQuery : null, (r35 & 2048) != 0 ? r3.historySearch : null, (r35 & 4096) != 0 ? r3.logout : false, (r35 & 8192) != 0 ? r3.progressBar : false, (r35 & 16384) != 0 ? r3.emptyMessage : null, (r35 & 32768) != 0 ? r3.versionApp : null, (r35 & 65536) != 0 ? ((LisProductState) mutableStateFlow2.getValue()).addBagBoolean : false);
        mutableStateFlow.setValue(copy);
        return Unit.INSTANCE;
    }
}
