package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.material.card.MaterialCardView;

/* loaded from: classes3.dex */
public abstract class LayoutCustomSheetDigitalTagBinding extends ViewDataBinding {
    public final MaterialCardView auxLinear;
    public final ImageView firstImgLogo;
    public final ImageView imgBarCode;
    public final ProgressBar loader;
    public final TextView txtTagPan;
    public final TextView txtVehicleAlias;

    /* JADX INFO: Access modifiers changed from: protected */
    public LayoutCustomSheetDigitalTagBinding(Object obj, View view, int i, MaterialCardView materialCardView, ImageView imageView, ImageView imageView2, ProgressBar progressBar, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.auxLinear = materialCardView;
        this.firstImgLogo = imageView;
        this.imgBarCode = imageView2;
        this.loader = progressBar;
        this.txtTagPan = textView;
        this.txtVehicleAlias = textView2;
    }

    public static LayoutCustomSheetDigitalTagBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutCustomSheetDigitalTagBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (LayoutCustomSheetDigitalTagBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_custom_sheet_digital_tag, viewGroup, z, obj);
    }

    public static LayoutCustomSheetDigitalTagBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutCustomSheetDigitalTagBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutCustomSheetDigitalTagBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_custom_sheet_digital_tag, null, false, obj);
    }

    public static LayoutCustomSheetDigitalTagBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutCustomSheetDigitalTagBinding bind(View view, Object obj) {
        return (LayoutCustomSheetDigitalTagBinding) bind(obj, view, R.layout.layout_custom_sheet_digital_tag);
    }
}
