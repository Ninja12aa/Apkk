package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.dto.FavoriteDTO;
import com.grupopakar.zapateriaspakarapp.dto.MessageDTO;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.repository.ListProductsRepository;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.ListProductViewModel$addFavorite$1", f = "ListProductViewModel.kt", i = {}, l = {159}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class ListProductViewModel$addFavorite$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FavoriteDTO $favoriteDTO;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    int label;
    final /* synthetic */ ListProductViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ListProductViewModel$addFavorite$1(ListProductViewModel listProductViewModel, FavoriteDTO favoriteDTO, NavigationViewModel navigationViewModel, Continuation<? super ListProductViewModel$addFavorite$1> continuation) {
        super(2, continuation);
        this.this$0 = listProductViewModel;
        this.$favoriteDTO = favoriteDTO;
        this.$navigationViewModel = navigationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ListProductViewModel$addFavorite$1(this.this$0, this.$favoriteDTO, this.$navigationViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ListProductViewModel$addFavorite$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ListProductsRepository listProductsRepository;
        Object addFavorite;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        List modifyAddFav;
        MutableStateFlow mutableStateFlow4;
        List modifyAddFav2;
        MutableStateFlow mutableStateFlow5;
        List modifyAddFav3;
        MutableStateFlow mutableStateFlow6;
        List modifyAddFav4;
        MutableStateFlow mutableStateFlow7;
        List modifyAddFav5;
        MutableStateFlow mutableStateFlow8;
        List modifyAddFav6;
        MutableStateFlow mutableStateFlow9;
        MutableStateFlow mutableStateFlow10;
        LisProductState copy;
        List modifyAddFav7;
        List modifyAddFav8;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                listProductsRepository = this.this$0.access;
                this.label = 1;
                addFavorite = listProductsRepository.addFavorite(this.$favoriteDTO, this);
                if (addFavorite == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                addFavorite = obj;
            }
            this.$navigationViewModel.showMessage(((MessageDTO) addFavorite).getMensaje(), SnackbarType.SUCCESS);
            mutableStateFlow = this.this$0._state;
            mutableStateFlow2 = this.this$0._state;
            LisProductState lisProductState = (LisProductState) mutableStateFlow2.getValue();
            ListProductViewModel listProductViewModel = this.this$0;
            mutableStateFlow3 = listProductViewModel._state;
            modifyAddFav = listProductViewModel.modifyAddFav(((LisProductState) mutableStateFlow3.getValue()).getProducts(), this.$favoriteDTO);
            ListProductViewModel listProductViewModel2 = this.this$0;
            mutableStateFlow4 = listProductViewModel2._state;
            modifyAddFav2 = listProductViewModel2.modifyAddFav(((LisProductState) mutableStateFlow4.getValue()).getProductsSearch(), this.$favoriteDTO);
            ListProductViewModel listProductViewModel3 = this.this$0;
            mutableStateFlow5 = listProductViewModel3._state;
            modifyAddFav3 = listProductViewModel3.modifyAddFav(((LisProductState) mutableStateFlow5.getValue()).getProductsTop(), this.$favoriteDTO);
            ListProductViewModel listProductViewModel4 = this.this$0;
            mutableStateFlow6 = listProductViewModel4._state;
            modifyAddFav4 = listProductViewModel4.modifyAddFav(((LisProductState) mutableStateFlow6.getValue()).getProductsPreferences(), this.$favoriteDTO);
            ListProductViewModel listProductViewModel5 = this.this$0;
            mutableStateFlow7 = listProductViewModel5._state;
            modifyAddFav5 = listProductViewModel5.modifyAddFav(((LisProductState) mutableStateFlow7.getValue()).getProductsNews(), this.$favoriteDTO);
            ListProductViewModel listProductViewModel6 = this.this$0;
            mutableStateFlow8 = listProductViewModel6._state;
            modifyAddFav6 = listProductViewModel6.modifyAddFav(((LisProductState) mutableStateFlow8.getValue()).getProductsOffer(), this.$favoriteDTO);
            mutableStateFlow9 = this.this$0._state;
            Map<String, List<ProductDTO>> productsN = ((LisProductState) mutableStateFlow9.getValue()).getProductsN();
            ListProductViewModel listProductViewModel7 = this.this$0;
            FavoriteDTO favoriteDTO = this.$favoriteDTO;
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(productsN.size()));
            for (Object obj2 : productsN.entrySet()) {
                Object key = ((Map.Entry) obj2).getKey();
                modifyAddFav8 = listProductViewModel7.modifyAddFav((List) ((Map.Entry) obj2).getValue(), favoriteDTO);
                if (modifyAddFav8 == null) {
                    modifyAddFav8 = CollectionsKt.emptyList();
                }
                linkedHashMap.put(key, modifyAddFav8);
            }
            mutableStateFlow10 = this.this$0._state;
            Map<String, List<ProductDTO>> productOptions = ((LisProductState) mutableStateFlow10.getValue()).getProductOptions();
            ListProductViewModel listProductViewModel8 = this.this$0;
            FavoriteDTO favoriteDTO2 = this.$favoriteDTO;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(productOptions.size()));
            for (Object obj3 : productOptions.entrySet()) {
                Object key2 = ((Map.Entry) obj3).getKey();
                modifyAddFav7 = listProductViewModel8.modifyAddFav((List) ((Map.Entry) obj3).getValue(), favoriteDTO2);
                if (modifyAddFav7 == null) {
                    modifyAddFav7 = CollectionsKt.emptyList();
                }
                linkedHashMap2.put(key2, modifyAddFav7);
            }
            copy = lisProductState.copy((r35 & 1) != 0 ? lisProductState.products : modifyAddFav, (r35 & 2) != 0 ? lisProductState.productsN : linkedHashMap, (r35 & 4) != 0 ? lisProductState.productOptions : linkedHashMap2, (r35 & 8) != 0 ? lisProductState.productsSearch : modifyAddFav2, (r35 & 16) != 0 ? lisProductState.productsTop : modifyAddFav3, (r35 & 32) != 0 ? lisProductState.productsNews : modifyAddFav5, (r35 & 64) != 0 ? lisProductState.productsOffer : modifyAddFav6, (r35 & 128) != 0 ? lisProductState.productsPreferences : modifyAddFav4, (r35 & 256) != 0 ? lisProductState.countSearch : 0, (r35 & 512) != 0 ? lisProductState.noMoreResults : false, (r35 & 1024) != 0 ? lisProductState.lastSearchQuery : null, (r35 & 2048) != 0 ? lisProductState.historySearch : null, (r35 & 4096) != 0 ? lisProductState.logout : false, (r35 & 8192) != 0 ? lisProductState.progressBar : false, (r35 & 16384) != 0 ? lisProductState.emptyMessage : null, (r35 & 32768) != 0 ? lisProductState.versionApp : null, (r35 & 65536) != 0 ? lisProductState.addBagBoolean : false);
            mutableStateFlow.setValue(copy);
        } catch (Exception e) {
            this.$navigationViewModel.showMessage(String.valueOf(e.getMessage()), SnackbarType.ERROR);
        }
        return Unit.INSTANCE;
    }
}
