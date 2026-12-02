package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.easytrip.user.cases.newCard.NewCardViewModel;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class FragmentAddNewCardBinding extends ViewDataBinding {
    public final TextView acceptTermsConditionLabel;
    public final TextInputEditText addressInput;
    public final TextInputLayout addressInputLayout;
    public final Button btnContinue;
    public final TextInputEditText cityInput;
    public final TextInputLayout cityInputLayout;
    public final ConstraintLayout clContainerMonthYear;
    public final AutoCompleteTextView countriesAutocompleteTextview;
    public final TextInputLayout countriesInputLayout;
    public final TextInputEditText cvcCodeInput;
    public final TextInputLayout cvcCodeInputLayout;
    public final EditText etMonthValue;
    public final EditText etYearValue;
    public final ImageView helpCvc;
    public final ImageView helpYearMonth;
    public final ProgressBar loader;

    @Bindable
    protected NewCardViewModel mViewModel;
    public final TextInputEditText nameInput;
    public final TextInputLayout nameInputLayout;
    public final TextInputEditText numberInput;
    public final TextInputLayout numberInputLayout;
    public final TextInputEditText stateInput;
    public final TextInputLayout stateInputLayout;
    public final SwitchMaterial switchEasytrip;
    public final TextView tvDivisorTA;
    public final TextInputEditText zipCodeInput;
    public final TextInputLayout zipCodeInputLayout;

    public abstract void setViewModel(NewCardViewModel newCardViewModel);

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentAddNewCardBinding(Object obj, View view, int i, TextView textView, TextInputEditText textInputEditText, TextInputLayout textInputLayout, Button button, TextInputEditText textInputEditText2, TextInputLayout textInputLayout2, ConstraintLayout constraintLayout, AutoCompleteTextView autoCompleteTextView, TextInputLayout textInputLayout3, TextInputEditText textInputEditText3, TextInputLayout textInputLayout4, EditText editText, EditText editText2, ImageView imageView, ImageView imageView2, ProgressBar progressBar, TextInputEditText textInputEditText4, TextInputLayout textInputLayout5, TextInputEditText textInputEditText5, TextInputLayout textInputLayout6, TextInputEditText textInputEditText6, TextInputLayout textInputLayout7, SwitchMaterial switchMaterial, TextView textView2, TextInputEditText textInputEditText7, TextInputLayout textInputLayout8) {
        super(obj, view, i);
        this.acceptTermsConditionLabel = textView;
        this.addressInput = textInputEditText;
        this.addressInputLayout = textInputLayout;
        this.btnContinue = button;
        this.cityInput = textInputEditText2;
        this.cityInputLayout = textInputLayout2;
        this.clContainerMonthYear = constraintLayout;
        this.countriesAutocompleteTextview = autoCompleteTextView;
        this.countriesInputLayout = textInputLayout3;
        this.cvcCodeInput = textInputEditText3;
        this.cvcCodeInputLayout = textInputLayout4;
        this.etMonthValue = editText;
        this.etYearValue = editText2;
        this.helpCvc = imageView;
        this.helpYearMonth = imageView2;
        this.loader = progressBar;
        this.nameInput = textInputEditText4;
        this.nameInputLayout = textInputLayout5;
        this.numberInput = textInputEditText5;
        this.numberInputLayout = textInputLayout6;
        this.stateInput = textInputEditText6;
        this.stateInputLayout = textInputLayout7;
        this.switchEasytrip = switchMaterial;
        this.tvDivisorTA = textView2;
        this.zipCodeInput = textInputEditText7;
        this.zipCodeInputLayout = textInputLayout8;
    }

    public NewCardViewModel getViewModel() {
        return this.mViewModel;
    }

    public static FragmentAddNewCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentAddNewCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentAddNewCardBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_add_new_card, viewGroup, z, obj);
    }

    public static FragmentAddNewCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentAddNewCardBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentAddNewCardBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_add_new_card, null, false, obj);
    }

    public static FragmentAddNewCardBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentAddNewCardBinding bind(View view, Object obj) {
        return (FragmentAddNewCardBinding) bind(obj, view, R.layout.fragment_add_new_card);
    }
}
