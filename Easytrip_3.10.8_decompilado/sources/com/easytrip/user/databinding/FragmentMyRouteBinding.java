package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;

/* loaded from: classes3.dex */
public abstract class FragmentMyRouteBinding extends ViewDataBinding {
    public final BottomSheetBinding bottomSheet;
    public final Button btnSearchRoute;
    public final ConstraintLayout clContainerEndRoute;
    public final ConstraintLayout clContainerStartRoute;
    public final ContentMapMyRouteBinding contentMapMyRoute;
    public final ImageView ivEndRoute;
    public final ImageView ivStartRoute;
    public final TextView tvEndRoute;
    public final TextView tvStartRoute;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentMyRouteBinding(Object obj, View view, int i, BottomSheetBinding bottomSheetBinding, Button button, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ContentMapMyRouteBinding contentMapMyRouteBinding, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.bottomSheet = bottomSheetBinding;
        this.btnSearchRoute = button;
        this.clContainerEndRoute = constraintLayout;
        this.clContainerStartRoute = constraintLayout2;
        this.contentMapMyRoute = contentMapMyRouteBinding;
        this.ivEndRoute = imageView;
        this.ivStartRoute = imageView2;
        this.tvEndRoute = textView;
        this.tvStartRoute = textView2;
    }

    public static FragmentMyRouteBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentMyRouteBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentMyRouteBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_my_route, viewGroup, z, obj);
    }

    public static FragmentMyRouteBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentMyRouteBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentMyRouteBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_my_route, null, false, obj);
    }

    public static FragmentMyRouteBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentMyRouteBinding bind(View view, Object obj) {
        return (FragmentMyRouteBinding) bind(obj, view, R.layout.fragment_my_route);
    }
}
