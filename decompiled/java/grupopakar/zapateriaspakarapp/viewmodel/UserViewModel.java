package com.grupopakar.zapateriaspakarapp.viewmodel;

import androidx.autofill.HintConstants;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.navigation.NavController;
import com.grupopakar.zapateriaspakarapp.dto.FavoriteDTO;
import com.grupopakar.zapateriaspakarapp.dto.InvoiceDTO;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserAddressDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserGeneralDTO;
import com.grupopakar.zapateriaspakarapp.repository.UserRepository;
import com.grupopakar.zapateriaspakarapp.services.UserService;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: UserViewModel.kt */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J.\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0012J\u001e\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0016\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u001e\u0010 \u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$J\u0016\u0010%\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u001e\u0010&\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\"2\u0006\u0010'\u001a\u00020(J\u0016\u0010)\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010*\u001a\u00020+J\u001e\u0010,\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010.\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010/\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u0012J\u0016\u00101\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u0012J\u0016\u00102\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u00103\u001a\u00020\u0012J.\u00104\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0012JD\u00106\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u00103\u001a\u00020\u00122\u0006\u00107\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00122\u0006\u00109\u001a\u00020(2\u0006\u0010:\u001a\u00020\u00122\f\u0010;\u001a\b\u0012\u0004\u0012\u00020=0<J\u001e\u0010>\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020\u0014J\u0016\u0010B\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010C\u001a\u00020\u0012J\u0006\u0010D\u001a\u00020\u000eJ\u0016\u0010E\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010F\u001a\u00020\u0012J6\u0010G\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010H\u001a\u00020\u00122\u0006\u0010I\u001a\u00020\u00122\u0006\u0010J\u001a\u00020\u0014J\u001e\u0010K\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0018\u0010L\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010M\u001a\u00020\u0014J\u001e\u0010N\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010O\u001a\u00020\u0012J&\u0010P\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010F\u001a\u00020\u0012J\u0018\u0010Q\u001a\u00020\u000e2\b\b\u0002\u0010R\u001a\u00020SH\u0086@¢\u0006\u0002\u0010TJ\u0006\u0010U\u001a\u00020\u000eJ\u000e\u0010V\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010WJ\u000e\u0010X\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010Y\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006Z"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "access", "Lcom/grupopakar/zapateriaspakarapp/repository/UserRepository;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/UserState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "validateMember", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "idUser", "", "conexion", "", "delUser", "changeUserPass", "passOld", "passNew", "passConfirm", "addUserGeneral", "dataStoreManager", "Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;", "userGeneralDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/UserGeneralDTO;", "getUserGeneral", "addAddress", "navController", "Landroidx/navigation/NavController;", "addressDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/UserAddressDTO;", "getAddresses", "delAddress", "idAddress", "", "addFavorite", "favoriteDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/FavoriteDTO;", "delFavorite", "key", "getFavorites", "replicaFavorites", "token", "replicaBag", "recoverPassword", "email", "validateRecoveryPass", HintConstants.AUTOFILL_HINT_PASSWORD, "sendEmailDev", "idOrder", "contact", "nProducts", "motivo", "products", "", "Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO;", "sendEmailInvoice", "invoiceDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/InvoiceDTO;", "acceptPrivacy", "inputText", "input", "clearResponseChat", "getColony", "cp", "setColorFavorite", "color", "initial", "showMessage", "getLoyaltyClient", "getHistoryPoints", "reset", "activeScheme", HintConstants.AUTOFILL_HINT_PHONE, "saveCP", "clearMessageToast", "time", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetPointsState", "showProgressBar", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBases", "cerrarBases", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class UserViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<UserState> _state;
    private final UserRepository access = new UserRepository(new UserService());
    private final StateFlow<UserState> state;

    public UserViewModel() {
        MutableStateFlow<UserState> MutableStateFlow = StateFlowKt.MutableStateFlow(new UserState(null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, 0, false, null, false, 1048575, null));
        this._state = MutableStateFlow;
        this.state = MutableStateFlow;
    }

    public final StateFlow<UserState> getState() {
        return this.state;
    }

    public final void validateMember(NavigationViewModel navigationViewModel, String idUser, boolean conexion) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        if (conexion) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UserViewModel$validateMember$1(this, idUser, navigationViewModel, null), 3, null);
        }
    }

    public final void delUser(NavigationViewModel navigationViewModel, String idUser) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UserViewModel$delUser$1(navigationViewModel, this, idUser, null), 3, null);
    }

    public final void changeUserPass(NavigationViewModel navigationViewModel, String passOld, String passNew, String passConfirm, String idUser) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(passOld, "passOld");
        Intrinsics.checkNotNullParameter(passNew, "passNew");
        Intrinsics.checkNotNullParameter(passConfirm, "passConfirm");
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UserViewModel$changeUserPass$1(passOld, passNew, passConfirm, navigationViewModel, this, idUser, null), 3, null);
    }

    public final void addUserGeneral(NavigationViewModel navigationViewModel, DataStoreManager dataStoreManager, UserGeneralDTO userGeneralDTO) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(dataStoreManager, "dataStoreManager");
        Intrinsics.checkNotNullParameter(userGeneralDTO, "userGeneralDTO");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UserViewModel$addUserGeneral$1(userGeneralDTO, navigationViewModel, this, dataStoreManager, null), 3, null);
    }

    public final void getUserGeneral(NavigationViewModel navigationViewModel, String idUser) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UserViewModel$getUserGeneral$1(navigationViewModel, this, idUser, null), 3, null);
    }

    public final void addAddress(NavigationViewModel navigationViewModel, NavController navController, UserAddressDTO addressDTO) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(addressDTO, "addressDTO");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UserViewModel$addAddress$1(addressDTO, this, navigationViewModel, navController, null), 3, null);
    }

    public final void getAddresses(NavigationViewModel navigationViewModel, String idUser) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UserViewModel$getAddresses$1(this, idUser, navigationViewModel, null), 3, null);
    }

    public final void delAddress(NavigationViewModel navigationViewModel, NavController navController, int idAddress) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(navController, "navController");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UserViewModel$delAddress$1(this, idAddress, navigationViewModel, navController, null), 3, null);
    }

    public final void addFavorite(NavigationViewModel navigationViewModel, FavoriteDTO favoriteDTO) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(favoriteDTO, "favoriteDTO");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UserViewModel$addFavorite$1(this, favoriteDTO, navigationViewModel, null), 3, null);
    }

    public final void delFavorite(NavigationViewModel navigationViewModel, String key, String idUser) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UserViewModel$delFavorite$1(this, key, idUser, navigationViewModel, null), 3, null);
    }

    public final void getFavorites(String idUser) {
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UserViewModel$getFavorites$1(this, idUser, null), 3, null);
    }

    public final void replicaFavorites(String idUser, String token) {
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        Intrinsics.checkNotNullParameter(token, "token");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UserViewModel$replicaFavorites$1(this, idUser, token, null), 3, null);
    }

    public final void replicaBag(String idUser, String token) {
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        Intrinsics.checkNotNullParameter(token, "token");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UserViewModel$replicaBag$1(this, idUser, token, null), 3, null);
    }

    public final void recoverPassword(NavigationViewModel navigationViewModel, String email) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(email, "email");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UserViewModel$recoverPassword$1(email, navigationViewModel, this, null), 3, null);
    }

    public final void validateRecoveryPass(NavigationViewModel navigationViewModel, String token, String email, String password, String passConfirm) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(passConfirm, "passConfirm");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UserViewModel$validateRecoveryPass$1(token, password, passConfirm, email, navigationViewModel, this, null), 3, null);
    }

    public final void sendEmailDev(NavigationViewModel navigationViewModel, String email, String idOrder, String contact, int nProducts, String motivo, List<ProductDTO> products) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(motivo, "motivo");
        Intrinsics.checkNotNullParameter(products, "products");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UserViewModel$sendEmailDev$1(this, email, idOrder, contact, nProducts, motivo, products, navigationViewModel, null), 3, null);
    }

    public final void sendEmailInvoice(NavigationViewModel navigationViewModel, InvoiceDTO invoiceDTO, boolean acceptPrivacy) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(invoiceDTO, "invoiceDTO");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UserViewModel$sendEmailInvoice$1(invoiceDTO, acceptPrivacy, this, navigationViewModel, null), 3, null);
    }

    public final void inputText(NavigationViewModel navigationViewModel, String input) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(input, "input");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UserViewModel$inputText$1(this, input, navigationViewModel, null), 3, null);
    }

    public final void clearResponseChat() {
        UserState copy;
        MutableStateFlow<UserState> mutableStateFlow = this._state;
        copy = r3.copy((r38 & 1) != 0 ? r3.loyaltyStatus : null, (r38 & 2) != 0 ? r3.userGeneral : null, (r38 & 4) != 0 ? r3.userAddresses : null, (r38 & 8) != 0 ? r3.validateMember : null, (r38 & 16) != 0 ? r3.favorites : null, (r38 & 32) != 0 ? r3.successRevocery : null, (r38 & 64) != 0 ? r3.responseChat : null, (r38 & 128) != 0 ? r3.success : null, (r38 & 256) != 0 ? r3.successDeleteUser : null, (r38 & 512) != 0 ? r3.successChangePass : null, (r38 & 1024) != 0 ? r3.successColorAdd : null, (r38 & 2048) != 0 ? r3.errorScreen : null, (r38 & 4096) != 0 ? r3.progressBar : false, (r38 & 8192) != 0 ? r3.historyPoints : null, (r38 & 16384) != 0 ? r3.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r3.colony : null, (r38 & 65536) != 0 ? r3.countHistory : 0, (r38 & 131072) != 0 ? r3.noMoreResults : false, (r38 & 262144) != 0 ? r3.basesPromo : null, (r38 & 524288) != 0 ? mutableStateFlow.getValue().showBases : false);
        mutableStateFlow.setValue(copy);
    }

    public final void getColony(NavigationViewModel navigationViewModel, String cp) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(cp, "cp");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UserViewModel$getColony$1(this, cp, navigationViewModel, null), 3, null);
    }

    public final void setColorFavorite(NavigationViewModel navigationViewModel, DataStoreManager dataStoreManager, String idUser, String color, String initial, boolean showMessage) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(dataStoreManager, "dataStoreManager");
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(initial, "initial");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UserViewModel$setColorFavorite$1(initial, color, navigationViewModel, this, idUser, dataStoreManager, showMessage, null), 3, null);
    }

    public final void getLoyaltyClient(NavigationViewModel navigationViewModel, String idUser, boolean conexion) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        if (conexion) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UserViewModel$getLoyaltyClient$1(this, idUser, navigationViewModel, null), 3, null);
        }
    }

    public static /* synthetic */ void getHistoryPoints$default(UserViewModel userViewModel, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        userViewModel.getHistoryPoints(str, z);
    }

    public final void getHistoryPoints(String idUser, boolean reset) {
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UserViewModel$getHistoryPoints$1(reset, this, idUser, null), 3, null);
    }

    public final void activeScheme(NavigationViewModel navigationViewModel, String idUser, String phone) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        Intrinsics.checkNotNullParameter(phone, "phone");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UserViewModel$activeScheme$1(phone, this, idUser, navigationViewModel, null), 3, null);
    }

    public final void saveCP(NavigationViewModel navigationViewModel, DataStoreManager dataStoreManager, String idUser, String cp) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(dataStoreManager, "dataStoreManager");
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        Intrinsics.checkNotNullParameter(cp, "cp");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UserViewModel$saveCP$1(cp, navigationViewModel, this, idUser, dataStoreManager, null), 3, null);
    }

    public static /* synthetic */ Object clearMessageToast$default(UserViewModel userViewModel, long j, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 1000;
        }
        return userViewModel.clearMessageToast(j, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object clearMessageToast(long j, Continuation<? super Unit> continuation) {
        UserViewModel$clearMessageToast$1 userViewModel$clearMessageToast$1;
        int i;
        UserState copy;
        UserState copy2;
        UserState copy3;
        UserState copy4;
        UserState copy5;
        UserState copy6;
        UserState copy7;
        if (continuation instanceof UserViewModel$clearMessageToast$1) {
            userViewModel$clearMessageToast$1 = (UserViewModel$clearMessageToast$1) continuation;
            if ((userViewModel$clearMessageToast$1.label & Integer.MIN_VALUE) != 0) {
                userViewModel$clearMessageToast$1.label -= Integer.MIN_VALUE;
                Object obj = userViewModel$clearMessageToast$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userViewModel$clearMessageToast$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    userViewModel$clearMessageToast$1.J$0 = j;
                    userViewModel$clearMessageToast$1.label = 1;
                    if (DelayKt.delay(j, userViewModel$clearMessageToast$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j2 = userViewModel$clearMessageToast$1.J$0;
                    ResultKt.throwOnFailure(obj);
                }
                MutableStateFlow<UserState> mutableStateFlow = this._state;
                copy = r3.copy((r38 & 1) != 0 ? r3.loyaltyStatus : null, (r38 & 2) != 0 ? r3.userGeneral : null, (r38 & 4) != 0 ? r3.userAddresses : null, (r38 & 8) != 0 ? r3.validateMember : null, (r38 & 16) != 0 ? r3.favorites : null, (r38 & 32) != 0 ? r3.successRevocery : null, (r38 & 64) != 0 ? r3.responseChat : null, (r38 & 128) != 0 ? r3.success : null, (r38 & 256) != 0 ? r3.successDeleteUser : null, (r38 & 512) != 0 ? r3.successChangePass : null, (r38 & 1024) != 0 ? r3.successColorAdd : null, (r38 & 2048) != 0 ? r3.errorScreen : null, (r38 & 4096) != 0 ? r3.progressBar : false, (r38 & 8192) != 0 ? r3.historyPoints : null, (r38 & 16384) != 0 ? r3.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r3.colony : null, (r38 & 65536) != 0 ? r3.countHistory : 0, (r38 & 131072) != 0 ? r3.noMoreResults : false, (r38 & 262144) != 0 ? r3.basesPromo : null, (r38 & 524288) != 0 ? mutableStateFlow.getValue().showBases : false);
                mutableStateFlow.setValue(copy);
                MutableStateFlow<UserState> mutableStateFlow2 = this._state;
                copy2 = r3.copy((r38 & 1) != 0 ? r3.loyaltyStatus : null, (r38 & 2) != 0 ? r3.userGeneral : null, (r38 & 4) != 0 ? r3.userAddresses : null, (r38 & 8) != 0 ? r3.validateMember : null, (r38 & 16) != 0 ? r3.favorites : null, (r38 & 32) != 0 ? r3.successRevocery : null, (r38 & 64) != 0 ? r3.responseChat : null, (r38 & 128) != 0 ? r3.success : null, (r38 & 256) != 0 ? r3.successDeleteUser : null, (r38 & 512) != 0 ? r3.successChangePass : null, (r38 & 1024) != 0 ? r3.successColorAdd : null, (r38 & 2048) != 0 ? r3.errorScreen : null, (r38 & 4096) != 0 ? r3.progressBar : false, (r38 & 8192) != 0 ? r3.historyPoints : null, (r38 & 16384) != 0 ? r3.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r3.colony : null, (r38 & 65536) != 0 ? r3.countHistory : 0, (r38 & 131072) != 0 ? r3.noMoreResults : false, (r38 & 262144) != 0 ? r3.basesPromo : null, (r38 & 524288) != 0 ? mutableStateFlow2.getValue().showBases : false);
                mutableStateFlow2.setValue(copy2);
                MutableStateFlow<UserState> mutableStateFlow3 = this._state;
                copy3 = r3.copy((r38 & 1) != 0 ? r3.loyaltyStatus : null, (r38 & 2) != 0 ? r3.userGeneral : null, (r38 & 4) != 0 ? r3.userAddresses : null, (r38 & 8) != 0 ? r3.validateMember : null, (r38 & 16) != 0 ? r3.favorites : null, (r38 & 32) != 0 ? r3.successRevocery : null, (r38 & 64) != 0 ? r3.responseChat : null, (r38 & 128) != 0 ? r3.success : null, (r38 & 256) != 0 ? r3.successDeleteUser : null, (r38 & 512) != 0 ? r3.successChangePass : null, (r38 & 1024) != 0 ? r3.successColorAdd : null, (r38 & 2048) != 0 ? r3.errorScreen : null, (r38 & 4096) != 0 ? r3.progressBar : false, (r38 & 8192) != 0 ? r3.historyPoints : null, (r38 & 16384) != 0 ? r3.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r3.colony : null, (r38 & 65536) != 0 ? r3.countHistory : 0, (r38 & 131072) != 0 ? r3.noMoreResults : false, (r38 & 262144) != 0 ? r3.basesPromo : null, (r38 & 524288) != 0 ? mutableStateFlow3.getValue().showBases : false);
                mutableStateFlow3.setValue(copy3);
                MutableStateFlow<UserState> mutableStateFlow4 = this._state;
                copy4 = r3.copy((r38 & 1) != 0 ? r3.loyaltyStatus : null, (r38 & 2) != 0 ? r3.userGeneral : null, (r38 & 4) != 0 ? r3.userAddresses : null, (r38 & 8) != 0 ? r3.validateMember : null, (r38 & 16) != 0 ? r3.favorites : null, (r38 & 32) != 0 ? r3.successRevocery : null, (r38 & 64) != 0 ? r3.responseChat : null, (r38 & 128) != 0 ? r3.success : null, (r38 & 256) != 0 ? r3.successDeleteUser : null, (r38 & 512) != 0 ? r3.successChangePass : null, (r38 & 1024) != 0 ? r3.successColorAdd : null, (r38 & 2048) != 0 ? r3.errorScreen : null, (r38 & 4096) != 0 ? r3.progressBar : false, (r38 & 8192) != 0 ? r3.historyPoints : null, (r38 & 16384) != 0 ? r3.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r3.colony : null, (r38 & 65536) != 0 ? r3.countHistory : 0, (r38 & 131072) != 0 ? r3.noMoreResults : false, (r38 & 262144) != 0 ? r3.basesPromo : null, (r38 & 524288) != 0 ? mutableStateFlow4.getValue().showBases : false);
                mutableStateFlow4.setValue(copy4);
                MutableStateFlow<UserState> mutableStateFlow5 = this._state;
                copy5 = r3.copy((r38 & 1) != 0 ? r3.loyaltyStatus : null, (r38 & 2) != 0 ? r3.userGeneral : null, (r38 & 4) != 0 ? r3.userAddresses : null, (r38 & 8) != 0 ? r3.validateMember : null, (r38 & 16) != 0 ? r3.favorites : null, (r38 & 32) != 0 ? r3.successRevocery : null, (r38 & 64) != 0 ? r3.responseChat : null, (r38 & 128) != 0 ? r3.success : null, (r38 & 256) != 0 ? r3.successDeleteUser : null, (r38 & 512) != 0 ? r3.successChangePass : null, (r38 & 1024) != 0 ? r3.successColorAdd : null, (r38 & 2048) != 0 ? r3.errorScreen : null, (r38 & 4096) != 0 ? r3.progressBar : false, (r38 & 8192) != 0 ? r3.historyPoints : null, (r38 & 16384) != 0 ? r3.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r3.colony : null, (r38 & 65536) != 0 ? r3.countHistory : 0, (r38 & 131072) != 0 ? r3.noMoreResults : false, (r38 & 262144) != 0 ? r3.basesPromo : null, (r38 & 524288) != 0 ? mutableStateFlow5.getValue().showBases : false);
                mutableStateFlow5.setValue(copy5);
                MutableStateFlow<UserState> mutableStateFlow6 = this._state;
                copy6 = r3.copy((r38 & 1) != 0 ? r3.loyaltyStatus : null, (r38 & 2) != 0 ? r3.userGeneral : null, (r38 & 4) != 0 ? r3.userAddresses : null, (r38 & 8) != 0 ? r3.validateMember : null, (r38 & 16) != 0 ? r3.favorites : null, (r38 & 32) != 0 ? r3.successRevocery : null, (r38 & 64) != 0 ? r3.responseChat : null, (r38 & 128) != 0 ? r3.success : null, (r38 & 256) != 0 ? r3.successDeleteUser : null, (r38 & 512) != 0 ? r3.successChangePass : null, (r38 & 1024) != 0 ? r3.successColorAdd : null, (r38 & 2048) != 0 ? r3.errorScreen : null, (r38 & 4096) != 0 ? r3.progressBar : false, (r38 & 8192) != 0 ? r3.historyPoints : null, (r38 & 16384) != 0 ? r3.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r3.colony : null, (r38 & 65536) != 0 ? r3.countHistory : 0, (r38 & 131072) != 0 ? r3.noMoreResults : false, (r38 & 262144) != 0 ? r3.basesPromo : null, (r38 & 524288) != 0 ? mutableStateFlow6.getValue().showBases : false);
                mutableStateFlow6.setValue(copy6);
                MutableStateFlow<UserState> mutableStateFlow7 = this._state;
                copy7 = r3.copy((r38 & 1) != 0 ? r3.loyaltyStatus : null, (r38 & 2) != 0 ? r3.userGeneral : null, (r38 & 4) != 0 ? r3.userAddresses : null, (r38 & 8) != 0 ? r3.validateMember : null, (r38 & 16) != 0 ? r3.favorites : null, (r38 & 32) != 0 ? r3.successRevocery : null, (r38 & 64) != 0 ? r3.responseChat : null, (r38 & 128) != 0 ? r3.success : null, (r38 & 256) != 0 ? r3.successDeleteUser : null, (r38 & 512) != 0 ? r3.successChangePass : null, (r38 & 1024) != 0 ? r3.successColorAdd : null, (r38 & 2048) != 0 ? r3.errorScreen : null, (r38 & 4096) != 0 ? r3.progressBar : false, (r38 & 8192) != 0 ? r3.historyPoints : null, (r38 & 16384) != 0 ? r3.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r3.colony : null, (r38 & 65536) != 0 ? r3.countHistory : 0, (r38 & 131072) != 0 ? r3.noMoreResults : false, (r38 & 262144) != 0 ? r3.basesPromo : null, (r38 & 524288) != 0 ? mutableStateFlow7.getValue().showBases : false);
                mutableStateFlow7.setValue(copy7);
                return Unit.INSTANCE;
            }
        }
        userViewModel$clearMessageToast$1 = new UserViewModel$clearMessageToast$1(this, continuation);
        Object obj2 = userViewModel$clearMessageToast$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userViewModel$clearMessageToast$1.label;
        if (i != 0) {
        }
        MutableStateFlow<UserState> mutableStateFlow8 = this._state;
        copy = r3.copy((r38 & 1) != 0 ? r3.loyaltyStatus : null, (r38 & 2) != 0 ? r3.userGeneral : null, (r38 & 4) != 0 ? r3.userAddresses : null, (r38 & 8) != 0 ? r3.validateMember : null, (r38 & 16) != 0 ? r3.favorites : null, (r38 & 32) != 0 ? r3.successRevocery : null, (r38 & 64) != 0 ? r3.responseChat : null, (r38 & 128) != 0 ? r3.success : null, (r38 & 256) != 0 ? r3.successDeleteUser : null, (r38 & 512) != 0 ? r3.successChangePass : null, (r38 & 1024) != 0 ? r3.successColorAdd : null, (r38 & 2048) != 0 ? r3.errorScreen : null, (r38 & 4096) != 0 ? r3.progressBar : false, (r38 & 8192) != 0 ? r3.historyPoints : null, (r38 & 16384) != 0 ? r3.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r3.colony : null, (r38 & 65536) != 0 ? r3.countHistory : 0, (r38 & 131072) != 0 ? r3.noMoreResults : false, (r38 & 262144) != 0 ? r3.basesPromo : null, (r38 & 524288) != 0 ? mutableStateFlow8.getValue().showBases : false);
        mutableStateFlow8.setValue(copy);
        MutableStateFlow<UserState> mutableStateFlow22 = this._state;
        copy2 = r3.copy((r38 & 1) != 0 ? r3.loyaltyStatus : null, (r38 & 2) != 0 ? r3.userGeneral : null, (r38 & 4) != 0 ? r3.userAddresses : null, (r38 & 8) != 0 ? r3.validateMember : null, (r38 & 16) != 0 ? r3.favorites : null, (r38 & 32) != 0 ? r3.successRevocery : null, (r38 & 64) != 0 ? r3.responseChat : null, (r38 & 128) != 0 ? r3.success : null, (r38 & 256) != 0 ? r3.successDeleteUser : null, (r38 & 512) != 0 ? r3.successChangePass : null, (r38 & 1024) != 0 ? r3.successColorAdd : null, (r38 & 2048) != 0 ? r3.errorScreen : null, (r38 & 4096) != 0 ? r3.progressBar : false, (r38 & 8192) != 0 ? r3.historyPoints : null, (r38 & 16384) != 0 ? r3.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r3.colony : null, (r38 & 65536) != 0 ? r3.countHistory : 0, (r38 & 131072) != 0 ? r3.noMoreResults : false, (r38 & 262144) != 0 ? r3.basesPromo : null, (r38 & 524288) != 0 ? mutableStateFlow22.getValue().showBases : false);
        mutableStateFlow22.setValue(copy2);
        MutableStateFlow<UserState> mutableStateFlow32 = this._state;
        copy3 = r3.copy((r38 & 1) != 0 ? r3.loyaltyStatus : null, (r38 & 2) != 0 ? r3.userGeneral : null, (r38 & 4) != 0 ? r3.userAddresses : null, (r38 & 8) != 0 ? r3.validateMember : null, (r38 & 16) != 0 ? r3.favorites : null, (r38 & 32) != 0 ? r3.successRevocery : null, (r38 & 64) != 0 ? r3.responseChat : null, (r38 & 128) != 0 ? r3.success : null, (r38 & 256) != 0 ? r3.successDeleteUser : null, (r38 & 512) != 0 ? r3.successChangePass : null, (r38 & 1024) != 0 ? r3.successColorAdd : null, (r38 & 2048) != 0 ? r3.errorScreen : null, (r38 & 4096) != 0 ? r3.progressBar : false, (r38 & 8192) != 0 ? r3.historyPoints : null, (r38 & 16384) != 0 ? r3.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r3.colony : null, (r38 & 65536) != 0 ? r3.countHistory : 0, (r38 & 131072) != 0 ? r3.noMoreResults : false, (r38 & 262144) != 0 ? r3.basesPromo : null, (r38 & 524288) != 0 ? mutableStateFlow32.getValue().showBases : false);
        mutableStateFlow32.setValue(copy3);
        MutableStateFlow<UserState> mutableStateFlow42 = this._state;
        copy4 = r3.copy((r38 & 1) != 0 ? r3.loyaltyStatus : null, (r38 & 2) != 0 ? r3.userGeneral : null, (r38 & 4) != 0 ? r3.userAddresses : null, (r38 & 8) != 0 ? r3.validateMember : null, (r38 & 16) != 0 ? r3.favorites : null, (r38 & 32) != 0 ? r3.successRevocery : null, (r38 & 64) != 0 ? r3.responseChat : null, (r38 & 128) != 0 ? r3.success : null, (r38 & 256) != 0 ? r3.successDeleteUser : null, (r38 & 512) != 0 ? r3.successChangePass : null, (r38 & 1024) != 0 ? r3.successColorAdd : null, (r38 & 2048) != 0 ? r3.errorScreen : null, (r38 & 4096) != 0 ? r3.progressBar : false, (r38 & 8192) != 0 ? r3.historyPoints : null, (r38 & 16384) != 0 ? r3.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r3.colony : null, (r38 & 65536) != 0 ? r3.countHistory : 0, (r38 & 131072) != 0 ? r3.noMoreResults : false, (r38 & 262144) != 0 ? r3.basesPromo : null, (r38 & 524288) != 0 ? mutableStateFlow42.getValue().showBases : false);
        mutableStateFlow42.setValue(copy4);
        MutableStateFlow<UserState> mutableStateFlow52 = this._state;
        copy5 = r3.copy((r38 & 1) != 0 ? r3.loyaltyStatus : null, (r38 & 2) != 0 ? r3.userGeneral : null, (r38 & 4) != 0 ? r3.userAddresses : null, (r38 & 8) != 0 ? r3.validateMember : null, (r38 & 16) != 0 ? r3.favorites : null, (r38 & 32) != 0 ? r3.successRevocery : null, (r38 & 64) != 0 ? r3.responseChat : null, (r38 & 128) != 0 ? r3.success : null, (r38 & 256) != 0 ? r3.successDeleteUser : null, (r38 & 512) != 0 ? r3.successChangePass : null, (r38 & 1024) != 0 ? r3.successColorAdd : null, (r38 & 2048) != 0 ? r3.errorScreen : null, (r38 & 4096) != 0 ? r3.progressBar : false, (r38 & 8192) != 0 ? r3.historyPoints : null, (r38 & 16384) != 0 ? r3.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r3.colony : null, (r38 & 65536) != 0 ? r3.countHistory : 0, (r38 & 131072) != 0 ? r3.noMoreResults : false, (r38 & 262144) != 0 ? r3.basesPromo : null, (r38 & 524288) != 0 ? mutableStateFlow52.getValue().showBases : false);
        mutableStateFlow52.setValue(copy5);
        MutableStateFlow<UserState> mutableStateFlow62 = this._state;
        copy6 = r3.copy((r38 & 1) != 0 ? r3.loyaltyStatus : null, (r38 & 2) != 0 ? r3.userGeneral : null, (r38 & 4) != 0 ? r3.userAddresses : null, (r38 & 8) != 0 ? r3.validateMember : null, (r38 & 16) != 0 ? r3.favorites : null, (r38 & 32) != 0 ? r3.successRevocery : null, (r38 & 64) != 0 ? r3.responseChat : null, (r38 & 128) != 0 ? r3.success : null, (r38 & 256) != 0 ? r3.successDeleteUser : null, (r38 & 512) != 0 ? r3.successChangePass : null, (r38 & 1024) != 0 ? r3.successColorAdd : null, (r38 & 2048) != 0 ? r3.errorScreen : null, (r38 & 4096) != 0 ? r3.progressBar : false, (r38 & 8192) != 0 ? r3.historyPoints : null, (r38 & 16384) != 0 ? r3.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r3.colony : null, (r38 & 65536) != 0 ? r3.countHistory : 0, (r38 & 131072) != 0 ? r3.noMoreResults : false, (r38 & 262144) != 0 ? r3.basesPromo : null, (r38 & 524288) != 0 ? mutableStateFlow62.getValue().showBases : false);
        mutableStateFlow62.setValue(copy6);
        MutableStateFlow<UserState> mutableStateFlow72 = this._state;
        copy7 = r3.copy((r38 & 1) != 0 ? r3.loyaltyStatus : null, (r38 & 2) != 0 ? r3.userGeneral : null, (r38 & 4) != 0 ? r3.userAddresses : null, (r38 & 8) != 0 ? r3.validateMember : null, (r38 & 16) != 0 ? r3.favorites : null, (r38 & 32) != 0 ? r3.successRevocery : null, (r38 & 64) != 0 ? r3.responseChat : null, (r38 & 128) != 0 ? r3.success : null, (r38 & 256) != 0 ? r3.successDeleteUser : null, (r38 & 512) != 0 ? r3.successChangePass : null, (r38 & 1024) != 0 ? r3.successColorAdd : null, (r38 & 2048) != 0 ? r3.errorScreen : null, (r38 & 4096) != 0 ? r3.progressBar : false, (r38 & 8192) != 0 ? r3.historyPoints : null, (r38 & 16384) != 0 ? r3.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r3.colony : null, (r38 & 65536) != 0 ? r3.countHistory : 0, (r38 & 131072) != 0 ? r3.noMoreResults : false, (r38 & 262144) != 0 ? r3.basesPromo : null, (r38 & 524288) != 0 ? mutableStateFlow72.getValue().showBases : false);
        mutableStateFlow72.setValue(copy7);
        return Unit.INSTANCE;
    }

    public final void resetPointsState() {
        UserState copy;
        MutableStateFlow<UserState> mutableStateFlow = this._state;
        copy = r3.copy((r38 & 1) != 0 ? r3.loyaltyStatus : null, (r38 & 2) != 0 ? r3.userGeneral : null, (r38 & 4) != 0 ? r3.userAddresses : null, (r38 & 8) != 0 ? r3.validateMember : null, (r38 & 16) != 0 ? r3.favorites : null, (r38 & 32) != 0 ? r3.successRevocery : null, (r38 & 64) != 0 ? r3.responseChat : null, (r38 & 128) != 0 ? r3.success : null, (r38 & 256) != 0 ? r3.successDeleteUser : null, (r38 & 512) != 0 ? r3.successChangePass : null, (r38 & 1024) != 0 ? r3.successColorAdd : null, (r38 & 2048) != 0 ? r3.errorScreen : null, (r38 & 4096) != 0 ? r3.progressBar : false, (r38 & 8192) != 0 ? r3.historyPoints : CollectionsKt.emptyList(), (r38 & 16384) != 0 ? r3.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r3.colony : null, (r38 & 65536) != 0 ? r3.countHistory : 1, (r38 & 131072) != 0 ? r3.noMoreResults : false, (r38 & 262144) != 0 ? r3.basesPromo : null, (r38 & 524288) != 0 ? mutableStateFlow.getValue().showBases : false);
        mutableStateFlow.setValue(copy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object showProgressBar(Continuation<? super Unit> continuation) {
        UserState copy;
        MutableStateFlow<UserState> mutableStateFlow = this._state;
        copy = r3.copy((r38 & 1) != 0 ? r3.loyaltyStatus : null, (r38 & 2) != 0 ? r3.userGeneral : null, (r38 & 4) != 0 ? r3.userAddresses : null, (r38 & 8) != 0 ? r3.validateMember : null, (r38 & 16) != 0 ? r3.favorites : null, (r38 & 32) != 0 ? r3.successRevocery : null, (r38 & 64) != 0 ? r3.responseChat : null, (r38 & 128) != 0 ? r3.success : null, (r38 & 256) != 0 ? r3.successDeleteUser : null, (r38 & 512) != 0 ? r3.successChangePass : null, (r38 & 1024) != 0 ? r3.successColorAdd : null, (r38 & 2048) != 0 ? r3.errorScreen : null, (r38 & 4096) != 0 ? r3.progressBar : true, (r38 & 8192) != 0 ? r3.historyPoints : null, (r38 & 16384) != 0 ? r3.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r3.colony : null, (r38 & 65536) != 0 ? r3.countHistory : 0, (r38 & 131072) != 0 ? r3.noMoreResults : false, (r38 & 262144) != 0 ? r3.basesPromo : null, (r38 & 524288) != 0 ? mutableStateFlow.getValue().showBases : false);
        mutableStateFlow.setValue(copy);
        Object delay = DelayKt.delay(500L, continuation);
        return delay == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? delay : Unit.INSTANCE;
    }

    public final void getBases(NavigationViewModel navigationViewModel) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UserViewModel$getBases$1(this, navigationViewModel, null), 3, null);
    }

    public final void cerrarBases() {
        UserState copy;
        MutableStateFlow<UserState> mutableStateFlow = this._state;
        copy = r3.copy((r38 & 1) != 0 ? r3.loyaltyStatus : null, (r38 & 2) != 0 ? r3.userGeneral : null, (r38 & 4) != 0 ? r3.userAddresses : null, (r38 & 8) != 0 ? r3.validateMember : null, (r38 & 16) != 0 ? r3.favorites : null, (r38 & 32) != 0 ? r3.successRevocery : null, (r38 & 64) != 0 ? r3.responseChat : null, (r38 & 128) != 0 ? r3.success : null, (r38 & 256) != 0 ? r3.successDeleteUser : null, (r38 & 512) != 0 ? r3.successChangePass : null, (r38 & 1024) != 0 ? r3.successColorAdd : null, (r38 & 2048) != 0 ? r3.errorScreen : null, (r38 & 4096) != 0 ? r3.progressBar : false, (r38 & 8192) != 0 ? r3.historyPoints : null, (r38 & 16384) != 0 ? r3.successRegisterLoyalty : null, (r38 & 32768) != 0 ? r3.colony : null, (r38 & 65536) != 0 ? r3.countHistory : 0, (r38 & 131072) != 0 ? r3.noMoreResults : false, (r38 & 262144) != 0 ? r3.basesPromo : "", (r38 & 524288) != 0 ? mutableStateFlow.getValue().showBases : false);
        mutableStateFlow.setValue(copy);
    }
}
