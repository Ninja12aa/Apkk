package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;

/* loaded from: classes3.dex */
public abstract class FragmentSpeiHaveMoneyRechargeDialogBinding extends ViewDataBinding {
    public final AppCompatButton btnClose;
    public final AppCompatButton btnCloseText;
    public final ConstraintLayout clContainerContent;
    public final ConstraintLayout clContainerToolbar;
    public final NestedScrollView content;
    public final TextView txtDescriptionOne;
    public final TextView txtDescriptionTwo;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentSpeiHaveMoneyRechargeDialogBinding(Object obj, View view, int i, AppCompatButton appCompatButton, AppCompatButton appCompatButton2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, NestedScrollView nestedScrollView, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.btnClose = appCompatButton;
        this.btnCloseText = appCompatButton2;
        this.clContainerContent = constraintLayout;
        this.clContainerToolbar = constraintLayout2;
        this.content = nestedScrollView;
        this.txtDescriptionOne = textView;
        this.txtDescriptionTwo = textView2;
    }

    public static FragmentSpeiHaveMoneyRechargeDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentSpeiHaveMoneyRechargeDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentSpeiHaveMoneyRechargeDialogBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_spei_have_money_recharge_dialog, viewGroup, z, obj);
    }

    public static FragmentSpeiHaveMoneyRechargeDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentSpeiHaveMoneyRechargeDialogBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentSpeiHaveMoneyRechargeDialogBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_spei_have_money_recharge_dialog, null, false, obj);
    }

    public static FragmentSpeiHaveMoneyRechargeDialogBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentSpeiHaveMoneyRechargeDialogBinding bind(View view, Object obj) {
        return (FragmentSpeiHaveMoneyRechargeDialogBinding) bind(obj, view, R.layout.fragment_spei_have_money_recharge_dialog);
    }
}
