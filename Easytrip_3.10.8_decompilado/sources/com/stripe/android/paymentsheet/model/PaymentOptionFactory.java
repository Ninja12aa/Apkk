package com.stripe.android.paymentsheet.model;

import android.content.res.Resources;
import com.stripe.android.model.PaymentMethodCreateParams;
import com.stripe.android.paymentsheet.R;
import com.stripe.android.paymentsheet.model.PaymentSelection;
import com.stripe.android.paymentsheet.ui.PaymentMethodsUiExtensionKt;
import com.stripe.android.paymentsheet.viewmodels.BaseSheetViewModel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentOptionFactory.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/stripe/android/paymentsheet/model/PaymentOptionFactory;", "", "resources", "Landroid/content/res/Resources;", "(Landroid/content/res/Resources;)V", "create", "Lcom/stripe/android/paymentsheet/model/PaymentOption;", BaseSheetViewModel.SAVE_SELECTION, "Lcom/stripe/android/paymentsheet/model/PaymentSelection;", "paymentsheet_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PaymentOptionFactory {
    private final Resources resources;

    public PaymentOptionFactory(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.resources = resources;
    }

    public final PaymentOption create(PaymentSelection selection) {
        PaymentOption paymentOption;
        Intrinsics.checkNotNullParameter(selection, "selection");
        if (Intrinsics.areEqual(selection, PaymentSelection.GooglePay.INSTANCE)) {
            int i = R.drawable.stripe_google_pay_mark;
            String string = this.resources.getString(R.string.google_pay);
            Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.string.google_pay)");
            return new PaymentOption(i, string);
        }
        if (selection instanceof PaymentSelection.Saved) {
            PaymentSelection.Saved saved = (PaymentSelection.Saved) selection;
            Integer savedPaymentMethodIcon = PaymentMethodsUiExtensionKt.getSavedPaymentMethodIcon(saved.getPaymentMethod());
            int intValue = savedPaymentMethodIcon == null ? 0 : savedPaymentMethodIcon.intValue();
            String label = PaymentMethodsUiExtensionKt.getLabel(saved.getPaymentMethod(), this.resources);
            if (label == null) {
                label = "";
            }
            paymentOption = new PaymentOption(intValue, label);
        } else if (selection instanceof PaymentSelection.New.Card) {
            PaymentSelection.New.Card card = (PaymentSelection.New.Card) selection;
            int cardBrandIcon = PaymentMethodsUiExtensionKt.getCardBrandIcon(card.getBrand());
            Resources resources = this.resources;
            PaymentMethodCreateParams.Card card2 = card.getPaymentMethodCreateParams().getCard();
            paymentOption = new PaymentOption(cardBrandIcon, PaymentMethodsUiExtensionKt.createCardLabel(resources, card2 == null ? null : card2.getLast4()));
        } else {
            if (!(selection instanceof PaymentSelection.New.GenericPaymentMethod)) {
                throw new NoWhenBranchMatchedException();
            }
            PaymentSelection.New.GenericPaymentMethod genericPaymentMethod = (PaymentSelection.New.GenericPaymentMethod) selection;
            int iconResource = genericPaymentMethod.getIconResource();
            String string2 = this.resources.getString(genericPaymentMethod.getLabelResource());
            Intrinsics.checkNotNullExpressionValue(string2, "resources.getString(selection.labelResource)");
            paymentOption = new PaymentOption(iconResource, string2);
        }
        return paymentOption;
    }
}
