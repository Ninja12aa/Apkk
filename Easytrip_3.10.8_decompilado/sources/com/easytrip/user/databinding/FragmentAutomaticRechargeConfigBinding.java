package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.easytrip.user.cases.automaticRecharge.AutomaticRechargeViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class FragmentAutomaticRechargeConfigBinding extends ViewDataBinding {
    public final TextInputEditText amountInput;
    public final TextInputLayout amountInputLayout;
    public final Button btnBack;
    public final Button btnContinue;
    public final ProgressBar loader;

    @Bindable
    protected AutomaticRechargeViewModel mViewModel;
    public final TextInputEditText minRechargeInput;
    public final TextInputLayout minRechargeInputLayout;
    public final AutoCompleteTextView rechargePeriodAutocompleteTextview;
    public final TextInputLayout rechargePeriodInputLayout;
    public final AutoCompleteTextView rechargeWeeklyPeriodAutocompleteTextview;
    public final TextInputLayout rechargeWeeklyPeriodInputLayout;
    public final TextView txtLabelRequiredFields;

    public abstract void setViewModel(AutomaticRechargeViewModel automaticRechargeViewModel);

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentAutomaticRechargeConfigBinding(Object obj, View view, int i, TextInputEditText textInputEditText, TextInputLayout textInputLayout, Button button, Button button2, ProgressBar progressBar, TextInputEditText textInputEditText2, TextInputLayout textInputLayout2, AutoCompleteTextView autoCompleteTextView, TextInputLayout textInputLayout3, AutoCompleteTextView autoCompleteTextView2, TextInputLayout textInputLayout4, TextView textView) {
        super(obj, view, i);
        this.amountInput = textInputEditText;
        this.amountInputLayout = textInputLayout;
        this.btnBack = button;
        this.btnContinue = button2;
        this.loader = progressBar;
        this.minRechargeInput = textInputEditText2;
        this.minRechargeInputLayout = textInputLayout2;
        this.rechargePeriodAutocompleteTextview = autoCompleteTextView;
        this.rechargePeriodInputLayout = textInputLayout3;
        this.rechargeWeeklyPeriodAutocompleteTextview = autoCompleteTextView2;
        this.rechargeWeeklyPeriodInputLayout = textInputLayout4;
        this.txtLabelRequiredFields = textView;
    }

    public AutomaticRechargeViewModel getViewModel() {
        return this.mViewModel;
    }

    public static FragmentAutomaticRechargeConfigBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentAutomaticRechargeConfigBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentAutomaticRechargeConfigBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_automatic_recharge_config, viewGroup, z, obj);
    }

    public static FragmentAutomaticRechargeConfigBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentAutomaticRechargeConfigBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentAutomaticRechargeConfigBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_automatic_recharge_config, null, false, obj);
    }

    public static FragmentAutomaticRechargeConfigBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentAutomaticRechargeConfigBinding bind(View view, Object obj) {
        return (FragmentAutomaticRechargeConfigBinding) bind(obj, view, R.layout.fragment_automatic_recharge_config);
    }
}
