package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

/* loaded from: classes3.dex */
public abstract class ItemBillingInvoiceBinding extends ViewDataBinding {
    public final TextView billingAmount;
    public final ImageView billingChevron;
    public final TextView billingDate;
    public final TextView billingStatus;
    public final MaterialCardView cardItem;
    public final MaterialButton iconActive;

    /* JADX INFO: Access modifiers changed from: protected */
    public ItemBillingInvoiceBinding(Object obj, View view, int i, TextView textView, ImageView imageView, TextView textView2, TextView textView3, MaterialCardView materialCardView, MaterialButton materialButton) {
        super(obj, view, i);
        this.billingAmount = textView;
        this.billingChevron = imageView;
        this.billingDate = textView2;
        this.billingStatus = textView3;
        this.cardItem = materialCardView;
        this.iconActive = materialButton;
    }

    public static ItemBillingInvoiceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemBillingInvoiceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemBillingInvoiceBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_billing_invoice, viewGroup, z, obj);
    }

    public static ItemBillingInvoiceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemBillingInvoiceBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemBillingInvoiceBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_billing_invoice, null, false, obj);
    }

    public static ItemBillingInvoiceBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemBillingInvoiceBinding bind(View view, Object obj) {
        return (ItemBillingInvoiceBinding) bind(obj, view, R.layout.item_billing_invoice);
    }
}
