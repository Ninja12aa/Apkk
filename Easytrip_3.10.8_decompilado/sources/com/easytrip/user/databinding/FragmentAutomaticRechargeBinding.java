package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.ImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class FragmentAutomaticRechargeBinding extends ViewDataBinding {
    public final Button btnBack;
    public final Button btnContinue;
    public final AutoCompleteTextView rechargesTypesAutocompleteTextview;
    public final TextInputLayout rechargesTypesInputLayout;
    public final ImageView tooltipRechargeTypes;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentAutomaticRechargeBinding(Object obj, View view, int i, Button button, Button button2, AutoCompleteTextView autoCompleteTextView, TextInputLayout textInputLayout, ImageView imageView) {
        super(obj, view, i);
        this.btnBack = button;
        this.btnContinue = button2;
        this.rechargesTypesAutocompleteTextview = autoCompleteTextView;
        this.rechargesTypesInputLayout = textInputLayout;
        this.tooltipRechargeTypes = imageView;
    }

    public static FragmentAutomaticRechargeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentAutomaticRechargeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentAutomaticRechargeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_automatic_recharge, viewGroup, z, obj);
    }

    public static FragmentAutomaticRechargeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentAutomaticRechargeBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentAutomaticRechargeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_automatic_recharge, null, false, obj);
    }

    public static FragmentAutomaticRechargeBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentAutomaticRechargeBinding bind(View view, Object obj) {
        return (FragmentAutomaticRechargeBinding) bind(obj, view, R.layout.fragment_automatic_recharge);
    }
}
