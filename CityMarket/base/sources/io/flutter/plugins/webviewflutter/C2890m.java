package io.flutter.plugins.webviewflutter;

import io.flutter.plugin.common.BasicMessageChannel;

/* JADX INFO: renamed from: io.flutter.plugins.webviewflutter.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2890m implements BasicMessageChannel.MessageHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29150b;

    public /* synthetic */ C2890m(Object obj, int i10) {
        this.f29149a = i10;
        this.f29150b = obj;
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
        switch (this.f29149a) {
            case 0:
                PigeonApiCertificate.Companion.setUpMessageHandlers$lambda$0$0((PigeonApiCertificate) this.f29150b, obj, reply);
                break;
            case 1:
                PigeonApiClientCertRequest.Companion.setUpMessageHandlers$lambda$1$0((PigeonApiClientCertRequest) this.f29150b, obj, reply);
                break;
            case 2:
                PigeonApiCookieManager.Companion.setUpMessageHandlers$lambda$1$0((PigeonApiCookieManager) this.f29150b, obj, reply);
                break;
            case 3:
                PigeonApiDownloadListener.Companion.setUpMessageHandlers$lambda$0$0((PigeonApiDownloadListener) this.f29150b, obj, reply);
                break;
            case 4:
                PigeonApiFlutterAssetManager.Companion.setUpMessageHandlers$lambda$0$0((PigeonApiFlutterAssetManager) this.f29150b, obj, reply);
                break;
            case 5:
                PigeonApiHttpAuthHandler.Companion.setUpMessageHandlers$lambda$0$0((PigeonApiHttpAuthHandler) this.f29150b, obj, reply);
                break;
            case 6:
                PigeonApiPermissionRequest.Companion.setUpMessageHandlers$lambda$0$0((PigeonApiPermissionRequest) this.f29150b, obj, reply);
                break;
            case 7:
                PigeonApiSslCertificate.Companion.setUpMessageHandlers$lambda$2$0((PigeonApiSslCertificate) this.f29150b, obj, reply);
                break;
            case 8:
                PigeonApiSslCertificateDName.Companion.setUpMessageHandlers$lambda$2$0((PigeonApiSslCertificateDName) this.f29150b, obj, reply);
                break;
            case 9:
                PigeonApiSslError.Companion.setUpMessageHandlers$lambda$0$0((PigeonApiSslError) this.f29150b, obj, reply);
                break;
            case 10:
                PigeonApiSslErrorHandler.Companion.setUpMessageHandlers$lambda$0$0((PigeonApiSslErrorHandler) this.f29150b, obj, reply);
                break;
            case 11:
                PigeonApiWebStorage.Companion.setUpMessageHandlers$lambda$0$0((PigeonApiWebStorage) this.f29150b, obj, reply);
                break;
            case 12:
                PigeonApiWebViewClient.Companion.setUpMessageHandlers$lambda$0$0((PigeonApiWebViewClient) this.f29150b, obj, reply);
                break;
            default:
                PigeonApiWebViewFeature.Companion.setUpMessageHandlers$lambda$0$0((PigeonApiWebViewFeature) this.f29150b, obj, reply);
                break;
        }
    }
}
