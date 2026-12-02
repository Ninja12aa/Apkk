package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;

/* loaded from: classes3.dex */
public abstract class LayoutSheetCustomTagMenuBinding extends ViewDataBinding {
    public final TextView auxLine;
    public final TextView auxLineDeactivateTag;
    public final TextView auxLineEditaTag;
    public final TextView auxLineLimitTag;
    public final TextView auxLineTagCancel;
    public final TextView txtActiveDeactivateTag;
    public final TextView txtDigitalTag;
    public final TextView txtEditTag;
    public final TextView txtLimitTag;
    public final TextView txtTagCancel;
    public final TextView txtTitle;

    /* JADX INFO: Access modifiers changed from: protected */
    public LayoutSheetCustomTagMenuBinding(Object obj, View view, int i, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11) {
        super(obj, view, i);
        this.auxLine = textView;
        this.auxLineDeactivateTag = textView2;
        this.auxLineEditaTag = textView3;
        this.auxLineLimitTag = textView4;
        this.auxLineTagCancel = textView5;
        this.txtActiveDeactivateTag = textView6;
        this.txtDigitalTag = textView7;
        this.txtEditTag = textView8;
        this.txtLimitTag = textView9;
        this.txtTagCancel = textView10;
        this.txtTitle = textView11;
    }

    public static LayoutSheetCustomTagMenuBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutSheetCustomTagMenuBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (LayoutSheetCustomTagMenuBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_sheet_custom_tag_menu, viewGroup, z, obj);
    }

    public static LayoutSheetCustomTagMenuBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutSheetCustomTagMenuBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutSheetCustomTagMenuBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_sheet_custom_tag_menu, null, false, obj);
    }

    public static LayoutSheetCustomTagMenuBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutSheetCustomTagMenuBinding bind(View view, Object obj) {
        return (LayoutSheetCustomTagMenuBinding) bind(obj, view, R.layout.layout_sheet_custom_tag_menu);
    }
}
