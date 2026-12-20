package io.flutter.plugins.webviewflutter;

import io.flutter.plugin.common.BasicMessageChannel;

/* JADX INFO: renamed from: io.flutter.plugins.webviewflutter.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2881d implements BasicMessageChannel.MessageHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29130b;

    public /* synthetic */ C2881d(Object obj, int i10) {
        this.f29129a = i10;
        this.f29130b = obj;
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
        switch (this.f29129a) {
            case 0:
                AndroidWebkitLibraryPigeonInstanceManagerApi.Companion.setUpMessageHandlers$lambda$0$0((AndroidWebkitLibraryPigeonInstanceManager) this.f29130b, obj, reply);
                break;
            case 1:
                PigeonApiAndroidMessage.Companion.setUpMessageHandlers$lambda$0$0((PigeonApiAndroidMessage) this.f29130b, obj, reply);
                break;
            case 2:
                PigeonApiClientCertRequest.Companion.setUpMessageHandlers$lambda$2$0((PigeonApiClientCertRequest) this.f29130b, obj, reply);
                break;
            case 3:
                PigeonApiCookieManager.Companion.setUpMessageHandlers$lambda$2$0((PigeonApiCookieManager) this.f29130b, obj, reply);
                break;
            case 4:
                PigeonApiCustomViewCallback.Companion.setUpMessageHandlers$lambda$0$0((PigeonApiCustomViewCallback) this.f29130b, obj, reply);
                break;
            case 5:
                PigeonApiFlutterAssetManager.Companion.setUpMessageHandlers$lambda$1$0((PigeonApiFlutterAssetManager) this.f29130b, obj, reply);
                break;
            case 6:
                PigeonApiGeolocationPermissionsCallback.Companion.setUpMessageHandlers$lambda$0$0((PigeonApiGeolocationPermissionsCallback) this.f29130b, obj, reply);
                break;
            case 7:
                PigeonApiHttpAuthHandler.Companion.setUpMessageHandlers$lambda$1$0((PigeonApiHttpAuthHandler) this.f29130b, obj, reply);
                break;
            case 8:
                PigeonApiJavaScriptChannel.Companion.setUpMessageHandlers$lambda$0$0((PigeonApiJavaScriptChannel) this.f29130b, obj, reply);
                break;
            case 9:
                PigeonApiPermissionRequest.Companion.setUpMessageHandlers$lambda$1$0((PigeonApiPermissionRequest) this.f29130b, obj, reply);
                break;
            case 10:
                PigeonApiSslError.Companion.setUpMessageHandlers$lambda$1$0((PigeonApiSslError) this.f29130b, obj, reply);
                break;
            case 11:
                PigeonApiSslErrorHandler.Companion.setUpMessageHandlers$lambda$1$0((PigeonApiSslErrorHandler) this.f29130b, obj, reply);
                break;
            case 12:
                PigeonApiWebSettingsCompat.Companion.setUpMessageHandlers$lambda$0$0((PigeonApiWebSettingsCompat) this.f29130b, obj, reply);
                break;
            case 13:
                PigeonApiWebStorage.Companion.setUpMessageHandlers$lambda$1$0((PigeonApiWebStorage) this.f29130b, obj, reply);
                break;
            default:
                PigeonApiWebViewClient.Companion.setUpMessageHandlers$lambda$1$0((PigeonApiWebViewClient) this.f29130b, obj, reply);
                break;
        }
    }
}
