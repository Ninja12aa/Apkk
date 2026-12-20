package io.flutter.plugins.webviewflutter;

import com.huawei.hms.api.ConnectionResult;
import io.flutter.Build;
import io.flutter.plugin.common.BasicMessageChannel;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: io.flutter.plugins.webviewflutter.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2889l implements BasicMessageChannel.Reply {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f29148b;

    public /* synthetic */ C2889l(int i10, Function1 function1) {
        this.f29147a = i10;
        this.f29148b = function1;
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
    public final void reply(Object obj) {
        switch (this.f29147a) {
            case 0:
                PigeonApiAndroidMessage.pigeon_newInstance$lambda$0(this.f29148b, "dev.flutter.pigeon.webview_flutter_android.AndroidMessage.pigeon_newInstance", obj);
                break;
            case 1:
                PigeonApiCertificate.pigeon_newInstance$lambda$0(this.f29148b, "dev.flutter.pigeon.webview_flutter_android.Certificate.pigeon_newInstance", obj);
                break;
            case 2:
                PigeonApiConsoleMessage.pigeon_newInstance$lambda$0(this.f29148b, "dev.flutter.pigeon.webview_flutter_android.ConsoleMessage.pigeon_newInstance", obj);
                break;
            case 3:
                PigeonApiDownloadListener.onDownloadStart$lambda$0(this.f29148b, "dev.flutter.pigeon.webview_flutter_android.DownloadListener.onDownloadStart", obj);
                break;
            case 4:
                PigeonApiFlutterAssetManager.pigeon_newInstance$lambda$0(this.f29148b, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.pigeon_newInstance", obj);
                break;
            case 5:
                PigeonApiHttpAuthHandler.pigeon_newInstance$lambda$0(this.f29148b, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.pigeon_newInstance", obj);
                break;
            case 6:
                PigeonApiPermissionRequest.pigeon_newInstance$lambda$0(this.f29148b, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.pigeon_newInstance", obj);
                break;
            case 7:
                PigeonApiPrivateKey.pigeon_newInstance$lambda$0(this.f29148b, "dev.flutter.pigeon.webview_flutter_android.PrivateKey.pigeon_newInstance", obj);
                break;
            case 8:
                PigeonApiSslError.pigeon_newInstance$lambda$0(this.f29148b, "dev.flutter.pigeon.webview_flutter_android.SslError.pigeon_newInstance", obj);
                break;
            case 9:
                PigeonApiSslErrorHandler.pigeon_newInstance$lambda$0(this.f29148b, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.pigeon_newInstance", obj);
                break;
            case 10:
                PigeonApiView.pigeon_newInstance$lambda$0(this.f29148b, "dev.flutter.pigeon.webview_flutter_android.View.pigeon_newInstance", obj);
                break;
            case 11:
                PigeonApiWebChromeClient.onJsPrompt$lambda$0(this.f29148b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsPrompt", obj);
                break;
            case 12:
                PigeonApiWebChromeClient.onPermissionRequest$lambda$0(this.f29148b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onPermissionRequest", obj);
                break;
            case 13:
                PigeonApiWebChromeClient.onGeolocationPermissionsShowPrompt$lambda$0(this.f29148b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsShowPrompt", obj);
                break;
            case 14:
                PigeonApiWebResourceError.pigeon_newInstance$lambda$0(this.f29148b, "dev.flutter.pigeon.webview_flutter_android.WebResourceError.pigeon_newInstance", obj);
                break;
            case 15:
                PigeonApiWebResourceResponse.pigeon_newInstance$lambda$0(this.f29148b, "dev.flutter.pigeon.webview_flutter_android.WebResourceResponse.pigeon_newInstance", obj);
                break;
            case 16:
                PigeonApiWebStorage.pigeon_newInstance$lambda$0(this.f29148b, "dev.flutter.pigeon.webview_flutter_android.WebStorage.pigeon_newInstance", obj);
                break;
            case 17:
                PigeonApiWebView.onScrollChanged$lambda$0(this.f29148b, "dev.flutter.pigeon.webview_flutter_android.WebView.onScrollChanged", obj);
                break;
            case 18:
                PigeonApiWebViewClient.urlLoading$lambda$0(this.f29148b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.urlLoading", obj);
                break;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                PigeonApiWebViewClient.onLoadResource$lambda$0(this.f29148b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onLoadResource", obj);
                break;
            case 20:
                PigeonApiWebViewClient.onReceivedClientCertRequest$lambda$0(this.f29148b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedClientCertRequest", obj);
                break;
            case 21:
                PigeonApiWebViewClient.onReceivedRequestError$lambda$0(this.f29148b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedRequestError", obj);
                break;
            case Build.API_LEVELS.API_22 /* 22 */:
                PigeonApiWebViewClient.onFormResubmission$lambda$0(this.f29148b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onFormResubmission", obj);
                break;
            case Build.API_LEVELS.API_23 /* 23 */:
                PigeonApiWebViewClient.onScaleChanged$lambda$0(this.f29148b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onScaleChanged", obj);
                break;
            case 24:
                PigeonApiWebViewFeature.pigeon_newInstance$lambda$0(this.f29148b, "dev.flutter.pigeon.webview_flutter_android.WebViewFeature.pigeon_newInstance", obj);
                break;
            default:
                PigeonApiX509Certificate.pigeon_newInstance$lambda$0(this.f29148b, "dev.flutter.pigeon.webview_flutter_android.X509Certificate.pigeon_newInstance", obj);
                break;
        }
    }
}
