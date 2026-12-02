package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class FragmentConfigAutomaticBillingBinding extends ViewDataBinding {
    public final TextView btnAddRfc;
    public final MaterialButton btnContinue;
    public final MaterialButton btnDesactive;
    public final ConstraintLayout clMainContainer;
    public final ProgressBar loader;
    public final AutoCompleteTextView perdiosAutocompleteTextview;
    public final TextInputLayout periodsInputLayout;
    public final AutoCompleteTextView rfcAutocompleteTextview;
    public final TextInputLayout rfcInputLayout;
    public final ScrollView scroll;
    public final TextView txtSubtitleLabel;
    public final TextView txtSubtitleValue;
    public final TextView txtTitleLabel;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentConfigAutomaticBillingBinding(Object obj, View view, int i, TextView textView, MaterialButton materialButton, MaterialButton materialButton2, ConstraintLayout constraintLayout, ProgressBar progressBar, AutoCompleteTextView autoCompleteTextView, TextInputLayout textInputLayout, AutoCompleteTextView autoCompleteTextView2, TextInputLayout textInputLayout2, ScrollView scrollView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.btnAddRfc = textView;
        this.btnContinue = materialButton;
        this.btnDesactive = materialButton2;
        this.clMainContainer = constraintLayout;
        this.loader = progressBar;
        this.perdiosAutocompleteTextview = autoCompleteTextView;
        this.periodsInputLayout = textInputLayout;
        this.rfcAutocompleteTextview = autoCompleteTextView2;
        this.rfcInputLayout = textInputLayout2;
        this.scroll = scrollView;
        this.txtSubtitleLabel = textView2;
        this.txtSubtitleValue = textView3;
        this.txtTitleLabel = textView4;
    }

    public static FragmentConfigAutomaticBillingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentConfigAutomaticBillingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentConfigAutomaticBillingBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_config_automatic_billing, viewGroup, z, obj);
    }

    public static FragmentConfigAutomaticBillingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentConfigAutomaticBillingBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentConfigAutomaticBillingBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_config_automatic_billing, null, false, obj);
    }

    public static FragmentConfigAutomaticBillingBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentConfigAutomaticBillingBinding bind(View view, Object obj) {
        return (FragmentConfigAutomaticBillingBinding) bind(obj, view, R.layout.fragment_config_automatic_billing);
    }
}
