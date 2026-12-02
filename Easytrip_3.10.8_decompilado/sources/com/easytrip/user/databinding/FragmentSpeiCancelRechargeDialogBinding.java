package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;

/* loaded from: classes3.dex */
public abstract class FragmentSpeiCancelRechargeDialogBinding extends ViewDataBinding {
    public final AppCompatButton btnCancelRechargeStartNew;
    public final ImageButton btnClose;
    public final AppCompatButton btnKeepRecharge;
    public final ConstraintLayout clContainerContent;
    public final ConstraintLayout clContainerToolbar;
    public final NestedScrollView content;
    public final TextView txtDescriptionOne;
    public final TextView txtDescriptionTwo;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentSpeiCancelRechargeDialogBinding(Object obj, View view, int i, AppCompatButton appCompatButton, ImageButton imageButton, AppCompatButton appCompatButton2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, NestedScrollView nestedScrollView, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.btnCancelRechargeStartNew = appCompatButton;
        this.btnClose = imageButton;
        this.btnKeepRecharge = appCompatButton2;
        this.clContainerContent = constraintLayout;
        this.clContainerToolbar = constraintLayout2;
        this.content = nestedScrollView;
        this.txtDescriptionOne = textView;
        this.txtDescriptionTwo = textView2;
    }

    public static FragmentSpeiCancelRechargeDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentSpeiCancelRechargeDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentSpeiCancelRechargeDialogBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_spei_cancel_recharge_dialog, viewGroup, z, obj);
    }

    public static FragmentSpeiCancelRechargeDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentSpeiCancelRechargeDialogBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentSpeiCancelRechargeDialogBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_spei_cancel_recharge_dialog, null, false, obj);
    }

    public static FragmentSpeiCancelRechargeDialogBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentSpeiCancelRechargeDialogBinding bind(View view, Object obj) {
        return (FragmentSpeiCancelRechargeDialogBinding) bind(obj, view, R.layout.fragment_spei_cancel_recharge_dialog);
    }
}
