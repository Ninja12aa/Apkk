package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.easytrip.user.cases.personalAccountUpdate.PersonalAccountUpdateViewModel;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class FragmentEditAccountBinding extends ViewDataBinding {
    public final Button btnBack;
    public final Button btnCancelAccount;
    public final Button btnContinue;
    public final MaterialButton btnDatePicker;
    public final TextInputEditText firstNameInput;
    public final TextInputLayout firstNameInputLayout;
    public final AutoCompleteTextView genderAutocompleteTextview;
    public final TextInputLayout genderInputLayout;
    public final TextInputEditText lastNameInput;
    public final TextInputLayout lastNameInputLayout;
    public final ProgressBar loader;

    @Bindable
    protected PersonalAccountUpdateViewModel mViewModel;
    public final TextInputEditText phoneInput;
    public final TextInputLayout phoneInputLayout;
    public final TextView txtLabelRequiredFields;

    public abstract void setViewModel(PersonalAccountUpdateViewModel personalAccountUpdateViewModel);

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentEditAccountBinding(Object obj, View view, int i, Button button, Button button2, Button button3, MaterialButton materialButton, TextInputEditText textInputEditText, TextInputLayout textInputLayout, AutoCompleteTextView autoCompleteTextView, TextInputLayout textInputLayout2, TextInputEditText textInputEditText2, TextInputLayout textInputLayout3, ProgressBar progressBar, TextInputEditText textInputEditText3, TextInputLayout textInputLayout4, TextView textView) {
        super(obj, view, i);
        this.btnBack = button;
        this.btnCancelAccount = button2;
        this.btnContinue = button3;
        this.btnDatePicker = materialButton;
        this.firstNameInput = textInputEditText;
        this.firstNameInputLayout = textInputLayout;
        this.genderAutocompleteTextview = autoCompleteTextView;
        this.genderInputLayout = textInputLayout2;
        this.lastNameInput = textInputEditText2;
        this.lastNameInputLayout = textInputLayout3;
        this.loader = progressBar;
        this.phoneInput = textInputEditText3;
        this.phoneInputLayout = textInputLayout4;
        this.txtLabelRequiredFields = textView;
    }

    public PersonalAccountUpdateViewModel getViewModel() {
        return this.mViewModel;
    }

    public static FragmentEditAccountBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentEditAccountBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentEditAccountBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_edit_account, viewGroup, z, obj);
    }

    public static FragmentEditAccountBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentEditAccountBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentEditAccountBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_edit_account, null, false, obj);
    }

    public static FragmentEditAccountBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentEditAccountBinding bind(View view, Object obj) {
        return (FragmentEditAccountBinding) bind(obj, view, R.layout.fragment_edit_account);
    }
}
