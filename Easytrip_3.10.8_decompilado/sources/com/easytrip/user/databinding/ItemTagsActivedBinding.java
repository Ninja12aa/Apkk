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

/* loaded from: classes3.dex */
public abstract class ItemTagsActivedBinding extends ViewDataBinding {
    public final ImageView dotsMore;
    public final MaterialButton iconActive;
    public final ImageView imageTag;
    public final TextView maxLimitLabel;
    public final TextView maxLimitValue;
    public final TextView spendingPeriodValue;
    public final TextView status;
    public final TextView tagPan;
    public final TextView vehicleAlias;

    /* JADX INFO: Access modifiers changed from: protected */
    public ItemTagsActivedBinding(Object obj, View view, int i, ImageView imageView, MaterialButton materialButton, ImageView imageView2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        super(obj, view, i);
        this.dotsMore = imageView;
        this.iconActive = materialButton;
        this.imageTag = imageView2;
        this.maxLimitLabel = textView;
        this.maxLimitValue = textView2;
        this.spendingPeriodValue = textView3;
        this.status = textView4;
        this.tagPan = textView5;
        this.vehicleAlias = textView6;
    }

    public static ItemTagsActivedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemTagsActivedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemTagsActivedBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_tags_actived, viewGroup, z, obj);
    }

    public static ItemTagsActivedBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemTagsActivedBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemTagsActivedBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_tags_actived, null, false, obj);
    }

    public static ItemTagsActivedBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemTagsActivedBinding bind(View view, Object obj) {
        return (ItemTagsActivedBinding) bind(obj, view, R.layout.item_tags_actived);
    }
}
