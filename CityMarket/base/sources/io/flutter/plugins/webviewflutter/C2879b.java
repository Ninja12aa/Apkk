package io.flutter.plugins.webviewflutter;

import io.flutter.plugin.common.BasicMessageChannel;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: io.flutter.plugins.webviewflutter.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2879b implements BasicMessageChannel.Reply {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f29128b;

    public /* synthetic */ C2879b(int i10, Function1 function1) {
        this.f29127a = i10;
        this.f29128b = function1;
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
    public final void reply(Object obj) {
        switch (this.f29127a) {
            case 0:
                AndroidWebkitLibraryPigeonInstanceManagerApi.removeStrongReference$lambda$0(this.f29128b, "dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.removeStrongReference", obj);
                break;
            case 1:
                PigeonApiClientCertRequest.pigeon_newInstance$lambda$0(this.f29128b, "dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.pigeon_newInstance", obj);
                break;
            case 2:
                PigeonApiFileChooserParams.pigeon_newInstance$lambda$0(this.f29128b, "dev.flutter.pigeon.webview_flutter_android.FileChooserParams.pigeon_newInstance", obj);
                break;
            case 3:
                PigeonApiWebChromeClient.onProgressChanged$lambda$0(this.f29128b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onProgressChanged", obj);
                break;
            case 4:
                PigeonApiWebChromeClient.onShowFileChooser$lambda$0(this.f29128b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowFileChooser", obj);
                break;
            case 5:
                PigeonApiWebChromeClient.onConsoleMessage$lambda$0(this.f29128b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onConsoleMessage", obj);
                break;
            case 6:
                PigeonApiWebChromeClient.onGeolocationPermissionsHidePrompt$lambda$0(this.f29128b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsHidePrompt", obj);
                break;
            case 7:
                PigeonApiWebResourceRequest.pigeon_newInstance$lambda$0(this.f29128b, "dev.flutter.pigeon.webview_flutter_android.WebResourceRequest.pigeon_newInstance", obj);
                break;
            case 8:
                PigeonApiWebViewClient.onReceivedRequestErrorCompat$lambda$0(this.f29128b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedRequestErrorCompat", obj);
                break;
            case 9:
                PigeonApiWebViewClient.onReceivedHttpError$lambda$0(this.f29128b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpError", obj);
                break;
            case 10:
                PigeonApiWebViewClient.onPageStarted$lambda$0(this.f29128b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageStarted", obj);
                break;
            case 11:
                PigeonApiWebViewClient.onPageCommitVisible$lambda$0(this.f29128b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageCommitVisible", obj);
                break;
            case 12:
                PigeonApiWebViewClient.onReceivedHttpAuthRequest$lambda$0(this.f29128b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpAuthRequest", obj);
                break;
            case 13:
                PigeonApiWebViewClient.onReceivedSslError$lambda$0(this.f29128b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedSslError", obj);
                break;
            default:
                PigeonApiWebViewPoint.pigeon_newInstance$lambda$0(this.f29128b, "dev.flutter.pigeon.webview_flutter_android.WebViewPoint.pigeon_newInstance", obj);
                break;
        }
    }
}
