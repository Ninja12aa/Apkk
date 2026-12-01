package com.grupopakar.zapateriaspakarapp.viewmodel;

import androidx.compose.runtime.Composer;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NavigationViewModel.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b;\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bç\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0002\b\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0015\b\u0002\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0002\b\r\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0006HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0006HÆ\u0003J\t\u00107\u001a\u00020\u0006HÆ\u0003J\u001b\u00108\u001a\u000f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0002\b\rHÆ\u0003¢\u0006\u0002\u0010#J\t\u00109\u001a\u00020\u0006HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0006HÆ\u0003J\t\u0010<\u001a\u00020\u0006HÆ\u0003J\t\u0010=\u001a\u00020\u0006HÆ\u0003J\u000f\u0010>\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u000f\u0010?\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u001b\u0010@\u001a\u000f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0002\b\rHÆ\u0003¢\u0006\u0002\u0010#J\t\u0010A\u001a\u00020\u0006HÆ\u0003J\u000f\u0010B\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\t\u0010C\u001a\u00020\u0006HÆ\u0003Jî\u0001\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0002\b\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0015\b\u0002\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0002\b\r2\b\b\u0002\u0010\u0016\u001a\u00020\u00062\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010EJ\u0013\u0010F\u001a\u00020\u00062\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010H\u001a\u00020IHÖ\u0001J\t\u0010J\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u001fR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR \u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0002\b\r¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001fR\u0011\u0010\u0011\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001fR\u0011\u0010\u0012\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001fR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R \u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0002\b\r¢\u0006\n\n\u0002\u0010$\u001a\u0004\b-\u0010#R\u0011\u0010\u0016\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u001fR \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010+\"\u0004\b/\u00100R\u0011\u0010\u0018\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001f¨\u0006K"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/viewmodel/AppUiState;", "", "idUser", "", "nombreUser", "progressBar", "", "labelProgressBar", "isInitialized", "showBottomDialog", "contentBottomDialog", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "showDialog", LinkHeader.Parameters.Title, "showProgressBarDialog", "dismissOnBackPress", "dismissOnClickOutside", "onAccept", "onDismiss", "content", "isRefreshing", "onRefreshAction", "showPermissionApp", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZLkotlin/jvm/functions/Function2;ZLjava/lang/String;ZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Z)V", "getIdUser", "()Ljava/lang/String;", "getNombreUser", "getProgressBar", "()Z", "getLabelProgressBar", "getShowBottomDialog", "getContentBottomDialog", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "getShowDialog", "getTitle", "getShowProgressBarDialog", "getDismissOnBackPress", "getDismissOnClickOutside", "getOnAccept", "()Lkotlin/jvm/functions/Function0;", "getOnDismiss", "getContent", "getOnRefreshAction", "setOnRefreshAction", "(Lkotlin/jvm/functions/Function0;)V", "getShowPermissionApp", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZLkotlin/jvm/functions/Function2;ZLjava/lang/String;ZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Z)Lcom/grupopakar/zapateriaspakarapp/viewmodel/AppUiState;", "equals", "other", "hashCode", "", "toString", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AppUiState {
    public static final int $stable = 8;
    private final Function2<Composer, Integer, Unit> content;
    private final Function2<Composer, Integer, Unit> contentBottomDialog;
    private final boolean dismissOnBackPress;
    private final boolean dismissOnClickOutside;
    private final String idUser;
    private final boolean isInitialized;
    private final boolean isRefreshing;
    private final String labelProgressBar;
    private final String nombreUser;
    private final Function0<Unit> onAccept;
    private final Function0<Unit> onDismiss;
    private Function0<Unit> onRefreshAction;
    private final boolean progressBar;
    private final boolean showBottomDialog;
    private final boolean showDialog;
    private final boolean showPermissionApp;
    private final boolean showProgressBarDialog;
    private final String title;

    public AppUiState() {
        this(null, null, false, null, false, false, null, false, null, false, false, false, null, null, null, false, null, false, 262143, null);
    }

    /* renamed from: component1, reason: from getter */
    public final String getIdUser() {
        return this.idUser;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getShowProgressBarDialog() {
        return this.showProgressBarDialog;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getDismissOnBackPress() {
        return this.dismissOnBackPress;
    }

    /* renamed from: component12, reason: from getter */
    public final boolean getDismissOnClickOutside() {
        return this.dismissOnClickOutside;
    }

    public final Function0<Unit> component13() {
        return this.onAccept;
    }

    public final Function0<Unit> component14() {
        return this.onDismiss;
    }

    public final Function2<Composer, Integer, Unit> component15() {
        return this.content;
    }

    /* renamed from: component16, reason: from getter */
    public final boolean getIsRefreshing() {
        return this.isRefreshing;
    }

    public final Function0<Unit> component17() {
        return this.onRefreshAction;
    }

    /* renamed from: component18, reason: from getter */
    public final boolean getShowPermissionApp() {
        return this.showPermissionApp;
    }

    /* renamed from: component2, reason: from getter */
    public final String getNombreUser() {
        return this.nombreUser;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getProgressBar() {
        return this.progressBar;
    }

    /* renamed from: component4, reason: from getter */
    public final String getLabelProgressBar() {
        return this.labelProgressBar;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsInitialized() {
        return this.isInitialized;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getShowBottomDialog() {
        return this.showBottomDialog;
    }

    public final Function2<Composer, Integer, Unit> component7() {
        return this.contentBottomDialog;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getShowDialog() {
        return this.showDialog;
    }

    /* renamed from: component9, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final AppUiState copy(String idUser, String nombreUser, boolean progressBar, String labelProgressBar, boolean isInitialized, boolean showBottomDialog, Function2<? super Composer, ? super Integer, Unit> contentBottomDialog, boolean showDialog, String title, boolean showProgressBarDialog, boolean dismissOnBackPress, boolean dismissOnClickOutside, Function0<Unit> onAccept, Function0<Unit> onDismiss, Function2<? super Composer, ? super Integer, Unit> content, boolean isRefreshing, Function0<Unit> onRefreshAction, boolean showPermissionApp) {
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        Intrinsics.checkNotNullParameter(nombreUser, "nombreUser");
        Intrinsics.checkNotNullParameter(labelProgressBar, "labelProgressBar");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onAccept, "onAccept");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onRefreshAction, "onRefreshAction");
        return new AppUiState(idUser, nombreUser, progressBar, labelProgressBar, isInitialized, showBottomDialog, contentBottomDialog, showDialog, title, showProgressBarDialog, dismissOnBackPress, dismissOnClickOutside, onAccept, onDismiss, content, isRefreshing, onRefreshAction, showPermissionApp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppUiState)) {
            return false;
        }
        AppUiState appUiState = (AppUiState) other;
        return Intrinsics.areEqual(this.idUser, appUiState.idUser) && Intrinsics.areEqual(this.nombreUser, appUiState.nombreUser) && this.progressBar == appUiState.progressBar && Intrinsics.areEqual(this.labelProgressBar, appUiState.labelProgressBar) && this.isInitialized == appUiState.isInitialized && this.showBottomDialog == appUiState.showBottomDialog && Intrinsics.areEqual(this.contentBottomDialog, appUiState.contentBottomDialog) && this.showDialog == appUiState.showDialog && Intrinsics.areEqual(this.title, appUiState.title) && this.showProgressBarDialog == appUiState.showProgressBarDialog && this.dismissOnBackPress == appUiState.dismissOnBackPress && this.dismissOnClickOutside == appUiState.dismissOnClickOutside && Intrinsics.areEqual(this.onAccept, appUiState.onAccept) && Intrinsics.areEqual(this.onDismiss, appUiState.onDismiss) && Intrinsics.areEqual(this.content, appUiState.content) && this.isRefreshing == appUiState.isRefreshing && Intrinsics.areEqual(this.onRefreshAction, appUiState.onRefreshAction) && this.showPermissionApp == appUiState.showPermissionApp;
    }

    public int hashCode() {
        int hashCode = ((((((((((this.idUser.hashCode() * 31) + this.nombreUser.hashCode()) * 31) + Boolean.hashCode(this.progressBar)) * 31) + this.labelProgressBar.hashCode()) * 31) + Boolean.hashCode(this.isInitialized)) * 31) + Boolean.hashCode(this.showBottomDialog)) * 31;
        Function2<Composer, Integer, Unit> function2 = this.contentBottomDialog;
        int hashCode2 = (((((((((((((((hashCode + (function2 == null ? 0 : function2.hashCode())) * 31) + Boolean.hashCode(this.showDialog)) * 31) + this.title.hashCode()) * 31) + Boolean.hashCode(this.showProgressBarDialog)) * 31) + Boolean.hashCode(this.dismissOnBackPress)) * 31) + Boolean.hashCode(this.dismissOnClickOutside)) * 31) + this.onAccept.hashCode()) * 31) + this.onDismiss.hashCode()) * 31;
        Function2<Composer, Integer, Unit> function22 = this.content;
        return ((((((hashCode2 + (function22 != null ? function22.hashCode() : 0)) * 31) + Boolean.hashCode(this.isRefreshing)) * 31) + this.onRefreshAction.hashCode()) * 31) + Boolean.hashCode(this.showPermissionApp);
    }

    public String toString() {
        return "AppUiState(idUser=" + this.idUser + ", nombreUser=" + this.nombreUser + ", progressBar=" + this.progressBar + ", labelProgressBar=" + this.labelProgressBar + ", isInitialized=" + this.isInitialized + ", showBottomDialog=" + this.showBottomDialog + ", contentBottomDialog=" + this.contentBottomDialog + ", showDialog=" + this.showDialog + ", title=" + this.title + ", showProgressBarDialog=" + this.showProgressBarDialog + ", dismissOnBackPress=" + this.dismissOnBackPress + ", dismissOnClickOutside=" + this.dismissOnClickOutside + ", onAccept=" + this.onAccept + ", onDismiss=" + this.onDismiss + ", content=" + this.content + ", isRefreshing=" + this.isRefreshing + ", onRefreshAction=" + this.onRefreshAction + ", showPermissionApp=" + this.showPermissionApp + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AppUiState(String idUser, String nombreUser, boolean z, String labelProgressBar, boolean z2, boolean z3, Function2<? super Composer, ? super Integer, Unit> function2, boolean z4, String title, boolean z5, boolean z6, boolean z7, Function0<Unit> onAccept, Function0<Unit> onDismiss, Function2<? super Composer, ? super Integer, Unit> function22, boolean z8, Function0<Unit> onRefreshAction, boolean z9) {
        Intrinsics.checkNotNullParameter(idUser, "idUser");
        Intrinsics.checkNotNullParameter(nombreUser, "nombreUser");
        Intrinsics.checkNotNullParameter(labelProgressBar, "labelProgressBar");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onAccept, "onAccept");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onRefreshAction, "onRefreshAction");
        this.idUser = idUser;
        this.nombreUser = nombreUser;
        this.progressBar = z;
        this.labelProgressBar = labelProgressBar;
        this.isInitialized = z2;
        this.showBottomDialog = z3;
        this.contentBottomDialog = function2;
        this.showDialog = z4;
        this.title = title;
        this.showProgressBarDialog = z5;
        this.dismissOnBackPress = z6;
        this.dismissOnClickOutside = z7;
        this.onAccept = onAccept;
        this.onDismiss = onDismiss;
        this.content = function22;
        this.isRefreshing = z8;
        this.onRefreshAction = onRefreshAction;
        this.showPermissionApp = z9;
    }

    public /* synthetic */ AppUiState(String str, String str2, boolean z, String str3, boolean z2, boolean z3, Function2 function2, boolean z4, String str4, boolean z5, boolean z6, boolean z7, Function0 function0, Function0 function02, Function2 function22, boolean z8, Function0 function03, boolean z9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? false : z, (i & 8) == 0 ? str3 : "", (i & 16) != 0 ? false : z2, (i & 32) != 0 ? false : z3, (i & 64) != 0 ? null : function2, (i & 128) != 0 ? false : z4, (i & 256) != 0 ? Strings.lb_pedido : str4, (i & 512) != 0 ? false : z5, (i & 1024) != 0 ? true : z6, (i & 2048) == 0 ? z7 : true, (i & 4096) != 0 ? new Function0() { // from class: com.grupopakar.zapateriaspakarapp.viewmodel.AppUiState$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        } : function0, (i & 8192) != 0 ? new Function0() { // from class: com.grupopakar.zapateriaspakarapp.viewmodel.AppUiState$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        } : function02, (i & 16384) != 0 ? null : function22, (i & 32768) != 0 ? false : z8, (i & 65536) != 0 ? new Function0() { // from class: com.grupopakar.zapateriaspakarapp.viewmodel.AppUiState$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        } : function03, (i & 131072) != 0 ? false : z9);
    }

    public final String getIdUser() {
        return this.idUser;
    }

    public final String getNombreUser() {
        return this.nombreUser;
    }

    public final boolean getProgressBar() {
        return this.progressBar;
    }

    public final String getLabelProgressBar() {
        return this.labelProgressBar;
    }

    public final boolean isInitialized() {
        return this.isInitialized;
    }

    public final boolean getShowBottomDialog() {
        return this.showBottomDialog;
    }

    public final Function2<Composer, Integer, Unit> getContentBottomDialog() {
        return this.contentBottomDialog;
    }

    public final boolean getShowDialog() {
        return this.showDialog;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean getShowProgressBarDialog() {
        return this.showProgressBarDialog;
    }

    public final boolean getDismissOnBackPress() {
        return this.dismissOnBackPress;
    }

    public final boolean getDismissOnClickOutside() {
        return this.dismissOnClickOutside;
    }

    public final Function0<Unit> getOnAccept() {
        return this.onAccept;
    }

    public final Function0<Unit> getOnDismiss() {
        return this.onDismiss;
    }

    public final Function2<Composer, Integer, Unit> getContent() {
        return this.content;
    }

    public final boolean isRefreshing() {
        return this.isRefreshing;
    }

    public final Function0<Unit> getOnRefreshAction() {
        return this.onRefreshAction;
    }

    public final void setOnRefreshAction(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onRefreshAction = function0;
    }

    public final boolean getShowPermissionApp() {
        return this.showPermissionApp;
    }
}
