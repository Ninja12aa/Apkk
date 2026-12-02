package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.easytrip.user.cases.register.RegisterViewModel;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class FragmentRegisterBinding extends ViewDataBinding {
    public final TextView acceptPrivacyLabel;
    public final TextView acceptTermsConditionLabel;
    public final TextInputEditText accountInput;
    public final TextInputLayout accountInputLayout;
    public final Button btnContinue;
    public final ConstraintLayout clContainerTag;
    public final Guideline glOneTagRegister;
    public final ImageView helpTag;
    public final ImageView imgHeader;
    public final ImageView ivCaptureBarCode;
    public final ProgressBar loader;

    @Bindable
    protected RegisterViewModel mViewModel;
    public final TextInputEditText passwordConfirmInput;
    public final TextInputLayout passwordConfirmInputLayout;
    public final TextInputEditText passwordInput;
    public final TextInputLayout passwordInputLayout;
    public final SwitchMaterial switchTermsConditions;
    public final EditText tagInput;
    public final TextInputEditText telInput;
    public final TextInputLayout telInputLayout;
    public final TextView txtDesc;
    public final TextView txtLabelAux;
    public final TextView txtLabelFirstAux;
    public final TextView txtLabelRequiredFields;
    public final TextView txtTitle;

    public abstract void setViewModel(RegisterViewModel registerViewModel);

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentRegisterBinding(Object obj, View view, int i, TextView textView, TextView textView2, TextInputEditText textInputEditText, TextInputLayout textInputLayout, Button button, ConstraintLayout constraintLayout, Guideline guideline, ImageView imageView, ImageView imageView2, ImageView imageView3, ProgressBar progressBar, TextInputEditText textInputEditText2, TextInputLayout textInputLayout2, TextInputEditText textInputEditText3, TextInputLayout textInputLayout3, SwitchMaterial switchMaterial, EditText editText, TextInputEditText textInputEditText4, TextInputLayout textInputLayout4, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        super(obj, view, i);
        this.acceptPrivacyLabel = textView;
        this.acceptTermsConditionLabel = textView2;
        this.accountInput = textInputEditText;
        this.accountInputLayout = textInputLayout;
        this.btnContinue = button;
        this.clContainerTag = constraintLayout;
        this.glOneTagRegister = guideline;
        this.helpTag = imageView;
        this.imgHeader = imageView2;
        this.ivCaptureBarCode = imageView3;
        this.loader = progressBar;
        this.passwordConfirmInput = textInputEditText2;
        this.passwordConfirmInputLayout = textInputLayout2;
        this.passwordInput = textInputEditText3;
        this.passwordInputLayout = textInputLayout3;
        this.switchTermsConditions = switchMaterial;
        this.tagInput = editText;
        this.telInput = textInputEditText4;
        this.telInputLayout = textInputLayout4;
        this.txtDesc = textView3;
        this.txtLabelAux = textView4;
        this.txtLabelFirstAux = textView5;
        this.txtLabelRequiredFields = textView6;
        this.txtTitle = textView7;
    }

    public RegisterViewModel getViewModel() {
        return this.mViewModel;
    }

    public static FragmentRegisterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentRegisterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentRegisterBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_register, viewGroup, z, obj);
    }

    public static FragmentRegisterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentRegisterBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentRegisterBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_register, null, false, obj);
    }

    public static FragmentRegisterBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentRegisterBinding bind(View view, Object obj) {
        return (FragmentRegisterBinding) bind(obj, view, R.layout.fragment_register);
    }
}
