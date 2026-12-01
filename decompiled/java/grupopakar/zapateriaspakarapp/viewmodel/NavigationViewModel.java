package com.grupopakar.zapateriaspakarapp.viewmodel;

import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.google.firebase.messaging.Constants;
import com.grupopakar.zapateriaspakarapp.SharedConfiguration_androidKt;
import com.grupopakar.zapateriaspakarapp.enums.PermisssionRequiredType;
import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: NavigationViewModel.kt */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001aJ\u0018\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001aJ\u0018\u0010\u001c\u001a\u00020\u00162\b\b\u0002\u0010\u001d\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010\u001eJ\b\u0010\u001f\u001a\u00020\u0016H\u0002J\u0010\u0010 \u001a\u00020\u00162\b\b\u0002\u0010!\u001a\u00020\"J\u001e\u0010#\u001a\u00020\u00162\u0011\u0010$\u001a\r\u0012\u0004\u0012\u00020\u00160%¢\u0006\u0002\b&¢\u0006\u0002\u0010'J\u0006\u0010(\u001a\u00020\u0016Jf\u0010)\u001a\u00020\u00162\b\b\u0002\u0010*\u001a\u00020\u00182\b\b\u0002\u0010\u001c\u001a\u00020\"2\b\b\u0002\u0010+\u001a\u00020\"2\b\b\u0002\u0010,\u001a\u00020\"2\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00160%2\u000e\b\u0002\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00160%2\u0011\u0010$\u001a\r\u0012\u0004\u0012\u00020\u00160%¢\u0006\u0002\b&¢\u0006\u0002\u0010/J\u0006\u00100\u001a\u00020\u0016J\u0014\u00101\u001a\u00020\u00162\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00160%J>\u00103\u001a\u00020\u00162\u0006\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u0001072\u001c\u00108\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160:\u0012\u0006\u0012\u0004\u0018\u00010709H\u0086@¢\u0006\u0002\u0010;R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011¨\u0006<"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/AppUiState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "_snackbarMessage", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/SnackbarMessage;", "snackbarMessage", "Lkotlinx/coroutines/flow/SharedFlow;", "getSnackbarMessage", "()Lkotlinx/coroutines/flow/SharedFlow;", "_snackbarMessageDialog", "snackbarMessageDialog", "getSnackbarMessageDialog", "showMessage", "", NotificationCompat.CATEGORY_MESSAGE, "", "type", "Lcom/grupopakar/zapateriaspakarapp/enums/SnackbarType;", "showMessageDialog", "showProgressBar", Constants.ScionAnalytics.PARAM_LABEL, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hideProgressBar", "showProgressBarDialog", "boolean", "", "showBottomSheet", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;)V", "hideBottomSheet", "showDialog", LinkHeader.Parameters.Title, "dismissOnBackPress", "dismissOnClickOutside", "onAccept", "onDismiss", "(Ljava/lang/String;ZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "hideDialog", "onRefresh", "action", "validatePermission", "permission", "Lcom/grupopakar/zapateriaspakarapp/enums/PermisssionRequiredType;", "context", "", "onGranted", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lcom/grupopakar/zapateriaspakarapp/enums/PermisssionRequiredType;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class NavigationViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableSharedFlow<SnackbarMessage> _snackbarMessage;
    private final MutableSharedFlow<SnackbarMessage> _snackbarMessageDialog;
    private final MutableStateFlow<AppUiState> _uiState;
    private final SharedFlow<SnackbarMessage> snackbarMessage;
    private final SharedFlow<SnackbarMessage> snackbarMessageDialog;
    private final StateFlow<AppUiState> state;

    /* compiled from: NavigationViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PermisssionRequiredType.values().length];
            try {
                iArr[PermisssionRequiredType.CAMARA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PermisssionRequiredType.NOTIFICACIONES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public NavigationViewModel() {
        MutableStateFlow<AppUiState> MutableStateFlow = StateFlowKt.MutableStateFlow(new AppUiState(null, null, false, null, false, false, null, false, null, false, false, false, null, null, null, false, null, false, 262143, null));
        this._uiState = MutableStateFlow;
        this.state = MutableStateFlow;
        MutableSharedFlow<SnackbarMessage> MutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this._snackbarMessage = MutableSharedFlow$default;
        this.snackbarMessage = MutableSharedFlow$default;
        MutableSharedFlow<SnackbarMessage> MutableSharedFlow$default2 = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this._snackbarMessageDialog = MutableSharedFlow$default2;
        this.snackbarMessageDialog = MutableSharedFlow$default2;
    }

    public final StateFlow<AppUiState> getState() {
        return this.state;
    }

    public final SharedFlow<SnackbarMessage> getSnackbarMessage() {
        return this.snackbarMessage;
    }

    public final SharedFlow<SnackbarMessage> getSnackbarMessageDialog() {
        return this.snackbarMessageDialog;
    }

    public static /* synthetic */ void showMessage$default(NavigationViewModel navigationViewModel, String str, SnackbarType snackbarType, int i, Object obj) {
        if ((i & 2) != 0) {
            snackbarType = SnackbarType.INFO;
        }
        navigationViewModel.showMessage(str, snackbarType);
    }

    public final void showMessage(String msg, SnackbarType type) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(type, "type");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new NavigationViewModel$showMessage$1(this, msg, type, null), 3, null);
    }

    public static /* synthetic */ void showMessageDialog$default(NavigationViewModel navigationViewModel, String str, SnackbarType snackbarType, int i, Object obj) {
        if ((i & 2) != 0) {
            snackbarType = SnackbarType.INFO;
        }
        navigationViewModel.showMessageDialog(str, snackbarType);
    }

    public final void showMessageDialog(String msg, SnackbarType type) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(type, "type");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new NavigationViewModel$showMessageDialog$1(this, msg, type, null), 3, null);
    }

    static /* synthetic */ Object showProgressBar$default(NavigationViewModel navigationViewModel, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        return navigationViewModel.showProgressBar(str, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object showProgressBar(String str, Continuation<? super Unit> continuation) {
        AppUiState value;
        AppUiState copy;
        MutableStateFlow<AppUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            copy = r3.copy((r36 & 1) != 0 ? r3.idUser : null, (r36 & 2) != 0 ? r3.nombreUser : null, (r36 & 4) != 0 ? r3.progressBar : true, (r36 & 8) != 0 ? r3.labelProgressBar : str, (r36 & 16) != 0 ? r3.isInitialized : false, (r36 & 32) != 0 ? r3.showBottomDialog : false, (r36 & 64) != 0 ? r3.contentBottomDialog : null, (r36 & 128) != 0 ? r3.showDialog : false, (r36 & 256) != 0 ? r3.title : null, (r36 & 512) != 0 ? r3.showProgressBarDialog : false, (r36 & 1024) != 0 ? r3.dismissOnBackPress : false, (r36 & 2048) != 0 ? r3.dismissOnClickOutside : false, (r36 & 4096) != 0 ? r3.onAccept : null, (r36 & 8192) != 0 ? r3.onDismiss : null, (r36 & 16384) != 0 ? r3.content : null, (r36 & 32768) != 0 ? r3.isRefreshing : false, (r36 & 65536) != 0 ? r3.onRefreshAction : null, (r36 & 131072) != 0 ? value.showPermissionApp : false);
        } while (!mutableStateFlow.compareAndSet(value, copy));
        Object delay = DelayKt.delay(1000L, continuation);
        return delay == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? delay : Unit.INSTANCE;
    }

    private final void hideProgressBar() {
        AppUiState value;
        AppUiState copy;
        MutableStateFlow<AppUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            copy = r3.copy((r36 & 1) != 0 ? r3.idUser : null, (r36 & 2) != 0 ? r3.nombreUser : null, (r36 & 4) != 0 ? r3.progressBar : false, (r36 & 8) != 0 ? r3.labelProgressBar : "", (r36 & 16) != 0 ? r3.isInitialized : false, (r36 & 32) != 0 ? r3.showBottomDialog : false, (r36 & 64) != 0 ? r3.contentBottomDialog : null, (r36 & 128) != 0 ? r3.showDialog : false, (r36 & 256) != 0 ? r3.title : null, (r36 & 512) != 0 ? r3.showProgressBarDialog : false, (r36 & 1024) != 0 ? r3.dismissOnBackPress : false, (r36 & 2048) != 0 ? r3.dismissOnClickOutside : false, (r36 & 4096) != 0 ? r3.onAccept : null, (r36 & 8192) != 0 ? r3.onDismiss : null, (r36 & 16384) != 0 ? r3.content : null, (r36 & 32768) != 0 ? r3.isRefreshing : false, (r36 & 65536) != 0 ? r3.onRefreshAction : null, (r36 & 131072) != 0 ? value.showPermissionApp : false);
        } while (!mutableStateFlow.compareAndSet(value, copy));
    }

    public static /* synthetic */ void showProgressBarDialog$default(NavigationViewModel navigationViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        navigationViewModel.showProgressBarDialog(z);
    }

    public final void showProgressBarDialog(boolean r25) {
        AppUiState value;
        AppUiState copy;
        MutableStateFlow<AppUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            copy = r3.copy((r36 & 1) != 0 ? r3.idUser : null, (r36 & 2) != 0 ? r3.nombreUser : null, (r36 & 4) != 0 ? r3.progressBar : false, (r36 & 8) != 0 ? r3.labelProgressBar : null, (r36 & 16) != 0 ? r3.isInitialized : false, (r36 & 32) != 0 ? r3.showBottomDialog : false, (r36 & 64) != 0 ? r3.contentBottomDialog : null, (r36 & 128) != 0 ? r3.showDialog : false, (r36 & 256) != 0 ? r3.title : null, (r36 & 512) != 0 ? r3.showProgressBarDialog : r25, (r36 & 1024) != 0 ? r3.dismissOnBackPress : false, (r36 & 2048) != 0 ? r3.dismissOnClickOutside : false, (r36 & 4096) != 0 ? r3.onAccept : null, (r36 & 8192) != 0 ? r3.onDismiss : null, (r36 & 16384) != 0 ? r3.content : null, (r36 & 32768) != 0 ? r3.isRefreshing : false, (r36 & 65536) != 0 ? r3.onRefreshAction : null, (r36 & 131072) != 0 ? value.showPermissionApp : false);
        } while (!mutableStateFlow.compareAndSet(value, copy));
    }

    public final void showBottomSheet(Function2<? super Composer, ? super Integer, Unit> content) {
        AppUiState copy;
        Intrinsics.checkNotNullParameter(content, "content");
        MutableStateFlow<AppUiState> mutableStateFlow = this._uiState;
        while (true) {
            AppUiState value = mutableStateFlow.getValue();
            MutableStateFlow<AppUiState> mutableStateFlow2 = mutableStateFlow;
            copy = r1.copy((r36 & 1) != 0 ? r1.idUser : null, (r36 & 2) != 0 ? r1.nombreUser : null, (r36 & 4) != 0 ? r1.progressBar : false, (r36 & 8) != 0 ? r1.labelProgressBar : null, (r36 & 16) != 0 ? r1.isInitialized : false, (r36 & 32) != 0 ? r1.showBottomDialog : true, (r36 & 64) != 0 ? r1.contentBottomDialog : content, (r36 & 128) != 0 ? r1.showDialog : false, (r36 & 256) != 0 ? r1.title : null, (r36 & 512) != 0 ? r1.showProgressBarDialog : false, (r36 & 1024) != 0 ? r1.dismissOnBackPress : false, (r36 & 2048) != 0 ? r1.dismissOnClickOutside : false, (r36 & 4096) != 0 ? r1.onAccept : null, (r36 & 8192) != 0 ? r1.onDismiss : null, (r36 & 16384) != 0 ? r1.content : null, (r36 & 32768) != 0 ? r1.isRefreshing : false, (r36 & 65536) != 0 ? r1.onRefreshAction : null, (r36 & 131072) != 0 ? value.showPermissionApp : false);
            if (mutableStateFlow2.compareAndSet(value, copy)) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void hideBottomSheet() {
        AppUiState value;
        AppUiState copy;
        MutableStateFlow<AppUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            copy = r3.copy((r36 & 1) != 0 ? r3.idUser : null, (r36 & 2) != 0 ? r3.nombreUser : null, (r36 & 4) != 0 ? r3.progressBar : false, (r36 & 8) != 0 ? r3.labelProgressBar : null, (r36 & 16) != 0 ? r3.isInitialized : false, (r36 & 32) != 0 ? r3.showBottomDialog : false, (r36 & 64) != 0 ? r3.contentBottomDialog : null, (r36 & 128) != 0 ? r3.showDialog : false, (r36 & 256) != 0 ? r3.title : null, (r36 & 512) != 0 ? r3.showProgressBarDialog : false, (r36 & 1024) != 0 ? r3.dismissOnBackPress : false, (r36 & 2048) != 0 ? r3.dismissOnClickOutside : false, (r36 & 4096) != 0 ? r3.onAccept : null, (r36 & 8192) != 0 ? r3.onDismiss : null, (r36 & 16384) != 0 ? r3.content : null, (r36 & 32768) != 0 ? r3.isRefreshing : false, (r36 & 65536) != 0 ? r3.onRefreshAction : null, (r36 & 131072) != 0 ? value.showPermissionApp : false);
        } while (!mutableStateFlow.compareAndSet(value, copy));
    }

    public static /* synthetic */ void showDialog$default(final NavigationViewModel navigationViewModel, String str, boolean z, boolean z2, boolean z3, Function0 function0, Function0 function02, Function2 function2, int i, Object obj) {
        navigationViewModel.showDialog((i & 1) != 0 ? Strings.lb_pedido : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? true : z2, (i & 8) != 0 ? true : z3, (i & 16) != 0 ? new Function0() { // from class: com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        } : function0, (i & 32) != 0 ? new Function0() { // from class: com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit showDialog$lambda$6;
                showDialog$lambda$6 = NavigationViewModel.showDialog$lambda$6(NavigationViewModel.this);
                return showDialog$lambda$6;
            }
        } : function02, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDialog$lambda$6(NavigationViewModel navigationViewModel) {
        navigationViewModel.hideDialog();
        return Unit.INSTANCE;
    }

    public final void showDialog(String title, boolean showProgressBar, boolean dismissOnBackPress, boolean dismissOnClickOutside, Function0<Unit> onAccept, Function0<Unit> onDismiss, Function2<? super Composer, ? super Integer, Unit> content) {
        AppUiState copy;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onAccept, "onAccept");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(content, "content");
        MutableStateFlow<AppUiState> mutableStateFlow = this._uiState;
        while (true) {
            AppUiState value = mutableStateFlow.getValue();
            MutableStateFlow<AppUiState> mutableStateFlow2 = mutableStateFlow;
            copy = r1.copy((r36 & 1) != 0 ? r1.idUser : null, (r36 & 2) != 0 ? r1.nombreUser : null, (r36 & 4) != 0 ? r1.progressBar : false, (r36 & 8) != 0 ? r1.labelProgressBar : null, (r36 & 16) != 0 ? r1.isInitialized : false, (r36 & 32) != 0 ? r1.showBottomDialog : false, (r36 & 64) != 0 ? r1.contentBottomDialog : null, (r36 & 128) != 0 ? r1.showDialog : true, (r36 & 256) != 0 ? r1.title : title, (r36 & 512) != 0 ? r1.showProgressBarDialog : showProgressBar, (r36 & 1024) != 0 ? r1.dismissOnBackPress : dismissOnBackPress, (r36 & 2048) != 0 ? r1.dismissOnClickOutside : dismissOnClickOutside, (r36 & 4096) != 0 ? r1.onAccept : onAccept, (r36 & 8192) != 0 ? r1.onDismiss : onDismiss, (r36 & 16384) != 0 ? r1.content : content, (r36 & 32768) != 0 ? r1.isRefreshing : false, (r36 & 65536) != 0 ? r1.onRefreshAction : null, (r36 & 131072) != 0 ? value.showPermissionApp : false);
            if (mutableStateFlow2.compareAndSet(value, copy)) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void hideDialog() {
        AppUiState value;
        AppUiState copy;
        MutableStateFlow<AppUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            copy = r3.copy((r36 & 1) != 0 ? r3.idUser : null, (r36 & 2) != 0 ? r3.nombreUser : null, (r36 & 4) != 0 ? r3.progressBar : false, (r36 & 8) != 0 ? r3.labelProgressBar : null, (r36 & 16) != 0 ? r3.isInitialized : false, (r36 & 32) != 0 ? r3.showBottomDialog : false, (r36 & 64) != 0 ? r3.contentBottomDialog : null, (r36 & 128) != 0 ? r3.showDialog : false, (r36 & 256) != 0 ? r3.title : null, (r36 & 512) != 0 ? r3.showProgressBarDialog : false, (r36 & 1024) != 0 ? r3.dismissOnBackPress : false, (r36 & 2048) != 0 ? r3.dismissOnClickOutside : false, (r36 & 4096) != 0 ? r3.onAccept : null, (r36 & 8192) != 0 ? r3.onDismiss : null, (r36 & 16384) != 0 ? r3.content : null, (r36 & 32768) != 0 ? r3.isRefreshing : false, (r36 & 65536) != 0 ? r3.onRefreshAction : null, (r36 & 131072) != 0 ? value.showPermissionApp : false);
        } while (!mutableStateFlow.compareAndSet(value, copy));
    }

    public final void onRefresh(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (this._uiState.getValue().isRefreshing()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new NavigationViewModel$onRefresh$1(this, action, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object validatePermission(final PermisssionRequiredType permisssionRequiredType, final Object obj, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Unit> continuation) {
        NavigationViewModel$validatePermission$1 navigationViewModel$validatePermission$1;
        int i;
        boolean booleanValue;
        if (continuation instanceof NavigationViewModel$validatePermission$1) {
            navigationViewModel$validatePermission$1 = (NavigationViewModel$validatePermission$1) continuation;
            if ((navigationViewModel$validatePermission$1.label & Integer.MIN_VALUE) != 0) {
                navigationViewModel$validatePermission$1.label -= Integer.MIN_VALUE;
                Object obj2 = navigationViewModel$validatePermission$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = navigationViewModel$validatePermission$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    int i2 = WhenMappings.$EnumSwitchMapping$0[permisssionRequiredType.ordinal()];
                    if (i2 == 1) {
                        navigationViewModel$validatePermission$1.L$0 = permisssionRequiredType;
                        navigationViewModel$validatePermission$1.L$1 = obj;
                        navigationViewModel$validatePermission$1.L$2 = function1;
                        navigationViewModel$validatePermission$1.label = 1;
                        obj2 = SharedConfiguration_androidKt.requestCameraPermission(obj, navigationViewModel$validatePermission$1);
                        if (obj2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        booleanValue = ((Boolean) obj2).booleanValue();
                    } else {
                        if (i2 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        navigationViewModel$validatePermission$1.L$0 = permisssionRequiredType;
                        navigationViewModel$validatePermission$1.L$1 = obj;
                        navigationViewModel$validatePermission$1.L$2 = function1;
                        navigationViewModel$validatePermission$1.label = 2;
                        obj2 = SharedConfiguration_androidKt.requestNotificationPermission(obj, navigationViewModel$validatePermission$1);
                        if (obj2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        booleanValue = ((Boolean) obj2).booleanValue();
                    }
                } else if (i == 1) {
                    function1 = (Function1) navigationViewModel$validatePermission$1.L$2;
                    obj = navigationViewModel$validatePermission$1.L$1;
                    permisssionRequiredType = (PermisssionRequiredType) navigationViewModel$validatePermission$1.L$0;
                    ResultKt.throwOnFailure(obj2);
                    booleanValue = ((Boolean) obj2).booleanValue();
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        boolean z = navigationViewModel$validatePermission$1.Z$0;
                        Object obj3 = navigationViewModel$validatePermission$1.L$1;
                        ResultKt.throwOnFailure(obj2);
                        return Unit.INSTANCE;
                    }
                    function1 = (Function1) navigationViewModel$validatePermission$1.L$2;
                    obj = navigationViewModel$validatePermission$1.L$1;
                    permisssionRequiredType = (PermisssionRequiredType) navigationViewModel$validatePermission$1.L$0;
                    ResultKt.throwOnFailure(obj2);
                    booleanValue = ((Boolean) obj2).booleanValue();
                }
                if (!booleanValue) {
                    navigationViewModel$validatePermission$1.L$0 = SpillingKt.nullOutSpilledVariable(permisssionRequiredType);
                    navigationViewModel$validatePermission$1.L$1 = SpillingKt.nullOutSpilledVariable(obj);
                    navigationViewModel$validatePermission$1.L$2 = SpillingKt.nullOutSpilledVariable(function1);
                    navigationViewModel$validatePermission$1.Z$0 = booleanValue;
                    navigationViewModel$validatePermission$1.label = 3;
                    if (function1.invoke(navigationViewModel$validatePermission$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                showDialog$default(this, permisssionRequiredType.getTitle(), false, false, false, new Function0() { // from class: com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit validatePermission$lambda$9;
                        validatePermission$lambda$9 = NavigationViewModel.validatePermission$lambda$9(NavigationViewModel.this, obj);
                        return validatePermission$lambda$9;
                    }
                }, null, ComposableLambdaKt.composableLambdaInstance(1588477373, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj4, Object obj5) {
                        Unit validatePermission$lambda$10;
                        validatePermission$lambda$10 = NavigationViewModel.validatePermission$lambda$10(PermisssionRequiredType.this, (Composer) obj4, ((Integer) obj5).intValue());
                        return validatePermission$lambda$10;
                    }
                }), 46, null);
                return Unit.INSTANCE;
            }
        }
        navigationViewModel$validatePermission$1 = new NavigationViewModel$validatePermission$1(this, continuation);
        Object obj22 = navigationViewModel$validatePermission$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = navigationViewModel$validatePermission$1.label;
        if (i != 0) {
        }
        if (!booleanValue) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit validatePermission$lambda$9(NavigationViewModel navigationViewModel, Object obj) {
        navigationViewModel.hideDialog();
        SharedConfiguration_androidKt.showPermissionApp(obj);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit validatePermission$lambda$10(PermisssionRequiredType permisssionRequiredType, Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1588477373, i, -1, "com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel.validatePermission.<anonymous> (NavigationViewModel.kt:128)");
            }
            TextKt.m2803Text4IGK_g(permisssionRequiredType.getContent(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
