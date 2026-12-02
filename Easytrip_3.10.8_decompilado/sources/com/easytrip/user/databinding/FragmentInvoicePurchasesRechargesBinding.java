package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.ProgressBar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class FragmentInvoicePurchasesRechargesBinding extends ViewDataBinding {
    public final Button btnContinue;
    public final ProgressBar loader;
    public final AutoCompleteTextView rfcAutocompleteTextview;
    public final TextInputLayout rfcInputLayout;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentInvoicePurchasesRechargesBinding(Object obj, View view, int i, Button button, ProgressBar progressBar, AutoCompleteTextView autoCompleteTextView, TextInputLayout textInputLayout) {
        super(obj, view, i);
        this.btnContinue = button;
        this.loader = progressBar;
        this.rfcAutocompleteTextview = autoCompleteTextView;
        this.rfcInputLayout = textInputLayout;
    }

    public static FragmentInvoicePurchasesRechargesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentInvoicePurchasesRechargesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentInvoicePurchasesRechargesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_invoice_purchases_recharges, viewGroup, z, obj);
    }

    public static FragmentInvoicePurchasesRechargesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentInvoicePurchasesRechargesBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentInvoicePurchasesRechargesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_invoice_purchases_recharges, null, false, obj);
    }

    public static FragmentInvoicePurchasesRechargesBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentInvoicePurchasesRechargesBinding bind(View view, Object obj) {
        return (FragmentInvoicePurchasesRechargesBinding) bind(obj, view, R.layout.fragment_invoice_purchases_recharges);
    }
}
