package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

/* loaded from: classes3.dex */
public abstract class ItemPurchasesRechargesBinding extends ViewDataBinding {
    public final MaterialCardView cardRecharge;
    public final ConstraintLayout clContainerIconActive;
    public final Guideline glOne;
    public final MaterialButton iconActiveBlue;
    public final MaterialButton iconActiveOrange;
    public final TextView tvAmountRecharge;
    public final TextView tvDateRecharge;
    public final TextView tvHourRecharge;
    public final TextView tvNamePayment;
    public final TextView tvStatusPayment;
    public final TextView tvTypePayment;

    /* JADX INFO: Access modifiers changed from: protected */
    public ItemPurchasesRechargesBinding(Object obj, View view, int i, MaterialCardView materialCardView, ConstraintLayout constraintLayout, Guideline guideline, MaterialButton materialButton, MaterialButton materialButton2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        super(obj, view, i);
        this.cardRecharge = materialCardView;
        this.clContainerIconActive = constraintLayout;
        this.glOne = guideline;
        this.iconActiveBlue = materialButton;
        this.iconActiveOrange = materialButton2;
        this.tvAmountRecharge = textView;
        this.tvDateRecharge = textView2;
        this.tvHourRecharge = textView3;
        this.tvNamePayment = textView4;
        this.tvStatusPayment = textView5;
        this.tvTypePayment = textView6;
    }

    public static ItemPurchasesRechargesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemPurchasesRechargesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemPurchasesRechargesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_purchases_recharges, viewGroup, z, obj);
    }

    public static ItemPurchasesRechargesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemPurchasesRechargesBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemPurchasesRechargesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_purchases_recharges, null, false, obj);
    }

    public static ItemPurchasesRechargesBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemPurchasesRechargesBinding bind(View view, Object obj) {
        return (ItemPurchasesRechargesBinding) bind(obj, view, R.layout.item_purchases_recharges);
    }
}
