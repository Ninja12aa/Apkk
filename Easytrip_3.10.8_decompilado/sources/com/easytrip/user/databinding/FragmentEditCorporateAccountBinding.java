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
import com.easytrip.user.cases.corporateAccountUpdate.CorporateAccountViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class FragmentEditCorporateAccountBinding extends ViewDataBinding {
    public final Button btnBack;
    public final Button btnCancelAccount;
    public final Button btnContinue;
    public final AutoCompleteTextView businessTypeAutocompleteTextview;
    public final TextInputLayout businessTypeInputLayout;
    public final TextInputEditText contactInput;
    public final TextInputLayout contactInputLayout;
    public final TextInputEditText designationInput;
    public final TextInputLayout designationInputLayout;
    public final ImageView helpRfc;
    public final ProgressBar loader;

    @Bindable
    protected CorporateAccountViewModel mViewModel;
    public final TextInputEditText phoneInput;
    public final TextInputLayout phoneInputLayout;
    public final TextInputEditText rfcInput;
    public final TextInputLayout rfcInputLayout;
    public final TextView txtLabelRequiredFields;

    public abstract void setViewModel(CorporateAccountViewModel corporateAccountViewModel);

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentEditCorporateAccountBinding(Object obj, View view, int i, Button button, Button button2, Button button3, AutoCompleteTextView autoCompleteTextView, TextInputLayout textInputLayout, TextInputEditText textInputEditText, TextInputLayout textInputLayout2, TextInputEditText textInputEditText2, TextInputLayout textInputLayout3, ImageView imageView, ProgressBar progressBar, TextInputEditText textInputEditText3, TextInputLayout textInputLayout4, TextInputEditText textInputEditText4, TextInputLayout textInputLayout5, TextView textView) {
        super(obj, view, i);
        this.btnBack = button;
        this.btnCancelAccount = button2;
        this.btnContinue = button3;
        this.businessTypeAutocompleteTextview = autoCompleteTextView;
        this.businessTypeInputLayout = textInputLayout;
        this.contactInput = textInputEditText;
        this.contactInputLayout = textInputLayout2;
        this.designationInput = textInputEditText2;
        this.designationInputLayout = textInputLayout3;
        this.helpRfc = imageView;
        this.loader = progressBar;
        this.phoneInput = textInputEditText3;
        this.phoneInputLayout = textInputLayout4;
        this.rfcInput = textInputEditText4;
        this.rfcInputLayout = textInputLayout5;
        this.txtLabelRequiredFields = textView;
    }

    public CorporateAccountViewModel getViewModel() {
        return this.mViewModel;
    }

    public static FragmentEditCorporateAccountBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentEditCorporateAccountBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentEditCorporateAccountBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_edit_corporate_account, viewGroup, z, obj);
    }

    public static FragmentEditCorporateAccountBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentEditCorporateAccountBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentEditCorporateAccountBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_edit_corporate_account, null, false, obj);
    }

    public static FragmentEditCorporateAccountBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentEditCorporateAccountBinding bind(View view, Object obj) {
        return (FragmentEditCorporateAccountBinding) bind(obj, view, R.layout.fragment_edit_corporate_account);
    }
}
