package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;

/* loaded from: classes3.dex */
public abstract class LayoutCustomSheetTooltipYearMonthBinding extends ViewDataBinding {
    /* JADX INFO: Access modifiers changed from: protected */
    public LayoutCustomSheetTooltipYearMonthBinding(Object obj, View view, int i) {
        super(obj, view, i);
    }

    public static LayoutCustomSheetTooltipYearMonthBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutCustomSheetTooltipYearMonthBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (LayoutCustomSheetTooltipYearMonthBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_custom_sheet_tooltip_year_month, viewGroup, z, obj);
    }

    public static LayoutCustomSheetTooltipYearMonthBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutCustomSheetTooltipYearMonthBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutCustomSheetTooltipYearMonthBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_custom_sheet_tooltip_year_month, null, false, obj);
    }

    public static LayoutCustomSheetTooltipYearMonthBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutCustomSheetTooltipYearMonthBinding bind(View view, Object obj) {
        return (LayoutCustomSheetTooltipYearMonthBinding) bind(obj, view, R.layout.layout_custom_sheet_tooltip_year_month);
    }
}
