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
public abstract class ItemAccountCardBinding extends ViewDataBinding {
    public final MaterialCardView cardCardMaterial;
    public final TextView expiredDate;
    public final ImageView imageCardType;
    public final ImageView imgDeletePaymentMethod;
    public final TextView lastDigits;
    public final TextView typeCard;

    /* JADX INFO: Access modifiers changed from: protected */
    public ItemAccountCardBinding(Object obj, View view, int i, MaterialCardView materialCardView, TextView textView, ImageView imageView, ImageView imageView2, TextView textView2, TextView textView3) {
        super(obj, view, i);
        this.cardCardMaterial = materialCardView;
        this.expiredDate = textView;
        this.imageCardType = imageView;
        this.imgDeletePaymentMethod = imageView2;
        this.lastDigits = textView2;
        this.typeCard = textView3;
    }

    public static ItemAccountCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemAccountCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemAccountCardBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_account_card, viewGroup, z, obj);
    }

    public static ItemAccountCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemAccountCardBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemAccountCardBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_account_card, null, false, obj);
    }

    public static ItemAccountCardBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemAccountCardBinding bind(View view, Object obj) {
        return (ItemAccountCardBinding) bind(obj, view, R.layout.item_account_card);
    }
}
