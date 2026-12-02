package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class FragmentDisputeReasonsBinding extends ViewDataBinding {
    public final Button btnCloseError;
    public final Button btnCloseSuccess;
    public final Button btnContinue;
    public final ConstraintLayout clContainerErrorData;
    public final ConstraintLayout clContainerMain;
    public final ConstraintLayout clContainerSuccessData;
    public final AutoCompleteTextView disputeReasonsAutocompleteTextview;
    public final TextInputLayout disputeReasonsInputLayout;
    public final ImageView ivCloseDialog;
    public final ImageView ivError;
    public final ImageView ivSuccess;
    public final ProgressBar loader;
    public final TextView txtLabelCompleted;
    public final TextView txtLabelCompletedError;
    public final TextView txtLabelDisputeReasons;
    public final TextView txtLabelErrorData;
    public final TextView txtLabelSuccessData;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentDisputeReasonsBinding(Object obj, View view, int i, Button button, Button button2, Button button3, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, AutoCompleteTextView autoCompleteTextView, TextInputLayout textInputLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ProgressBar progressBar, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i);
        this.btnCloseError = button;
        this.btnCloseSuccess = button2;
        this.btnContinue = button3;
        this.clContainerErrorData = constraintLayout;
        this.clContainerMain = constraintLayout2;
        this.clContainerSuccessData = constraintLayout3;
        this.disputeReasonsAutocompleteTextview = autoCompleteTextView;
        this.disputeReasonsInputLayout = textInputLayout;
        this.ivCloseDialog = imageView;
        this.ivError = imageView2;
        this.ivSuccess = imageView3;
        this.loader = progressBar;
        this.txtLabelCompleted = textView;
        this.txtLabelCompletedError = textView2;
        this.txtLabelDisputeReasons = textView3;
        this.txtLabelErrorData = textView4;
        this.txtLabelSuccessData = textView5;
    }

    public static FragmentDisputeReasonsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentDisputeReasonsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentDisputeReasonsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_dispute_reasons, viewGroup, z, obj);
    }

    public static FragmentDisputeReasonsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentDisputeReasonsBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentDisputeReasonsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_dispute_reasons, null, false, obj);
    }

    public static FragmentDisputeReasonsBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentDisputeReasonsBinding bind(View view, Object obj) {
        return (FragmentDisputeReasonsBinding) bind(obj, view, R.layout.fragment_dispute_reasons);
    }
}
