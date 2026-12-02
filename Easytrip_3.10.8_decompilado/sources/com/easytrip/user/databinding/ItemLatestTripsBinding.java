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
public abstract class ItemLatestTripsBinding extends ViewDataBinding {
    public final TextView amountValue;
    public final TextView dateTrip;
    public final ImageView imageTag;
    public final TextView plazaVia;
    public final TextView tagAlias;

    /* JADX INFO: Access modifiers changed from: protected */
    public ItemLatestTripsBinding(Object obj, View view, int i, TextView textView, TextView textView2, ImageView imageView, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.amountValue = textView;
        this.dateTrip = textView2;
        this.imageTag = imageView;
        this.plazaVia = textView3;
        this.tagAlias = textView4;
    }

    public static ItemLatestTripsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemLatestTripsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemLatestTripsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_latest_trips, viewGroup, z, obj);
    }

    public static ItemLatestTripsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemLatestTripsBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemLatestTripsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_latest_trips, null, false, obj);
    }

    public static ItemLatestTripsBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemLatestTripsBinding bind(View view, Object obj) {
        return (ItemLatestTripsBinding) bind(obj, view, R.layout.item_latest_trips);
    }
}
