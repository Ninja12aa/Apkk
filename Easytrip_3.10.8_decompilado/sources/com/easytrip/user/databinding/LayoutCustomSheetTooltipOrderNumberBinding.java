package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;

/* loaded from: classes3.dex */
public abstract class LayoutCustomSheetTooltipOrderNumberBinding extends ViewDataBinding {
    public final TextView txtSubtitleAmericanExpress;
    public final TextView txtSubtitleVisa;
    public final TextView txtTitle;

    /* JADX INFO: Access modifiers changed from: protected */
    public LayoutCustomSheetTooltipOrderNumberBinding(Object obj, View view, int i, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i);
        this.txtSubtitleAmericanExpress = textView;
        this.txtSubtitleVisa = textView2;
        this.txtTitle = textView3;
    }

    public static LayoutCustomSheetTooltipOrderNumberBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutCustomSheetTooltipOrderNumberBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (LayoutCustomSheetTooltipOrderNumberBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_custom_sheet_tooltip_order_number, viewGroup, z, obj);
    }

    public static LayoutCustomSheetTooltipOrderNumberBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutCustomSheetTooltipOrderNumberBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutCustomSheetTooltipOrderNumberBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_custom_sheet_tooltip_order_number, null, false, obj);
    }

    public static LayoutCustomSheetTooltipOrderNumberBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutCustomSheetTooltipOrderNumberBinding bind(View view, Object obj) {
        return (LayoutCustomSheetTooltipOrderNumberBinding) bind(obj, view, R.layout.layout_custom_sheet_tooltip_order_number);
    }
}
