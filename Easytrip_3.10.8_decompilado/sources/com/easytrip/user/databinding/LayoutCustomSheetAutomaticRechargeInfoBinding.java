package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;

/* loaded from: classes3.dex */
public abstract class LayoutCustomSheetAutomaticRechargeInfoBinding extends ViewDataBinding {
    public final TextView txtSubtitleVisa;
    public final TextView txtTitle;

    /* JADX INFO: Access modifiers changed from: protected */
    public LayoutCustomSheetAutomaticRechargeInfoBinding(Object obj, View view, int i, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.txtSubtitleVisa = textView;
        this.txtTitle = textView2;
    }

    public static LayoutCustomSheetAutomaticRechargeInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutCustomSheetAutomaticRechargeInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (LayoutCustomSheetAutomaticRechargeInfoBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_custom_sheet_automatic_recharge_info, viewGroup, z, obj);
    }

    public static LayoutCustomSheetAutomaticRechargeInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutCustomSheetAutomaticRechargeInfoBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutCustomSheetAutomaticRechargeInfoBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_custom_sheet_automatic_recharge_info, null, false, obj);
    }

    public static LayoutCustomSheetAutomaticRechargeInfoBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutCustomSheetAutomaticRechargeInfoBinding bind(View view, Object obj) {
        return (LayoutCustomSheetAutomaticRechargeInfoBinding) bind(obj, view, R.layout.layout_custom_sheet_automatic_recharge_info);
    }
}
