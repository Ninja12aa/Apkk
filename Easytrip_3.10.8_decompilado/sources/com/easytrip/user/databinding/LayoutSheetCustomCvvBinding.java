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
public abstract class LayoutSheetCustomCvvBinding extends ViewDataBinding {
    public final ImageView firstImgTooltip;
    public final TextView txtSubtitleAmericanExpress;
    public final TextView txtSubtitleVisa;
    public final TextView txtTitle;

    /* JADX INFO: Access modifiers changed from: protected */
    public LayoutSheetCustomCvvBinding(Object obj, View view, int i, ImageView imageView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i);
        this.firstImgTooltip = imageView;
        this.txtSubtitleAmericanExpress = textView;
        this.txtSubtitleVisa = textView2;
        this.txtTitle = textView3;
    }

    public static LayoutSheetCustomCvvBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutSheetCustomCvvBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (LayoutSheetCustomCvvBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_sheet_custom_cvv, viewGroup, z, obj);
    }

    public static LayoutSheetCustomCvvBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutSheetCustomCvvBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutSheetCustomCvvBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_sheet_custom_cvv, null, false, obj);
    }

    public static LayoutSheetCustomCvvBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutSheetCustomCvvBinding bind(View view, Object obj) {
        return (LayoutSheetCustomCvvBinding) bind(obj, view, R.layout.layout_sheet_custom_cvv);
    }
}
