package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;

/* loaded from: classes3.dex */
public abstract class ItemRechargesBinding extends ViewDataBinding {
    public final ImageView imageTag;
    public final TextView status;
    public final TextView tagAlias;
    public final TextView tagId;

    /* JADX INFO: Access modifiers changed from: protected */
    public ItemRechargesBinding(Object obj, View view, int i, ImageView imageView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i);
        this.imageTag = imageView;
        this.status = textView;
        this.tagAlias = textView2;
        this.tagId = textView3;
    }

    public static ItemRechargesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemRechargesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemRechargesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_recharges, viewGroup, z, obj);
    }

    public static ItemRechargesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemRechargesBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemRechargesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_recharges, null, false, obj);
    }

    public static ItemRechargesBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemRechargesBinding bind(View view, Object obj) {
        return (ItemRechargesBinding) bind(obj, view, R.layout.item_recharges);
    }
}
