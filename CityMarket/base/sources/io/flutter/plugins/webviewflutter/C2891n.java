package io.flutter.plugins.webviewflutter;

import io.flutter.plugin.common.BasicMessageChannel;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: io.flutter.plugins.webviewflutter.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2891n implements BasicMessageChannel.Reply {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f29152b;

    public /* synthetic */ C2891n(int i10, Function1 function1) {
        this.f29151a = i10;
        this.f29152b = function1;
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
    public final void reply(Object obj) {
        switch (this.f29151a) {
            case 0:
                PigeonApiCookieManager.pigeon_newInstance$lambda$0(this.f29152b, "dev.flutter.pigeon.webview_flutter_android.CookieManager.pigeon_newInstance", obj);
                break;
            case 1:
                PigeonApiCustomViewCallback.pigeon_newInstance$lambda$0(this.f29152b, "dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.pigeon_newInstance", obj);
                break;
            case 2:
                PigeonApiGeolocationPermissionsCallback.pigeon_newInstance$lambda$0(this.f29152b, "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.pigeon_newInstance", obj);
                break;
            case 3:
                PigeonApiJavaScriptChannel.postMessage$lambda$0(this.f29152b, "dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.postMessage", obj);
                break;
            case 4:
                PigeonApiSslCertificate.pigeon_newInstance$lambda$0(this.f29152b, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.pigeon_newInstance", obj);
                break;
            case 5:
                PigeonApiSslCertificateDName.pigeon_newInstance$lambda$0(this.f29152b, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.pigeon_newInstance", obj);
                break;
            case 6:
                PigeonApiWebChromeClient.onHideCustomView$lambda$0(this.f29152b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onHideCustomView", obj);
                break;
            case 7:
                PigeonApiWebChromeClient.onJsAlert$lambda$0(this.f29152b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsAlert", obj);
                break;
            case 8:
                PigeonApiWebChromeClient.onShowCustomView$lambda$0(this.f29152b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowCustomView", obj);
                break;
            case 9:
                PigeonApiWebChromeClient.onJsConfirm$lambda$0(this.f29152b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsConfirm", obj);
                break;
            case 10:
                PigeonApiWebResourceErrorCompat.pigeon_newInstance$lambda$0(this.f29152b, "dev.flutter.pigeon.webview_flutter_android.WebResourceErrorCompat.pigeon_newInstance", obj);
                break;
            case 11:
                PigeonApiWebSettings.pigeon_newInstance$lambda$0(this.f29152b, "dev.flutter.pigeon.webview_flutter_android.WebSettings.pigeon_newInstance", obj);
                break;
            case 12:
                PigeonApiWebSettingsCompat.pigeon_newInstance$lambda$0(this.f29152b, "dev.flutter.pigeon.webview_flutter_android.WebSettingsCompat.pigeon_newInstance", obj);
                break;
            case 13:
                PigeonApiWebView.pigeon_newInstance$lambda$0(this.f29152b, "dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_newInstance", obj);
                break;
            case 14:
                PigeonApiWebViewClient.doUpdateVisitedHistory$lambda$0(this.f29152b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.doUpdateVisitedHistory", obj);
                break;
            case 15:
                PigeonApiWebViewClient.onReceivedLoginRequest$lambda$0(this.f29152b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedLoginRequest", obj);
                break;
            case 16:
                PigeonApiWebViewClient.requestLoading$lambda$0(this.f29152b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.requestLoading", obj);
                break;
            case 17:
                PigeonApiWebViewClient.onPageFinished$lambda$0(this.f29152b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageFinished", obj);
                break;
            default:
                PigeonApiWebViewClient.pigeon_newInstance$lambda$0(this.f29152b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_newInstance", obj);
                break;
        }
    }
}
