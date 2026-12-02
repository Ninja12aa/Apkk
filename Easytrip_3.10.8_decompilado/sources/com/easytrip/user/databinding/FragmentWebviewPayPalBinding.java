package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ProgressBar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;

/* loaded from: classes3.dex */
public abstract class FragmentWebviewPayPalBinding extends ViewDataBinding {
    public final ProgressBar loader;
    public final WebView wbPayPalRecharges;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentWebviewPayPalBinding(Object obj, View view, int i, ProgressBar progressBar, WebView webView) {
        super(obj, view, i);
        this.loader = progressBar;
        this.wbPayPalRecharges = webView;
    }

    public static FragmentWebviewPayPalBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentWebviewPayPalBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentWebviewPayPalBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_webview_pay_pal, viewGroup, z, obj);
    }

    public static FragmentWebviewPayPalBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentWebviewPayPalBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentWebviewPayPalBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_webview_pay_pal, null, false, obj);
    }

    public static FragmentWebviewPayPalBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentWebviewPayPalBinding bind(View view, Object obj) {
        return (FragmentWebviewPayPalBinding) bind(obj, view, R.layout.fragment_webview_pay_pal);
    }
}
