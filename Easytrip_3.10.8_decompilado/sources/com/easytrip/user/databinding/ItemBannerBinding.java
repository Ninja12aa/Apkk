package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.material.card.MaterialCardView;

/* loaded from: classes3.dex */
public abstract class ItemBannerBinding extends ViewDataBinding {
    public final MaterialCardView cardParent;
    public final ImageView imgBanner;

    /* JADX INFO: Access modifiers changed from: protected */
    public ItemBannerBinding(Object obj, View view, int i, MaterialCardView materialCardView, ImageView imageView) {
        super(obj, view, i);
        this.cardParent = materialCardView;
        this.imgBanner = imageView;
    }

    public static ItemBannerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemBannerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemBannerBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_banner, viewGroup, z, obj);
    }

    public static ItemBannerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemBannerBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemBannerBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_banner, null, false, obj);
    }

    public static ItemBannerBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemBannerBinding bind(View view, Object obj) {
        return (ItemBannerBinding) bind(obj, view, R.layout.item_banner);
    }
}
