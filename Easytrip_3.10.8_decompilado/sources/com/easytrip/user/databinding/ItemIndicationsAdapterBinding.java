package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.material.card.MaterialCardView;

/* loaded from: classes3.dex */
public abstract class ItemIndicationsAdapterBinding extends ViewDataBinding {
    public final MaterialCardView cardIndications;
    public final ConstraintLayout clContainerMain;
    public final ImageView ivIconIndication;
    public final TextView tvContinueFor;
    public final TextView tvIndication;

    /* JADX INFO: Access modifiers changed from: protected */
    public ItemIndicationsAdapterBinding(Object obj, View view, int i, MaterialCardView materialCardView, ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.cardIndications = materialCardView;
        this.clContainerMain = constraintLayout;
        this.ivIconIndication = imageView;
        this.tvContinueFor = textView;
        this.tvIndication = textView2;
    }

    public static ItemIndicationsAdapterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemIndicationsAdapterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemIndicationsAdapterBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_indications_adapter, viewGroup, z, obj);
    }

    public static ItemIndicationsAdapterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemIndicationsAdapterBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemIndicationsAdapterBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_indications_adapter, null, false, obj);
    }

    public static ItemIndicationsAdapterBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemIndicationsAdapterBinding bind(View view, Object obj) {
        return (ItemIndicationsAdapterBinding) bind(obj, view, R.layout.item_indications_adapter);
    }
}
