package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.easytrip.user.cases.addresses.create.CreateAddressViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class FragmentAddAddressesBinding extends ViewDataBinding {
    public final TextInputEditText addressInput;
    public final TextInputLayout addressInputLayout;
    public final TextInputEditText aliasInput;
    public final TextInputLayout aliasInputLayout;
    public final Button btnBack;
    public final Button btnContinue;
    public final TextInputEditText cityInput;
    public final TextInputLayout cityInputLayout;
    public final ImageView helpAlias;
    public final ProgressBar loader;

    @Bindable
    protected CreateAddressViewModel mViewModel;
    public final TextInputEditText referenceInput;
    public final TextInputLayout referenceInputLayout;
    public final AutoCompleteTextView statesAutocompleteTextview;
    public final TextInputLayout statesInputLayout;
    public final TextInputEditText suburbInput;
    public final TextInputLayout suburbInputLayout;
    public final TextView txtLabelRequiredFields;
    public final TextInputEditText zipCodeInput;
    public final TextInputLayout zipCodeInputLayout;

    public abstract void setViewModel(CreateAddressViewModel createAddressViewModel);

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentAddAddressesBinding(Object obj, View view, int i, TextInputEditText textInputEditText, TextInputLayout textInputLayout, TextInputEditText textInputEditText2, TextInputLayout textInputLayout2, Button button, Button button2, TextInputEditText textInputEditText3, TextInputLayout textInputLayout3, ImageView imageView, ProgressBar progressBar, TextInputEditText textInputEditText4, TextInputLayout textInputLayout4, AutoCompleteTextView autoCompleteTextView, TextInputLayout textInputLayout5, TextInputEditText textInputEditText5, TextInputLayout textInputLayout6, TextView textView, TextInputEditText textInputEditText6, TextInputLayout textInputLayout7) {
        super(obj, view, i);
        this.addressInput = textInputEditText;
        this.addressInputLayout = textInputLayout;
        this.aliasInput = textInputEditText2;
        this.aliasInputLayout = textInputLayout2;
        this.btnBack = button;
        this.btnContinue = button2;
        this.cityInput = textInputEditText3;
        this.cityInputLayout = textInputLayout3;
        this.helpAlias = imageView;
        this.loader = progressBar;
        this.referenceInput = textInputEditText4;
        this.referenceInputLayout = textInputLayout4;
        this.statesAutocompleteTextview = autoCompleteTextView;
        this.statesInputLayout = textInputLayout5;
        this.suburbInput = textInputEditText5;
        this.suburbInputLayout = textInputLayout6;
        this.txtLabelRequiredFields = textView;
        this.zipCodeInput = textInputEditText6;
        this.zipCodeInputLayout = textInputLayout7;
    }

    public CreateAddressViewModel getViewModel() {
        return this.mViewModel;
    }

    public static FragmentAddAddressesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentAddAddressesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentAddAddressesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_add_addresses, viewGroup, z, obj);
    }

    public static FragmentAddAddressesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentAddAddressesBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentAddAddressesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_add_addresses, null, false, obj);
    }

    public static FragmentAddAddressesBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentAddAddressesBinding bind(View view, Object obj) {
        return (FragmentAddAddressesBinding) bind(obj, view, R.layout.fragment_add_addresses);
    }
}
