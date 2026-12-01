package com.grupopakar.zapateriaspakarapp.viewmodel;

import androidx.core.view.MotionEventCompat;
import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.repository.ListProductsRepository;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: ListProductViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.ListProductViewModel$getNProducts$1", f = "ListProductViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_12, 45}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class ListProductViewModel$getNProducts$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $idCollection;
    final /* synthetic */ String $idUser;
    final /* synthetic */ int $n;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    int label;
    final /* synthetic */ ListProductViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ListProductViewModel$getNProducts$1(ListProductViewModel listProductViewModel, String str, int i, int i2, NavigationViewModel navigationViewModel, Continuation<? super ListProductViewModel$getNProducts$1> continuation) {
        super(2, continuation);
        this.this$0 = listProductViewModel;
        this.$idUser = str;
        this.$idCollection = i;
        this.$n = i2;
        this.$navigationViewModel = navigationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ListProductViewModel$getNProducts$1(this.this$0, this.$idUser, this.$idCollection, this.$n, this.$navigationViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ListProductViewModel$getNProducts$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        LisProductState copy;
        Object showProgressBar;
        ListProductsRepository listProductsRepository;
        Object nProducts;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        MutableStateFlow mutableStateFlow5;
        LisProductState copy2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            mutableStateFlow = this.this$0._state;
            mutableStateFlow2 = this.this$0._state;
            copy = r4.copy((r35 & 1) != 0 ? r4.products : null, (r35 & 2) != 0 ? r4.productsN : null, (r35 & 4) != 0 ? r4.productOptions : null, (r35 & 8) != 0 ? r4.productsSearch : null, (r35 & 16) != 0 ? r4.productsTop : null, (r35 & 32) != 0 ? r4.productsNews : null, (r35 & 64) != 0 ? r4.productsOffer : null, (r35 & 128) != 0 ? r4.productsPreferences : null, (r35 & 256) != 0 ? r4.countSearch : 0, (r35 & 512) != 0 ? r4.noMoreResults : false, (r35 & 1024) != 0 ? r4.lastSearchQuery : null, (r35 & 2048) != 0 ? r4.historySearch : null, (r35 & 4096) != 0 ? r4.logout : false, (r35 & 8192) != 0 ? r4.progressBar : false, (r35 & 16384) != 0 ? r4.emptyMessage : null, (r35 & 32768) != 0 ? r4.versionApp : null, (r35 & 65536) != 0 ? ((LisProductState) mutableStateFlow2.getValue()).addBagBoolean : false);
            mutableStateFlow.setValue(copy);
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
                nProducts = obj;
                mutableStateFlow3 = this.this$0._state;
                mutableStateFlow4 = this.this$0._state;
                LisProductState lisProductState = (LisProductState) mutableStateFlow4.getValue();
                mutableStateFlow5 = this.this$0._state;
                Map mutableMap = MapsKt.toMutableMap(((LisProductState) mutableStateFlow5.getValue()).getProductsN());
                mutableMap.put(String.valueOf(this.$idCollection), (List) nProducts);
                Unit unit = Unit.INSTANCE;
                copy2 = lisProductState.copy((r35 & 1) != 0 ? lisProductState.products : null, (r35 & 2) != 0 ? lisProductState.productsN : mutableMap, (r35 & 4) != 0 ? lisProductState.productOptions : null, (r35 & 8) != 0 ? lisProductState.productsSearch : null, (r35 & 16) != 0 ? lisProductState.productsTop : null, (r35 & 32) != 0 ? lisProductState.productsNews : null, (r35 & 64) != 0 ? lisProductState.productsOffer : null, (r35 & 128) != 0 ? lisProductState.productsPreferences : null, (r35 & 256) != 0 ? lisProductState.countSearch : 0, (r35 & 512) != 0 ? lisProductState.noMoreResults : false, (r35 & 1024) != 0 ? lisProductState.lastSearchQuery : null, (r35 & 2048) != 0 ? lisProductState.historySearch : null, (r35 & 4096) != 0 ? lisProductState.logout : false, (r35 & 8192) != 0 ? lisProductState.progressBar : false, (r35 & 16384) != 0 ? lisProductState.emptyMessage : null, (r35 & 32768) != 0 ? lisProductState.versionApp : null, (r35 & 65536) != 0 ? lisProductState.addBagBoolean : false);
                mutableStateFlow3.setValue(copy2);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        listProductsRepository = this.this$0.access;
        this.label = 2;
        nProducts = listProductsRepository.getNProducts(this.$idUser, this.$idCollection, this.$n, this);
        if (nProducts == coroutine_suspended) {
            return coroutine_suspended;
        }
        mutableStateFlow3 = this.this$0._state;
        mutableStateFlow4 = this.this$0._state;
        LisProductState lisProductState2 = (LisProductState) mutableStateFlow4.getValue();
        mutableStateFlow5 = this.this$0._state;
        Map mutableMap2 = MapsKt.toMutableMap(((LisProductState) mutableStateFlow5.getValue()).getProductsN());
        mutableMap2.put(String.valueOf(this.$idCollection), (List) nProducts);
        Unit unit2 = Unit.INSTANCE;
        copy2 = lisProductState2.copy((r35 & 1) != 0 ? lisProductState2.products : null, (r35 & 2) != 0 ? lisProductState2.productsN : mutableMap2, (r35 & 4) != 0 ? lisProductState2.productOptions : null, (r35 & 8) != 0 ? lisProductState2.productsSearch : null, (r35 & 16) != 0 ? lisProductState2.productsTop : null, (r35 & 32) != 0 ? lisProductState2.productsNews : null, (r35 & 64) != 0 ? lisProductState2.productsOffer : null, (r35 & 128) != 0 ? lisProductState2.productsPreferences : null, (r35 & 256) != 0 ? lisProductState2.countSearch : 0, (r35 & 512) != 0 ? lisProductState2.noMoreResults : false, (r35 & 1024) != 0 ? lisProductState2.lastSearchQuery : null, (r35 & 2048) != 0 ? lisProductState2.historySearch : null, (r35 & 4096) != 0 ? lisProductState2.logout : false, (r35 & 8192) != 0 ? lisProductState2.progressBar : false, (r35 & 16384) != 0 ? lisProductState2.emptyMessage : null, (r35 & 32768) != 0 ? lisProductState2.versionApp : null, (r35 & 65536) != 0 ? lisProductState2.addBagBoolean : false);
        mutableStateFlow3.setValue(copy2);
        return Unit.INSTANCE;
    }
}
