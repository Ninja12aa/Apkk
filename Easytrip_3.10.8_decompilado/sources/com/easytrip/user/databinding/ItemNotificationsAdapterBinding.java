package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.material.card.MaterialCardView;

/* loaded from: classes3.dex */
public abstract class ItemNotificationsAdapterBinding extends ViewDataBinding {
    public final TextView contentNotification;
    public final TextView dateNotification;
    public final Guideline glOne;
    public final TextView hourNotification;
    public final MaterialCardView mcvMainContainer;

    /* JADX INFO: Access modifiers changed from: protected */
    public ItemNotificationsAdapterBinding(Object obj, View view, int i, TextView textView, TextView textView2, Guideline guideline, TextView textView3, MaterialCardView materialCardView) {
        super(obj, view, i);
        this.contentNotification = textView;
        this.dateNotification = textView2;
        this.glOne = guideline;
        this.hourNotification = textView3;
        this.mcvMainContainer = materialCardView;
    }

    public static ItemNotificationsAdapterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemNotificationsAdapterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemNotificationsAdapterBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_notifications_adapter, viewGroup, z, obj);
    }

    public static ItemNotificationsAdapterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemNotificationsAdapterBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemNotificationsAdapterBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_notifications_adapter, null, false, obj);
    }

    public static ItemNotificationsAdapterBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemNotificationsAdapterBinding bind(View view, Object obj) {
        return (ItemNotificationsAdapterBinding) bind(obj, view, R.layout.item_notifications_adapter);
    }
}
