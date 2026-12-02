package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.easytrip.user.cases.oxxoRecharges.OxxoRechargeViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class FragmentOxxoRechargeBinding extends ViewDataBinding {
    public final TextView acceptTermsConditionLabel;
    public final Button btnBack;
    public final Button btnContinue;
    public final ProgressBar loader;

    @Bindable
    protected OxxoRechargeViewModel mViewModel;
    public final TextInputEditText rechargeInput;
    public final TextInputLayout rechargeInputLayout;

    public abstract void setViewModel(OxxoRechargeViewModel oxxoRechargeViewModel);

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentOxxoRechargeBinding(Object obj, View view, int i, TextView textView, Button button, Button button2, ProgressBar progressBar, TextInputEditText textInputEditText, TextInputLayout textInputLayout) {
        super(obj, view, i);
        this.acceptTermsConditionLabel = textView;
        this.btnBack = button;
        this.btnContinue = button2;
        this.loader = progressBar;
        this.rechargeInput = textInputEditText;
        this.rechargeInputLayout = textInputLayout;
    }

    public OxxoRechargeViewModel getViewModel() {
        return this.mViewModel;
    }

    public static FragmentOxxoRechargeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentOxxoRechargeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentOxxoRechargeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_oxxo_recharge, viewGroup, z, obj);
    }

    public static FragmentOxxoRechargeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentOxxoRechargeBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentOxxoRechargeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_oxxo_recharge, null, false, obj);
    }

    public static FragmentOxxoRechargeBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentOxxoRechargeBinding bind(View view, Object obj) {
        return (FragmentOxxoRechargeBinding) bind(obj, view, R.layout.fragment_oxxo_recharge);
    }
}
