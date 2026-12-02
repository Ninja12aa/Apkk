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
import com.easytrip.user.cases.addressesInvoices.create.CreateAddressInvoiceViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class FragmentAddAddressesInvoicesBinding extends ViewDataBinding {
    public final TextInputEditText addressInput;
    public final TextInputLayout addressInputLayout;
    public final Button btnBack;
    public final Button btnContinue;
    public final TextInputEditText businessNameInput;
    public final TextInputLayout businessNameInputLayout;
    public final TextInputLayout cfdiInputLayout;
    public final AutoCompleteTextView cfdisAutocompleteTextview;
    public final TextInputEditText cityInput;
    public final TextInputLayout cityInputLayout;
    public final AutoCompleteTextView fiscalRegimesAutocompleteTextview;
    public final TextInputLayout fiscalRegimesInputLayout;
    public final ImageView helpRfc;
    public final ProgressBar loader;

    @Bindable
    protected CreateAddressInvoiceViewModel mViewModel;
    public final TextInputEditText referenceInput;
    public final TextInputLayout referenceInputLayout;
    public final TextInputEditText rfcInput;
    public final TextInputLayout rfcInputLayout;
    public final AutoCompleteTextView statesAutocompleteTextview;
    public final TextInputLayout statesInputLayout;
    public final TextInputEditText suburbInput;
    public final TextInputLayout suburbInputLayout;
    public final TextView txtLabelRequiredFields;
    public final TextInputEditText zipCodeInput;
    public final TextInputLayout zipCodeInputLayout;

    public abstract void setViewModel(CreateAddressInvoiceViewModel createAddressInvoiceViewModel);

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentAddAddressesInvoicesBinding(Object obj, View view, int i, TextInputEditText textInputEditText, TextInputLayout textInputLayout, Button button, Button button2, TextInputEditText textInputEditText2, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, AutoCompleteTextView autoCompleteTextView, TextInputEditText textInputEditText3, TextInputLayout textInputLayout4, AutoCompleteTextView autoCompleteTextView2, TextInputLayout textInputLayout5, ImageView imageView, ProgressBar progressBar, TextInputEditText textInputEditText4, TextInputLayout textInputLayout6, TextInputEditText textInputEditText5, TextInputLayout textInputLayout7, AutoCompleteTextView autoCompleteTextView3, TextInputLayout textInputLayout8, TextInputEditText textInputEditText6, TextInputLayout textInputLayout9, TextView textView, TextInputEditText textInputEditText7, TextInputLayout textInputLayout10) {
        super(obj, view, i);
        this.addressInput = textInputEditText;
        this.addressInputLayout = textInputLayout;
        this.btnBack = button;
        this.btnContinue = button2;
        this.businessNameInput = textInputEditText2;
        this.businessNameInputLayout = textInputLayout2;
        this.cfdiInputLayout = textInputLayout3;
        this.cfdisAutocompleteTextview = autoCompleteTextView;
        this.cityInput = textInputEditText3;
        this.cityInputLayout = textInputLayout4;
        this.fiscalRegimesAutocompleteTextview = autoCompleteTextView2;
        this.fiscalRegimesInputLayout = textInputLayout5;
        this.helpRfc = imageView;
        this.loader = progressBar;
        this.referenceInput = textInputEditText4;
        this.referenceInputLayout = textInputLayout6;
        this.rfcInput = textInputEditText5;
        this.rfcInputLayout = textInputLayout7;
        this.statesAutocompleteTextview = autoCompleteTextView3;
        this.statesInputLayout = textInputLayout8;
        this.suburbInput = textInputEditText6;
        this.suburbInputLayout = textInputLayout9;
        this.txtLabelRequiredFields = textView;
        this.zipCodeInput = textInputEditText7;
        this.zipCodeInputLayout = textInputLayout10;
    }

    public CreateAddressInvoiceViewModel getViewModel() {
        return this.mViewModel;
    }

    public static FragmentAddAddressesInvoicesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentAddAddressesInvoicesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentAddAddressesInvoicesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_add_addresses_invoices, viewGroup, z, obj);
    }

    public static FragmentAddAddressesInvoicesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentAddAddressesInvoicesBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentAddAddressesInvoicesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_add_addresses_invoices, null, false, obj);
    }

    public static FragmentAddAddressesInvoicesBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentAddAddressesInvoicesBinding bind(View view, Object obj) {
        return (FragmentAddAddressesInvoicesBinding) bind(obj, view, R.layout.fragment_add_addresses_invoices);
    }
}
