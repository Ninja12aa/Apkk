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
import com.easytrip.user.cases.updateTag.UpdateTagViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class FragmentEditTagBinding extends ViewDataBinding {
    public final AutoCompleteTextView brandAutocompleteTextview;
    public final TextInputLayout brandInputLayout;
    public final Button btnBack;
    public final Button btnContinue;
    public final AutoCompleteTextView categoryCarAutocompleteTextview;
    public final TextInputLayout categoryCarInputLayout;
    public final ImageView helpAlias;
    public final ImageView helpTag;
    public final ProgressBar loader;

    @Bindable
    protected UpdateTagViewModel mViewModel;
    public final AutoCompleteTextView modelAutocompleteTextview;
    public final TextInputLayout modelInputLayout;
    public final TextInputEditText platesInput;
    public final TextInputLayout platesInputLayout;
    public final TextInputEditText tagPanInput;
    public final TextInputLayout tagPanInputLayout;
    public final TextView txtLabelRequiredFields;
    public final TextInputEditText vehicleAliasInput;
    public final TextInputLayout vehicleAliasInputLayout;
    public final TextInputEditText vehicleColorInput;
    public final TextInputLayout vehicleColorInputLayout;

    public abstract void setViewModel(UpdateTagViewModel updateTagViewModel);

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentEditTagBinding(Object obj, View view, int i, AutoCompleteTextView autoCompleteTextView, TextInputLayout textInputLayout, Button button, Button button2, AutoCompleteTextView autoCompleteTextView2, TextInputLayout textInputLayout2, ImageView imageView, ImageView imageView2, ProgressBar progressBar, AutoCompleteTextView autoCompleteTextView3, TextInputLayout textInputLayout3, TextInputEditText textInputEditText, TextInputLayout textInputLayout4, TextInputEditText textInputEditText2, TextInputLayout textInputLayout5, TextView textView, TextInputEditText textInputEditText3, TextInputLayout textInputLayout6, TextInputEditText textInputEditText4, TextInputLayout textInputLayout7) {
        super(obj, view, i);
        this.brandAutocompleteTextview = autoCompleteTextView;
        this.brandInputLayout = textInputLayout;
        this.btnBack = button;
        this.btnContinue = button2;
        this.categoryCarAutocompleteTextview = autoCompleteTextView2;
        this.categoryCarInputLayout = textInputLayout2;
        this.helpAlias = imageView;
        this.helpTag = imageView2;
        this.loader = progressBar;
        this.modelAutocompleteTextview = autoCompleteTextView3;
        this.modelInputLayout = textInputLayout3;
        this.platesInput = textInputEditText;
        this.platesInputLayout = textInputLayout4;
        this.tagPanInput = textInputEditText2;
        this.tagPanInputLayout = textInputLayout5;
        this.txtLabelRequiredFields = textView;
        this.vehicleAliasInput = textInputEditText3;
        this.vehicleAliasInputLayout = textInputLayout6;
        this.vehicleColorInput = textInputEditText4;
        this.vehicleColorInputLayout = textInputLayout7;
    }

    public UpdateTagViewModel getViewModel() {
        return this.mViewModel;
    }

    public static FragmentEditTagBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentEditTagBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentEditTagBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_edit_tag, viewGroup, z, obj);
    }

    public static FragmentEditTagBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentEditTagBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentEditTagBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_edit_tag, null, false, obj);
    }

    public static FragmentEditTagBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentEditTagBinding bind(View view, Object obj) {
        return (FragmentEditTagBinding) bind(obj, view, R.layout.fragment_edit_tag);
    }
}
