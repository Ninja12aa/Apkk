package io.flutter.plugins.webviewflutter;

import io.flutter.Build;
import io.flutter.plugins.webviewflutter.DownloadListenerProxyApi;
import io.flutter.plugins.webviewflutter.WebChromeClientProxyApi;
import io.flutter.plugins.webviewflutter.WebViewClientProxyApi;
import io.flutter.plugins.webviewflutter.WebViewProxyApi;

/* renamed from: io.flutter.plugins.webviewflutter.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1461h implements R4.l {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10212S;

    public /* synthetic */ C1461h(int i5) {
        this.f10212S = i5;
    }

    @Override // R4.l
    public final Object invoke(Object obj) {
        F4.p lambda$onDownloadStart$0;
        F4.p lambda$postMessage$0;
        F4.p lambda$onGeolocationPermissionsHidePrompt$4;
        F4.p lambda$onConsoleMessage$7;
        F4.p lambda$onShowCustomView$1;
        F4.p lambda$onGeolocationPermissionsShowPrompt$3;
        F4.p lambda$onProgressChanged$0;
        F4.p lambda$onPermissionRequest$6;
        F4.p lambda$onHideCustomView$2;
        F4.p lambda$onFormResubmission$14;
        F4.p lambda$onReceivedHttpAuthRequest$12;
        F4.p lambda$shouldOverrideUrlLoading$8;
        F4.p lambda$onReceivedLoginRequest$22;
        F4.p lambda$onPageStarted$0;
        F4.p lambda$onLoadResource$16;
        F4.p lambda$onReceivedError$6;
        F4.p lambda$doUpdateVisitedHistory$10;
        F4.p lambda$onPageCommitVisible$18;
        F4.p lambda$onScaleChanged$26;
        F4.p lambda$onReceivedHttpError$4;
        F4.p lambda$onReceivedClientCertRequest$20;
        F4.p lambda$onReceivedSslError$24;
        F4.p lambda$onPageFinished$2;
        F4.p lambda$onScrollChanged$0;
        F4.j jVar = (F4.j) obj;
        switch (this.f10212S) {
            case 0:
                lambda$onDownloadStart$0 = DownloadListenerProxyApi.DownloadListenerImpl.lambda$onDownloadStart$0(jVar);
                return lambda$onDownloadStart$0;
            case 1:
                lambda$postMessage$0 = JavaScriptChannel.lambda$postMessage$0(jVar);
                return lambda$postMessage$0;
            case 2:
                lambda$onGeolocationPermissionsHidePrompt$4 = WebChromeClientProxyApi.WebChromeClientImpl.lambda$onGeolocationPermissionsHidePrompt$4(jVar);
                return lambda$onGeolocationPermissionsHidePrompt$4;
            case 3:
                lambda$onConsoleMessage$7 = WebChromeClientProxyApi.WebChromeClientImpl.lambda$onConsoleMessage$7(jVar);
                return lambda$onConsoleMessage$7;
            case 4:
                lambda$onShowCustomView$1 = WebChromeClientProxyApi.WebChromeClientImpl.lambda$onShowCustomView$1(jVar);
                return lambda$onShowCustomView$1;
            case 5:
                lambda$onGeolocationPermissionsShowPrompt$3 = WebChromeClientProxyApi.WebChromeClientImpl.lambda$onGeolocationPermissionsShowPrompt$3(jVar);
                return lambda$onGeolocationPermissionsShowPrompt$3;
            case 6:
                lambda$onProgressChanged$0 = WebChromeClientProxyApi.WebChromeClientImpl.lambda$onProgressChanged$0(jVar);
                return lambda$onProgressChanged$0;
            case 7:
                lambda$onPermissionRequest$6 = WebChromeClientProxyApi.WebChromeClientImpl.lambda$onPermissionRequest$6(jVar);
                return lambda$onPermissionRequest$6;
            case 8:
                lambda$onHideCustomView$2 = WebChromeClientProxyApi.WebChromeClientImpl.lambda$onHideCustomView$2(jVar);
                return lambda$onHideCustomView$2;
            case 9:
                lambda$onFormResubmission$14 = WebViewClientProxyApi.WebViewClientImpl.lambda$onFormResubmission$14(jVar);
                return lambda$onFormResubmission$14;
            case 10:
                lambda$onReceivedHttpAuthRequest$12 = WebViewClientProxyApi.WebViewClientImpl.lambda$onReceivedHttpAuthRequest$12(jVar);
                return lambda$onReceivedHttpAuthRequest$12;
            case 11:
                lambda$shouldOverrideUrlLoading$8 = WebViewClientProxyApi.WebViewClientImpl.lambda$shouldOverrideUrlLoading$8(jVar);
                return lambda$shouldOverrideUrlLoading$8;
            case 12:
                lambda$onReceivedLoginRequest$22 = WebViewClientProxyApi.WebViewClientImpl.lambda$onReceivedLoginRequest$22(jVar);
                return lambda$onReceivedLoginRequest$22;
            case 13:
                lambda$onPageStarted$0 = WebViewClientProxyApi.WebViewClientImpl.lambda$onPageStarted$0(jVar);
                return lambda$onPageStarted$0;
            case 14:
                lambda$onLoadResource$16 = WebViewClientProxyApi.WebViewClientImpl.lambda$onLoadResource$16(jVar);
                return lambda$onLoadResource$16;
            case 15:
                lambda$onReceivedError$6 = WebViewClientProxyApi.WebViewClientImpl.lambda$onReceivedError$6(jVar);
                return lambda$onReceivedError$6;
            case 16:
                lambda$doUpdateVisitedHistory$10 = WebViewClientProxyApi.WebViewClientImpl.lambda$doUpdateVisitedHistory$10(jVar);
                return lambda$doUpdateVisitedHistory$10;
            case 17:
                lambda$onPageCommitVisible$18 = WebViewClientProxyApi.WebViewClientImpl.lambda$onPageCommitVisible$18(jVar);
                return lambda$onPageCommitVisible$18;
            case IWLAN_VALUE:
                lambda$onScaleChanged$26 = WebViewClientProxyApi.WebViewClientImpl.lambda$onScaleChanged$26(jVar);
                return lambda$onScaleChanged$26;
            case LTE_CA_VALUE:
                lambda$onReceivedHttpError$4 = WebViewClientProxyApi.WebViewClientImpl.lambda$onReceivedHttpError$4(jVar);
                return lambda$onReceivedHttpError$4;
            case 20:
                lambda$onReceivedClientCertRequest$20 = WebViewClientProxyApi.WebViewClientImpl.lambda$onReceivedClientCertRequest$20(jVar);
                return lambda$onReceivedClientCertRequest$20;
            case Build.API_LEVELS.API_21 /* 21 */:
                lambda$onReceivedSslError$24 = WebViewClientProxyApi.WebViewClientImpl.lambda$onReceivedSslError$24(jVar);
                return lambda$onReceivedSslError$24;
            case Build.API_LEVELS.API_22 /* 22 */:
                lambda$onPageFinished$2 = WebViewClientProxyApi.WebViewClientImpl.lambda$onPageFinished$2(jVar);
                return lambda$onPageFinished$2;
            default:
                lambda$onScrollChanged$0 = WebViewProxyApi.WebViewPlatformView.lambda$onScrollChanged$0(jVar);
                return lambda$onScrollChanged$0;
        }
    }
}
