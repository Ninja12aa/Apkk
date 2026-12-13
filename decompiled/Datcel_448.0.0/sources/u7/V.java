package u7;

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
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class V extends WebViewClient {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f16632c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final C1323m f16633a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f16634b = false;

    public V(C1323m c1323m) {
        this.f16633a = c1323m;
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z8) {
        this.f16633a.f16684a.v(new C0.G(this, webView, str, z8));
    }

    @Override // android.webkit.WebViewClient
    public final void onFormResubmission(WebView webView, Message message, Message message2) {
        this.f16633a.f16684a.v(new A6.k(this, webView, message, message2, 7));
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        this.f16633a.f16684a.v(new T(this, webView, str, 1));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        this.f16633a.f16684a.v(new T(this, webView, str, 3));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        this.f16633a.f16684a.v(new T(this, webView, str, 2));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.f16633a.f16684a.v(new T(this, webView, str, 0));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        this.f16633a.f16684a.v(new B2.j(this, webView, clientCertRequest, 14));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        this.f16633a.f16684a.v(new A6.k(this, webView, webResourceRequest, webResourceError, 9));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        this.f16633a.f16684a.v(new Q2.a(this, webView, httpAuthHandler, str, str2));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        this.f16633a.f16684a.v(new A6.k(this, webView, webResourceRequest, webResourceResponse, 10));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        this.f16633a.f16684a.v(new Q2.a(this, webView, str, str2, str3, 2));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        this.f16633a.f16684a.v(new A6.k(this, webView, sslErrorHandler, sslError, 8));
    }

    @Override // android.webkit.WebViewClient
    public final void onScaleChanged(final WebView webView, final float f9, final float f10) {
        this.f16633a.f16684a.v(new Runnable() { // from class: u7.U
            @Override // java.lang.Runnable
            public final void run() {
                double d4 = f9;
                double d7 = f10;
                O7.k kVar = new O7.k(3);
                V v9 = V.this;
                C1323m c1323m = v9.f16633a;
                c1323m.getClass();
                WebView viewArg = webView;
                kotlin.jvm.internal.k.f(viewArg, "viewArg");
                C4.k kVar2 = c1323m.f16684a;
                kVar2.getClass();
                if (!((C1313c) kVar2.f1097b).d(v9)) {
                    h.e.n("missing-instance-error", "Callback to `WebViewClient.onScaleChanged` failed because native instance was not in the instance manager.", StringUtils.EMPTY);
                } else {
                    new J5.B(kVar2.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onScaleChanged", (Object) kVar2.n(), (Object) null, 16).E(y7.h.K(v9, viewArg, Double.valueOf(d4), Double.valueOf(d7)), new C1303K(kVar, 0));
                }
            }
        });
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        this.f16633a.f16684a.v(new B2.j(this, webView, webResourceRequest, 15));
        return webResourceRequest.isForMainFrame() && this.f16634b;
    }

    @Override // android.webkit.WebViewClient
    public final void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
    }
}
