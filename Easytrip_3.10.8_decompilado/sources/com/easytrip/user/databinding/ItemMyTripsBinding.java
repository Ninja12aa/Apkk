package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.material.card.MaterialCardView;

/* loaded from: classes3.dex */
public abstract class ItemMyTripsBinding extends ViewDataBinding {
    public final ConstraintLayout clParentView;
    public final ConstraintLayout cnContainerButtons;
    public final Guideline glOneAclaration;
    public final ImageView ivMyTrips;
    public final MaterialCardView mcvItemTrip;
    public final TextView tvAclaracionMyTrips;
    public final TextView tvAmountMyTrips;
    public final TextView tvDateMyTrip;
    public final TextView tvDetalleMyTrip;
    public final TextView tvFolioAclaration;
    public final TextView tvModelVehicle;
    public final TextView tvStatusTag;

    /* JADX INFO: Access modifiers changed from: protected */
    public ItemMyTripsBinding(Object obj, View view, int i, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Guideline guideline, ImageView imageView, MaterialCardView materialCardView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        super(obj, view, i);
        this.clParentView = constraintLayout;
        this.cnContainerButtons = constraintLayout2;
        this.glOneAclaration = guideline;
        this.ivMyTrips = imageView;
        this.mcvItemTrip = materialCardView;
        this.tvAclaracionMyTrips = textView;
        this.tvAmountMyTrips = textView2;
        this.tvDateMyTrip = textView3;
        this.tvDetalleMyTrip = textView4;
        this.tvFolioAclaration = textView5;
        this.tvModelVehicle = textView6;
        this.tvStatusTag = textView7;
    }

    public static ItemMyTripsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemMyTripsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemMyTripsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_my_trips, viewGroup, z, obj);
    }

    public static ItemMyTripsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemMyTripsBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ItemMyTripsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_my_trips, null, false, obj);
    }

    public static ItemMyTripsBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemMyTripsBinding bind(View view, Object obj) {
        return (ItemMyTripsBinding) bind(obj, view, R.layout.item_my_trips);
    }
}
