package io.flutter.plugins.webviewflutter;

import B.Y;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import io.flutter.plugins.webviewflutter.WebViewClientProxyApi;

/* loaded from: classes.dex */
public class WebViewClientProxyApi extends PigeonApiWebViewClient {

    public static class WebViewClientImpl extends WebViewClient {
        private final WebViewClientProxyApi api;
        private boolean returnValueForShouldOverrideUrlLoading = false;

        public WebViewClientImpl(WebViewClientProxyApi webViewClientProxyApi) {
            this.api = webViewClientProxyApi;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ F4.p lambda$doUpdateVisitedHistory$10(F4.j jVar) {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$doUpdateVisitedHistory$11(WebView webView, String str, boolean z2) {
            this.api.doUpdateVisitedHistory(this, webView, str, z2, new C1461h(16));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ F4.p lambda$onFormResubmission$14(F4.j jVar) {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFormResubmission$15(WebView webView, Message message, Message message2) {
            this.api.onFormResubmission(this, webView, message, message2, new C1461h(9));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ F4.p lambda$onLoadResource$16(F4.j jVar) {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onLoadResource$17(WebView webView, String str) {
            this.api.onLoadResource(this, webView, str, new C1461h(14));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ F4.p lambda$onPageCommitVisible$18(F4.j jVar) {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPageCommitVisible$19(WebView webView, String str) {
            this.api.onPageCommitVisible(this, webView, str, new C1461h(17));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ F4.p lambda$onPageFinished$2(F4.j jVar) {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPageFinished$3(WebView webView, String str) {
            this.api.onPageFinished(this, webView, str, new C1461h(22));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ F4.p lambda$onPageStarted$0(F4.j jVar) {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPageStarted$1(WebView webView, String str) {
            this.api.onPageStarted(this, webView, str, new C1461h(13));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ F4.p lambda$onReceivedClientCertRequest$20(F4.j jVar) {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onReceivedClientCertRequest$21(WebView webView, ClientCertRequest clientCertRequest) {
            this.api.onReceivedClientCertRequest(this, webView, clientCertRequest, new C1461h(20));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ F4.p lambda$onReceivedError$6(F4.j jVar) {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onReceivedError$7(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            this.api.onReceivedRequestError(this, webView, webResourceRequest, webResourceError, new C1461h(15));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ F4.p lambda$onReceivedHttpAuthRequest$12(F4.j jVar) {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onReceivedHttpAuthRequest$13(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
            this.api.onReceivedHttpAuthRequest(this, webView, httpAuthHandler, str, str2, new C1461h(10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ F4.p lambda$onReceivedHttpError$4(F4.j jVar) {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onReceivedHttpError$5(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            this.api.onReceivedHttpError(this, webView, webResourceRequest, webResourceResponse, new C1461h(19));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ F4.p lambda$onReceivedLoginRequest$22(F4.j jVar) {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onReceivedLoginRequest$23(WebView webView, String str, String str2, String str3) {
            this.api.onReceivedLoginRequest(this, webView, str, str2, str3, new C1461h(12));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ F4.p lambda$onReceivedSslError$24(F4.j jVar) {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onReceivedSslError$25(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            this.api.onReceivedSslError(this, webView, sslErrorHandler, sslError, new C1461h(21));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ F4.p lambda$onScaleChanged$26(F4.j jVar) {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onScaleChanged$27(WebView webView, float f6, float f7) {
            this.api.onScaleChanged(this, webView, f6, f7, new C1461h(18));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ F4.p lambda$shouldOverrideUrlLoading$8(F4.j jVar) {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$shouldOverrideUrlLoading$9(WebView webView, WebResourceRequest webResourceRequest) {
            this.api.requestLoading(this, webView, webResourceRequest, new C1461h(11));
        }

        @Override // android.webkit.WebViewClient
        public void doUpdateVisitedHistory(WebView webView, String str, boolean z2) {
            this.api.getPigeonRegistrar().runOnMainThread(new com.google.firebase.crashlytics.internal.common.h(this, webView, str, z2, 1));
        }

        @Override // android.webkit.WebViewClient
        public void onFormResubmission(WebView webView, Message message, Message message2) {
            this.api.getPigeonRegistrar().runOnMainThread(new Y(this, webView, message, message2, 8));
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView webView, String str) {
            this.api.getPigeonRegistrar().runOnMainThread(new F(this, webView, str, 3));
        }

        @Override // android.webkit.WebViewClient
        public void onPageCommitVisible(WebView webView, String str) {
            this.api.getPigeonRegistrar().runOnMainThread(new F(this, webView, str, 1));
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            this.api.getPigeonRegistrar().runOnMainThread(new F(this, webView, str, 0));
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            this.api.getPigeonRegistrar().runOnMainThread(new F(this, webView, str, 2));
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
            this.api.getPigeonRegistrar().runOnMainThread(new io.flutter.plugins.firebase.crashlytics.c(this, webView, clientCertRequest, 5));
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            this.api.getPigeonRegistrar().runOnMainThread(new Y(this, webView, webResourceRequest, webResourceError, 10));
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
            this.api.getPigeonRegistrar().runOnMainThread(new U1.a(this, webView, httpAuthHandler, str, str2));
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            this.api.getPigeonRegistrar().runOnMainThread(new Y(this, webView, webResourceRequest, webResourceResponse, 11));
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
            this.api.getPigeonRegistrar().runOnMainThread(new U1.a(this, webView, str, str2, str3, 2));
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            this.api.getPigeonRegistrar().runOnMainThread(new Y(this, webView, sslErrorHandler, sslError, 9));
        }

        @Override // android.webkit.WebViewClient
        public void onScaleChanged(final WebView webView, final float f6, final float f7) {
            this.api.getPigeonRegistrar().runOnMainThread(new Runnable() { // from class: io.flutter.plugins.webviewflutter.G
                @Override // java.lang.Runnable
                public final void run() {
                    WebViewClientProxyApi.WebViewClientImpl.this.lambda$onScaleChanged$27(webView, f6, f7);
                }
            });
        }

        @Override // android.webkit.WebViewClient
        public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        }

        public void setReturnValueForShouldOverrideUrlLoading(boolean z2) {
            this.returnValueForShouldOverrideUrlLoading = z2;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            this.api.getPigeonRegistrar().runOnMainThread(new io.flutter.plugins.firebase.crashlytics.c(this, webView, webResourceRequest, 4));
            return webResourceRequest.isForMainFrame() && this.returnValueForShouldOverrideUrlLoading;
        }
    }

    public WebViewClientProxyApi(ProxyApiRegistrar proxyApiRegistrar) {
        super(proxyApiRegistrar);
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiWebViewClient
    public WebViewClient pigeon_defaultConstructor() {
        return new WebViewClientImpl(this);
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiWebViewClient
    public void setSynchronousReturnValueForShouldOverrideUrlLoading(WebViewClient webViewClient, boolean z2) {
        if (!(webViewClient instanceof WebViewClientImpl)) {
            throw new IllegalStateException("This WebViewClient doesn't support setting the returnValueForShouldOverrideUrlLoading.");
        }
        ((WebViewClientImpl) webViewClient).setReturnValueForShouldOverrideUrlLoading(z2);
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiWebViewClient
    public ProxyApiRegistrar getPigeonRegistrar() {
        return (ProxyApiRegistrar) super.getPigeonRegistrar();
    }
}
