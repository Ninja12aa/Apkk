package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;

/* loaded from: classes3.dex */
public abstract class LayoutCustomSheetRechargeConfigMenuBinding extends ViewDataBinding {
    public final TextView auxLine;
    public final TextView auxLineRechargeConfigLabel;
    public final TextView txtCancelRechargeConfigLabel;
    public final TextView txtRechargeConfigLabel;
    public final TextView txtTitle;

    /* JADX INFO: Access modifiers changed from: protected */
    public LayoutCustomSheetRechargeConfigMenuBinding(Object obj, View view, int i, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i);
        this.auxLine = textView;
        this.auxLineRechargeConfigLabel = textView2;
        this.txtCancelRechargeConfigLabel = textView3;
        this.txtRechargeConfigLabel = textView4;
        this.txtTitle = textView5;
    }

    public static LayoutCustomSheetRechargeConfigMenuBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutCustomSheetRechargeConfigMenuBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (LayoutCustomSheetRechargeConfigMenuBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_custom_sheet_recharge_config_menu, viewGroup, z, obj);
    }

    public static LayoutCustomSheetRechargeConfigMenuBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutCustomSheetRechargeConfigMenuBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutCustomSheetRechargeConfigMenuBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_custom_sheet_recharge_config_menu, null, false, obj);
    }

    public static LayoutCustomSheetRechargeConfigMenuBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutCustomSheetRechargeConfigMenuBinding bind(View view, Object obj) {
        return (LayoutCustomSheetRechargeConfigMenuBinding) bind(obj, view, R.layout.layout_custom_sheet_recharge_config_menu);
    }
}
