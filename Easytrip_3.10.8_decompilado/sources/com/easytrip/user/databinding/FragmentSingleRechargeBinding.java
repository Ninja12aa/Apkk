package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.easytrip.user.cases.rechargeCard.RechargeCardIntentViewModel;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class FragmentSingleRechargeBinding extends ViewDataBinding {
    public final TextView acceptTermsConditionLabel;
    public final Button btn1000;
    public final Button btn200;
    public final Button btn400;
    public final Button btn600;
    public final Button btn800;
    public final Button btnBack;
    public final Button btnContinue;
    public final MaterialCardView cardCardMaterial;
    public final ConstraintLayout clContainerMontoOptionsOne;
    public final ConstraintLayout clContainerMontoOptionsTwo;
    public final TextView cvvLabel;
    public final TextView expiredDate;
    public final Guideline glThreeMont;
    public final Guideline glThreeSecond;
    public final Guideline glTwoMont;
    public final ImageView imageCardType;
    public final TextView labelImportantRecharge;
    public final TextView lastDigits;
    public final ProgressBar loader;

    @Bindable
    protected RechargeCardIntentViewModel mViewModel;
    public final TextInputEditText rechargeInput;
    public final TextInputEditText rechargeInputCvv;
    public final TextInputLayout rechargeInputLayout;
    public final TextInputLayout rechargeInputLayoutCvv;
    public final SwitchMaterial switchCvvDinamico;
    public final SwitchMaterial switchEasytrip;
    public final TextView typeCard;

    public abstract void setViewModel(RechargeCardIntentViewModel rechargeCardIntentViewModel);

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentSingleRechargeBinding(Object obj, View view, int i, TextView textView, Button button, Button button2, Button button3, Button button4, Button button5, Button button6, Button button7, MaterialCardView materialCardView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView2, TextView textView3, Guideline guideline, Guideline guideline2, Guideline guideline3, ImageView imageView, TextView textView4, TextView textView5, ProgressBar progressBar, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, SwitchMaterial switchMaterial, SwitchMaterial switchMaterial2, TextView textView6) {
        super(obj, view, i);
        this.acceptTermsConditionLabel = textView;
        this.btn1000 = button;
        this.btn200 = button2;
        this.btn400 = button3;
        this.btn600 = button4;
        this.btn800 = button5;
        this.btnBack = button6;
        this.btnContinue = button7;
        this.cardCardMaterial = materialCardView;
        this.clContainerMontoOptionsOne = constraintLayout;
        this.clContainerMontoOptionsTwo = constraintLayout2;
        this.cvvLabel = textView2;
        this.expiredDate = textView3;
        this.glThreeMont = guideline;
        this.glThreeSecond = guideline2;
        this.glTwoMont = guideline3;
        this.imageCardType = imageView;
        this.labelImportantRecharge = textView4;
        this.lastDigits = textView5;
        this.loader = progressBar;
        this.rechargeInput = textInputEditText;
        this.rechargeInputCvv = textInputEditText2;
        this.rechargeInputLayout = textInputLayout;
        this.rechargeInputLayoutCvv = textInputLayout2;
        this.switchCvvDinamico = switchMaterial;
        this.switchEasytrip = switchMaterial2;
        this.typeCard = textView6;
    }

    public RechargeCardIntentViewModel getViewModel() {
        return this.mViewModel;
    }

    public static FragmentSingleRechargeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentSingleRechargeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentSingleRechargeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_single_recharge, viewGroup, z, obj);
    }

    public static FragmentSingleRechargeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentSingleRechargeBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentSingleRechargeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_single_recharge, null, false, obj);
    }

    public static FragmentSingleRechargeBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentSingleRechargeBinding bind(View view, Object obj) {
        return (FragmentSingleRechargeBinding) bind(obj, view, R.layout.fragment_single_recharge);
    }
}
