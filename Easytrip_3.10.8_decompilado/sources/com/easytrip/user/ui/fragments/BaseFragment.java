package com.easytrip.user.ui.fragments;

import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.NavDirections;
import androidx.navigation.fragment.FragmentKt;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.WhichButton;
import com.afollestad.materialdialogs.actions.DialogActionExtKt;
import com.easytrip.user.R;
import com.easytrip.user.core.ExtensionFunctionsKt;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.ui.activities.OnboardingActivity;
import com.easytrip.user.ui.activities.TermsAndConditionsUpdatedActivity;
import com.easytrip.user.ui.customViews.customSheet.CustomAliasSheet;
import com.easytrip.user.ui.customViews.customSheet.CustomGenericTooltipSheet;
import com.easytrip.user.ui.customViews.customSheet.CustomGenericTooltipSheetInstalattion;
import com.easytrip.user.ui.customViews.customSheet.CustomSheet;
import com.easytrip.user.ui.customViews.customSheet.CustomSheetDigitalTag;
import com.easytrip.user.ui.customViews.customSheet.CustomSheetRechargeConfigMenu;
import com.easytrip.user.ui.customViews.customSheet.CustomSheetTooltipCreditCard;
import com.easytrip.user.ui.customViews.customSheet.CustomSheetTooltipOrderNumber;
import com.easytrip.user.ui.customViews.customSheet.CustomSheetTooltipRFC;
import com.easytrip.user.ui.customViews.customSheet.CustomSheetTooltipRechargeConfigInfo;
import com.easytrip.user.ui.customViews.customSheet.CustomSheetTooltipRechargeTypesInfo;
import com.easytrip.user.ui.customViews.customSheet.CustomSheetTooltipYearMonth;
import com.easytrip.user.ui.customViews.customSheet.CustomSheetTwoOptionsMenu;
import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.ktx.ParametersBuilder;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.maxkeppeler.sheets.options.DisplayMode;
import com.maxkeppeler.sheets.options.Option;
import com.maxkeppeler.sheets.options.OptionsSheet;
import de.mateware.snacky.Snacky;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseFragment.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b.\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\b\u0010\n\u001a\u00020\u000bH\u0016J\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eJ4\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016J\u000e\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0006J\u000e\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0006J\u000e\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u0006J\"\u0010\u001c\u001a\u00020\u000b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00162\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016J\u0006\u0010\u001f\u001a\u00020\u000bJf\u0010 \u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00162\u0006\u0010#\u001a\u00020\u00062\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00162\u0006\u0010%\u001a\u00020\u00062\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00162\u0006\u0010'\u001a\u00020\u00062\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016J\u0006\u0010)\u001a\u00020\u000bJ\u0006\u0010*\u001a\u00020\u000bJ\u0006\u0010+\u001a\u00020\u000bJ\u0006\u0010,\u001a\u00020\u000bJ\u0006\u0010-\u001a\u00020\u000bJ\u0006\u0010.\u001a\u00020\u000bJ\u0006\u0010/\u001a\u00020\u000bJ2\u00100\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u00062\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00162\u0006\u00103\u001a\u00020\u00062\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016J\u001c\u00105\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016J$\u00106\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016J$\u00107\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016J$\u00108\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016J$\u00109\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016J\u0016\u0010:\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006J\u001e\u0010:\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u0006J$\u0010<\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016J$\u0010=\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016J\u001e\u0010>\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u0006J2\u0010?\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00162\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016J\u000e\u0010A\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0006J\u000e\u0010B\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0006J\u000e\u0010C\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0006R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/easytrip/user/ui/fragments/BaseFragment;", "Landroidx/fragment/app/Fragment;", "()V", "snacky", "Lcom/google/android/material/snackbar/Snackbar;", "getErrorMessageFromResource", "", "resource", "Lcom/easytrip/user/core/util/Resource;", "", "onDestroyView", "", "safeNav", "navDirections", "Landroidx/navigation/NavDirections;", "showAlertCustomize", "title", "message", "labelPositiveButton", "", "labelNegativeButton", "onSend", "Lkotlin/Function0;", "showBottomSheetDigitalTag", "tagPan", "showBottomSheetGenericTooltip", "showBottomSheetGenericTooltipInstalattion", "imageUrl", "showBottomSheetRechargeConfigMenu", "actionRechargeConfig", "actionCancelRechargeConfig", "showBottomSheetTagAlias", "showBottomSheetTagMenu", "firstTitleOptions", "firstActionOptions", "secondTitleOptions", "secondActionOptions", "thirdTitleOptions", "thirdActionOptions", "fourthTitleOptions", "fourthActionOptions", "showBottomSheetTagNumber", "showBottomSheetTooltipCVV", "showBottomSheetTooltipOrderNumber", "showBottomSheetTooltipRFC", "showBottomSheetTooltipRechargeConfigInfo", "showBottomSheetTooltipRechargeTypesInfo", "showBottomSheetTooltipYearMonth", "showBottomSheetTwoOptionsMenu", "firstMessage", "firstAction", "secondMessage", "secondAction", "showConfirmDialog", "showConfirmTitleDialog", "showConfirmTitleDialogButtons", "showConfirmTitleDialogCancel", "showConfirmTitleDialogDelete", "showConfirmTitleDialogInfo", "messageButton", "showConfirmTitleDialogOneAction", "showConfirmTitleDialogStore", "showConfirmTitleDialogSucessBillAutomatic", "showConfirmTitleDialogWithCancelAction", "onCancel", "showError", "showSoftError", "showSuccess", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class BaseFragment extends Fragment {
    private Snackbar snacky;

    public final void showError(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ExtensionFunctionsKt.hideKeyboard(this);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Snacky.builder().setActivity(activity).setText(message).setDuration(10000).setActionText("OK").error().show();
        }
    }

    public final void showSuccess(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ExtensionFunctionsKt.hideKeyboard(this);
            Snacky.builder().setActivity(activity).setText(message).setDuration(4500).success().show();
        }
    }

    public final void showSoftError(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ExtensionFunctionsKt.hideKeyboard(this);
            Snackbar info = Snacky.builder().setActivity(activity).setBackgroundColor(ContextCompat.getColor(activity, R.color.colorBannerSoftError)).setDuration(JosStatusCodes.RTN_CODE_COMMON_ERROR).setText(message).info();
            this.snacky = info;
            if (info != null) {
                info.show();
            }
        }
    }

    public final void showConfirmDialog(String message, final Function0<Unit> onSend) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(onSend, "onSend");
        Context context = getContext();
        if (context != null) {
            final MaterialDialog materialDialog = new MaterialDialog(context, null, 2, null);
            MaterialDialog.message$default(materialDialog, null, message, null, 5, null);
            DialogActionExtKt.getActionButton(MaterialDialog.positiveButton$default(materialDialog, Integer.valueOf(R.string.confirm_dialog_accept), null, new Function1<MaterialDialog, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showConfirmDialog$1$1$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MaterialDialog materialDialog2) {
                    invoke2(materialDialog2);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(MaterialDialog it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    onSend.invoke();
                }
            }, 2, null), WhichButton.POSITIVE).updateTextColor(materialDialog.getContext().getColor(R.color.colorSpecial));
            DialogActionExtKt.getActionButton(MaterialDialog.negativeButton$default(materialDialog, Integer.valueOf(R.string.confirm_dialog_cancel), null, new Function1<MaterialDialog, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showConfirmDialog$1$1$2
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MaterialDialog materialDialog2) {
                    invoke2(materialDialog2);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(MaterialDialog it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    MaterialDialog.this.cancel();
                }
            }, 2, null), WhichButton.NEGATIVE).updateTextColor(materialDialog.getContext().getColor(R.color.colorSpecial));
            materialDialog.show();
        }
    }

    public final void showConfirmTitleDialogButtons(String title, String message, final Function0<Unit> onSend) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(onSend, "onSend");
        Context context = getContext();
        if (context != null) {
            final MaterialDialog materialDialog = new MaterialDialog(context, null, 2, null);
            MaterialDialog.title$default(materialDialog, null, title, 1, null);
            MaterialDialog.message$default(materialDialog, null, message, null, 5, null);
            DialogActionExtKt.getActionButton(MaterialDialog.positiveButton$default(materialDialog, Integer.valueOf(R.string.confirm_dialog_accept), null, new Function1<MaterialDialog, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showConfirmTitleDialogButtons$1$1$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MaterialDialog materialDialog2) {
                    invoke2(materialDialog2);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(MaterialDialog it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    onSend.invoke();
                }
            }, 2, null), WhichButton.POSITIVE).updateTextColor(materialDialog.getContext().getColor(R.color.colorSpecial));
            DialogActionExtKt.getActionButton(MaterialDialog.negativeButton$default(materialDialog, Integer.valueOf(R.string.confirm_dialog_cancel), null, new Function1<MaterialDialog, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showConfirmTitleDialogButtons$1$1$2
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MaterialDialog materialDialog2) {
                    invoke2(materialDialog2);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(MaterialDialog it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    MaterialDialog.this.cancel();
                }
            }, 2, null), WhichButton.NEGATIVE).updateTextColor(materialDialog.getContext().getColor(R.color.colorSpecial));
            materialDialog.show();
        }
    }

    public final void showConfirmTitleDialog(String title, String message, final Function0<Unit> onSend) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(onSend, "onSend");
        Context context = getContext();
        if (context != null) {
            final MaterialDialog materialDialog = new MaterialDialog(context, null, 2, null);
            MaterialDialog.title$default(materialDialog, null, title, 1, null);
            MaterialDialog.message$default(materialDialog, null, message, null, 5, null);
            DialogActionExtKt.getActionButton(MaterialDialog.positiveButton$default(materialDialog, Integer.valueOf(R.string.confirm_dialog_accept), null, new Function1<MaterialDialog, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showConfirmTitleDialog$1$1$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MaterialDialog materialDialog2) {
                    invoke2(materialDialog2);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(MaterialDialog it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    onSend.invoke();
                }
            }, 2, null), WhichButton.POSITIVE).updateTextColor(materialDialog.getContext().getColor(R.color.colorSpecial));
            DialogActionExtKt.getActionButton(MaterialDialog.negativeButton$default(materialDialog, Integer.valueOf(R.string.confirm_dialog_cancel), null, new Function1<MaterialDialog, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showConfirmTitleDialog$1$1$2
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MaterialDialog materialDialog2) {
                    invoke2(materialDialog2);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(MaterialDialog it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    MaterialDialog.this.cancel();
                }
            }, 2, null), WhichButton.NEGATIVE).updateTextColor(materialDialog.getContext().getColor(R.color.colorSpecial));
            materialDialog.show();
        }
    }

    public final void showConfirmTitleDialogWithCancelAction(String title, String message, final Function0<Unit> onSend, final Function0<Unit> onCancel) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(onSend, "onSend");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Context context = getContext();
        if (context != null) {
            MaterialDialog materialDialog = new MaterialDialog(context, null, 2, null);
            MaterialDialog.title$default(materialDialog, null, title, 1, null);
            MaterialDialog.message$default(materialDialog, null, message, null, 5, null);
            DialogActionExtKt.getActionButton(MaterialDialog.positiveButton$default(materialDialog, Integer.valueOf(R.string.confirm_dialog_accept), null, new Function1<MaterialDialog, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showConfirmTitleDialogWithCancelAction$1$1$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MaterialDialog materialDialog2) {
                    invoke2(materialDialog2);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(MaterialDialog it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    onSend.invoke();
                }
            }, 2, null), WhichButton.POSITIVE).updateTextColor(materialDialog.getContext().getColor(R.color.colorSpecial));
            DialogActionExtKt.getActionButton(MaterialDialog.negativeButton$default(materialDialog, Integer.valueOf(R.string.confirm_dialog_cancel), null, new Function1<MaterialDialog, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showConfirmTitleDialogWithCancelAction$1$1$2
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MaterialDialog materialDialog2) {
                    invoke2(materialDialog2);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(MaterialDialog it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    onCancel.invoke();
                }
            }, 2, null), WhichButton.NEGATIVE).updateTextColor(materialDialog.getContext().getColor(R.color.colorSpecial));
            materialDialog.show();
        }
    }

    public final void showConfirmTitleDialogInfo(String title, String message) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Context context = getContext();
        if (context != null) {
            MaterialDialog materialDialog = new MaterialDialog(context, null, 2, null);
            MaterialDialog.title$default(materialDialog, null, title, 1, null);
            MaterialDialog.message$default(materialDialog, null, message, null, 5, null);
            DialogActionExtKt.getActionButton(MaterialDialog.positiveButton$default(materialDialog, Integer.valueOf(R.string.confirm_dialog_accept), null, new Function1<MaterialDialog, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showConfirmTitleDialogInfo$1$1$1
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(MaterialDialog it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MaterialDialog materialDialog2) {
                    invoke2(materialDialog2);
                    return Unit.INSTANCE;
                }
            }, 2, null), WhichButton.POSITIVE).updateTextColor(materialDialog.getContext().getColor(R.color.colorSpecial));
            materialDialog.show();
        }
    }

    public final void showConfirmTitleDialogInfo(String title, String message, String messageButton) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(messageButton, "messageButton");
        Context context = getContext();
        if (context != null) {
            MaterialDialog materialDialog = new MaterialDialog(context, null, 2, null);
            MaterialDialog.title$default(materialDialog, null, title, 1, null);
            MaterialDialog.message$default(materialDialog, null, message, null, 5, null);
            DialogActionExtKt.getActionButton(MaterialDialog.positiveButton$default(materialDialog, null, messageButton, new Function1<MaterialDialog, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showConfirmTitleDialogInfo$2$1$1
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(MaterialDialog it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MaterialDialog materialDialog2) {
                    invoke2(materialDialog2);
                    return Unit.INSTANCE;
                }
            }, 1, null), WhichButton.POSITIVE).updateTextColor(materialDialog.getContext().getColor(R.color.colorSpecial));
            materialDialog.show();
        }
    }

    public final void showConfirmTitleDialogOneAction(String title, String message, final Function0<Unit> onSend) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(onSend, "onSend");
        Context context = getContext();
        if (context != null) {
            MaterialDialog materialDialog = new MaterialDialog(context, null, 2, null);
            MaterialDialog.title$default(materialDialog, null, title, 1, null);
            MaterialDialog.message$default(materialDialog, null, message, null, 5, null);
            DialogActionExtKt.getActionButton(MaterialDialog.positiveButton$default(materialDialog, Integer.valueOf(R.string.confirm_dialog_accept), null, new Function1<MaterialDialog, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showConfirmTitleDialogOneAction$1$1$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MaterialDialog materialDialog2) {
                    invoke2(materialDialog2);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(MaterialDialog it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    onSend.invoke();
                }
            }, 2, null), WhichButton.POSITIVE).updateTextColor(materialDialog.getContext().getColor(R.color.colorSpecial));
            materialDialog.show();
        }
    }

    public final void showConfirmTitleDialogDelete(String title, String message, final Function0<Unit> onSend) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(onSend, "onSend");
        Context context = getContext();
        if (context != null) {
            final MaterialDialog materialDialog = new MaterialDialog(context, null, 2, null);
            MaterialDialog.title$default(materialDialog, null, title, 1, null);
            MaterialDialog.message$default(materialDialog, null, message, null, 5, null);
            DialogActionExtKt.getActionButton(MaterialDialog.positiveButton$default(materialDialog, Integer.valueOf(R.string.confirm_dialog_delete), null, new Function1<MaterialDialog, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showConfirmTitleDialogDelete$1$1$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MaterialDialog materialDialog2) {
                    invoke2(materialDialog2);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(MaterialDialog it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    onSend.invoke();
                }
            }, 2, null), WhichButton.POSITIVE).updateTextColor(-65536);
            DialogActionExtKt.getActionButton(MaterialDialog.negativeButton$default(materialDialog, Integer.valueOf(R.string.confirm_dialog_cancel), null, new Function1<MaterialDialog, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showConfirmTitleDialogDelete$1$1$2
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MaterialDialog materialDialog2) {
                    invoke2(materialDialog2);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(MaterialDialog it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    MaterialDialog.this.cancel();
                }
            }, 2, null), WhichButton.NEGATIVE).updateTextColor(materialDialog.getContext().getColor(R.color.colorSpecial));
            materialDialog.show();
        }
    }

    public final void showConfirmTitleDialogSucessBillAutomatic(String title, String message, String messageButton) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(messageButton, "messageButton");
        Context context = getContext();
        if (context != null) {
            final MaterialDialog materialDialog = new MaterialDialog(context, null, 2, null);
            MaterialDialog.title$default(materialDialog, null, title, 1, null);
            MaterialDialog.message$default(materialDialog, null, message, null, 5, null);
            DialogActionExtKt.getActionButton(MaterialDialog.negativeButton$default(materialDialog, null, messageButton, new Function1<MaterialDialog, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showConfirmTitleDialogSucessBillAutomatic$1$1$1
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MaterialDialog materialDialog2) {
                    invoke2(materialDialog2);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(MaterialDialog it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    MaterialDialog.this.cancel();
                }
            }, 1, null), WhichButton.NEGATIVE).updateTextColor(materialDialog.getContext().getColor(R.color.colorSpecial));
            materialDialog.show();
        }
    }

    public final void showConfirmTitleDialogStore(String title, String message, final Function0<Unit> onSend) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(onSend, "onSend");
        Context context = getContext();
        if (context != null) {
            final MaterialDialog materialDialog = new MaterialDialog(context, null, 2, null);
            MaterialDialog.title$default(materialDialog, null, title, 1, null);
            MaterialDialog.message$default(materialDialog, null, message, null, 5, null);
            DialogActionExtKt.getActionButton(MaterialDialog.positiveButton$default(materialDialog, Integer.valueOf(R.string.confirm_dialog_go_to_store), null, new Function1<MaterialDialog, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showConfirmTitleDialogStore$1$1$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MaterialDialog materialDialog2) {
                    invoke2(materialDialog2);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(MaterialDialog it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    onSend.invoke();
                }
            }, 2, null), WhichButton.POSITIVE).updateTextColor(materialDialog.getContext().getColor(R.color.colorSpecial));
            DialogActionExtKt.getActionButton(MaterialDialog.negativeButton$default(materialDialog, Integer.valueOf(R.string.confirm_dialog_other_moment), null, new Function1<MaterialDialog, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showConfirmTitleDialogStore$1$1$2
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MaterialDialog materialDialog2) {
                    invoke2(materialDialog2);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(MaterialDialog it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    MaterialDialog.this.cancel();
                }
            }, 2, null), WhichButton.NEGATIVE).updateTextColor(materialDialog.getContext().getColor(R.color.colorSpecial));
            materialDialog.show();
        }
    }

    public final void showConfirmTitleDialogCancel(String title, String message, final Function0<Unit> onSend) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(onSend, "onSend");
        Context context = getContext();
        if (context != null) {
            final MaterialDialog materialDialog = new MaterialDialog(context, null, 2, null);
            MaterialDialog.title$default(materialDialog, null, title, 1, null);
            MaterialDialog.message$default(materialDialog, null, message, null, 5, null);
            DialogActionExtKt.getActionButton(MaterialDialog.positiveButton$default(materialDialog, Integer.valueOf(R.string.confirm_dialog_continue), null, new Function1<MaterialDialog, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showConfirmTitleDialogCancel$1$1$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MaterialDialog materialDialog2) {
                    invoke2(materialDialog2);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(MaterialDialog it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    onSend.invoke();
                }
            }, 2, null), WhichButton.POSITIVE).updateTextColor(-65536);
            DialogActionExtKt.getActionButton(MaterialDialog.negativeButton$default(materialDialog, Integer.valueOf(R.string.confirm_dialog_cancel), null, new Function1<MaterialDialog, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showConfirmTitleDialogCancel$1$1$2
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MaterialDialog materialDialog2) {
                    invoke2(materialDialog2);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(MaterialDialog it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    MaterialDialog.this.cancel();
                }
            }, 2, null), WhichButton.NEGATIVE).updateTextColor(materialDialog.getContext().getColor(R.color.colorSpecial));
            materialDialog.show();
        }
    }

    public final void showAlertCustomize(String title, String message, int labelPositiveButton, int labelNegativeButton, final Function0<Unit> onSend) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(onSend, "onSend");
        Context context = getContext();
        if (context != null) {
            final MaterialDialog materialDialog = new MaterialDialog(context, null, 2, null);
            MaterialDialog.title$default(materialDialog, null, title, 1, null);
            MaterialDialog.message$default(materialDialog, null, message, null, 5, null);
            DialogActionExtKt.getActionButton(MaterialDialog.positiveButton$default(materialDialog, Integer.valueOf(labelPositiveButton), null, new Function1<MaterialDialog, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showAlertCustomize$1$1$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MaterialDialog materialDialog2) {
                    invoke2(materialDialog2);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(MaterialDialog it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    onSend.invoke();
                }
            }, 2, null), WhichButton.POSITIVE).updateTextColor(materialDialog.getContext().getColor(R.color.colorSpecial));
            DialogActionExtKt.getActionButton(MaterialDialog.negativeButton$default(materialDialog, Integer.valueOf(labelNegativeButton), null, new Function1<MaterialDialog, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showAlertCustomize$1$1$2
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MaterialDialog materialDialog2) {
                    invoke2(materialDialog2);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(MaterialDialog it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    MaterialDialog.this.cancel();
                }
            }, 2, null), WhichButton.NEGATIVE).updateTextColor(materialDialog.getContext().getColor(R.color.colorSpecial));
            materialDialog.show();
        }
    }

    public final String getErrorMessageFromResource(Resource<? extends Object> resource) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(resource, "resource");
        if (resource.getCode() == 401 || resource.getCode() == 403) {
            Context context = getContext();
            if (context != null) {
                new TokenManager(context).clearAuthenticatedToken();
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.finish();
                FragmentActivity fragmentActivity = activity2;
                activity2.startActivity(new Intent(fragmentActivity, (Class<?>) OnboardingActivity.class));
                Toast.makeText(fragmentActivity, getText(R.string.message_token_expired), 1).show();
            }
        } else if (resource.getCode() == 432 && (activity = getActivity()) != null) {
            activity.finish();
            activity.startActivity(new Intent(activity, (Class<?>) TermsAndConditionsUpdatedActivity.class));
        }
        String msg = resource.getMsg();
        if (msg != null) {
            return msg;
        }
        String string = getString(R.string.error_request);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final void safeNav(NavDirections navDirections) {
        Intrinsics.checkNotNullParameter(navDirections, "navDirections");
        try {
            FragmentKt.findNavController(this).navigate(navDirections);
        } catch (IllegalArgumentException unused) {
        }
    }

    public final void showBottomSheetTagMenu(final String title, final String firstTitleOptions, final Function0<Unit> firstActionOptions, final String secondTitleOptions, final Function0<Unit> secondActionOptions, final String thirdTitleOptions, final Function0<Unit> thirdActionOptions, final String fourthTitleOptions, final Function0<Unit> fourthActionOptions) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(firstTitleOptions, "firstTitleOptions");
        Intrinsics.checkNotNullParameter(firstActionOptions, "firstActionOptions");
        Intrinsics.checkNotNullParameter(secondTitleOptions, "secondTitleOptions");
        Intrinsics.checkNotNullParameter(secondActionOptions, "secondActionOptions");
        Intrinsics.checkNotNullParameter(thirdTitleOptions, "thirdTitleOptions");
        Intrinsics.checkNotNullParameter(thirdActionOptions, "thirdActionOptions");
        Intrinsics.checkNotNullParameter(fourthTitleOptions, "fourthTitleOptions");
        Intrinsics.checkNotNullParameter(fourthActionOptions, "fourthActionOptions");
        Context context = getContext();
        if (context != null) {
            ExtensionFunctionsKt.hideKeyboard(this);
            OptionsSheet.show$default(new OptionsSheet(), context, null, new Function1<OptionsSheet, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showBottomSheetTagMenu$1$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(OptionsSheet optionsSheet) {
                    invoke2(optionsSheet);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(OptionsSheet show) {
                    Intrinsics.checkNotNullParameter(show, "$this$show");
                    show.title(title);
                    show.displayMode(DisplayMode.LIST);
                    show.with(new Option(firstTitleOptions), new Option(secondTitleOptions), new Option(thirdTitleOptions), new Option(fourthTitleOptions).defaultTitleColor(-65536));
                    final Function0<Unit> function0 = firstActionOptions;
                    final Function0<Unit> function02 = secondActionOptions;
                    final Function0<Unit> function03 = thirdActionOptions;
                    final Function0<Unit> function04 = fourthActionOptions;
                    show.onPositive(new Function2<Integer, Option, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showBottomSheetTagMenu$1$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Option option) {
                            invoke(num.intValue(), option);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(int i, Option option) {
                            Intrinsics.checkNotNullParameter(option, "option");
                            if (i == 0) {
                                function0.invoke();
                                return;
                            }
                            if (i == 1) {
                                function02.invoke();
                            } else if (i == 2) {
                                function03.invoke();
                            } else {
                                if (i != 3) {
                                    return;
                                }
                                function04.invoke();
                            }
                        }
                    });
                }
            }, 2, null);
            FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(context);
            Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
            ParametersBuilder parametersBuilder = new ParametersBuilder();
            parametersBuilder.param(FirebaseAnalytics.Param.SCREEN_NAME, "Acciones de tarjetas");
            firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, parametersBuilder.getZza());
        }
    }

    public final void showBottomSheetTagNumber() {
        Context context = getContext();
        if (context != null) {
            ExtensionFunctionsKt.hideKeyboard(this);
            CustomSheet.show$default(new CustomSheet(), context, null, new Function1<CustomSheet, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showBottomSheetTagNumber$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CustomSheet customSheet) {
                    invoke2(customSheet);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(CustomSheet show) {
                    Intrinsics.checkNotNullParameter(show, "$this$show");
                    show.onPositiveInVisible();
                    show.displayNegativeButton(false);
                    show.displayPositiveButton(false);
                }
            }, 2, null);
        }
    }

    public final void showBottomSheetTagAlias() {
        Context context = getContext();
        if (context != null) {
            ExtensionFunctionsKt.hideKeyboard(this);
            CustomAliasSheet.show$default(new CustomAliasSheet(), context, null, new Function1<CustomAliasSheet, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showBottomSheetTagAlias$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CustomAliasSheet customAliasSheet) {
                    invoke2(customAliasSheet);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(CustomAliasSheet show) {
                    Intrinsics.checkNotNullParameter(show, "$this$show");
                    show.onPositiveInVisible();
                    show.displayNegativeButton(false);
                    show.displayPositiveButton(false);
                }
            }, 2, null);
        }
    }

    public final void showBottomSheetGenericTooltip(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Context context = getContext();
        if (context != null) {
            ExtensionFunctionsKt.hideKeyboard(this);
            CustomGenericTooltipSheet.show$default(new CustomGenericTooltipSheet(message), context, null, new Function1<CustomGenericTooltipSheet, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showBottomSheetGenericTooltip$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CustomGenericTooltipSheet customGenericTooltipSheet) {
                    invoke2(customGenericTooltipSheet);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(CustomGenericTooltipSheet show) {
                    Intrinsics.checkNotNullParameter(show, "$this$show");
                    show.onPositiveInVisible();
                    show.displayNegativeButton(false);
                    show.displayPositiveButton(false);
                }
            }, 2, null);
        }
    }

    public final void showBottomSheetGenericTooltipInstalattion(String imageUrl) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Context context = getContext();
        if (context != null) {
            ExtensionFunctionsKt.hideKeyboard(this);
            CustomGenericTooltipSheetInstalattion.show$default(new CustomGenericTooltipSheetInstalattion(imageUrl), context, null, new Function1<CustomGenericTooltipSheetInstalattion, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showBottomSheetGenericTooltipInstalattion$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CustomGenericTooltipSheetInstalattion customGenericTooltipSheetInstalattion) {
                    invoke2(customGenericTooltipSheetInstalattion);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(CustomGenericTooltipSheetInstalattion show) {
                    Intrinsics.checkNotNullParameter(show, "$this$show");
                    show.onPositiveInVisible();
                    show.displayNegativeButton(false);
                    show.displayPositiveButton(false);
                }
            }, 2, null);
        }
    }

    public final void showBottomSheetTooltipYearMonth() {
        Context context = getContext();
        if (context != null) {
            ExtensionFunctionsKt.hideKeyboard(this);
            CustomSheetTooltipYearMonth.show$default(new CustomSheetTooltipYearMonth(), context, null, new Function1<CustomSheetTooltipYearMonth, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showBottomSheetTooltipYearMonth$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CustomSheetTooltipYearMonth customSheetTooltipYearMonth) {
                    invoke2(customSheetTooltipYearMonth);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(CustomSheetTooltipYearMonth show) {
                    Intrinsics.checkNotNullParameter(show, "$this$show");
                    show.onPositiveInVisible();
                    show.displayNegativeButton(false);
                    show.displayPositiveButton(false);
                }
            }, 2, null);
        }
    }

    public final void showBottomSheetTooltipCVV() {
        Context context = getContext();
        if (context != null) {
            ExtensionFunctionsKt.hideKeyboard(this);
            CustomSheetTooltipCreditCard.show$default(new CustomSheetTooltipCreditCard(), context, null, new Function1<CustomSheetTooltipCreditCard, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showBottomSheetTooltipCVV$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CustomSheetTooltipCreditCard customSheetTooltipCreditCard) {
                    invoke2(customSheetTooltipCreditCard);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(CustomSheetTooltipCreditCard show) {
                    Intrinsics.checkNotNullParameter(show, "$this$show");
                    show.onPositiveInVisible();
                    show.displayNegativeButton(false);
                    show.displayPositiveButton(false);
                }
            }, 2, null);
        }
    }

    public final void showBottomSheetTooltipRFC() {
        Context context = getContext();
        if (context != null) {
            ExtensionFunctionsKt.hideKeyboard(this);
            CustomSheetTooltipRFC.show$default(new CustomSheetTooltipRFC(), context, null, new Function1<CustomSheetTooltipRFC, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showBottomSheetTooltipRFC$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CustomSheetTooltipRFC customSheetTooltipRFC) {
                    invoke2(customSheetTooltipRFC);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(CustomSheetTooltipRFC show) {
                    Intrinsics.checkNotNullParameter(show, "$this$show");
                    show.onPositiveInVisible();
                    show.displayNegativeButton(false);
                    show.displayPositiveButton(false);
                }
            }, 2, null);
        }
    }

    public final void showBottomSheetDigitalTag(String tagPan) {
        Intrinsics.checkNotNullParameter(tagPan, "tagPan");
        Context context = getContext();
        if (context != null) {
            ExtensionFunctionsKt.hideKeyboard(this);
            CustomSheetDigitalTag.show$default(new CustomSheetDigitalTag(tagPan), context, null, new Function1<CustomSheetDigitalTag, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showBottomSheetDigitalTag$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CustomSheetDigitalTag customSheetDigitalTag) {
                    invoke2(customSheetDigitalTag);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(CustomSheetDigitalTag show) {
                    Intrinsics.checkNotNullParameter(show, "$this$show");
                    show.onPositiveInVisible();
                    show.displayNegativeButton(false);
                    show.displayPositiveButton(false);
                }
            }, 2, null);
        }
    }

    public final void showBottomSheetTooltipOrderNumber() {
        Context context = getContext();
        if (context != null) {
            ExtensionFunctionsKt.hideKeyboard(this);
            CustomSheetTooltipOrderNumber.show$default(new CustomSheetTooltipOrderNumber(), context, null, new Function1<CustomSheetTooltipOrderNumber, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showBottomSheetTooltipOrderNumber$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CustomSheetTooltipOrderNumber customSheetTooltipOrderNumber) {
                    invoke2(customSheetTooltipOrderNumber);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(CustomSheetTooltipOrderNumber show) {
                    Intrinsics.checkNotNullParameter(show, "$this$show");
                    show.onPositiveInVisible();
                    show.displayNegativeButton(false);
                    show.displayPositiveButton(false);
                }
            }, 2, null);
        }
    }

    public final void showBottomSheetTooltipRechargeConfigInfo() {
        Context context = getContext();
        if (context != null) {
            ExtensionFunctionsKt.hideKeyboard(this);
            CustomSheetTooltipRechargeConfigInfo.show$default(new CustomSheetTooltipRechargeConfigInfo(), context, null, new Function1<CustomSheetTooltipRechargeConfigInfo, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showBottomSheetTooltipRechargeConfigInfo$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CustomSheetTooltipRechargeConfigInfo customSheetTooltipRechargeConfigInfo) {
                    invoke2(customSheetTooltipRechargeConfigInfo);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(CustomSheetTooltipRechargeConfigInfo show) {
                    Intrinsics.checkNotNullParameter(show, "$this$show");
                    show.onPositiveInVisible();
                    show.displayNegativeButton(false);
                    show.displayPositiveButton(false);
                }
            }, 2, null);
        }
    }

    public final void showBottomSheetTooltipRechargeTypesInfo() {
        Context context = getContext();
        if (context != null) {
            ExtensionFunctionsKt.hideKeyboard(this);
            CustomSheetTooltipRechargeTypesInfo.show$default(new CustomSheetTooltipRechargeTypesInfo(), context, null, new Function1<CustomSheetTooltipRechargeTypesInfo, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showBottomSheetTooltipRechargeTypesInfo$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CustomSheetTooltipRechargeTypesInfo customSheetTooltipRechargeTypesInfo) {
                    invoke2(customSheetTooltipRechargeTypesInfo);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(CustomSheetTooltipRechargeTypesInfo show) {
                    Intrinsics.checkNotNullParameter(show, "$this$show");
                    show.onPositiveInVisible();
                    show.displayNegativeButton(false);
                    show.displayPositiveButton(false);
                }
            }, 2, null);
        }
    }

    public final void showBottomSheetRechargeConfigMenu(Function0<Unit> actionRechargeConfig, Function0<Unit> actionCancelRechargeConfig) {
        Intrinsics.checkNotNullParameter(actionRechargeConfig, "actionRechargeConfig");
        Intrinsics.checkNotNullParameter(actionCancelRechargeConfig, "actionCancelRechargeConfig");
        Context context = getContext();
        if (context != null) {
            ExtensionFunctionsKt.hideKeyboard(this);
            CustomSheetRechargeConfigMenu.show$default(new CustomSheetRechargeConfigMenu(actionRechargeConfig, actionCancelRechargeConfig), context, null, new Function1<CustomSheetRechargeConfigMenu, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showBottomSheetRechargeConfigMenu$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CustomSheetRechargeConfigMenu customSheetRechargeConfigMenu) {
                    invoke2(customSheetRechargeConfigMenu);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(CustomSheetRechargeConfigMenu show) {
                    Intrinsics.checkNotNullParameter(show, "$this$show");
                    show.onPositiveInVisible();
                    show.displayNegativeButton(false);
                    show.displayPositiveButton(false);
                }
            }, 2, null);
        }
    }

    public final void showBottomSheetTwoOptionsMenu(String firstMessage, Function0<Unit> firstAction, String secondMessage, Function0<Unit> secondAction) {
        Intrinsics.checkNotNullParameter(firstMessage, "firstMessage");
        Intrinsics.checkNotNullParameter(firstAction, "firstAction");
        Intrinsics.checkNotNullParameter(secondMessage, "secondMessage");
        Intrinsics.checkNotNullParameter(secondAction, "secondAction");
        Context context = getContext();
        if (context != null) {
            ExtensionFunctionsKt.hideKeyboard(this);
            CustomSheetTwoOptionsMenu.show$default(new CustomSheetTwoOptionsMenu(firstMessage, firstAction, secondMessage, secondAction), context, null, new Function1<CustomSheetTwoOptionsMenu, Unit>() { // from class: com.easytrip.user.ui.fragments.BaseFragment$showBottomSheetTwoOptionsMenu$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CustomSheetTwoOptionsMenu customSheetTwoOptionsMenu) {
                    invoke2(customSheetTwoOptionsMenu);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(CustomSheetTwoOptionsMenu show) {
                    Intrinsics.checkNotNullParameter(show, "$this$show");
                    show.onPositiveInVisible();
                    show.displayNegativeButton(false);
                    show.displayPositiveButton(false);
                }
            }, 2, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ExtensionFunctionsKt.hideKeyboard(activity);
        }
    }
}
