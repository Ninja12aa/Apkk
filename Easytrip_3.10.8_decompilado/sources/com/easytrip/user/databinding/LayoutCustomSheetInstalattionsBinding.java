package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.github.chrisbanes.photoview.PhotoView;

/* loaded from: classes3.dex */
public abstract class LayoutCustomSheetInstalattionsBinding extends ViewDataBinding {
    public final PhotoView ivZoomInstalattion;

    /* JADX INFO: Access modifiers changed from: protected */
    public LayoutCustomSheetInstalattionsBinding(Object obj, View view, int i, PhotoView photoView) {
        super(obj, view, i);
        this.ivZoomInstalattion = photoView;
    }

    public static LayoutCustomSheetInstalattionsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutCustomSheetInstalattionsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (LayoutCustomSheetInstalattionsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_custom_sheet_instalattions, viewGroup, z, obj);
    }

    public static LayoutCustomSheetInstalattionsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutCustomSheetInstalattionsBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutCustomSheetInstalattionsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_custom_sheet_instalattions, null, false, obj);
    }

    public static LayoutCustomSheetInstalattionsBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutCustomSheetInstalattionsBinding bind(View view, Object obj) {
        return (LayoutCustomSheetInstalattionsBinding) bind(obj, view, R.layout.layout_custom_sheet_instalattions);
    }
}
