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
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.easytrip.user.cases.activeNewTag.ActiveNewTagViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class FragmentActiveNewTagBinding extends ViewDataBinding {
    public final AutoCompleteTextView brandAutocompleteTextview;
    public final TextInputLayout brandInputLayout;
    public final Button btnBack;
    public final Button btnContinue;
    public final AutoCompleteTextView categoryCarAutocompleteTextview;
    public final TextInputLayout categoryCarInputLayout;
    public final ConstraintLayout clContainerTag;
    public final Guideline glOneTagRegister;
    public final ImageView helpAlias;
    public final ImageView helpTag;
    public final ImageView ivCaptureBarCode;
    public final ProgressBar loader;

    @Bindable
    protected ActiveNewTagViewModel mViewModel;
    public final AutoCompleteTextView modelAutocompleteTextview;
    public final TextInputLayout modelInputLayout;
    public final TextInputEditText platesInput;
    public final TextInputLayout platesInputLayout;
    public final EditText tagPanInput;
    public final TextView txtLabelRequiredFields;
    public final TextInputEditText vehicleAliasInput;
    public final TextInputLayout vehicleAliasInputLayout;
    public final TextInputEditText vehicleColorInput;
    public final TextInputLayout vehicleColorInputLayout;

    public abstract void setViewModel(ActiveNewTagViewModel activeNewTagViewModel);

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentActiveNewTagBinding(Object obj, View view, int i, AutoCompleteTextView autoCompleteTextView, TextInputLayout textInputLayout, Button button, Button button2, AutoCompleteTextView autoCompleteTextView2, TextInputLayout textInputLayout2, ConstraintLayout constraintLayout, Guideline guideline, ImageView imageView, ImageView imageView2, ImageView imageView3, ProgressBar progressBar, AutoCompleteTextView autoCompleteTextView3, TextInputLayout textInputLayout3, TextInputEditText textInputEditText, TextInputLayout textInputLayout4, EditText editText, TextView textView, TextInputEditText textInputEditText2, TextInputLayout textInputLayout5, TextInputEditText textInputEditText3, TextInputLayout textInputLayout6) {
        super(obj, view, i);
        this.brandAutocompleteTextview = autoCompleteTextView;
        this.brandInputLayout = textInputLayout;
        this.btnBack = button;
        this.btnContinue = button2;
        this.categoryCarAutocompleteTextview = autoCompleteTextView2;
        this.categoryCarInputLayout = textInputLayout2;
        this.clContainerTag = constraintLayout;
        this.glOneTagRegister = guideline;
        this.helpAlias = imageView;
        this.helpTag = imageView2;
        this.ivCaptureBarCode = imageView3;
        this.loader = progressBar;
        this.modelAutocompleteTextview = autoCompleteTextView3;
        this.modelInputLayout = textInputLayout3;
        this.platesInput = textInputEditText;
        this.platesInputLayout = textInputLayout4;
        this.tagPanInput = editText;
        this.txtLabelRequiredFields = textView;
        this.vehicleAliasInput = textInputEditText2;
        this.vehicleAliasInputLayout = textInputLayout5;
        this.vehicleColorInput = textInputEditText3;
        this.vehicleColorInputLayout = textInputLayout6;
    }

    public ActiveNewTagViewModel getViewModel() {
        return this.mViewModel;
    }

    public static FragmentActiveNewTagBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentActiveNewTagBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentActiveNewTagBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_active_new_tag, viewGroup, z, obj);
    }

    public static FragmentActiveNewTagBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentActiveNewTagBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentActiveNewTagBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_active_new_tag, null, false, obj);
    }

    public static FragmentActiveNewTagBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentActiveNewTagBinding bind(View view, Object obj) {
        return (FragmentActiveNewTagBinding) bind(obj, view, R.layout.fragment_active_new_tag);
    }
}
