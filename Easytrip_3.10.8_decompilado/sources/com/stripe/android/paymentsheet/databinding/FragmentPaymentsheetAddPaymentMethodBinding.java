package com.stripe.android.paymentsheet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.stripe.android.paymentsheet.R;
import com.stripe.android.paymentsheet.ui.GooglePayButton;
import com.stripe.android.paymentsheet.ui.GooglePayDivider;

/* loaded from: classes5.dex */
public final class FragmentPaymentsheetAddPaymentMethodBinding implements ViewBinding {
    public final TextView addPaymentMethodHeader;
    public final GooglePayButton googlePayButton;
    public final GooglePayDivider googlePayDivider;
    public final TextView message;
    public final FragmentContainerView paymentMethodFragmentContainer;
    public final RecyclerView paymentMethodsRecycler;
    private final ConstraintLayout rootView;
    public final LinearLayout topContainer;

    private FragmentPaymentsheetAddPaymentMethodBinding(ConstraintLayout constraintLayout, TextView textView, GooglePayButton googlePayButton, GooglePayDivider googlePayDivider, TextView textView2, FragmentContainerView fragmentContainerView, RecyclerView recyclerView, LinearLayout linearLayout) {
        this.rootView = constraintLayout;
        this.addPaymentMethodHeader = textView;
        this.googlePayButton = googlePayButton;
        this.googlePayDivider = googlePayDivider;
        this.message = textView2;
        this.paymentMethodFragmentContainer = fragmentContainerView;
        this.paymentMethodsRecycler = recyclerView;
        this.topContainer = linearLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentPaymentsheetAddPaymentMethodBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentPaymentsheetAddPaymentMethodBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_paymentsheet_add_payment_method, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentPaymentsheetAddPaymentMethodBinding bind(View view) {
        int i = R.id.add_payment_method_header;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.google_pay_button;
            GooglePayButton googlePayButton = (GooglePayButton) ViewBindings.findChildViewById(view, i);
            if (googlePayButton != null) {
                i = R.id.google_pay_divider;
                GooglePayDivider googlePayDivider = (GooglePayDivider) ViewBindings.findChildViewById(view, i);
                if (googlePayDivider != null) {
                    i = R.id.message;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.payment_method_fragment_container;
                        FragmentContainerView fragmentContainerView = (FragmentContainerView) ViewBindings.findChildViewById(view, i);
                        if (fragmentContainerView != null) {
                            i = R.id.payment_methods_recycler;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                            if (recyclerView != null) {
                                i = R.id.top_container;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout != null) {
                                    return new FragmentPaymentsheetAddPaymentMethodBinding((ConstraintLayout) view, textView, googlePayButton, googlePayDivider, textView2, fragmentContainerView, recyclerView, linearLayout);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
