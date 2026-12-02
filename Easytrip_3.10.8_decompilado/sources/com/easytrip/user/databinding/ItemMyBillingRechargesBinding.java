package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

/* loaded from: classes3.dex */
public abstract class ItemMyBillingRechargesBinding extends ViewDataBinding {
    public final ImageView billingChevron;
    public final MaterialCardView cardRecharge;
    public final ConstraintLayout clContainerIconActive;
    public final Guideline glOne;
    public final MaterialButton iconActiveBlue;
    public final MaterialButton iconActiveOrange;
    public final TextView tvAmountRecharge;
    public final TextView tvDateRecharge;
    public final TextView tvNamePayment;
    public final TextView tvStatusPayment;
    public final TextView tvTypePayment;

    /* JADX INFO: Access modifiers changed from: protected */
    public ItemMyBillingRechargesBinding(Object obj, View view, int i, ImageView imageView, MaterialCardView materialCardView, ConstraintLayout constraintLayout, Guideline guideline, MaterialButton materialButton, MaterialButton materialButton2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i);
        this.billingChevron = imageView;
        this.cardRecharge = materialCardView;
        this.clContainerIconActive = constraintLayout;
        this.glOne = guideline;
        this.iconActiveBlue = materialButton;
        this.iconActiveOrange = materialButton2;
        this.tvAmountRecharge = textView;
        this.tvDateRecharge = textView2;
        this.tvNamePayment = textView3;
        this.tvStatusPayment = textView4;
        this.tvTypePayment = textView5;
    }

    public static ItemMyBillingRechargesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemMyBillingRechargesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemMyBillingRechargesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_my_billing_recharges, viewGroup, z, obj);
    }

    public static ItemMyBillingRechargesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemMyBillingRechargesBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemMyBillingRechargesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_my_billing_recharges, null, false, obj);
    }

    public static ItemMyBillingRechargesBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemMyBillingRechargesBinding bind(View view, Object obj) {
        return (ItemMyBillingRechargesBinding) bind(obj, view, R.layout.item_my_billing_recharges);
    }
}
