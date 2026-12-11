package io.flutter.plugins.webviewflutter;

import io.flutter.Build;
import io.flutter.plugin.common.BasicMessageChannel;

/* loaded from: classes.dex */
public final /* synthetic */ class v implements BasicMessageChannel.Reply {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10243a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ R4.l f10244b;

    public /* synthetic */ v(R4.l lVar, int i5) {
        this.f10243a = i5;
        this.f10244b = lVar;
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
    public final void reply(Object obj) {
        switch (this.f10243a) {
            case 0:
                PigeonApiWebChromeClient.onGeolocationPermissionsHidePrompt$lambda$6(this.f10244b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsHidePrompt", obj);
                break;
            case 1:
                PigeonApiWebResourceError.pigeon_newInstance$lambda$0(this.f10244b, "dev.flutter.pigeon.webview_flutter_android.WebResourceError.pigeon_newInstance", obj);
                break;
            case 2:
                PigeonApiWebResourceRequest.pigeon_newInstance$lambda$0(this.f10244b, "dev.flutter.pigeon.webview_flutter_android.WebResourceRequest.pigeon_newInstance", obj);
                break;
            case 3:
                PigeonApiWebResourceResponse.pigeon_newInstance$lambda$0(this.f10244b, "dev.flutter.pigeon.webview_flutter_android.WebResourceResponse.pigeon_newInstance", obj);
                break;
            case 4:
                PigeonApiWebSettings.pigeon_newInstance$lambda$0(this.f10244b, "dev.flutter.pigeon.webview_flutter_android.WebSettings.pigeon_newInstance", obj);
                break;
            case 5:
                PigeonApiWebStorage.pigeon_newInstance$lambda$0(this.f10244b, "dev.flutter.pigeon.webview_flutter_android.WebStorage.pigeon_newInstance", obj);
                break;
            case 6:
                PigeonApiWebView.onScrollChanged$lambda$1(this.f10244b, "dev.flutter.pigeon.webview_flutter_android.WebView.onScrollChanged", obj);
                break;
            case 7:
                PigeonApiWebView.pigeon_newInstance$lambda$0(this.f10244b, "dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_newInstance", obj);
                break;
            case 8:
                PigeonApiWebViewClient.requestLoading$lambda$6(this.f10244b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.requestLoading", obj);
                break;
            case 9:
                PigeonApiWebViewClient.doUpdateVisitedHistory$lambda$8(this.f10244b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.doUpdateVisitedHistory", obj);
                break;
            case 10:
                PigeonApiWebViewClient.onReceivedHttpError$lambda$3(this.f10244b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpError", obj);
                break;
            case 11:
                PigeonApiWebViewClient.onLoadResource$lambda$11(this.f10244b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onLoadResource", obj);
                break;
            case 12:
                PigeonApiWebViewClient.onReceivedLoginRequest$lambda$14(this.f10244b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedLoginRequest", obj);
                break;
            case 13:
                PigeonApiWebViewClient.onPageStarted$lambda$1(this.f10244b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageStarted", obj);
                break;
            case 14:
                PigeonApiWebViewClient.onReceivedClientCertRequest$lambda$13(this.f10244b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedClientCertRequest", obj);
                break;
            case 15:
                PigeonApiWebViewClient.onPageCommitVisible$lambda$12(this.f10244b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageCommitVisible", obj);
                break;
            case 16:
                PigeonApiWebViewClient.onReceivedRequestError$lambda$4(this.f10244b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedRequestError", obj);
                break;
            case 17:
                PigeonApiWebViewClient.onPageFinished$lambda$2(this.f10244b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageFinished", obj);
                break;
            case IWLAN_VALUE:
                PigeonApiWebViewClient.onReceivedHttpAuthRequest$lambda$9(this.f10244b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpAuthRequest", obj);
                break;
            case LTE_CA_VALUE:
                PigeonApiWebViewClient.onFormResubmission$lambda$10(this.f10244b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onFormResubmission", obj);
                break;
            case 20:
                PigeonApiWebViewClient.pigeon_newInstance$lambda$0(this.f10244b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_newInstance", obj);
                break;
            case Build.API_LEVELS.API_21 /* 21 */:
                PigeonApiWebViewClient.onReceivedSslError$lambda$15(this.f10244b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedSslError", obj);
                break;
            case Build.API_LEVELS.API_22 /* 22 */:
                PigeonApiWebViewClient.onScaleChanged$lambda$16(this.f10244b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onScaleChanged", obj);
                break;
            case Build.API_LEVELS.API_23 /* 23 */:
                PigeonApiWebViewClient.urlLoading$lambda$7(this.f10244b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.urlLoading", obj);
                break;
            case 24:
                PigeonApiWebViewPoint.pigeon_newInstance$lambda$0(this.f10244b, "dev.flutter.pigeon.webview_flutter_android.WebViewPoint.pigeon_newInstance", obj);
                break;
            default:
                PigeonApiX509Certificate.pigeon_newInstance$lambda$0(this.f10244b, "dev.flutter.pigeon.webview_flutter_android.X509Certificate.pigeon_newInstance", obj);
                break;
        }
    }
}
