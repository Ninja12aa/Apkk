package com.grupopakar.zapateriaspakarapp.viewmodel;

import androidx.camera.video.AudioStats;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.grupopakar.zapateriaspakarapp.dto.BagDTO;
import com.grupopakar.zapateriaspakarapp.dto.EventDTO;
import com.grupopakar.zapateriaspakarapp.dto.PaymentMethodDTO;
import com.grupopakar.zapateriaspakarapp.dto.PaymentSantanderDTO;
import com.grupopakar.zapateriaspakarapp.dto.SaleDTO;
import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.enums.TypeMethodPayment;
import com.grupopakar.zapateriaspakarapp.repository.BagRepository;
import com.grupopakar.zapateriaspakarapp.services.BagService;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: BagViewModel.kt */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J&\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0019J2\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000e0\u001eJ^\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u001426\u0010 \u001a2\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u000e0!J\u0016\u0010&\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u0014J0\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u00142\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\u0014H\u0002J\u000e\u0010-\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014J\u001e\u0010.\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0014J&\u00100\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u00142\u0006\u00101\u001a\u00020*2\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u00102\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u00103\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014J\u001e\u00104\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u0019J\u0016\u00106\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u00107\u001a\u000208J\u0016\u00109\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010:\u001a\u00020;J\u0016\u0010<\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010=\u001a\u00020>J\u001e\u0010?\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u00142\u0006\u0010@\u001a\u00020*J\u0016\u0010A\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u0014J&\u0010B\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u00142\u0006\u0010C\u001a\u00020\u00192\u0006\u0010@\u001a\u00020*J&\u0010D\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u00142\u0006\u0010C\u001a\u00020\u00192\u0006\u0010@\u001a\u00020*J\u001e\u0010E\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00142\u0006\u0010F\u001a\u00020\u00192\u0006\u0010G\u001a\u00020\u0019J\u0016\u0010H\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010I\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u0014J\u000e\u0010J\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u0014J\u0016\u0010K\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u0014J=\u0010L\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u00142\n\b\u0002\u0010@\u001a\u0004\u0018\u00010*2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000e0M2\u0006\u0010\u001b\u001a\u00020\u001c¢\u0006\u0002\u0010NJ\u000e\u0010O\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010PJ\u0006\u0010Q\u001a\u00020\u000eJ\u0006\u0010R\u001a\u00020\u000eJ\u0006\u0010S\u001a\u00020\u000eJ\u0006\u0010T\u001a\u00020\u000eJ\u001a\u0010U\u001a\u00020\u000e2\n\b\u0002\u0010V\u001a\u0004\u0018\u00010W2\u0006\u0010X\u001a\u00020\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006Y"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "access", "Lcom/grupopakar/zapateriaspakarapp/repository/BagRepository;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "updateItem", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "bagDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/BagDTO;", "idUser", "", "addBag", "addBagStore", "idStore", "isDialog", "", "payNow", "dataStoreManager", "Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;", "navigateAddressSelect", "Lkotlin/Function1;", "payNowStore", "navigatePaymentMethod", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "idOrder", "idStoreNow", "confirmOrder", "updateBag", OptionalModuleUtils.BARCODE, "newQty", "", "newInventory", "success", "showBag", "deleteProductBag", "codeVariant", "deleteProductBagStore", "idLine", "emptyBag", "emptyBagStore", "getPaymentMethod", "sendStore", "addEvent", "eventDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/EventDTO;", "registerSale", "saleDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/SaleDTO;", "getLinkSantander", "paymentSantanderDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/PaymentSantanderDTO;", "getLinkMercadoPago", "idAddress", "getLinkPayPal", "getLinkAplazo", "new", "getLinkKueski", "validateStatusOrder", "purchaseNow", "pedidoTienda", "getPurchaseHistorial", "getPurchaseDetail", "sendEmailEcommers", "getTotalBag", "updateAddress", "Lkotlin/Function0;", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;)V", "showProgressBar", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearSuccessConfirmOrder", "clearSuccesBagAdd", "clearStatusValidate", "clearLinks", "selectTypeMethodPayment", "typeMethodPayment", "Lcom/grupopakar/zapateriaspakarapp/enums/TypeMethodPayment;", "isNewLink", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BagViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<BagState> _state;
    private final BagRepository access = new BagRepository(new BagService());
    private final StateFlow<BagState> state;

    public BagViewModel() {
        MutableStateFlow<BagState> MutableStateFlow = StateFlowKt.MutableStateFlow(new BagState(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, 524287, null));
        this._state = MutableStateFlow;
        this.state = MutableStateFlow;
    }

    public final StateFlow<BagState> getState() {
        return this.state;
    }

    public final void updateItem(NavigationViewModel navigationViewModel, BagDTO bagDTO, String idUser) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(bagDTO, "bagDTO");
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BagViewModel$updateItem$1(bagDTO, this, navigationViewModel, idUser, null), 3, null);
    }

    public final void addBag(NavigationViewModel navigationViewModel, BagDTO bagDTO) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(bagDTO, "bagDTO");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BagViewModel$addBag$1(this, bagDTO, navigationViewModel, null), 3, null);
    }

    public final void addBagStore(NavigationViewModel navigationViewModel, BagDTO bagDTO, String idStore, boolean isDialog) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(bagDTO, "bagDTO");
        Intrinsics.checkNotNullParameter(idStore, "idStore");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BagViewModel$addBagStore$1(this, bagDTO, idStore, isDialog, navigationViewModel, null), 3, null);
    }

    public final void payNow(NavigationViewModel navigationViewModel, DataStoreManager dataStoreManager, BagDTO bagDTO, Function1<? super String, Unit> navigateAddressSelect) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(dataStoreManager, "dataStoreManager");
        Intrinsics.checkNotNullParameter(bagDTO, "bagDTO");
        Intrinsics.checkNotNullParameter(navigateAddressSelect, "navigateAddressSelect");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BagViewModel$payNow$1(this, bagDTO, dataStoreManager, navigateAddressSelect, navigationViewModel, null), 3, null);
    }

    public final void payNowStore(NavigationViewModel navigationViewModel, DataStoreManager dataStoreManager, BagDTO bagDTO, String idStore, Function2<? super String, ? super String, Unit> navigatePaymentMethod) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(dataStoreManager, "dataStoreManager");
        Intrinsics.checkNotNullParameter(bagDTO, "bagDTO");
        Intrinsics.checkNotNullParameter(idStore, "idStore");
        Intrinsics.checkNotNullParameter(navigatePaymentMethod, "navigatePaymentMethod");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BagViewModel$payNowStore$1(this, bagDTO, idStore, dataStoreManager, navigationViewModel, navigatePaymentMethod, null), 3, null);
    }

    public final void confirmOrder(NavigationViewModel navigationViewModel, String idOrder) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BagViewModel$confirmOrder$1(this, idOrder, navigationViewModel, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateBag(NavigationViewModel navigationViewModel, String barcode, int newQty, int newInventory, String success) {
        ArrayList arrayList;
        BagState copy;
        navigationViewModel.showMessage(success, SnackbarType.SUCCESS);
        MutableStateFlow<BagState> mutableStateFlow = this._state;
        BagState value = mutableStateFlow.getValue();
        List<BagDTO> bagProducts = this._state.getValue().getBagProducts();
        if (bagProducts != null) {
            List<BagDTO> list = bagProducts;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (BagDTO bagDTO : list) {
                if (Intrinsics.areEqual(bagDTO.getBarcode(), barcode)) {
                    bagDTO = bagDTO.copy((r38 & 1) != 0 ? bagDTO.idCliente : null, (r38 & 2) != 0 ? bagDTO.idLinea : null, (r38 & 4) != 0 ? bagDTO.idOrden : null, (r38 & 8) != 0 ? bagDTO.barcode : null, (r38 & 16) != 0 ? bagDTO.llave : null, (r38 & 32) != 0 ? bagDTO.talla : null, (r38 & 64) != 0 ? bagDTO.titulo : null, (r38 & 128) != 0 ? bagDTO.imagenURL : null, (r38 & 256) != 0 ? bagDTO.categoria : null, (r38 & 512) != 0 ? bagDTO.cantidad : newQty, (r38 & 1024) != 0 ? bagDTO.precio : AudioStats.AUDIO_AMPLITUDE_NONE, (r38 & 2048) != 0 ? bagDTO.prefioOferta : AudioStats.AUDIO_AMPLITUDE_NONE, (r38 & 4096) != 0 ? bagDTO.operador : null, (r38 & 8192) != 0 ? bagDTO.descuentoCF : 0, (r38 & 16384) != 0 ? bagDTO.disponible : newInventory, (r38 & 32768) != 0 ? bagDTO.tiendaDestino : null, (r38 & 65536) != 0 ? bagDTO.fechaPromesa : null, (r38 & 131072) != 0 ? bagDTO.messageSuccess : null);
                }
                arrayList2.add(bagDTO);
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        copy = value.copy((r37 & 1) != 0 ? value.paymentMethod : null, (r37 & 2) != 0 ? value.bagProducts : arrayList, (r37 & 4) != 0 ? value.productGeneral : null, (r37 & 8) != 0 ? value.succesBagAdd : null, (r37 & 16) != 0 ? value.succesBagAddStore : null, (r37 & 32) != 0 ? value.successConfirmOrder : null, (r37 & 64) != 0 ? value.purchaseHistorial : null, (r37 & 128) != 0 ? value.purchaseDetail : null, (r37 & 256) != 0 ? value.paymentHistory : null, (r37 & 512) != 0 ? value.linkMercadoPago : null, (r37 & 1024) != 0 ? value.linkPayPal : null, (r37 & 2048) != 0 ? value.linkAplazo : null, (r37 & 4096) != 0 ? value.linkKueski : null, (r37 & 8192) != 0 ? value.linkSantander : null, (r37 & 16384) != 0 ? value.totalBag : null, (r37 & 32768) != 0 ? value.validateStatusOrder : null, (r37 & 65536) != 0 ? value.progressBar : false, (r37 & 131072) != 0 ? value.selectMPayInvoicing : null, (r37 & 262144) != 0 ? value.isNewLink : false);
        mutableStateFlow.setValue(copy);
    }

    public final void showBag(String idUser) {
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BagViewModel$showBag$1(this, idUser, null), 3, null);
    }

    public final void deleteProductBag(NavigationViewModel navigationViewModel, String codeVariant, String idUser) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(codeVariant, "codeVariant");
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BagViewModel$deleteProductBag$1(this, codeVariant, idUser, navigationViewModel, null), 3, null);
    }

    public final void deleteProductBagStore(NavigationViewModel navigationViewModel, String codeVariant, int idLine, String idUser) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(codeVariant, "codeVariant");
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BagViewModel$deleteProductBagStore$1(this, codeVariant, idLine, idUser, navigationViewModel, null), 3, null);
    }

    public final void emptyBag(NavigationViewModel navigationViewModel, String idUser) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BagViewModel$emptyBag$1(this, idUser, navigationViewModel, null), 3, null);
    }

    public final void emptyBagStore(NavigationViewModel navigationViewModel, String idUser) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BagViewModel$emptyBagStore$1(this, idUser, navigationViewModel, null), 3, null);
    }

    public final void getPaymentMethod(NavigationViewModel navigationViewModel, String idStore, boolean sendStore) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(idStore, "idStore");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BagViewModel$getPaymentMethod$1(this, idStore, sendStore, new PaymentMethodDTO(1, Strings.lb_contra_entrega, Strings.lb_paga_contra_entrega, (String) null, false, false, (String) null, true, Strings.lb_pick_up, 72, (DefaultConstructorMarker) null), navigationViewModel, null), 3, null);
    }

    public final void addEvent(NavigationViewModel navigationViewModel, EventDTO eventDTO) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(eventDTO, "eventDTO");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BagViewModel$addEvent$1(this, eventDTO, navigationViewModel, null), 3, null);
    }

    public final void registerSale(NavigationViewModel navigationViewModel, SaleDTO saleDTO) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(saleDTO, "saleDTO");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BagViewModel$registerSale$1(this, saleDTO, null), 3, null);
    }

    public final void getLinkSantander(NavigationViewModel navigationViewModel, PaymentSantanderDTO paymentSantanderDTO) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(paymentSantanderDTO, "paymentSantanderDTO");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BagViewModel$getLinkSantander$1(this, paymentSantanderDTO, navigationViewModel, null), 3, null);
    }

    public final void getLinkMercadoPago(NavigationViewModel navigationViewModel, String idOrder, int idAddress) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BagViewModel$getLinkMercadoPago$1(this, idOrder, idAddress, navigationViewModel, null), 3, null);
    }

    public final void getLinkPayPal(NavigationViewModel navigationViewModel, String idOrder) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BagViewModel$getLinkPayPal$1(this, idOrder, navigationViewModel, null), 3, null);
    }

    public final void getLinkAplazo(NavigationViewModel navigationViewModel, String idOrder, boolean r12, int idAddress) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BagViewModel$getLinkAplazo$1(this, idOrder, r12, idAddress, navigationViewModel, null), 3, null);
    }

    public final void getLinkKueski(NavigationViewModel navigationViewModel, String idOrder, boolean r12, int idAddress) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BagViewModel$getLinkKueski$1(this, idOrder, r12, idAddress, navigationViewModel, null), 3, null);
    }

    public final void validateStatusOrder(String idOrder, boolean purchaseNow, boolean pedidoTienda) {
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BagViewModel$validateStatusOrder$1(this, idOrder, purchaseNow, pedidoTienda, null), 3, null);
    }

    public final void getPurchaseHistorial(NavigationViewModel navigationViewModel, String idUser) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BagViewModel$getPurchaseHistorial$1(this, idUser, navigationViewModel, null), 3, null);
    }

    public final void getPurchaseDetail(NavigationViewModel navigationViewModel, String idOrder) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BagViewModel$getPurchaseDetail$1(this, idOrder, navigationViewModel, null), 3, null);
    }

    public final void sendEmailEcommers(String idOrder) {
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BagViewModel$sendEmailEcommers$1(this, idOrder, null), 3, null);
    }

    public final void getTotalBag(NavigationViewModel navigationViewModel, String idOrder) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BagViewModel$getTotalBag$1(this, idOrder, navigationViewModel, null), 3, null);
    }

    public static /* synthetic */ void updateAddress$default(BagViewModel bagViewModel, NavigationViewModel navigationViewModel, String str, Integer num, Function0 function0, DataStoreManager dataStoreManager, int i, Object obj) {
        if ((i & 4) != 0) {
            num = null;
        }
        bagViewModel.updateAddress(navigationViewModel, str, num, function0, dataStoreManager);
    }

    public final void updateAddress(NavigationViewModel navigationViewModel, String idOrder, Integer idAddress, Function0<Unit> navigatePaymentMethod, DataStoreManager dataStoreManager) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        Intrinsics.checkNotNullParameter(navigatePaymentMethod, "navigatePaymentMethod");
        Intrinsics.checkNotNullParameter(dataStoreManager, "dataStoreManager");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BagViewModel$updateAddress$1(idAddress, idOrder, this, navigationViewModel, navigatePaymentMethod, dataStoreManager, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object showProgressBar(Continuation<? super Unit> continuation) {
        BagState copy;
        MutableStateFlow<BagState> mutableStateFlow = this._state;
        copy = r3.copy((r37 & 1) != 0 ? r3.paymentMethod : null, (r37 & 2) != 0 ? r3.bagProducts : null, (r37 & 4) != 0 ? r3.productGeneral : null, (r37 & 8) != 0 ? r3.succesBagAdd : null, (r37 & 16) != 0 ? r3.succesBagAddStore : null, (r37 & 32) != 0 ? r3.successConfirmOrder : null, (r37 & 64) != 0 ? r3.purchaseHistorial : null, (r37 & 128) != 0 ? r3.purchaseDetail : null, (r37 & 256) != 0 ? r3.paymentHistory : null, (r37 & 512) != 0 ? r3.linkMercadoPago : null, (r37 & 1024) != 0 ? r3.linkPayPal : null, (r37 & 2048) != 0 ? r3.linkAplazo : null, (r37 & 4096) != 0 ? r3.linkKueski : null, (r37 & 8192) != 0 ? r3.linkSantander : null, (r37 & 16384) != 0 ? r3.totalBag : null, (r37 & 32768) != 0 ? r3.validateStatusOrder : null, (r37 & 65536) != 0 ? r3.progressBar : true, (r37 & 131072) != 0 ? r3.selectMPayInvoicing : null, (r37 & 262144) != 0 ? mutableStateFlow.getValue().isNewLink : false);
        mutableStateFlow.setValue(copy);
        Object delay = DelayKt.delay(500L, continuation);
        return delay == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? delay : Unit.INSTANCE;
    }

    public final void clearSuccessConfirmOrder() {
        BagState copy;
        MutableStateFlow<BagState> mutableStateFlow = this._state;
        copy = r3.copy((r37 & 1) != 0 ? r3.paymentMethod : null, (r37 & 2) != 0 ? r3.bagProducts : null, (r37 & 4) != 0 ? r3.productGeneral : null, (r37 & 8) != 0 ? r3.succesBagAdd : null, (r37 & 16) != 0 ? r3.succesBagAddStore : null, (r37 & 32) != 0 ? r3.successConfirmOrder : null, (r37 & 64) != 0 ? r3.purchaseHistorial : null, (r37 & 128) != 0 ? r3.purchaseDetail : null, (r37 & 256) != 0 ? r3.paymentHistory : null, (r37 & 512) != 0 ? r3.linkMercadoPago : null, (r37 & 1024) != 0 ? r3.linkPayPal : null, (r37 & 2048) != 0 ? r3.linkAplazo : null, (r37 & 4096) != 0 ? r3.linkKueski : null, (r37 & 8192) != 0 ? r3.linkSantander : null, (r37 & 16384) != 0 ? r3.totalBag : null, (r37 & 32768) != 0 ? r3.validateStatusOrder : null, (r37 & 65536) != 0 ? r3.progressBar : false, (r37 & 131072) != 0 ? r3.selectMPayInvoicing : null, (r37 & 262144) != 0 ? mutableStateFlow.getValue().isNewLink : false);
        mutableStateFlow.setValue(copy);
    }

    public final void clearSuccesBagAdd() {
        BagState copy;
        BagState copy2;
        MutableStateFlow<BagState> mutableStateFlow = this._state;
        copy = r3.copy((r37 & 1) != 0 ? r3.paymentMethod : null, (r37 & 2) != 0 ? r3.bagProducts : null, (r37 & 4) != 0 ? r3.productGeneral : null, (r37 & 8) != 0 ? r3.succesBagAdd : null, (r37 & 16) != 0 ? r3.succesBagAddStore : null, (r37 & 32) != 0 ? r3.successConfirmOrder : null, (r37 & 64) != 0 ? r3.purchaseHistorial : null, (r37 & 128) != 0 ? r3.purchaseDetail : null, (r37 & 256) != 0 ? r3.paymentHistory : null, (r37 & 512) != 0 ? r3.linkMercadoPago : null, (r37 & 1024) != 0 ? r3.linkPayPal : null, (r37 & 2048) != 0 ? r3.linkAplazo : null, (r37 & 4096) != 0 ? r3.linkKueski : null, (r37 & 8192) != 0 ? r3.linkSantander : null, (r37 & 16384) != 0 ? r3.totalBag : null, (r37 & 32768) != 0 ? r3.validateStatusOrder : null, (r37 & 65536) != 0 ? r3.progressBar : false, (r37 & 131072) != 0 ? r3.selectMPayInvoicing : null, (r37 & 262144) != 0 ? mutableStateFlow.getValue().isNewLink : false);
        mutableStateFlow.setValue(copy);
        MutableStateFlow<BagState> mutableStateFlow2 = this._state;
        copy2 = r3.copy((r37 & 1) != 0 ? r3.paymentMethod : null, (r37 & 2) != 0 ? r3.bagProducts : null, (r37 & 4) != 0 ? r3.productGeneral : null, (r37 & 8) != 0 ? r3.succesBagAdd : null, (r37 & 16) != 0 ? r3.succesBagAddStore : null, (r37 & 32) != 0 ? r3.successConfirmOrder : null, (r37 & 64) != 0 ? r3.purchaseHistorial : null, (r37 & 128) != 0 ? r3.purchaseDetail : null, (r37 & 256) != 0 ? r3.paymentHistory : null, (r37 & 512) != 0 ? r3.linkMercadoPago : null, (r37 & 1024) != 0 ? r3.linkPayPal : null, (r37 & 2048) != 0 ? r3.linkAplazo : null, (r37 & 4096) != 0 ? r3.linkKueski : null, (r37 & 8192) != 0 ? r3.linkSantander : null, (r37 & 16384) != 0 ? r3.totalBag : null, (r37 & 32768) != 0 ? r3.validateStatusOrder : null, (r37 & 65536) != 0 ? r3.progressBar : false, (r37 & 131072) != 0 ? r3.selectMPayInvoicing : null, (r37 & 262144) != 0 ? mutableStateFlow2.getValue().isNewLink : false);
        mutableStateFlow2.setValue(copy2);
    }

    public final void clearStatusValidate() {
        BagState copy;
        MutableStateFlow<BagState> mutableStateFlow = this._state;
        copy = r3.copy((r37 & 1) != 0 ? r3.paymentMethod : null, (r37 & 2) != 0 ? r3.bagProducts : null, (r37 & 4) != 0 ? r3.productGeneral : null, (r37 & 8) != 0 ? r3.succesBagAdd : null, (r37 & 16) != 0 ? r3.succesBagAddStore : null, (r37 & 32) != 0 ? r3.successConfirmOrder : null, (r37 & 64) != 0 ? r3.purchaseHistorial : null, (r37 & 128) != 0 ? r3.purchaseDetail : null, (r37 & 256) != 0 ? r3.paymentHistory : null, (r37 & 512) != 0 ? r3.linkMercadoPago : null, (r37 & 1024) != 0 ? r3.linkPayPal : null, (r37 & 2048) != 0 ? r3.linkAplazo : null, (r37 & 4096) != 0 ? r3.linkKueski : null, (r37 & 8192) != 0 ? r3.linkSantander : null, (r37 & 16384) != 0 ? r3.totalBag : null, (r37 & 32768) != 0 ? r3.validateStatusOrder : null, (r37 & 65536) != 0 ? r3.progressBar : false, (r37 & 131072) != 0 ? r3.selectMPayInvoicing : null, (r37 & 262144) != 0 ? mutableStateFlow.getValue().isNewLink : false);
        mutableStateFlow.setValue(copy);
    }

    public final void clearLinks() {
        BagState copy;
        BagState copy2;
        BagState copy3;
        BagState copy4;
        BagState copy5;
        MutableStateFlow<BagState> mutableStateFlow = this._state;
        copy = r3.copy((r37 & 1) != 0 ? r3.paymentMethod : null, (r37 & 2) != 0 ? r3.bagProducts : null, (r37 & 4) != 0 ? r3.productGeneral : null, (r37 & 8) != 0 ? r3.succesBagAdd : null, (r37 & 16) != 0 ? r3.succesBagAddStore : null, (r37 & 32) != 0 ? r3.successConfirmOrder : null, (r37 & 64) != 0 ? r3.purchaseHistorial : null, (r37 & 128) != 0 ? r3.purchaseDetail : null, (r37 & 256) != 0 ? r3.paymentHistory : null, (r37 & 512) != 0 ? r3.linkMercadoPago : null, (r37 & 1024) != 0 ? r3.linkPayPal : null, (r37 & 2048) != 0 ? r3.linkAplazo : null, (r37 & 4096) != 0 ? r3.linkKueski : null, (r37 & 8192) != 0 ? r3.linkSantander : null, (r37 & 16384) != 0 ? r3.totalBag : null, (r37 & 32768) != 0 ? r3.validateStatusOrder : null, (r37 & 65536) != 0 ? r3.progressBar : false, (r37 & 131072) != 0 ? r3.selectMPayInvoicing : null, (r37 & 262144) != 0 ? mutableStateFlow.getValue().isNewLink : false);
        mutableStateFlow.setValue(copy);
        MutableStateFlow<BagState> mutableStateFlow2 = this._state;
        copy2 = r3.copy((r37 & 1) != 0 ? r3.paymentMethod : null, (r37 & 2) != 0 ? r3.bagProducts : null, (r37 & 4) != 0 ? r3.productGeneral : null, (r37 & 8) != 0 ? r3.succesBagAdd : null, (r37 & 16) != 0 ? r3.succesBagAddStore : null, (r37 & 32) != 0 ? r3.successConfirmOrder : null, (r37 & 64) != 0 ? r3.purchaseHistorial : null, (r37 & 128) != 0 ? r3.purchaseDetail : null, (r37 & 256) != 0 ? r3.paymentHistory : null, (r37 & 512) != 0 ? r3.linkMercadoPago : null, (r37 & 1024) != 0 ? r3.linkPayPal : null, (r37 & 2048) != 0 ? r3.linkAplazo : null, (r37 & 4096) != 0 ? r3.linkKueski : null, (r37 & 8192) != 0 ? r3.linkSantander : null, (r37 & 16384) != 0 ? r3.totalBag : null, (r37 & 32768) != 0 ? r3.validateStatusOrder : null, (r37 & 65536) != 0 ? r3.progressBar : false, (r37 & 131072) != 0 ? r3.selectMPayInvoicing : null, (r37 & 262144) != 0 ? mutableStateFlow2.getValue().isNewLink : false);
        mutableStateFlow2.setValue(copy2);
        MutableStateFlow<BagState> mutableStateFlow3 = this._state;
        copy3 = r3.copy((r37 & 1) != 0 ? r3.paymentMethod : null, (r37 & 2) != 0 ? r3.bagProducts : null, (r37 & 4) != 0 ? r3.productGeneral : null, (r37 & 8) != 0 ? r3.succesBagAdd : null, (r37 & 16) != 0 ? r3.succesBagAddStore : null, (r37 & 32) != 0 ? r3.successConfirmOrder : null, (r37 & 64) != 0 ? r3.purchaseHistorial : null, (r37 & 128) != 0 ? r3.purchaseDetail : null, (r37 & 256) != 0 ? r3.paymentHistory : null, (r37 & 512) != 0 ? r3.linkMercadoPago : null, (r37 & 1024) != 0 ? r3.linkPayPal : null, (r37 & 2048) != 0 ? r3.linkAplazo : null, (r37 & 4096) != 0 ? r3.linkKueski : null, (r37 & 8192) != 0 ? r3.linkSantander : null, (r37 & 16384) != 0 ? r3.totalBag : null, (r37 & 32768) != 0 ? r3.validateStatusOrder : null, (r37 & 65536) != 0 ? r3.progressBar : false, (r37 & 131072) != 0 ? r3.selectMPayInvoicing : null, (r37 & 262144) != 0 ? mutableStateFlow3.getValue().isNewLink : false);
        mutableStateFlow3.setValue(copy3);
        MutableStateFlow<BagState> mutableStateFlow4 = this._state;
        copy4 = r3.copy((r37 & 1) != 0 ? r3.paymentMethod : null, (r37 & 2) != 0 ? r3.bagProducts : null, (r37 & 4) != 0 ? r3.productGeneral : null, (r37 & 8) != 0 ? r3.succesBagAdd : null, (r37 & 16) != 0 ? r3.succesBagAddStore : null, (r37 & 32) != 0 ? r3.successConfirmOrder : null, (r37 & 64) != 0 ? r3.purchaseHistorial : null, (r37 & 128) != 0 ? r3.purchaseDetail : null, (r37 & 256) != 0 ? r3.paymentHistory : null, (r37 & 512) != 0 ? r3.linkMercadoPago : null, (r37 & 1024) != 0 ? r3.linkPayPal : null, (r37 & 2048) != 0 ? r3.linkAplazo : null, (r37 & 4096) != 0 ? r3.linkKueski : null, (r37 & 8192) != 0 ? r3.linkSantander : null, (r37 & 16384) != 0 ? r3.totalBag : null, (r37 & 32768) != 0 ? r3.validateStatusOrder : null, (r37 & 65536) != 0 ? r3.progressBar : false, (r37 & 131072) != 0 ? r3.selectMPayInvoicing : null, (r37 & 262144) != 0 ? mutableStateFlow4.getValue().isNewLink : false);
        mutableStateFlow4.setValue(copy4);
        MutableStateFlow<BagState> mutableStateFlow5 = this._state;
        copy5 = r3.copy((r37 & 1) != 0 ? r3.paymentMethod : null, (r37 & 2) != 0 ? r3.bagProducts : null, (r37 & 4) != 0 ? r3.productGeneral : null, (r37 & 8) != 0 ? r3.succesBagAdd : null, (r37 & 16) != 0 ? r3.succesBagAddStore : null, (r37 & 32) != 0 ? r3.successConfirmOrder : null, (r37 & 64) != 0 ? r3.purchaseHistorial : null, (r37 & 128) != 0 ? r3.purchaseDetail : null, (r37 & 256) != 0 ? r3.paymentHistory : null, (r37 & 512) != 0 ? r3.linkMercadoPago : null, (r37 & 1024) != 0 ? r3.linkPayPal : null, (r37 & 2048) != 0 ? r3.linkAplazo : null, (r37 & 4096) != 0 ? r3.linkKueski : null, (r37 & 8192) != 0 ? r3.linkSantander : null, (r37 & 16384) != 0 ? r3.totalBag : null, (r37 & 32768) != 0 ? r3.validateStatusOrder : null, (r37 & 65536) != 0 ? r3.progressBar : false, (r37 & 131072) != 0 ? r3.selectMPayInvoicing : null, (r37 & 262144) != 0 ? mutableStateFlow5.getValue().isNewLink : false);
        mutableStateFlow5.setValue(copy5);
    }

    public static /* synthetic */ void selectTypeMethodPayment$default(BagViewModel bagViewModel, TypeMethodPayment typeMethodPayment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            typeMethodPayment = null;
        }
        bagViewModel.selectTypeMethodPayment(typeMethodPayment, z);
    }

    public final void selectTypeMethodPayment(TypeMethodPayment typeMethodPayment, boolean isNewLink) {
        BagState copy;
        MutableStateFlow<BagState> mutableStateFlow = this._state;
        copy = r0.copy((r37 & 1) != 0 ? r0.paymentMethod : null, (r37 & 2) != 0 ? r0.bagProducts : null, (r37 & 4) != 0 ? r0.productGeneral : null, (r37 & 8) != 0 ? r0.succesBagAdd : null, (r37 & 16) != 0 ? r0.succesBagAddStore : null, (r37 & 32) != 0 ? r0.successConfirmOrder : null, (r37 & 64) != 0 ? r0.purchaseHistorial : null, (r37 & 128) != 0 ? r0.purchaseDetail : null, (r37 & 256) != 0 ? r0.paymentHistory : null, (r37 & 512) != 0 ? r0.linkMercadoPago : null, (r37 & 1024) != 0 ? r0.linkPayPal : null, (r37 & 2048) != 0 ? r0.linkAplazo : null, (r37 & 4096) != 0 ? r0.linkKueski : null, (r37 & 8192) != 0 ? r0.linkSantander : null, (r37 & 16384) != 0 ? r0.totalBag : null, (r37 & 32768) != 0 ? r0.validateStatusOrder : null, (r37 & 65536) != 0 ? r0.progressBar : false, (r37 & 131072) != 0 ? r0.selectMPayInvoicing : typeMethodPayment, (r37 & 262144) != 0 ? mutableStateFlow.getValue().isNewLink : isNewLink);
        mutableStateFlow.setValue(copy);
    }
}
