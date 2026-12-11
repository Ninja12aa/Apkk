package io.flutter.plugins.webviewflutter;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugins.webviewflutter.PigeonApiAndroidMessage;
import io.flutter.plugins.webviewflutter.PigeonApiCertificate;
import io.flutter.plugins.webviewflutter.PigeonApiCustomViewCallback;
import io.flutter.plugins.webviewflutter.PigeonApiDownloadListener;
import io.flutter.plugins.webviewflutter.PigeonApiGeolocationPermissionsCallback;
import io.flutter.plugins.webviewflutter.PigeonApiJavaScriptChannel;
import io.flutter.plugins.webviewflutter.PigeonApiWebSettingsCompat;
import io.flutter.plugins.webviewflutter.PigeonApiWebViewFeature;

/* loaded from: classes.dex */
public final /* synthetic */ class j implements BasicMessageChannel.MessageHandler {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10219S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f10220T;

    public /* synthetic */ j(int i5, Object obj) {
        this.f10219S = i5;
        this.f10220T = obj;
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
        switch (this.f10219S) {
            case 0:
                PigeonApiAndroidMessage.Companion.setUpMessageHandlers$lambda$1$lambda$0((PigeonApiAndroidMessage) this.f10220T, obj, reply);
                break;
            case 1:
                PigeonApiCertificate.Companion.setUpMessageHandlers$lambda$1$lambda$0((PigeonApiCertificate) this.f10220T, obj, reply);
                break;
            case 2:
                PigeonApiCustomViewCallback.Companion.setUpMessageHandlers$lambda$1$lambda$0((PigeonApiCustomViewCallback) this.f10220T, obj, reply);
                break;
            case 3:
                PigeonApiDownloadListener.Companion.setUpMessageHandlers$lambda$1$lambda$0((PigeonApiDownloadListener) this.f10220T, obj, reply);
                break;
            case 4:
                PigeonApiGeolocationPermissionsCallback.Companion.setUpMessageHandlers$lambda$1$lambda$0((PigeonApiGeolocationPermissionsCallback) this.f10220T, obj, reply);
                break;
            case 5:
                PigeonApiJavaScriptChannel.Companion.setUpMessageHandlers$lambda$1$lambda$0((PigeonApiJavaScriptChannel) this.f10220T, obj, reply);
                break;
            case 6:
                PigeonApiWebSettingsCompat.Companion.setUpMessageHandlers$lambda$1$lambda$0((PigeonApiWebSettingsCompat) this.f10220T, obj, reply);
                break;
            default:
                PigeonApiWebViewFeature.Companion.setUpMessageHandlers$lambda$1$lambda$0((PigeonApiWebViewFeature) this.f10220T, obj, reply);
                break;
        }
    }
}
