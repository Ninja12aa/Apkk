package com.easytrip.user.core;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.WhichButton;
import com.afollestad.materialdialogs.actions.DialogActionExtKt;
import com.easytrip.user.R;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.ui.activities.OnboardingActivity;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.internal.AnalyticsEvents;
import de.mateware.snacky.Snacky;
import j$.time.ZonedDateTime;
import j$.time.format.DateTimeFormatter;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: ExtensionFunctions.kt */
@Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001a\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\n\u0010\u0006\u001a\u00020\u0007*\u00020\u0003\u001a\n\u0010\b\u001a\u00020\u0003*\u00020\t\u001a\n\u0010\b\u001a\u00020\u0003*\u00020\u0003\u001a\n\u0010\n\u001a\u00020\u0003*\u00020\u0007\u001a\n\u0010\u000b\u001a\u00020\u0003*\u00020\u0007\u001a\n\u0010\f\u001a\u00020\u0003*\u00020\r\u001a\n\u0010\u000e\u001a\u00020\u0003*\u00020\u0003\u001a\u0018\u0010\u000f\u001a\u00020\u0003*\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u001a\n\u0010\u0014\u001a\u00020\u0015*\u00020\u0010\u001a\u0012\u0010\u0014\u001a\u00020\u0015*\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017\u001a\n\u0010\u0014\u001a\u00020\u0015*\u00020\u0018\u001a\n\u0010\u0019\u001a\u00020\u0003*\u00020\u0003\u001a\u0012\u0010\u001a\u001a\u00020\u0015*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\r\u001a\u0018\u0010\u001d\u001a\u00020\u0015*\u00020\u00102\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u001f\u001a(\u0010 \u001a\u00020\u0015*\u00020\u00102\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u00032\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u001f\u001a\u0012\u0010#\u001a\u00020\u0015*\u00020\u00102\u0006\u0010\"\u001a\u00020\u0003¨\u0006$"}, d2 = {"setCreditCardImage", "Landroid/graphics/drawable/Drawable;", "cardType", "", "context", "Landroid/content/Context;", "convertNiceFormatToTimeInMillis", "", "convertToMoneyFormat", "", "convertToNiceFormat", "convertToQueryFormat", "convertToTimeFormat", "", "creditCardTitle", "getErrorMessageFromResource", "Landroid/app/Activity;", "resource", "Lcom/easytrip/user/core/util/Resource;", "", "hideKeyboard", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "Landroidx/fragment/app/Fragment;", "removeWhitespaces", "setWidthPercent", "Landroidx/fragment/app/DialogFragment;", "percentage", "showConfirmDialogWithTitleLogout", "onSend", "Lkotlin/Function0;", "showConfirmTitleDialogStore", "title", "message", "showError", "app_googleRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ExtensionFunctionsKt {
    public static final void hideKeyboard(Fragment fragment) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        View view = fragment.getView();
        if (view == null || (activity = fragment.getActivity()) == null) {
            return;
        }
        Intrinsics.checkNotNull(activity);
        hideKeyboard(activity, view);
    }

    public static final void hideKeyboard(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Activity activity2 = activity;
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus == null) {
            currentFocus = new View(activity2);
        }
        hideKeyboard(activity2, currentFocus);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void showConfirmDialogWithTitleLogout(Activity activity, final Function0<Unit> onSend) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(onSend, "onSend");
        final MaterialDialog materialDialog = new MaterialDialog(activity, null, 2, 0 == true ? 1 : 0);
        MaterialDialog.title$default(materialDialog, Integer.valueOf(R.string.alert_easytrip_logout_confirmation), null, 2, null);
        MaterialDialog.message$default(materialDialog, Integer.valueOf(R.string.alert_easytrip_logout), null, null, 6, null);
        DialogActionExtKt.getActionButton(MaterialDialog.positiveButton$default(materialDialog, Integer.valueOf(R.string.alert_easytrip_logout_accept), null, new Function1<MaterialDialog, Unit>() { // from class: com.easytrip.user.core.ExtensionFunctionsKt$showConfirmDialogWithTitleLogout$1$1$1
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
        DialogActionExtKt.getActionButton(MaterialDialog.negativeButton$default(materialDialog, Integer.valueOf(R.string.alert_easytrip_logout_cancel), null, new Function1<MaterialDialog, Unit>() { // from class: com.easytrip.user.core.ExtensionFunctionsKt$showConfirmDialogWithTitleLogout$1$1$2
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
        }, 2, null), WhichButton.NEGATIVE).updateTextColor(ViewCompat.MEASURED_STATE_MASK);
        materialDialog.show();
    }

    public static final void showError(Activity activity, String message) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        hideKeyboard(activity);
        Snacky.builder().setActivity(activity).setText(message).setDuration(10000).error().show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void showConfirmTitleDialogStore(Activity activity, String title, String message, final Function0<Unit> onSend) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(onSend, "onSend");
        final MaterialDialog materialDialog = new MaterialDialog(activity, null, 2, 0 == true ? 1 : 0);
        MaterialDialog.title$default(materialDialog, null, title, 1, null);
        MaterialDialog.message$default(materialDialog, null, message, null, 5, null);
        DialogActionExtKt.getActionButton(MaterialDialog.positiveButton$default(materialDialog, Integer.valueOf(R.string.confirm_dialog_go_to_store), null, new Function1<MaterialDialog, Unit>() { // from class: com.easytrip.user.core.ExtensionFunctionsKt$showConfirmTitleDialogStore$1$1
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
        DialogActionExtKt.getActionButton(MaterialDialog.negativeButton$default(materialDialog, Integer.valueOf(R.string.confirm_dialog_other_moment), null, new Function1<MaterialDialog, Unit>() { // from class: com.easytrip.user.core.ExtensionFunctionsKt$showConfirmTitleDialogStore$1$2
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

    public static final String getErrorMessageFromResource(Activity activity, Resource<? extends Object> resource) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(resource, "resource");
        if (resource.getCode() == 401 || resource.getCode() == 403) {
            Activity activity2 = activity;
            new TokenManager(activity2).clearAuthenticatedToken();
            activity.finish();
            activity.startActivity(new Intent(activity2, (Class<?>) OnboardingActivity.class));
            Toast.makeText(activity2, activity.getText(R.string.message_token_expired), 1).show();
            String string = activity.getString(R.string.error_request);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String msg = resource.getMsg();
        if (msg != null) {
            return msg;
        }
        String string2 = activity.getString(R.string.error_request);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    public static final void hideKeyboard(Context context, View view) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        Object systemService = context.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public static final String convertToMoneyFormat(double d) {
        try {
            String format = NumberFormat.getCurrencyInstance(new Locale("es", "MX")).format(d);
            Intrinsics.checkNotNull(format);
            return format;
        } catch (Exception unused) {
            return "$0.00";
        }
    }

    public static final String convertToMoneyFormat(String str) {
        String format;
        Intrinsics.checkNotNullParameter(str, "<this>");
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(new Locale("es", "MX"));
        try {
            if (str.length() == 0) {
                format = currencyInstance.format(0.0d);
            } else {
                format = currencyInstance.format(Double.parseDouble(str));
            }
            Intrinsics.checkNotNull(format);
            return format;
        } catch (Exception unused) {
            return "$0.00";
        }
    }

    public static final String convertToTimeFormat(int i) {
        if (i < 10) {
            return AppEventsConstants.EVENT_PARAM_VALUE_NO + i;
        }
        return String.valueOf(i);
    }

    public static final String convertToQueryFormat(long j) {
        String format = new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date(j));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public static final String convertToNiceFormat(long j) {
        String format = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date(j));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public static final long convertNiceFormatToTimeInMillis(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return ZonedDateTime.parse(str, DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss")).toInstant().toEpochMilli();
    }

    public static final String removeWhitespaces(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.replace$default(str, " ", "", false, 4, (Object) null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0024. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Drawable setCreditCardImage(String str, Context context) {
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (str != null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase != null) {
                str2 = removeWhitespaces(lowerCase);
                if (str2 != null) {
                    switch (str2.hashCode()) {
                        case -2038717326:
                            if (str2.equals("mastercard")) {
                                return ContextCompat.getDrawable(context, R.drawable.ic_mastercard_brands);
                            }
                            break;
                        case -1331704771:
                            if (str2.equals("diners")) {
                                return ContextCompat.getDrawable(context, R.drawable.ic_diners_club_brand);
                            }
                            break;
                        case -995205389:
                            if (str2.equals("paypal")) {
                                return ContextCompat.getDrawable(context, R.drawable.ic_paypal_brand);
                            }
                            break;
                        case -296504455:
                            if (str2.equals("unionpay")) {
                                return ContextCompat.getDrawable(context, R.drawable.ic_credit_card_generic);
                            }
                            break;
                        case -284840886:
                            if (str2.equals("unknown")) {
                                return ContextCompat.getDrawable(context, R.drawable.ic_credit_card_generic);
                            }
                            break;
                        case 105033:
                            if (str2.equals("jcb")) {
                                return ContextCompat.getDrawable(context, R.drawable.ic_jcb_brand);
                            }
                            break;
                        case 2997727:
                            if (str2.equals("amex")) {
                                return ContextCompat.getDrawable(context, R.drawable.ic_amex_brand);
                            }
                            break;
                        case 3619905:
                            if (str2.equals("visa")) {
                                return ContextCompat.getDrawable(context, R.drawable.ic_visa_brand);
                            }
                            break;
                        case 273184745:
                            if (str2.equals("discover")) {
                                return ContextCompat.getDrawable(context, R.drawable.ic_discover_brands);
                            }
                            break;
                    }
                }
                return ContextCompat.getDrawable(context, R.drawable.ic_credit_card_generic);
            }
        }
        str2 = null;
        if (str2 != null) {
        }
        return ContextCompat.getDrawable(context, R.drawable.ic_credit_card_generic);
    }

    public static final String creditCardTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String removeWhitespaces = removeWhitespaces(lowerCase);
        switch (removeWhitespaces.hashCode()) {
            case -2038717326:
                if (removeWhitespaces.equals("mastercard")) {
                    return "MasterCard";
                }
                break;
            case -1331704771:
                if (removeWhitespaces.equals("diners")) {
                    return "Diners Club";
                }
                break;
            case -995205389:
                if (removeWhitespaces.equals("paypal")) {
                    return "PayPal";
                }
                break;
            case -296504455:
                if (removeWhitespaces.equals("unionpay")) {
                    return "UnionPay";
                }
                break;
            case -284840886:
                if (removeWhitespaces.equals("unknown")) {
                    return AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
                }
                break;
            case 105033:
                if (removeWhitespaces.equals("jcb")) {
                    return "JCB";
                }
                break;
            case 2997727:
                if (removeWhitespaces.equals("amex")) {
                    return "American Express";
                }
                break;
            case 3619905:
                if (removeWhitespaces.equals("visa")) {
                    return "Visa";
                }
                break;
            case 273184745:
                if (removeWhitespaces.equals("discover")) {
                    return "Discover";
                }
                break;
        }
        if (str.length() <= 0) {
            return str;
        }
        char upperCase = Character.toUpperCase(str.charAt(0));
        String substring = str.substring(1);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return upperCase + substring;
    }

    public static final void setWidthPercent(DialogFragment dialogFragment, int i) {
        Window window;
        Intrinsics.checkNotNullParameter(dialogFragment, "<this>");
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        float width = new Rect(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels).width() * (i / 100);
        Dialog dialog = dialogFragment.getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout((int) width, -2);
    }
}
