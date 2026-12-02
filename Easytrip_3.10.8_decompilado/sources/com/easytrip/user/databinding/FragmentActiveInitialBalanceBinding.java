package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.easytrip.user.cases.activeInitialBalance.ActiveInitialBalanceViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class FragmentActiveInitialBalanceBinding extends ViewDataBinding {
    public final TextInputEditText accountInput;
    public final TextInputLayout accountInputLayout;
    public final Button btnContinue;
    public final ProgressBar loader;

    @Bindable
    protected ActiveInitialBalanceViewModel mViewModel;
    public final TextInputEditText orderNumberInput;
    public final TextInputLayout orderNumberInputLayout;
    public final ImageView tooltipOrderNumber;

    public abstract void setViewModel(ActiveInitialBalanceViewModel activeInitialBalanceViewModel);

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentActiveInitialBalanceBinding(Object obj, View view, int i, TextInputEditText textInputEditText, TextInputLayout textInputLayout, Button button, ProgressBar progressBar, TextInputEditText textInputEditText2, TextInputLayout textInputLayout2, ImageView imageView) {
        super(obj, view, i);
        this.accountInput = textInputEditText;
        this.accountInputLayout = textInputLayout;
        this.btnContinue = button;
        this.loader = progressBar;
        this.orderNumberInput = textInputEditText2;
        this.orderNumberInputLayout = textInputLayout2;
        this.tooltipOrderNumber = imageView;
    }

    public ActiveInitialBalanceViewModel getViewModel() {
        return this.mViewModel;
    }

    public static FragmentActiveInitialBalanceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentActiveInitialBalanceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentActiveInitialBalanceBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_active_initial_balance, viewGroup, z, obj);
    }

    public static FragmentActiveInitialBalanceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentActiveInitialBalanceBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentActiveInitialBalanceBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_active_initial_balance, null, false, obj);
    }

    public static FragmentActiveInitialBalanceBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentActiveInitialBalanceBinding bind(View view, Object obj) {
        return (FragmentActiveInitialBalanceBinding) bind(obj, view, R.layout.fragment_active_initial_balance);
    }
}
