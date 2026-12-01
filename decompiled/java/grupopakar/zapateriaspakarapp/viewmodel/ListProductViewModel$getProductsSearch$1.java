package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.repository.ListProductsRepository;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: ListProductViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.ListProductViewModel$getProductsSearch$1", f = "ListProductViewModel.kt", i = {}, l = {66, 68}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class ListProductViewModel$getProductsSearch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $idUser;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ boolean $reset;
    final /* synthetic */ String $tag;
    final /* synthetic */ String $tagFormat;
    int label;
    final /* synthetic */ ListProductViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ListProductViewModel$getProductsSearch$1(boolean z, ListProductViewModel listProductViewModel, String str, String str2, String str3, NavigationViewModel navigationViewModel, Continuation<? super ListProductViewModel$getProductsSearch$1> continuation) {
        super(2, continuation);
        this.$reset = z;
        this.this$0 = listProductViewModel;
        this.$tag = str;
        this.$idUser = str2;
        this.$tagFormat = str3;
        this.$navigationViewModel = navigationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ListProductViewModel$getProductsSearch$1(this.$reset, this.this$0, this.$tag, this.$idUser, this.$tagFormat, this.$navigationViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ListProductViewModel$getProductsSearch$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00be A[Catch: Exception -> 0x0017, TryCatch #0 {Exception -> 0x0017, blocks: (B:6:0x0010, B:8:0x00b3, B:10:0x00be, B:12:0x00e3, B:13:0x00e7, B:17:0x0125, B:19:0x0137, B:21:0x013d, B:22:0x0172, B:26:0x008d), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0125 A[Catch: Exception -> 0x0017, TryCatch #0 {Exception -> 0x0017, blocks: (B:6:0x0010, B:8:0x00b3, B:10:0x00be, B:12:0x00e3, B:13:0x00e7, B:17:0x0125, B:19:0x0137, B:21:0x013d, B:22:0x0172, B:26:0x008d), top: B:2:0x000a }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        LisProductState copy;
        MutableStateFlow mutableStateFlow3;
        Object showProgressBar;
        MutableStateFlow mutableStateFlow4;
        MutableStateFlow mutableStateFlow5;
        LisProductState copy2;
        ListProductsRepository listProductsRepository;
        MutableStateFlow mutableStateFlow6;
        Object productsSearch;
        List list;
        MutableStateFlow mutableStateFlow7;
        MutableStateFlow mutableStateFlow8;
        MutableStateFlow mutableStateFlow9;
        LisProductState copy3;
        MutableStateFlow mutableStateFlow10;
        MutableStateFlow mutableStateFlow11;
        LisProductState copy4;
        MutableStateFlow mutableStateFlow12;
        MutableStateFlow mutableStateFlow13;
        MutableStateFlow mutableStateFlow14;
        MutableStateFlow mutableStateFlow15;
        LisProductState copy5;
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
            if (this.$reset) {
                mutableStateFlow4 = this.this$0._state;
                mutableStateFlow5 = this.this$0._state;
                copy2 = r6.copy((r35 & 1) != 0 ? r6.products : null, (r35 & 2) != 0 ? r6.productsN : null, (r35 & 4) != 0 ? r6.productOptions : null, (r35 & 8) != 0 ? r6.productsSearch : CollectionsKt.emptyList(), (r35 & 16) != 0 ? r6.productsTop : null, (r35 & 32) != 0 ? r6.productsNews : null, (r35 & 64) != 0 ? r6.productsOffer : null, (r35 & 128) != 0 ? r6.productsPreferences : null, (r35 & 256) != 0 ? r6.countSearch : 0, (r35 & 512) != 0 ? r6.noMoreResults : false, (r35 & 1024) != 0 ? r6.lastSearchQuery : this.$tag, (r35 & 2048) != 0 ? r6.historySearch : null, (r35 & 4096) != 0 ? r6.logout : false, (r35 & 8192) != 0 ? r6.progressBar : false, (r35 & 16384) != 0 ? r6.emptyMessage : null, (r35 & 32768) != 0 ? r6.versionApp : null, (r35 & 65536) != 0 ? ((LisProductState) mutableStateFlow5.getValue()).addBagBoolean : false);
                mutableStateFlow4.setValue(copy2);
            }
            mutableStateFlow3 = this.this$0._state;
            if (((LisProductState) mutableStateFlow3.getValue()).getNoMoreResults()) {
                return Unit.INSTANCE;
            }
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
                productsSearch = obj;
                list = (List) productsSearch;
                if (list.isEmpty()) {
                    mutableStateFlow12 = this.this$0._state;
                    mutableStateFlow13 = this.this$0._state;
                    LisProductState lisProductState = (LisProductState) mutableStateFlow13.getValue();
                    mutableStateFlow14 = this.this$0._state;
                    List<ProductDTO> productsSearch2 = ((LisProductState) mutableStateFlow14.getValue()).getProductsSearch();
                    if (productsSearch2 == null) {
                        productsSearch2 = CollectionsKt.emptyList();
                    }
                    List plus = CollectionsKt.plus((Collection) productsSearch2, (Iterable) list);
                    mutableStateFlow15 = this.this$0._state;
                    copy5 = lisProductState.copy((r35 & 1) != 0 ? lisProductState.products : null, (r35 & 2) != 0 ? lisProductState.productsN : null, (r35 & 4) != 0 ? lisProductState.productOptions : null, (r35 & 8) != 0 ? lisProductState.productsSearch : plus, (r35 & 16) != 0 ? lisProductState.productsTop : null, (r35 & 32) != 0 ? lisProductState.productsNews : null, (r35 & 64) != 0 ? lisProductState.productsOffer : null, (r35 & 128) != 0 ? lisProductState.productsPreferences : null, (r35 & 256) != 0 ? lisProductState.countSearch : ((LisProductState) mutableStateFlow15.getValue()).getCountSearch() + 1, (r35 & 512) != 0 ? lisProductState.noMoreResults : false, (r35 & 1024) != 0 ? lisProductState.lastSearchQuery : null, (r35 & 2048) != 0 ? lisProductState.historySearch : null, (r35 & 4096) != 0 ? lisProductState.logout : false, (r35 & 8192) != 0 ? lisProductState.progressBar : false, (r35 & 16384) != 0 ? lisProductState.emptyMessage : null, (r35 & 32768) != 0 ? lisProductState.versionApp : null, (r35 & 65536) != 0 ? lisProductState.addBagBoolean : false);
                    mutableStateFlow12.setValue(copy5);
                } else {
                    mutableStateFlow7 = this.this$0._state;
                    List<ProductDTO> productsSearch3 = ((LisProductState) mutableStateFlow7.getValue()).getProductsSearch();
                    if (productsSearch3 != null && productsSearch3.isEmpty()) {
                        mutableStateFlow10 = this.this$0._state;
                        mutableStateFlow11 = this.this$0._state;
                        copy4 = r3.copy((r35 & 1) != 0 ? r3.products : null, (r35 & 2) != 0 ? r3.productsN : null, (r35 & 4) != 0 ? r3.productOptions : null, (r35 & 8) != 0 ? r3.productsSearch : null, (r35 & 16) != 0 ? r3.productsTop : null, (r35 & 32) != 0 ? r3.productsNews : null, (r35 & 64) != 0 ? r3.productsOffer : null, (r35 & 128) != 0 ? r3.productsPreferences : null, (r35 & 256) != 0 ? r3.countSearch : 0, (r35 & 512) != 0 ? r3.noMoreResults : false, (r35 & 1024) != 0 ? r3.lastSearchQuery : null, (r35 & 2048) != 0 ? r3.historySearch : null, (r35 & 4096) != 0 ? r3.logout : false, (r35 & 8192) != 0 ? r3.progressBar : false, (r35 & 16384) != 0 ? r3.emptyMessage : Strings.mensaje_no_coincidencias, (r35 & 32768) != 0 ? r3.versionApp : null, (r35 & 65536) != 0 ? ((LisProductState) mutableStateFlow11.getValue()).addBagBoolean : false);
                        mutableStateFlow10.setValue(copy4);
                    }
                    mutableStateFlow8 = this.this$0._state;
                    mutableStateFlow9 = this.this$0._state;
                    copy3 = r3.copy((r35 & 1) != 0 ? r3.products : null, (r35 & 2) != 0 ? r3.productsN : null, (r35 & 4) != 0 ? r3.productOptions : null, (r35 & 8) != 0 ? r3.productsSearch : null, (r35 & 16) != 0 ? r3.productsTop : null, (r35 & 32) != 0 ? r3.productsNews : null, (r35 & 64) != 0 ? r3.productsOffer : null, (r35 & 128) != 0 ? r3.productsPreferences : null, (r35 & 256) != 0 ? r3.countSearch : 0, (r35 & 512) != 0 ? r3.noMoreResults : true, (r35 & 1024) != 0 ? r3.lastSearchQuery : null, (r35 & 2048) != 0 ? r3.historySearch : null, (r35 & 4096) != 0 ? r3.logout : false, (r35 & 8192) != 0 ? r3.progressBar : false, (r35 & 16384) != 0 ? r3.emptyMessage : null, (r35 & 32768) != 0 ? r3.versionApp : null, (r35 & 65536) != 0 ? ((LisProductState) mutableStateFlow9.getValue()).addBagBoolean : false);
                    mutableStateFlow8.setValue(copy3);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        listProductsRepository = this.this$0.access;
        String str = this.$idUser;
        String str2 = this.$tagFormat;
        mutableStateFlow6 = this.this$0._state;
        this.label = 2;
        productsSearch = listProductsRepository.getProductsSearch(str, str2, ((LisProductState) mutableStateFlow6.getValue()).getCountSearch(), this);
        if (productsSearch == coroutine_suspended) {
            return coroutine_suspended;
        }
        list = (List) productsSearch;
        if (list.isEmpty()) {
        }
        return Unit.INSTANCE;
    }
}
