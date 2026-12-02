package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;

/* loaded from: classes3.dex */
public abstract class LayoutCustomSheetTooltipRfcBinding extends ViewDataBinding {
    /* JADX INFO: Access modifiers changed from: protected */
    public LayoutCustomSheetTooltipRfcBinding(Object obj, View view, int i) {
        super(obj, view, i);
    }

    public static LayoutCustomSheetTooltipRfcBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutCustomSheetTooltipRfcBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (LayoutCustomSheetTooltipRfcBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_custom_sheet_tooltip_rfc, viewGroup, z, obj);
    }

    public static LayoutCustomSheetTooltipRfcBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutCustomSheetTooltipRfcBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutCustomSheetTooltipRfcBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_custom_sheet_tooltip_rfc, null, false, obj);
    }

    public static LayoutCustomSheetTooltipRfcBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutCustomSheetTooltipRfcBinding bind(View view, Object obj) {
        return (LayoutCustomSheetTooltipRfcBinding) bind(obj, view, R.layout.layout_custom_sheet_tooltip_rfc);
    }
}
