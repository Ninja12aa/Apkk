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
public abstract class LayoutSheetsCustomBinding extends ViewDataBinding {
    public final ImageView firstImgTooltip;
    public final TextView txtSubtitle;
    public final TextView txtTitle;

    /* JADX INFO: Access modifiers changed from: protected */
    public LayoutSheetsCustomBinding(Object obj, View view, int i, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.firstImgTooltip = imageView;
        this.txtSubtitle = textView;
        this.txtTitle = textView2;
    }

    public static LayoutSheetsCustomBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutSheetsCustomBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (LayoutSheetsCustomBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_sheets_custom, viewGroup, z, obj);
    }

    public static LayoutSheetsCustomBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutSheetsCustomBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutSheetsCustomBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_sheets_custom, null, false, obj);
    }

    public static LayoutSheetsCustomBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutSheetsCustomBinding bind(View view, Object obj) {
        return (LayoutSheetsCustomBinding) bind(obj, view, R.layout.layout_sheets_custom);
    }
}
