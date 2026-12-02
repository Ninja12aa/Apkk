package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;

/* loaded from: classes3.dex */
public abstract class LayoutCustomSheetAliasBinding extends ViewDataBinding {
    public final TextView txtGenericMessage;

    /* JADX INFO: Access modifiers changed from: protected */
    public LayoutCustomSheetAliasBinding(Object obj, View view, int i, TextView textView) {
        super(obj, view, i);
        this.txtGenericMessage = textView;
    }

    public static LayoutCustomSheetAliasBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutCustomSheetAliasBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (LayoutCustomSheetAliasBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_custom_sheet_alias, viewGroup, z, obj);
    }

    public static LayoutCustomSheetAliasBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutCustomSheetAliasBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutCustomSheetAliasBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_custom_sheet_alias, null, false, obj);
    }

    public static LayoutCustomSheetAliasBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutCustomSheetAliasBinding bind(View view, Object obj) {
        return (LayoutCustomSheetAliasBinding) bind(obj, view, R.layout.layout_custom_sheet_alias);
    }
}
