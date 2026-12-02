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
import com.easytrip.user.cases.changePassword.ChangePasswordViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class FragmentChangePasswordBinding extends ViewDataBinding {
    public final Button btnBack;
    public final Button btnContinue;
    public final TextInputEditText currentPasswordInput;
    public final TextInputLayout currentPasswordInputLayout;
    public final ProgressBar loader;

    @Bindable
    protected ChangePasswordViewModel mViewModel;
    public final TextInputEditText newPasswordConfirmationInput;
    public final TextInputLayout newPasswordConfirmationInputLayout;
    public final TextInputEditText newPasswordInput;
    public final TextInputLayout newPasswordInputLayout;
    public final TextView txtLabelRequiredFields;

    public abstract void setViewModel(ChangePasswordViewModel changePasswordViewModel);

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentChangePasswordBinding(Object obj, View view, int i, Button button, Button button2, TextInputEditText textInputEditText, TextInputLayout textInputLayout, ProgressBar progressBar, TextInputEditText textInputEditText2, TextInputLayout textInputLayout2, TextInputEditText textInputEditText3, TextInputLayout textInputLayout3, TextView textView) {
        super(obj, view, i);
        this.btnBack = button;
        this.btnContinue = button2;
        this.currentPasswordInput = textInputEditText;
        this.currentPasswordInputLayout = textInputLayout;
        this.loader = progressBar;
        this.newPasswordConfirmationInput = textInputEditText2;
        this.newPasswordConfirmationInputLayout = textInputLayout2;
        this.newPasswordInput = textInputEditText3;
        this.newPasswordInputLayout = textInputLayout3;
        this.txtLabelRequiredFields = textView;
    }

    public ChangePasswordViewModel getViewModel() {
        return this.mViewModel;
    }

    public static FragmentChangePasswordBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentChangePasswordBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentChangePasswordBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_change_password, viewGroup, z, obj);
    }

    public static FragmentChangePasswordBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentChangePasswordBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentChangePasswordBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_change_password, null, false, obj);
    }

    public static FragmentChangePasswordBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentChangePasswordBinding bind(View view, Object obj) {
        return (FragmentChangePasswordBinding) bind(obj, view, R.layout.fragment_change_password);
    }
}
