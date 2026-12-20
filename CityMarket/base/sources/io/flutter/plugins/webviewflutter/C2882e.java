package io.flutter.plugins.webviewflutter;

import io.flutter.plugin.common.BasicMessageChannel;

/* JADX INFO: renamed from: io.flutter.plugins.webviewflutter.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2882e implements BasicMessageChannel.MessageHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29132b;

    public /* synthetic */ C2882e(Object obj, int i10) {
        this.f29131a = i10;
        this.f29132b = obj;
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
        switch (this.f29131a) {
            case 0:
                AndroidWebkitLibraryPigeonInstanceManagerApi.Companion.setUpMessageHandlers$lambda$1$0((AndroidWebkitLibraryPigeonInstanceManager) this.f29132b, obj, reply);
                break;
            case 1:
                PigeonApiClientCertRequest.Companion.setUpMessageHandlers$lambda$0$0((PigeonApiClientCertRequest) this.f29132b, obj, reply);
                break;
            case 2:
                PigeonApiFlutterAssetManager.Companion.setUpMessageHandlers$lambda$2$0((PigeonApiFlutterAssetManager) this.f29132b, obj, reply);
                break;
            case 3:
                PigeonApiHttpAuthHandler.Companion.setUpMessageHandlers$lambda$2$0((PigeonApiHttpAuthHandler) this.f29132b, obj, reply);
                break;
            default:
                PigeonApiSslCertificateDName.Companion.setUpMessageHandlers$lambda$1$0((PigeonApiSslCertificateDName) this.f29132b, obj, reply);
                break;
        }
    }
}
