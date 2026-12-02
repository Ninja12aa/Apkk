package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;

/* loaded from: classes3.dex */
public abstract class ActivitySplashScreenBinding extends ViewDataBinding {
    public final ImageView imgSplashScreen;

    /* JADX INFO: Access modifiers changed from: protected */
    public ActivitySplashScreenBinding(Object obj, View view, int i, ImageView imageView) {
        super(obj, view, i);
        this.imgSplashScreen = imageView;
    }

    public static ActivitySplashScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivitySplashScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivitySplashScreenBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_splash_screen, viewGroup, z, obj);
    }

    public static ActivitySplashScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivitySplashScreenBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivitySplashScreenBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_splash_screen, null, false, obj);
    }

    public static ActivitySplashScreenBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivitySplashScreenBinding bind(View view, Object obj) {
        return (ActivitySplashScreenBinding) bind(obj, view, R.layout.activity_splash_screen);
    }
}
