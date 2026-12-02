package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.easytrip.user.cases.paypalRecharges.PaypalRechargeViewModel;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class FragmentPaypalBinding extends ViewDataBinding {
    public final TextView acceptTermsConditionLabel;
    public final Button btn1000;
    public final Button btn200;
    public final Button btn400;
    public final Button btn600;
    public final Button btn800;
    public final Button btnBack;
    public final Button btnContinue;
    public final ConstraintLayout clContainerMontoOptionsOne;
    public final ConstraintLayout clContainerMontoOptionsTwo;
    public final Guideline glThreeMont;
    public final Guideline glThreeSecond;
    public final Guideline glTwoMont;
    public final TextView labelDesvincularPaypal;
    public final TextView labelImportantRecharge;
    public final ProgressBar loader;

    @Bindable
    protected PaypalRechargeViewModel mViewModel;
    public final TextInputEditText rechargeInput;
    public final TextInputLayout rechargeInputLayout;
    public final SwitchMaterial switchEasytrip;
    public final TextView tvLabelSelectAmount;
    public final View view;

    public abstract void setViewModel(PaypalRechargeViewModel paypalRechargeViewModel);

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentPaypalBinding(Object obj, View view, int i, TextView textView, Button button, Button button2, Button button3, Button button4, Button button5, Button button6, Button button7, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Guideline guideline, Guideline guideline2, Guideline guideline3, TextView textView2, TextView textView3, ProgressBar progressBar, TextInputEditText textInputEditText, TextInputLayout textInputLayout, SwitchMaterial switchMaterial, TextView textView4, View view2) {
        super(obj, view, i);
        this.acceptTermsConditionLabel = textView;
        this.btn1000 = button;
        this.btn200 = button2;
        this.btn400 = button3;
        this.btn600 = button4;
        this.btn800 = button5;
        this.btnBack = button6;
        this.btnContinue = button7;
        this.clContainerMontoOptionsOne = constraintLayout;
        this.clContainerMontoOptionsTwo = constraintLayout2;
        this.glThreeMont = guideline;
        this.glThreeSecond = guideline2;
        this.glTwoMont = guideline3;
        this.labelDesvincularPaypal = textView2;
        this.labelImportantRecharge = textView3;
        this.loader = progressBar;
        this.rechargeInput = textInputEditText;
        this.rechargeInputLayout = textInputLayout;
        this.switchEasytrip = switchMaterial;
        this.tvLabelSelectAmount = textView4;
        this.view = view2;
    }

    public PaypalRechargeViewModel getViewModel() {
        return this.mViewModel;
    }

    public static FragmentPaypalBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentPaypalBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentPaypalBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_paypal, viewGroup, z, obj);
    }

    public static FragmentPaypalBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentPaypalBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentPaypalBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_paypal, null, false, obj);
    }

    public static FragmentPaypalBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentPaypalBinding bind(View view, Object obj) {
        return (FragmentPaypalBinding) bind(obj, view, R.layout.fragment_paypal);
    }
}
