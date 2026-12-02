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
import com.easytrip.user.cases.speiRecharges.SpeiRechargeViewModel;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class FragmentSpeiRechargeBinding extends ViewDataBinding {
    public final TextView acceptTermsConditionLabel;
    public final Button btn100;
    public final Button btn1000;
    public final Button btn200;
    public final Button btn300;
    public final Button btn500;
    public final Button btn600;
    public final Button btn800;
    public final Button btnBack;
    public final Button btnContinue;
    public final ConstraintLayout clContainerMontoOptionsOne;
    public final ConstraintLayout clContainerMontoOptionsTwo;
    public final Guideline glOneMont;
    public final Guideline glThreeMont;
    public final Guideline glTwoMont;
    public final ProgressBar loader;

    @Bindable
    protected SpeiRechargeViewModel mViewModel;
    public final TextInputEditText rechargeInput;
    public final TextInputLayout rechargeInputLayout;
    public final SwitchMaterial switchEasytrip;
    public final TextView tvCheckSpei;

    public abstract void setViewModel(SpeiRechargeViewModel speiRechargeViewModel);

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentSpeiRechargeBinding(Object obj, View view, int i, TextView textView, Button button, Button button2, Button button3, Button button4, Button button5, Button button6, Button button7, Button button8, Button button9, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Guideline guideline, Guideline guideline2, Guideline guideline3, ProgressBar progressBar, TextInputEditText textInputEditText, TextInputLayout textInputLayout, SwitchMaterial switchMaterial, TextView textView2) {
        super(obj, view, i);
        this.acceptTermsConditionLabel = textView;
        this.btn100 = button;
        this.btn1000 = button2;
        this.btn200 = button3;
        this.btn300 = button4;
        this.btn500 = button5;
        this.btn600 = button6;
        this.btn800 = button7;
        this.btnBack = button8;
        this.btnContinue = button9;
        this.clContainerMontoOptionsOne = constraintLayout;
        this.clContainerMontoOptionsTwo = constraintLayout2;
        this.glOneMont = guideline;
        this.glThreeMont = guideline2;
        this.glTwoMont = guideline3;
        this.loader = progressBar;
        this.rechargeInput = textInputEditText;
        this.rechargeInputLayout = textInputLayout;
        this.switchEasytrip = switchMaterial;
        this.tvCheckSpei = textView2;
    }

    public SpeiRechargeViewModel getViewModel() {
        return this.mViewModel;
    }

    public static FragmentSpeiRechargeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentSpeiRechargeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentSpeiRechargeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_spei_recharge, viewGroup, z, obj);
    }

    public static FragmentSpeiRechargeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentSpeiRechargeBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentSpeiRechargeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_spei_recharge, null, false, obj);
    }

    public static FragmentSpeiRechargeBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentSpeiRechargeBinding bind(View view, Object obj) {
        return (FragmentSpeiRechargeBinding) bind(obj, view, R.layout.fragment_spei_recharge);
    }
}
