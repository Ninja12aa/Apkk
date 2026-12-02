package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;

/* loaded from: classes3.dex */
public abstract class LayoutCustomSheetAutomaticRechargeTypesBinding extends ViewDataBinding {
    public final TextView txtFirstSubtitleLabel;
    public final TextView txtFirstTitleLabel;
    public final TextView txtSecondSubtitleLabel;
    public final TextView txtSecondTitleLabel;
    public final TextView txtThirdSubtitleLabel;
    public final TextView txtThirdTitleLabel;

    /* JADX INFO: Access modifiers changed from: protected */
    public LayoutCustomSheetAutomaticRechargeTypesBinding(Object obj, View view, int i, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        super(obj, view, i);
        this.txtFirstSubtitleLabel = textView;
        this.txtFirstTitleLabel = textView2;
        this.txtSecondSubtitleLabel = textView3;
        this.txtSecondTitleLabel = textView4;
        this.txtThirdSubtitleLabel = textView5;
        this.txtThirdTitleLabel = textView6;
    }

    public static LayoutCustomSheetAutomaticRechargeTypesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutCustomSheetAutomaticRechargeTypesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (LayoutCustomSheetAutomaticRechargeTypesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_custom_sheet_automatic_recharge_types, viewGroup, z, obj);
    }

    public static LayoutCustomSheetAutomaticRechargeTypesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutCustomSheetAutomaticRechargeTypesBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutCustomSheetAutomaticRechargeTypesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_custom_sheet_automatic_recharge_types, null, false, obj);
    }

    public static LayoutCustomSheetAutomaticRechargeTypesBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutCustomSheetAutomaticRechargeTypesBinding bind(View view, Object obj) {
        return (LayoutCustomSheetAutomaticRechargeTypesBinding) bind(obj, view, R.layout.layout_custom_sheet_automatic_recharge_types);
    }
}
