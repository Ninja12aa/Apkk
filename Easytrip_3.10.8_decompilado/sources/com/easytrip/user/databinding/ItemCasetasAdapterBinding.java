package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.material.card.MaterialCardView;

/* loaded from: classes3.dex */
public abstract class ItemCasetasAdapterBinding extends ViewDataBinding {
    public final MaterialCardView cardIndications;
    public final Guideline glOneCaseta;
    public final ImageView ivIconCaseta;
    public final TextView tvTitleCruceCaseta;
    public final TextView tvTitleNameCaseta;
    public final TextView tvTitlePriceCaseta;

    /* JADX INFO: Access modifiers changed from: protected */
    public ItemCasetasAdapterBinding(Object obj, View view, int i, MaterialCardView materialCardView, Guideline guideline, ImageView imageView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i);
        this.cardIndications = materialCardView;
        this.glOneCaseta = guideline;
        this.ivIconCaseta = imageView;
        this.tvTitleCruceCaseta = textView;
        this.tvTitleNameCaseta = textView2;
        this.tvTitlePriceCaseta = textView3;
    }

    public static ItemCasetasAdapterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemCasetasAdapterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemCasetasAdapterBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_casetas_adapter, viewGroup, z, obj);
    }

    public static ItemCasetasAdapterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemCasetasAdapterBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemCasetasAdapterBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_casetas_adapter, null, false, obj);
    }

    public static ItemCasetasAdapterBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemCasetasAdapterBinding bind(View view, Object obj) {
        return (ItemCasetasAdapterBinding) bind(obj, view, R.layout.item_casetas_adapter);
    }
}
