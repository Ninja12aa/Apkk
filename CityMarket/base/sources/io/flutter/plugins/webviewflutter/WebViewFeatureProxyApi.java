package io.flutter.plugins.webviewflutter;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class WebViewFeatureProxyApi extends PigeonApiWebViewFeature {
    public WebViewFeatureProxyApi(@NonNull ProxyApiRegistrar proxyApiRegistrar) {
        super(proxyApiRegistrar);
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiWebViewFeature
    public boolean isFeatureSupported(@NonNull String str) {
        return B1.d.a(str);
    }
}
