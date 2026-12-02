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
public abstract class ItemSearchPlacesAdapterBinding extends ViewDataBinding {
    public final ImageView ivIconItem;
    public final MaterialCardView mcvMainContainer;
    public final TextView tvTitleItemSearchPLaces;

    /* JADX INFO: Access modifiers changed from: protected */
    public ItemSearchPlacesAdapterBinding(Object obj, View view, int i, ImageView imageView, MaterialCardView materialCardView, TextView textView) {
        super(obj, view, i);
        this.ivIconItem = imageView;
        this.mcvMainContainer = materialCardView;
        this.tvTitleItemSearchPLaces = textView;
    }

    public static ItemSearchPlacesAdapterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemSearchPlacesAdapterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemSearchPlacesAdapterBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_search_places_adapter, viewGroup, z, obj);
    }

    public static ItemSearchPlacesAdapterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemSearchPlacesAdapterBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemSearchPlacesAdapterBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_search_places_adapter, null, false, obj);
    }

    public static ItemSearchPlacesAdapterBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemSearchPlacesAdapterBinding bind(View view, Object obj) {
        return (ItemSearchPlacesAdapterBinding) bind(obj, view, R.layout.item_search_places_adapter);
    }
}
