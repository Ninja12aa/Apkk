package com.stripe.android.paymentsheet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stripe.android.paymentsheet.R;

/* loaded from: classes5.dex */
public final class StripeGooglePayDividerBinding implements ViewBinding {
    public final TextView dividerText;
    private final View rootView;

    private StripeGooglePayDividerBinding(View view, TextView textView) {
        this.rootView = view;
        this.dividerText = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static StripeGooglePayDividerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.stripe_google_pay_divider, viewGroup);
        return bind(viewGroup);
    }

    public static StripeGooglePayDividerBinding bind(View view) {
        int i = R.id.divider_text;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            return new StripeGooglePayDividerBinding(view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
