package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.material.card.MaterialCardView;

/* loaded from: classes3.dex */
public abstract class ItemAddressInvoiceBinding extends ViewDataBinding {
    public final MaterialCardView cardCardMaterial;
    public final ImageView imageAddressInvoice;
    public final ImageView imgDots;
    public final TextView txtAddressInvoiceValue;
    public final TextView txtNameAddressInvoice;
    public final TextView txtReferLabel;
    public final TextView txtReferValue;
    public final TextView txtRfcNumberValue;

    /* JADX INFO: Access modifiers changed from: protected */
    public ItemAddressInvoiceBinding(Object obj, View view, int i, MaterialCardView materialCardView, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i);
        this.cardCardMaterial = materialCardView;
        this.imageAddressInvoice = imageView;
        this.imgDots = imageView2;
        this.txtAddressInvoiceValue = textView;
        this.txtNameAddressInvoice = textView2;
        this.txtReferLabel = textView3;
        this.txtReferValue = textView4;
        this.txtRfcNumberValue = textView5;
    }

    public static ItemAddressInvoiceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemAddressInvoiceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemAddressInvoiceBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_address_invoice, viewGroup, z, obj);
    }

    public static ItemAddressInvoiceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemAddressInvoiceBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemAddressInvoiceBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_address_invoice, null, false, obj);
    }

    public static ItemAddressInvoiceBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemAddressInvoiceBinding bind(View view, Object obj) {
        return (ItemAddressInvoiceBinding) bind(obj, view, R.layout.item_address_invoice);
    }
}
