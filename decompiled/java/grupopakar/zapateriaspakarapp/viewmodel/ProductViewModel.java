package com.grupopakar.zapateriaspakarapp.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.grupopakar.zapateriaspakarapp.dto.FavoriteDTO;
import com.grupopakar.zapateriaspakarapp.dto.PreferencesDTO;
import com.grupopakar.zapateriaspakarapp.repository.ProductRepository;
import com.grupopakar.zapateriaspakarapp.services.ProductService;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ProductViewModel.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u001e\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015J\u0016\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015J\u001e\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015J\u0016\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0015J\u000e\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010\u001fJ\u000e\u0010 \u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010\u001fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006!"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/viewmodel/ProductViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "access", "Lcom/grupopakar/zapateriaspakarapp/repository/ProductRepository;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/ProductState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "addFavorites", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "favoriteDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/FavoriteDTO;", "deleteFavorites", "key", "", "idUser", "getProductSizes", "getProductGeneral", "code", "getProductShots", "savePreferences", "preferencesDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/PreferencesDTO;", "clearSuccess", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showProgressBar", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ProductViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<ProductState> _state;
    private final ProductRepository access = new ProductRepository(new ProductService());
    private final StateFlow<ProductState> state;

    public ProductViewModel() {
        MutableStateFlow<ProductState> MutableStateFlow = StateFlowKt.MutableStateFlow(new ProductState(null, null, null, null, false, 31, null));
        this._state = MutableStateFlow;
        this.state = MutableStateFlow;
    }

    public final StateFlow<ProductState> getState() {
        return this.state;
    }

    public final void addFavorites(NavigationViewModel navigationViewModel, FavoriteDTO favoriteDTO) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(favoriteDTO, "favoriteDTO");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ProductViewModel$addFavorites$1(this, favoriteDTO, navigationViewModel, null), 3, null);
    }

    public final void deleteFavorites(NavigationViewModel navigationViewModel, String key, String idUser) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ProductViewModel$deleteFavorites$1(this, key, idUser, navigationViewModel, null), 3, null);
    }

    public final void getProductSizes(NavigationViewModel navigationViewModel, String key) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(key, "key");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ProductViewModel$getProductSizes$1(this, key, navigationViewModel, null), 3, null);
    }

    public final void getProductGeneral(NavigationViewModel navigationViewModel, String code, String idUser) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ProductViewModel$getProductGeneral$1(this, code, idUser, navigationViewModel, null), 3, null);
    }

    public final void getProductShots(String key, String code) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(code, "code");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ProductViewModel$getProductShots$1(this, key, code, null), 3, null);
    }

    public final void savePreferences(PreferencesDTO preferencesDTO) {
        Intrinsics.checkNotNullParameter(preferencesDTO, "preferencesDTO");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ProductViewModel$savePreferences$1(this, preferencesDTO, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object clearSuccess(Continuation<? super Unit> continuation) {
        ProductViewModel$clearSuccess$1 productViewModel$clearSuccess$1;
        int i;
        if (continuation instanceof ProductViewModel$clearSuccess$1) {
            productViewModel$clearSuccess$1 = (ProductViewModel$clearSuccess$1) continuation;
            if ((productViewModel$clearSuccess$1.label & Integer.MIN_VALUE) != 0) {
                productViewModel$clearSuccess$1.label -= Integer.MIN_VALUE;
                Object obj = productViewModel$clearSuccess$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = productViewModel$clearSuccess$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    productViewModel$clearSuccess$1.label = 1;
                    if (DelayKt.delay(1000L, productViewModel$clearSuccess$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                MutableStateFlow<ProductState> mutableStateFlow = this._state;
                mutableStateFlow.setValue(ProductState.copy$default(mutableStateFlow.getValue(), null, null, null, null, false, 23, null));
                return Unit.INSTANCE;
            }
        }
        productViewModel$clearSuccess$1 = new ProductViewModel$clearSuccess$1(this, continuation);
        Object obj2 = productViewModel$clearSuccess$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = productViewModel$clearSuccess$1.label;
        if (i != 0) {
        }
        MutableStateFlow<ProductState> mutableStateFlow2 = this._state;
        mutableStateFlow2.setValue(ProductState.copy$default(mutableStateFlow2.getValue(), null, null, null, null, false, 23, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object showProgressBar(Continuation<? super Unit> continuation) {
        MutableStateFlow<ProductState> mutableStateFlow = this._state;
        mutableStateFlow.setValue(ProductState.copy$default(mutableStateFlow.getValue(), null, null, null, null, true, 15, null));
        Object delay = DelayKt.delay(500L, continuation);
        return delay == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? delay : Unit.INSTANCE;
    }
}
