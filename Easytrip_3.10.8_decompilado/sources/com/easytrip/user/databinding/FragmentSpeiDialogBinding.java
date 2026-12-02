package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.material.card.MaterialCardView;

/* loaded from: classes3.dex */
public abstract class FragmentSpeiDialogBinding extends ViewDataBinding {
    public final ImageButton btnClose;
    public final MaterialCardView cardInstructions;
    public final ConstraintLayout clContainerBeneficiario;
    public final ConstraintLayout clContainerCLABE;
    public final ConstraintLayout clContainerContent;
    public final ConstraintLayout clContainerInstructions;
    public final ConstraintLayout clContainerNameBank;
    public final ConstraintLayout clContainerReferencia;
    public final ConstraintLayout clContainerToolbar;
    public final ConstraintLayout clContainerTotalCost;
    public final NestedScrollView content;
    public final Guideline glInstructions;
    public final ImageView ivBeneficiarioCopy;
    public final ImageView ivCLABECopy;
    public final ImageView ivIconSpeiInstruccions;
    public final ImageView ivReferenceCopy;
    public final ImageView textView;
    public final TextView txtBeneficiario;
    public final TextView txtBeneficiarioContent;
    public final TextView txtCLABE;
    public final TextView txtCLABEContent;
    public final TextView txtDescrriptionInstruccions;
    public final TextView txtLabelInstructions;
    public final TextView txtNameBank;
    public final TextView txtNameBankContent;
    public final TextView txtReferencia;
    public final TextView txtReferenciaContent;
    public final TextView txtTotalCost;
    public final TextView txtTotalCostContent;
    public final View vOne;
    public final View vThree;
    public final View vTwo;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentSpeiDialogBinding(Object obj, View view, int i, ImageButton imageButton, MaterialCardView materialCardView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, ConstraintLayout constraintLayout6, ConstraintLayout constraintLayout7, ConstraintLayout constraintLayout8, NestedScrollView nestedScrollView, Guideline guideline, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, View view2, View view3, View view4) {
        super(obj, view, i);
        this.btnClose = imageButton;
        this.cardInstructions = materialCardView;
        this.clContainerBeneficiario = constraintLayout;
        this.clContainerCLABE = constraintLayout2;
        this.clContainerContent = constraintLayout3;
        this.clContainerInstructions = constraintLayout4;
        this.clContainerNameBank = constraintLayout5;
        this.clContainerReferencia = constraintLayout6;
        this.clContainerToolbar = constraintLayout7;
        this.clContainerTotalCost = constraintLayout8;
        this.content = nestedScrollView;
        this.glInstructions = guideline;
        this.ivBeneficiarioCopy = imageView;
        this.ivCLABECopy = imageView2;
        this.ivIconSpeiInstruccions = imageView3;
        this.ivReferenceCopy = imageView4;
        this.textView = imageView5;
        this.txtBeneficiario = textView;
        this.txtBeneficiarioContent = textView2;
        this.txtCLABE = textView3;
        this.txtCLABEContent = textView4;
        this.txtDescrriptionInstruccions = textView5;
        this.txtLabelInstructions = textView6;
        this.txtNameBank = textView7;
        this.txtNameBankContent = textView8;
        this.txtReferencia = textView9;
        this.txtReferenciaContent = textView10;
        this.txtTotalCost = textView11;
        this.txtTotalCostContent = textView12;
        this.vOne = view2;
        this.vThree = view3;
        this.vTwo = view4;
    }

    public static FragmentSpeiDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentSpeiDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentSpeiDialogBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_spei_dialog, viewGroup, z, obj);
    }

    public static FragmentSpeiDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentSpeiDialogBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentSpeiDialogBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_spei_dialog, null, false, obj);
    }

    public static FragmentSpeiDialogBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentSpeiDialogBinding bind(View view, Object obj) {
        return (FragmentSpeiDialogBinding) bind(obj, view, R.layout.fragment_spei_dialog);
    }
}
