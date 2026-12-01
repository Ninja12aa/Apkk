package com.grupopakar.zapateriaspakarapp.viewmodel;

import androidx.compose.ui.platform.ClipboardManager;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.google.android.gms.common.internal.ImagesContract;
import com.grupopakar.zapateriaspakarapp.repository.PurchaseRegistrationRepository;
import com.grupopakar.zapateriaspakarapp.services.PurchaseRegistrationService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: PurchaseViewModel.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u001e\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015JA\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00122!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u000e0\u00192\u0006\u0010\u001d\u001a\u00020\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/viewmodel/PurchaseViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "access", "Lcom/grupopakar/zapateriaspakarapp/repository/PurchaseRegistrationRepository;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/PurchaseState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "recoveryPurchaseData", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "idOrder", "", "addAppreciation", "valoration", "", "navigateEstafetaURL", "guia", "navigateWebView", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", ImagesContract.URL, "clipboardManager", "Landroidx/compose/ui/platform/ClipboardManager;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PurchaseViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<PurchaseState> _state;
    private final PurchaseRegistrationRepository access = new PurchaseRegistrationRepository(new PurchaseRegistrationService());
    private final StateFlow<PurchaseState> state;

    public PurchaseViewModel() {
        MutableStateFlow<PurchaseState> MutableStateFlow = StateFlowKt.MutableStateFlow(new PurchaseState(null, null, 3, null));
        this._state = MutableStateFlow;
        this.state = MutableStateFlow;
    }

    public final StateFlow<PurchaseState> getState() {
        return this.state;
    }

    public final void recoveryPurchaseData(NavigationViewModel navigationViewModel, String idOrder) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new PurchaseViewModel$recoveryPurchaseData$1(this, idOrder, navigationViewModel, null), 3, null);
    }

    public final void addAppreciation(NavigationViewModel navigationViewModel, String idOrder, int valoration) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(idOrder, "idOrder");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new PurchaseViewModel$addAppreciation$1(this, idOrder, valoration, navigationViewModel, null), 3, null);
    }

    public final void navigateEstafetaURL(NavigationViewModel navigationViewModel, String guia, Function1<? super String, Unit> navigateWebView, ClipboardManager clipboardManager) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(guia, "guia");
        Intrinsics.checkNotNullParameter(navigateWebView, "navigateWebView");
        Intrinsics.checkNotNullParameter(clipboardManager, "clipboardManager");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new PurchaseViewModel$navigateEstafetaURL$1(navigationViewModel, clipboardManager, guia, navigateWebView, null), 3, null);
    }
}
