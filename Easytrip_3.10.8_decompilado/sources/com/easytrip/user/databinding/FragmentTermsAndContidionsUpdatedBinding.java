package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;

/* loaded from: classes3.dex */
public abstract class FragmentTermsAndContidionsUpdatedBinding extends ViewDataBinding {
    public final Button btnContinue;
    public final AppCompatCheckBox cbAcceptTermsAndConditions;
    public final ConstraintLayout clContainerParent;
    public final ConstraintLayout clContainerTermsAndConditions;
    public final Guideline glOneTermsAndConditions;
    public final ProgressBar loader;
    public final TextView tvLogout;
    public final TextView tvTermsAndConditionsUserIndividual;
    public final TextView txtPleaseAcceptTermsAndConditions;
    public final TextView txtTitleTermsAndConditions;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentTermsAndContidionsUpdatedBinding(Object obj, View view, int i, Button button, AppCompatCheckBox appCompatCheckBox, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Guideline guideline, ProgressBar progressBar, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.btnContinue = button;
        this.cbAcceptTermsAndConditions = appCompatCheckBox;
        this.clContainerParent = constraintLayout;
        this.clContainerTermsAndConditions = constraintLayout2;
        this.glOneTermsAndConditions = guideline;
        this.loader = progressBar;
        this.tvLogout = textView;
        this.tvTermsAndConditionsUserIndividual = textView2;
        this.txtPleaseAcceptTermsAndConditions = textView3;
        this.txtTitleTermsAndConditions = textView4;
    }

    public static FragmentTermsAndContidionsUpdatedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentTermsAndContidionsUpdatedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentTermsAndContidionsUpdatedBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_terms_and_contidions_updated, viewGroup, z, obj);
    }

    public static FragmentTermsAndContidionsUpdatedBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentTermsAndContidionsUpdatedBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentTermsAndContidionsUpdatedBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_terms_and_contidions_updated, null, false, obj);
    }

    public static FragmentTermsAndContidionsUpdatedBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentTermsAndContidionsUpdatedBinding bind(View view, Object obj) {
        return (FragmentTermsAndContidionsUpdatedBinding) bind(obj, view, R.layout.fragment_terms_and_contidions_updated);
    }
}
