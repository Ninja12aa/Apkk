package io.flutter.plugins.webviewflutter;

import h1.AbstractC1444d;

/* loaded from: classes.dex */
public class WebViewFeatureProxyApi extends PigeonApiWebViewFeature {
    public WebViewFeatureProxyApi(ProxyApiRegistrar proxyApiRegistrar) {
        super(proxyApiRegistrar);
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiWebViewFeature
    public boolean isFeatureSupported(String str) {
        return AbstractC1444d.a(str);
    }
}
