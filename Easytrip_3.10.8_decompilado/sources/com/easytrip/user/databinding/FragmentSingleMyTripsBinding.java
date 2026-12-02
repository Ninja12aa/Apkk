package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.material.card.MaterialCardView;

/* loaded from: classes3.dex */
public abstract class FragmentSingleMyTripsBinding extends ViewDataBinding {
    public final ConstraintLayout clContainerAmount;
    public final ConstraintLayout clContainerCategory;
    public final ConstraintLayout clContainerCruze;
    public final ConstraintLayout clContainerDate;
    public final ConstraintLayout clContainerNameTripCanceled;
    public final ConstraintLayout clParentView;
    public final Guideline glCategorySingleTrip;
    public final Guideline glFourSingleTrip;
    public final Guideline glOneSingleTrip;
    public final Guideline glThreeSingleTrip;
    public final Guideline glTwoSingleTrip;
    public final ImageView ivAmount;
    public final ImageView ivCategory;
    public final ImageView ivCruze;
    public final ImageView ivDate;
    public final ImageView ivTripName;
    public final MaterialCardView mcvContainerData;
    public final TextView tvDescriptionAmount;
    public final TextView tvDescriptionCategory;
    public final TextView tvDescriptionCruze;
    public final TextView tvDescriptionDate;
    public final Button tvDontRecognizeTrip;
    public final TextView tvNameAmount;
    public final TextView tvNameCategory;
    public final TextView tvNameCruze;
    public final TextView tvNameDate;
    public final TextView tvNameTrip;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentSingleMyTripsBinding(Object obj, View view, int i, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, ConstraintLayout constraintLayout6, Guideline guideline, Guideline guideline2, Guideline guideline3, Guideline guideline4, Guideline guideline5, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, MaterialCardView materialCardView, TextView textView, TextView textView2, TextView textView3, TextView textView4, Button button, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9) {
        super(obj, view, i);
        this.clContainerAmount = constraintLayout;
        this.clContainerCategory = constraintLayout2;
        this.clContainerCruze = constraintLayout3;
        this.clContainerDate = constraintLayout4;
        this.clContainerNameTripCanceled = constraintLayout5;
        this.clParentView = constraintLayout6;
        this.glCategorySingleTrip = guideline;
        this.glFourSingleTrip = guideline2;
        this.glOneSingleTrip = guideline3;
        this.glThreeSingleTrip = guideline4;
        this.glTwoSingleTrip = guideline5;
        this.ivAmount = imageView;
        this.ivCategory = imageView2;
        this.ivCruze = imageView3;
        this.ivDate = imageView4;
        this.ivTripName = imageView5;
        this.mcvContainerData = materialCardView;
        this.tvDescriptionAmount = textView;
        this.tvDescriptionCategory = textView2;
        this.tvDescriptionCruze = textView3;
        this.tvDescriptionDate = textView4;
        this.tvDontRecognizeTrip = button;
        this.tvNameAmount = textView5;
        this.tvNameCategory = textView6;
        this.tvNameCruze = textView7;
        this.tvNameDate = textView8;
        this.tvNameTrip = textView9;
    }

    public static FragmentSingleMyTripsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentSingleMyTripsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentSingleMyTripsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_single_my_trips, viewGroup, z, obj);
    }

    public static FragmentSingleMyTripsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentSingleMyTripsBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentSingleMyTripsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_single_my_trips, null, false, obj);
    }

    public static FragmentSingleMyTripsBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentSingleMyTripsBinding bind(View view, Object obj) {
        return (FragmentSingleMyTripsBinding) bind(obj, view, R.layout.fragment_single_my_trips);
    }
}
