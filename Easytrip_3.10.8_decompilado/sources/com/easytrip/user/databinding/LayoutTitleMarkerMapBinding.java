package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;

/* loaded from: classes3.dex */
public abstract class LayoutTitleMarkerMapBinding extends ViewDataBinding {
    public final TextView tvTitleMarker;

    /* JADX INFO: Access modifiers changed from: protected */
    public LayoutTitleMarkerMapBinding(Object obj, View view, int i, TextView textView) {
        super(obj, view, i);
        this.tvTitleMarker = textView;
    }

    public static LayoutTitleMarkerMapBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutTitleMarkerMapBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (LayoutTitleMarkerMapBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_title_marker_map, viewGroup, z, obj);
    }

    public static LayoutTitleMarkerMapBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutTitleMarkerMapBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutTitleMarkerMapBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_title_marker_map, null, false, obj);
    }

    public static LayoutTitleMarkerMapBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static LayoutTitleMarkerMapBinding bind(View view, Object obj) {
        return (LayoutTitleMarkerMapBinding) bind(obj, view, R.layout.layout_title_marker_map);
    }
}
