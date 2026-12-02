package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.gms.maps.MapView;

/* loaded from: classes3.dex */
public abstract class ContentMapMyRouteBinding extends ViewDataBinding {
    public final MapView flContainerMapa;

    /* JADX INFO: Access modifiers changed from: protected */
    public ContentMapMyRouteBinding(Object obj, View view, int i, MapView mapView) {
        super(obj, view, i);
        this.flContainerMapa = mapView;
    }

    public static ContentMapMyRouteBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ContentMapMyRouteBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ContentMapMyRouteBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.content_map_my_route, viewGroup, z, obj);
    }

    public static ContentMapMyRouteBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ContentMapMyRouteBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ContentMapMyRouteBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.content_map_my_route, null, false, obj);
    }

    public static ContentMapMyRouteBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ContentMapMyRouteBinding bind(View view, Object obj) {
        return (ContentMapMyRouteBinding) bind(obj, view, R.layout.content_map_my_route);
    }
}
