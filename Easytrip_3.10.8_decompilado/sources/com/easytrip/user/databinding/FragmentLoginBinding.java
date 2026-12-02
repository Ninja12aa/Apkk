package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.easytrip.user.cases.login.LoginViewModel;
import com.facebook.login.widget.LoginButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class FragmentLoginBinding extends ViewDataBinding {
    public final TextInputEditText accountInput;
    public final TextInputLayout accountInputLayout;
    public final Button btnContinue;
    public final TextView btnForgotNip;
    public final Button btnRegister;
    public final ImageView imgHeader;
    public final ProgressBar loader;
    public final ProgressBar loaderFacebook;
    public final ProgressBar loaderGoogle;
    public final LoginButton loginButton;

    @Bindable
    protected LoginViewModel mViewModel;
    public final TextInputEditText passwordInput;
    public final TextInputLayout passwordInputLayout;
    public final Button signInButtonGoogle;
    public final TextView txtCreateAccountLabel;
    public final TextView txtDesc;
    public final TextView txtDescWelcome;
    public final TextView txtNoAccountLabel;
    public final TextView txtTitle;

    public abstract void setViewModel(LoginViewModel loginViewModel);

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentLoginBinding(Object obj, View view, int i, TextInputEditText textInputEditText, TextInputLayout textInputLayout, Button button, TextView textView, Button button2, ImageView imageView, ProgressBar progressBar, ProgressBar progressBar2, ProgressBar progressBar3, LoginButton loginButton, TextInputEditText textInputEditText2, TextInputLayout textInputLayout2, Button button3, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        super(obj, view, i);
        this.accountInput = textInputEditText;
        this.accountInputLayout = textInputLayout;
        this.btnContinue = button;
        this.btnForgotNip = textView;
        this.btnRegister = button2;
        this.imgHeader = imageView;
        this.loader = progressBar;
        this.loaderFacebook = progressBar2;
        this.loaderGoogle = progressBar3;
        this.loginButton = loginButton;
        this.passwordInput = textInputEditText2;
        this.passwordInputLayout = textInputLayout2;
        this.signInButtonGoogle = button3;
        this.txtCreateAccountLabel = textView2;
        this.txtDesc = textView3;
        this.txtDescWelcome = textView4;
        this.txtNoAccountLabel = textView5;
        this.txtTitle = textView6;
    }

    public LoginViewModel getViewModel() {
        return this.mViewModel;
    }

    public static FragmentLoginBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentLoginBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentLoginBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_login, viewGroup, z, obj);
    }

    public static FragmentLoginBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentLoginBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentLoginBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_login, null, false, obj);
    }

    public static FragmentLoginBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentLoginBinding bind(View view, Object obj) {
        return (FragmentLoginBinding) bind(obj, view, R.layout.fragment_login);
    }
}
