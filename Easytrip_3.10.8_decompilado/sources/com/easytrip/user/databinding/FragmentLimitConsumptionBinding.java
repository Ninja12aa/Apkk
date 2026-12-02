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
import com.easytrip.user.cases.limitBalance.LimitBalanceViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class FragmentLimitConsumptionBinding extends ViewDataBinding {
    public final Button btnContinue;
    public final ProgressBar loader;

    @Bindable
    protected LimitBalanceViewModel mViewModel;
    public final TextInputEditText maxSpendingInput;
    public final TextInputLayout maxSpendingInputLayout;
    public final AutoCompleteTextView spendingPeriodAutocompleteTextview;
    public final TextInputLayout spendingPeriodInputLayout;
    public final TextView txtAliasTagValue;
    public final TextView txtDesactiveLimiteBalenceLabel;
    public final TextView txtLabelRequiredFields;
    public final TextView txtTagPanValue;

    public abstract void setViewModel(LimitBalanceViewModel limitBalanceViewModel);

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentLimitConsumptionBinding(Object obj, View view, int i, Button button, ProgressBar progressBar, TextInputEditText textInputEditText, TextInputLayout textInputLayout, AutoCompleteTextView autoCompleteTextView, TextInputLayout textInputLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.btnContinue = button;
        this.loader = progressBar;
        this.maxSpendingInput = textInputEditText;
        this.maxSpendingInputLayout = textInputLayout;
        this.spendingPeriodAutocompleteTextview = autoCompleteTextView;
        this.spendingPeriodInputLayout = textInputLayout2;
        this.txtAliasTagValue = textView;
        this.txtDesactiveLimiteBalenceLabel = textView2;
        this.txtLabelRequiredFields = textView3;
        this.txtTagPanValue = textView4;
    }

    public LimitBalanceViewModel getViewModel() {
        return this.mViewModel;
    }

    public static FragmentLimitConsumptionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentLimitConsumptionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentLimitConsumptionBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_limit_consumption, viewGroup, z, obj);
    }

    public static FragmentLimitConsumptionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentLimitConsumptionBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentLimitConsumptionBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_limit_consumption, null, false, obj);
    }

    public static FragmentLimitConsumptionBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentLimitConsumptionBinding bind(View view, Object obj) {
        return (FragmentLimitConsumptionBinding) bind(obj, view, R.layout.fragment_limit_consumption);
    }
}
