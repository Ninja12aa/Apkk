package com.grupopakar.zapateriaspakarapp.viewmodel;

import androidx.camera.video.AudioStats;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.google.android.gms.fido.u2f.api.common.ClientData;
import com.grupopakar.zapateriaspakarapp.dto.FavoriteDTO;
import com.grupopakar.zapateriaspakarapp.dto.PreferencesDTO;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.enums.ActionOriginPreferences;
import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.models.PurchaseModel;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.repository.ListProductsRepository;
import com.grupopakar.zapateriaspakarapp.services.ListProductsService;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ListProductViewModel.kt */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J&\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0012J0\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00102\b\b\u0002\u0010\u001a\u001a\u00020\u001bJ\u0016\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0012J\u000e\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u001e\u0010 \u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0010J\u0016\u0010#\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010$\u001a\u00020%J\u001e\u0010&\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010(\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u0010J\u0016\u0010*\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u00102\u0006\u0010,\u001a\u00020\u0012J\u001e\u0010-\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u00101J\u0016\u00102\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020/H\u0086@¢\u0006\u0002\u00103J\u001e\u00104\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u00101J(\u00105\u001a\n\u0012\u0004\u0012\u000207\u0018\u0001062\u000e\u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u0001062\u0006\u0010$\u001a\u00020%H\u0002J(\u00109\u001a\n\u0012\u0004\u0012\u000207\u0018\u0001062\u000e\u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u0001062\u0006\u0010'\u001a\u00020\u0010H\u0002J\u000e\u0010:\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010;J\u0006\u0010<\u001a\u00020\u000eJ\u000e\u0010=\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015J\u001e\u0010>\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u00102\u0006\u0010@\u001a\u00020AJ6\u0010B\u001a\u00020\u000e2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\u00102\u0006\u0010F\u001a\u00020\u00102\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010K\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010.\u001a\u00020/R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006L"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/viewmodel/ListProductViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "access", "Lcom/grupopakar/zapateriaspakarapp/repository/ListProductsRepository;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/LisProductState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "getProducts", "", "idUser", "", "idCollection", "", "getNProducts", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "n", "getProductsSearch", "tag", "tagFormat", "reset", "", "getProductsPreferences", "getProductsTop", "getProductsNews", "getProductsOffer", "getProductOptions", "type", "color", "addFavorite", "favoriteDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/FavoriteDTO;", "deleteFavorite", "key", "deleteTokenNotification", "token", "getValidaVersion", "valor", "origenApp", "saveHistorySearch", "dataStoreManager", "Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;", "word", "(Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHistorySearch", "(Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteHistorySearch", "modifyAddFav", "", "Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO;", "products", "modifyDelFav", "showProgressBar", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cleanProductsN", "logout", "copyCodeProduct", "code", "clipboardManager", "Landroidx/compose/ui/platform/ClipboardManager;", "registerPreference", "productViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/ProductViewModel;", "nameComercial", "department", ClientData.KEY_ORIGIN, "Lcom/grupopakar/zapateriaspakarapp/enums/ActionOriginPreferences;", "price", "", "getConfigInit", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ListProductViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<LisProductState> _state;
    private final ListProductsRepository access = new ListProductsRepository(new ListProductsService());
    private final StateFlow<LisProductState> state;

    public ListProductViewModel() {
        MutableStateFlow<LisProductState> MutableStateFlow = StateFlowKt.MutableStateFlow(new LisProductState(null, null, null, null, null, null, null, null, 0, false, null, null, false, false, null, null, false, 131071, null));
        this._state = MutableStateFlow;
        this.state = MutableStateFlow;
    }

    public final StateFlow<LisProductState> getState() {
        return this.state;
    }

    public final void getProducts(String idUser, int idCollection) {
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ListProductViewModel$getProducts$1(this, idUser, idCollection, null), 3, null);
    }

    public final void getNProducts(NavigationViewModel navigationViewModel, String idUser, int idCollection, int n) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ListProductViewModel$getNProducts$1(this, idUser, idCollection, n, navigationViewModel, null), 3, null);
    }

    public static /* synthetic */ void getProductsSearch$default(ListProductViewModel listProductViewModel, NavigationViewModel navigationViewModel, String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        listProductViewModel.getProductsSearch(navigationViewModel, str, str2, str3, z);
    }

    public final void getProductsSearch(NavigationViewModel navigationViewModel, String idUser, String tag, String tagFormat, boolean reset) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(tagFormat, "tagFormat");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ListProductViewModel$getProductsSearch$1(reset, this, tag, idUser, tagFormat, navigationViewModel, null), 3, null);
    }

    public final void getProductsPreferences(String idUser, int n) {
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ListProductViewModel$getProductsPreferences$1(this, idUser, n, null), 3, null);
    }

    public final void getProductsTop(String idUser) {
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ListProductViewModel$getProductsTop$1(this, idUser, null), 3, null);
    }

    public final void getProductsNews(NavigationViewModel navigationViewModel, String idUser) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ListProductViewModel$getProductsNews$1(this, idUser, navigationViewModel, null), 3, null);
    }

    public final void getProductsOffer(String idUser) {
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ListProductViewModel$getProductsOffer$1(this, idUser, null), 3, null);
    }

    public final void getProductOptions(String idUser, String type, String color) {
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(color, "color");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ListProductViewModel$getProductOptions$1(this, idUser, type, color, null), 3, null);
    }

    public final void addFavorite(NavigationViewModel navigationViewModel, FavoriteDTO favoriteDTO) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(favoriteDTO, "favoriteDTO");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ListProductViewModel$addFavorite$1(this, favoriteDTO, navigationViewModel, null), 3, null);
    }

    public final void deleteFavorite(NavigationViewModel navigationViewModel, String key, String idUser) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ListProductViewModel$deleteFavorite$1(this, key, idUser, navigationViewModel, null), 3, null);
    }

    public final void deleteTokenNotification(String idUser, String token) {
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        Intrinsics.checkNotNullParameter(token, "token");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ListProductViewModel$deleteTokenNotification$1(this, idUser, token, null), 3, null);
    }

    public final void getValidaVersion(String valor, int origenApp) {
        Intrinsics.checkNotNullParameter(valor, "valor");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ListProductViewModel$getValidaVersion$1(this, valor, origenApp, null), 3, null);
    }

    public final Object saveHistorySearch(DataStoreManager dataStoreManager, String str, Continuation<? super Unit> continuation) {
        Object saveSearchHistory = dataStoreManager.saveSearchHistory(str, continuation);
        return saveSearchHistory == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? saveSearchHistory : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getHistorySearch(DataStoreManager dataStoreManager, Continuation<? super Unit> continuation) {
        ListProductViewModel$getHistorySearch$1 listProductViewModel$getHistorySearch$1;
        int i;
        LisProductState copy;
        if (continuation instanceof ListProductViewModel$getHistorySearch$1) {
            listProductViewModel$getHistorySearch$1 = (ListProductViewModel$getHistorySearch$1) continuation;
            if ((listProductViewModel$getHistorySearch$1.label & Integer.MIN_VALUE) != 0) {
                listProductViewModel$getHistorySearch$1.label -= Integer.MIN_VALUE;
                Object obj = listProductViewModel$getHistorySearch$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = listProductViewModel$getHistorySearch$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    listProductViewModel$getHistorySearch$1.L$0 = SpillingKt.nullOutSpilledVariable(dataStoreManager);
                    listProductViewModel$getHistorySearch$1.label = 1;
                    obj = dataStoreManager.getSearchHistory(listProductViewModel$getHistorySearch$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                List reversed = CollectionsKt.reversed((Iterable) obj);
                MutableStateFlow<LisProductState> mutableStateFlow = this._state;
                copy = r2.copy((r35 & 1) != 0 ? r2.products : null, (r35 & 2) != 0 ? r2.productsN : null, (r35 & 4) != 0 ? r2.productOptions : null, (r35 & 8) != 0 ? r2.productsSearch : null, (r35 & 16) != 0 ? r2.productsTop : null, (r35 & 32) != 0 ? r2.productsNews : null, (r35 & 64) != 0 ? r2.productsOffer : null, (r35 & 128) != 0 ? r2.productsPreferences : null, (r35 & 256) != 0 ? r2.countSearch : 0, (r35 & 512) != 0 ? r2.noMoreResults : false, (r35 & 1024) != 0 ? r2.lastSearchQuery : null, (r35 & 2048) != 0 ? r2.historySearch : reversed, (r35 & 4096) != 0 ? r2.logout : false, (r35 & 8192) != 0 ? r2.progressBar : false, (r35 & 16384) != 0 ? r2.emptyMessage : null, (r35 & 32768) != 0 ? r2.versionApp : null, (r35 & 65536) != 0 ? mutableStateFlow.getValue().addBagBoolean : false);
                mutableStateFlow.setValue(copy);
                return Unit.INSTANCE;
            }
        }
        listProductViewModel$getHistorySearch$1 = new ListProductViewModel$getHistorySearch$1(this, continuation);
        Object obj2 = listProductViewModel$getHistorySearch$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = listProductViewModel$getHistorySearch$1.label;
        if (i != 0) {
        }
        List reversed2 = CollectionsKt.reversed((Iterable) obj2);
        MutableStateFlow<LisProductState> mutableStateFlow2 = this._state;
        copy = r2.copy((r35 & 1) != 0 ? r2.products : null, (r35 & 2) != 0 ? r2.productsN : null, (r35 & 4) != 0 ? r2.productOptions : null, (r35 & 8) != 0 ? r2.productsSearch : null, (r35 & 16) != 0 ? r2.productsTop : null, (r35 & 32) != 0 ? r2.productsNews : null, (r35 & 64) != 0 ? r2.productsOffer : null, (r35 & 128) != 0 ? r2.productsPreferences : null, (r35 & 256) != 0 ? r2.countSearch : 0, (r35 & 512) != 0 ? r2.noMoreResults : false, (r35 & 1024) != 0 ? r2.lastSearchQuery : null, (r35 & 2048) != 0 ? r2.historySearch : reversed2, (r35 & 4096) != 0 ? r2.logout : false, (r35 & 8192) != 0 ? r2.progressBar : false, (r35 & 16384) != 0 ? r2.emptyMessage : null, (r35 & 32768) != 0 ? r2.versionApp : null, (r35 & 65536) != 0 ? mutableStateFlow2.getValue().addBagBoolean : false);
        mutableStateFlow2.setValue(copy);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object deleteHistorySearch(DataStoreManager dataStoreManager, String str, Continuation<? super Unit> continuation) {
        ListProductViewModel$deleteHistorySearch$1 listProductViewModel$deleteHistorySearch$1;
        int i;
        LisProductState copy;
        String str2 = str;
        if (continuation instanceof ListProductViewModel$deleteHistorySearch$1) {
            listProductViewModel$deleteHistorySearch$1 = (ListProductViewModel$deleteHistorySearch$1) continuation;
            if ((listProductViewModel$deleteHistorySearch$1.label & Integer.MIN_VALUE) != 0) {
                listProductViewModel$deleteHistorySearch$1.label -= Integer.MIN_VALUE;
                Object obj = listProductViewModel$deleteHistorySearch$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = listProductViewModel$deleteHistorySearch$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    listProductViewModel$deleteHistorySearch$1.L$0 = SpillingKt.nullOutSpilledVariable(dataStoreManager);
                    listProductViewModel$deleteHistorySearch$1.L$1 = str2;
                    listProductViewModel$deleteHistorySearch$1.label = 1;
                    if (dataStoreManager.deleteSearchHistory(str2, listProductViewModel$deleteHistorySearch$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str2 = (String) listProductViewModel$deleteHistorySearch$1.L$1;
                    ResultKt.throwOnFailure(obj);
                }
                MutableStateFlow<LisProductState> mutableStateFlow = this._state;
                LisProductState value = mutableStateFlow.getValue();
                List<String> historySearch = this._state.getValue().getHistorySearch();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : historySearch) {
                    if (!Intrinsics.areEqual((String) obj2, str2)) {
                        arrayList.add(obj2);
                    }
                }
                copy = value.copy((r35 & 1) != 0 ? value.products : null, (r35 & 2) != 0 ? value.productsN : null, (r35 & 4) != 0 ? value.productOptions : null, (r35 & 8) != 0 ? value.productsSearch : null, (r35 & 16) != 0 ? value.productsTop : null, (r35 & 32) != 0 ? value.productsNews : null, (r35 & 64) != 0 ? value.productsOffer : null, (r35 & 128) != 0 ? value.productsPreferences : null, (r35 & 256) != 0 ? value.countSearch : 0, (r35 & 512) != 0 ? value.noMoreResults : false, (r35 & 1024) != 0 ? value.lastSearchQuery : null, (r35 & 2048) != 0 ? value.historySearch : arrayList, (r35 & 4096) != 0 ? value.logout : false, (r35 & 8192) != 0 ? value.progressBar : false, (r35 & 16384) != 0 ? value.emptyMessage : null, (r35 & 32768) != 0 ? value.versionApp : null, (r35 & 65536) != 0 ? value.addBagBoolean : false);
                mutableStateFlow.setValue(copy);
                return Unit.INSTANCE;
            }
        }
        listProductViewModel$deleteHistorySearch$1 = new ListProductViewModel$deleteHistorySearch$1(this, continuation);
        Object obj3 = listProductViewModel$deleteHistorySearch$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = listProductViewModel$deleteHistorySearch$1.label;
        if (i != 0) {
        }
        MutableStateFlow<LisProductState> mutableStateFlow2 = this._state;
        LisProductState value2 = mutableStateFlow2.getValue();
        List<String> historySearch2 = this._state.getValue().getHistorySearch();
        ArrayList arrayList2 = new ArrayList();
        while (r3.hasNext()) {
        }
        copy = value2.copy((r35 & 1) != 0 ? value2.products : null, (r35 & 2) != 0 ? value2.productsN : null, (r35 & 4) != 0 ? value2.productOptions : null, (r35 & 8) != 0 ? value2.productsSearch : null, (r35 & 16) != 0 ? value2.productsTop : null, (r35 & 32) != 0 ? value2.productsNews : null, (r35 & 64) != 0 ? value2.productsOffer : null, (r35 & 128) != 0 ? value2.productsPreferences : null, (r35 & 256) != 0 ? value2.countSearch : 0, (r35 & 512) != 0 ? value2.noMoreResults : false, (r35 & 1024) != 0 ? value2.lastSearchQuery : null, (r35 & 2048) != 0 ? value2.historySearch : arrayList2, (r35 & 4096) != 0 ? value2.logout : false, (r35 & 8192) != 0 ? value2.progressBar : false, (r35 & 16384) != 0 ? value2.emptyMessage : null, (r35 & 32768) != 0 ? value2.versionApp : null, (r35 & 65536) != 0 ? value2.addBagBoolean : false);
        mutableStateFlow2.setValue(copy);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ProductDTO> modifyAddFav(List<ProductDTO> products, FavoriteDTO favoriteDTO) {
        if (products == null) {
            return null;
        }
        List<ProductDTO> list = products;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (ProductDTO productDTO : list) {
            if (Intrinsics.areEqual(productDTO.getCodigo(), favoriteDTO.getCodigoVisible())) {
                productDTO = productDTO.copy((r51 & 1) != 0 ? productDTO.codigoVisible : null, (r51 & 2) != 0 ? productDTO.codigo : null, (r51 & 4) != 0 ? productDTO.llave : null, (r51 & 8) != 0 ? productDTO.talla : null, (r51 & 16) != 0 ? productDTO.marca : null, (r51 & 32) != 0 ? productDTO.nombreMarca : null, (r51 & 64) != 0 ? productDTO.modelo : null, (r51 & 128) != 0 ? productDTO.nombreColor : null, (r51 & 256) != 0 ? productDTO.color : null, (r51 & 512) != 0 ? productDTO.hexColor : null, (r51 & 1024) != 0 ? productDTO.corridaVisible : null, (r51 & 2048) != 0 ? productDTO.corrida : null, (r51 & 4096) != 0 ? productDTO.material : null, (r51 & 8192) != 0 ? productDTO.precio : AudioStats.AUDIO_AMPLITUDE_NONE, (r51 & 16384) != 0 ? productDTO.nombreComercial : null, (32768 & r51) != 0 ? productDTO.url : null, (r51 & 65536) != 0 ? productDTO.tipo : null, (r51 & 131072) != 0 ? productDTO.tacon : null, (r51 & 262144) != 0 ? productDTO.dimensiones : null, (r51 & 524288) != 0 ? productDTO.promocionTexto : null, (r51 & 1048576) != 0 ? productDTO.descuento : AudioStats.AUDIO_AMPLITUDE_NONE, (r51 & 2097152) != 0 ? productDTO.oferta : false, (4194304 & r51) != 0 ? productDTO.precioOferta : AudioStats.AUDIO_AMPLITUDE_NONE, (r51 & 8388608) != 0 ? productDTO.descuentoDoble : null, (16777216 & r51) != 0 ? productDTO.descuentoTexto : null, (r51 & 33554432) != 0 ? productDTO.tallasDisponibles : null, (r51 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? productDTO.filtros : null, (r51 & 134217728) != 0 ? productDTO.esFavorito : true, (r51 & 268435456) != 0 ? productDTO.inventario : 0, (r51 & 536870912) != 0 ? productDTO.codigoVariante : null);
            }
            arrayList.add(productDTO);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ProductDTO> modifyDelFav(List<ProductDTO> products, String key) {
        if (products == null) {
            return null;
        }
        List<ProductDTO> list = products;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (ProductDTO productDTO : list) {
            if (Intrinsics.areEqual(productDTO.getLlave(), key)) {
                productDTO = productDTO.copy((r51 & 1) != 0 ? productDTO.codigoVisible : null, (r51 & 2) != 0 ? productDTO.codigo : null, (r51 & 4) != 0 ? productDTO.llave : null, (r51 & 8) != 0 ? productDTO.talla : null, (r51 & 16) != 0 ? productDTO.marca : null, (r51 & 32) != 0 ? productDTO.nombreMarca : null, (r51 & 64) != 0 ? productDTO.modelo : null, (r51 & 128) != 0 ? productDTO.nombreColor : null, (r51 & 256) != 0 ? productDTO.color : null, (r51 & 512) != 0 ? productDTO.hexColor : null, (r51 & 1024) != 0 ? productDTO.corridaVisible : null, (r51 & 2048) != 0 ? productDTO.corrida : null, (r51 & 4096) != 0 ? productDTO.material : null, (r51 & 8192) != 0 ? productDTO.precio : AudioStats.AUDIO_AMPLITUDE_NONE, (r51 & 16384) != 0 ? productDTO.nombreComercial : null, (32768 & r51) != 0 ? productDTO.url : null, (r51 & 65536) != 0 ? productDTO.tipo : null, (r51 & 131072) != 0 ? productDTO.tacon : null, (r51 & 262144) != 0 ? productDTO.dimensiones : null, (r51 & 524288) != 0 ? productDTO.promocionTexto : null, (r51 & 1048576) != 0 ? productDTO.descuento : AudioStats.AUDIO_AMPLITUDE_NONE, (r51 & 2097152) != 0 ? productDTO.oferta : false, (4194304 & r51) != 0 ? productDTO.precioOferta : AudioStats.AUDIO_AMPLITUDE_NONE, (r51 & 8388608) != 0 ? productDTO.descuentoDoble : null, (16777216 & r51) != 0 ? productDTO.descuentoTexto : null, (r51 & 33554432) != 0 ? productDTO.tallasDisponibles : null, (r51 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? productDTO.filtros : null, (r51 & 134217728) != 0 ? productDTO.esFavorito : false, (r51 & 268435456) != 0 ? productDTO.inventario : 0, (r51 & 536870912) != 0 ? productDTO.codigoVariante : null);
            }
            arrayList.add(productDTO);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object showProgressBar(Continuation<? super Unit> continuation) {
        LisProductState copy;
        LisProductState copy2;
        MutableStateFlow<LisProductState> mutableStateFlow = this._state;
        copy = r3.copy((r35 & 1) != 0 ? r3.products : null, (r35 & 2) != 0 ? r3.productsN : null, (r35 & 4) != 0 ? r3.productOptions : null, (r35 & 8) != 0 ? r3.productsSearch : null, (r35 & 16) != 0 ? r3.productsTop : null, (r35 & 32) != 0 ? r3.productsNews : null, (r35 & 64) != 0 ? r3.productsOffer : null, (r35 & 128) != 0 ? r3.productsPreferences : null, (r35 & 256) != 0 ? r3.countSearch : 0, (r35 & 512) != 0 ? r3.noMoreResults : false, (r35 & 1024) != 0 ? r3.lastSearchQuery : null, (r35 & 2048) != 0 ? r3.historySearch : null, (r35 & 4096) != 0 ? r3.logout : false, (r35 & 8192) != 0 ? r3.progressBar : false, (r35 & 16384) != 0 ? r3.emptyMessage : null, (r35 & 32768) != 0 ? r3.versionApp : null, (r35 & 65536) != 0 ? mutableStateFlow.getValue().addBagBoolean : false);
        mutableStateFlow.setValue(copy);
        MutableStateFlow<LisProductState> mutableStateFlow2 = this._state;
        copy2 = r3.copy((r35 & 1) != 0 ? r3.products : null, (r35 & 2) != 0 ? r3.productsN : null, (r35 & 4) != 0 ? r3.productOptions : null, (r35 & 8) != 0 ? r3.productsSearch : null, (r35 & 16) != 0 ? r3.productsTop : null, (r35 & 32) != 0 ? r3.productsNews : null, (r35 & 64) != 0 ? r3.productsOffer : null, (r35 & 128) != 0 ? r3.productsPreferences : null, (r35 & 256) != 0 ? r3.countSearch : 0, (r35 & 512) != 0 ? r3.noMoreResults : false, (r35 & 1024) != 0 ? r3.lastSearchQuery : null, (r35 & 2048) != 0 ? r3.historySearch : null, (r35 & 4096) != 0 ? r3.logout : false, (r35 & 8192) != 0 ? r3.progressBar : true, (r35 & 16384) != 0 ? r3.emptyMessage : null, (r35 & 32768) != 0 ? r3.versionApp : null, (r35 & 65536) != 0 ? mutableStateFlow2.getValue().addBagBoolean : false);
        mutableStateFlow2.setValue(copy2);
        Object delay = DelayKt.delay(500L, continuation);
        return delay == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? delay : Unit.INSTANCE;
    }

    public final void cleanProductsN() {
        LisProductState copy;
        MutableStateFlow<LisProductState> mutableStateFlow = this._state;
        copy = r3.copy((r35 & 1) != 0 ? r3.products : null, (r35 & 2) != 0 ? r3.productsN : MapsKt.emptyMap(), (r35 & 4) != 0 ? r3.productOptions : null, (r35 & 8) != 0 ? r3.productsSearch : null, (r35 & 16) != 0 ? r3.productsTop : null, (r35 & 32) != 0 ? r3.productsNews : null, (r35 & 64) != 0 ? r3.productsOffer : null, (r35 & 128) != 0 ? r3.productsPreferences : null, (r35 & 256) != 0 ? r3.countSearch : 0, (r35 & 512) != 0 ? r3.noMoreResults : false, (r35 & 1024) != 0 ? r3.lastSearchQuery : null, (r35 & 2048) != 0 ? r3.historySearch : null, (r35 & 4096) != 0 ? r3.logout : false, (r35 & 8192) != 0 ? r3.progressBar : false, (r35 & 16384) != 0 ? r3.emptyMessage : null, (r35 & 32768) != 0 ? r3.versionApp : null, (r35 & 65536) != 0 ? mutableStateFlow.getValue().addBagBoolean : false);
        mutableStateFlow.setValue(copy);
    }

    public final void logout(NavigationViewModel navigationViewModel) {
        LisProductState copy;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        if (PurchaseModel.INSTANCE.getTotalBag() > AudioStats.AUDIO_AMPLITUDE_NONE && PurchaseModel.INSTANCE.getQtyBag() > 0) {
            navigationViewModel.showMessage(Strings.lb_final_bolsa, SnackbarType.WARNING);
            return;
        }
        MutableStateFlow<LisProductState> mutableStateFlow = this._state;
        copy = r3.copy((r35 & 1) != 0 ? r3.products : null, (r35 & 2) != 0 ? r3.productsN : null, (r35 & 4) != 0 ? r3.productOptions : null, (r35 & 8) != 0 ? r3.productsSearch : null, (r35 & 16) != 0 ? r3.productsTop : null, (r35 & 32) != 0 ? r3.productsNews : null, (r35 & 64) != 0 ? r3.productsOffer : null, (r35 & 128) != 0 ? r3.productsPreferences : null, (r35 & 256) != 0 ? r3.countSearch : 0, (r35 & 512) != 0 ? r3.noMoreResults : false, (r35 & 1024) != 0 ? r3.lastSearchQuery : null, (r35 & 2048) != 0 ? r3.historySearch : null, (r35 & 4096) != 0 ? r3.logout : true, (r35 & 8192) != 0 ? r3.progressBar : false, (r35 & 16384) != 0 ? r3.emptyMessage : null, (r35 & 32768) != 0 ? r3.versionApp : null, (r35 & 65536) != 0 ? mutableStateFlow.getValue().addBagBoolean : false);
        mutableStateFlow.setValue(copy);
    }

    public final void copyCodeProduct(NavigationViewModel navigationViewModel, String code, ClipboardManager clipboardManager) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(clipboardManager, "clipboardManager");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ListProductViewModel$copyCodeProduct$1(navigationViewModel, clipboardManager, code, null), 3, null);
    }

    public final void registerPreference(ProductViewModel productViewModel, String nameComercial, String department, ActionOriginPreferences origin, double price, String idUser) {
        Intrinsics.checkNotNullParameter(productViewModel, "productViewModel");
        Intrinsics.checkNotNullParameter(nameComercial, "nameComercial");
        Intrinsics.checkNotNullParameter(department, "department");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        if (UserModel.INSTANCE.getIdUser().length() > 0) {
            productViewModel.savePreferences(new PreferencesDTO(nameComercial, department, origin, price, idUser));
        }
    }

    public final void getConfigInit(String idUser, DataStoreManager dataStoreManager) {
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        Intrinsics.checkNotNullParameter(dataStoreManager, "dataStoreManager");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ListProductViewModel$getConfigInit$1(this, idUser, dataStoreManager, null), 3, null);
    }
}
