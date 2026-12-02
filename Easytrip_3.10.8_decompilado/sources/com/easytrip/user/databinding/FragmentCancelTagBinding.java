package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class FragmentCancelTagBinding extends ViewDataBinding {
    public final AutoCompleteTextView autocompleteTextview;
    public final Button btnBack;
    public final Button btnContinue;
    public final ProgressBar loader;
    public final TextInputLayout spinnerInputLayout;
    public final TextView txtTitle;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentCancelTagBinding(Object obj, View view, int i, AutoCompleteTextView autoCompleteTextView, Button button, Button button2, ProgressBar progressBar, TextInputLayout textInputLayout, TextView textView) {
        super(obj, view, i);
        this.autocompleteTextview = autoCompleteTextView;
        this.btnBack = button;
        this.btnContinue = button2;
        this.loader = progressBar;
        this.spinnerInputLayout = textInputLayout;
        this.txtTitle = textView;
    }

    public static FragmentCancelTagBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentCancelTagBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentCancelTagBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_cancel_tag, viewGroup, z, obj);
    }

    public static FragmentCancelTagBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentCancelTagBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentCancelTagBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_cancel_tag, null, false, obj);
    }

    public static FragmentCancelTagBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentCancelTagBinding bind(View view, Object obj) {
        return (FragmentCancelTagBinding) bind(obj, view, R.layout.fragment_cancel_tag);
    }
}
