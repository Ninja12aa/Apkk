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
public abstract class ItemAddressSelectForInvoicesBinding extends ViewDataBinding {
    public final MaterialCardView cardCardMaterial;
    public final ImageView imageAddress;
    public final TextView txtAddressAlias;

    /* JADX INFO: Access modifiers changed from: protected */
    public ItemAddressSelectForInvoicesBinding(Object obj, View view, int i, MaterialCardView materialCardView, ImageView imageView, TextView textView) {
        super(obj, view, i);
        this.cardCardMaterial = materialCardView;
        this.imageAddress = imageView;
        this.txtAddressAlias = textView;
    }

    public static ItemAddressSelectForInvoicesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemAddressSelectForInvoicesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemAddressSelectForInvoicesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_address_select_for_invoices, viewGroup, z, obj);
    }

    public static ItemAddressSelectForInvoicesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemAddressSelectForInvoicesBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemAddressSelectForInvoicesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_address_select_for_invoices, null, false, obj);
    }

    public static ItemAddressSelectForInvoicesBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemAddressSelectForInvoicesBinding bind(View view, Object obj) {
        return (ItemAddressSelectForInvoicesBinding) bind(obj, view, R.layout.item_address_select_for_invoices);
    }
}
