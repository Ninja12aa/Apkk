package io.flutter.plugins.webviewflutter;

import X2.AbstractC0323t;
import android.net.http.SslError;
import android.os.Message;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import h1.AbstractC1441a;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugins.webviewflutter.PigeonApiWebViewClient;
import java.util.List;

/* loaded from: classes.dex */
public abstract class PigeonApiWebViewClient {
    public static final Companion Companion = new Companion(null);
    private final AndroidWebkitLibraryPigeonProxyApiRegistrar pigeonRegistrar;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$1$lambda$0(PigeonApiWebViewClient pigeonApiWebViewClient, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.Long");
            try {
                pigeonApiWebViewClient.getPigeonRegistrar().getInstanceManager().addDartCreatedInstance(pigeonApiWebViewClient.pigeon_defaultConstructor(), ((Long) obj2).longValue());
                wrapError = G4.l.e(null);
            } catch (Throwable th) {
                wrapError = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$3$lambda$2(PigeonApiWebViewClient pigeonApiWebViewClient, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type android.webkit.WebViewClient");
            WebViewClient webViewClient = (WebViewClient) obj2;
            Object obj3 = list.get(1);
            kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            try {
                pigeonApiWebViewClient.setSynchronousReturnValueForShouldOverrideUrlLoading(webViewClient, ((Boolean) obj3).booleanValue());
                wrapError = G4.l.e(null);
            } catch (Throwable th) {
                wrapError = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        public final void setUpMessageHandlers(BinaryMessenger binaryMessenger, final PigeonApiWebViewClient pigeonApiWebViewClient) {
            MessageCodec<Object> androidWebkitLibraryPigeonCodec;
            AndroidWebkitLibraryPigeonProxyApiRegistrar pigeonRegistrar;
            kotlin.jvm.internal.l.f(binaryMessenger, "binaryMessenger");
            if (pigeonApiWebViewClient == null || (pigeonRegistrar = pigeonApiWebViewClient.getPigeonRegistrar()) == null || (androidWebkitLibraryPigeonCodec = pigeonRegistrar.getCodec()) == null) {
                androidWebkitLibraryPigeonCodec = new AndroidWebkitLibraryPigeonCodec();
            }
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_defaultConstructor", androidWebkitLibraryPigeonCodec);
            if (pigeonApiWebViewClient != null) {
                final int i5 = 0;
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.webviewflutter.A
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i5) {
                            case 0:
                                PigeonApiWebViewClient.Companion.setUpMessageHandlers$lambda$1$lambda$0(pigeonApiWebViewClient, obj, reply);
                                break;
                            default:
                                PigeonApiWebViewClient.Companion.setUpMessageHandlers$lambda$3$lambda$2(pigeonApiWebViewClient, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.setSynchronousReturnValueForShouldOverrideUrlLoading", androidWebkitLibraryPigeonCodec);
            if (pigeonApiWebViewClient == null) {
                basicMessageChannel2.setMessageHandler(null);
            } else {
                final int i6 = 1;
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.webviewflutter.A
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i6) {
                            case 0:
                                PigeonApiWebViewClient.Companion.setUpMessageHandlers$lambda$1$lambda$0(pigeonApiWebViewClient, obj, reply);
                                break;
                            default:
                                PigeonApiWebViewClient.Companion.setUpMessageHandlers$lambda$3$lambda$2(pigeonApiWebViewClient, obj, reply);
                                break;
                        }
                    }
                });
            }
        }

        private Companion() {
        }
    }

    public PigeonApiWebViewClient(AndroidWebkitLibraryPigeonProxyApiRegistrar pigeonRegistrar) {
        kotlin.jvm.internal.l.f(pigeonRegistrar, "pigeonRegistrar");
        this.pigeonRegistrar = pigeonRegistrar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void doUpdateVisitedHistory$lambda$8(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(AndroidWebkitLibraryPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(F4.p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new AndroidWebKitError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFormResubmission$lambda$10(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(AndroidWebkitLibraryPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(F4.p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new AndroidWebKitError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onLoadResource$lambda$11(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(AndroidWebkitLibraryPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(F4.p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new AndroidWebKitError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPageCommitVisible$lambda$12(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(AndroidWebkitLibraryPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(F4.p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new AndroidWebKitError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPageFinished$lambda$2(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(AndroidWebkitLibraryPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(F4.p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new AndroidWebKitError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPageStarted$lambda$1(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(AndroidWebkitLibraryPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(F4.p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new AndroidWebKitError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReceivedClientCertRequest$lambda$13(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(AndroidWebkitLibraryPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(F4.p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new AndroidWebKitError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReceivedHttpAuthRequest$lambda$9(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(AndroidWebkitLibraryPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(F4.p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new AndroidWebKitError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReceivedHttpError$lambda$3(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(AndroidWebkitLibraryPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(F4.p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new AndroidWebKitError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReceivedLoginRequest$lambda$14(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(AndroidWebkitLibraryPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(F4.p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new AndroidWebKitError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReceivedRequestError$lambda$4(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(AndroidWebkitLibraryPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(F4.p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new AndroidWebKitError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    private static final void onReceivedRequestErrorCompat$lambda$5(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(AndroidWebkitLibraryPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(F4.p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new AndroidWebKitError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReceivedSslError$lambda$15(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(AndroidWebkitLibraryPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(F4.p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new AndroidWebKitError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onScaleChanged$lambda$16(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(AndroidWebkitLibraryPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(F4.p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new AndroidWebKitError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pigeon_newInstance$lambda$0(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(AndroidWebkitLibraryPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(F4.p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new AndroidWebKitError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestLoading$lambda$6(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(AndroidWebkitLibraryPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(F4.p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new AndroidWebKitError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void urlLoading$lambda$7(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(AndroidWebkitLibraryPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(F4.p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new AndroidWebKitError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    public final void doUpdateVisitedHistory(WebViewClient pigeon_instanceArg, WebView webViewArg, String urlArg, boolean z2, R4.l callback) {
        kotlin.jvm.internal.l.f(pigeon_instanceArg, "pigeon_instanceArg");
        kotlin.jvm.internal.l.f(webViewArg, "webViewArg");
        kotlin.jvm.internal.l.f(urlArg, "urlArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        if (getPigeonRegistrar().getIgnoreCallsToDart()) {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("ignore-calls-error", "Calls to Dart are being ignored.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        } else if (getPigeonRegistrar().getInstanceManager().containsInstance(pigeon_instanceArg)) {
            new BasicMessageChannel(getPigeonRegistrar().getBinaryMessenger(), "dev.flutter.pigeon.webview_flutter_android.WebViewClient.doUpdateVisitedHistory", getPigeonRegistrar().getCodec()).send(G4.l.f(pigeon_instanceArg, webViewArg, urlArg, Boolean.valueOf(z2)), new v(callback, 9));
        } else {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("missing-instance-error", "Callback to `WebViewClient.doUpdateVisitedHistory` failed because native instance was not in the instance manager.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        }
    }

    public AndroidWebkitLibraryPigeonProxyApiRegistrar getPigeonRegistrar() {
        return this.pigeonRegistrar;
    }

    public final void onFormResubmission(WebViewClient pigeon_instanceArg, WebView viewArg, Message dontResendArg, Message resendArg, R4.l callback) {
        kotlin.jvm.internal.l.f(pigeon_instanceArg, "pigeon_instanceArg");
        kotlin.jvm.internal.l.f(viewArg, "viewArg");
        kotlin.jvm.internal.l.f(dontResendArg, "dontResendArg");
        kotlin.jvm.internal.l.f(resendArg, "resendArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        if (getPigeonRegistrar().getIgnoreCallsToDart()) {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("ignore-calls-error", "Calls to Dart are being ignored.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        } else if (getPigeonRegistrar().getInstanceManager().containsInstance(pigeon_instanceArg)) {
            new BasicMessageChannel(getPigeonRegistrar().getBinaryMessenger(), "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onFormResubmission", getPigeonRegistrar().getCodec()).send(G4.l.f(pigeon_instanceArg, viewArg, dontResendArg, resendArg), new v(callback, 19));
        } else {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("missing-instance-error", "Callback to `WebViewClient.onFormResubmission` failed because native instance was not in the instance manager.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        }
    }

    public final void onLoadResource(WebViewClient pigeon_instanceArg, WebView viewArg, String urlArg, R4.l callback) {
        kotlin.jvm.internal.l.f(pigeon_instanceArg, "pigeon_instanceArg");
        kotlin.jvm.internal.l.f(viewArg, "viewArg");
        kotlin.jvm.internal.l.f(urlArg, "urlArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        if (getPigeonRegistrar().getIgnoreCallsToDart()) {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("ignore-calls-error", "Calls to Dart are being ignored.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        } else if (getPigeonRegistrar().getInstanceManager().containsInstance(pigeon_instanceArg)) {
            new BasicMessageChannel(getPigeonRegistrar().getBinaryMessenger(), "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onLoadResource", getPigeonRegistrar().getCodec()).send(G4.l.f(pigeon_instanceArg, viewArg, urlArg), new v(callback, 11));
        } else {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("missing-instance-error", "Callback to `WebViewClient.onLoadResource` failed because native instance was not in the instance manager.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        }
    }

    public final void onPageCommitVisible(WebViewClient pigeon_instanceArg, WebView viewArg, String urlArg, R4.l callback) {
        kotlin.jvm.internal.l.f(pigeon_instanceArg, "pigeon_instanceArg");
        kotlin.jvm.internal.l.f(viewArg, "viewArg");
        kotlin.jvm.internal.l.f(urlArg, "urlArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        if (getPigeonRegistrar().getIgnoreCallsToDart()) {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("ignore-calls-error", "Calls to Dart are being ignored.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        } else if (getPigeonRegistrar().getInstanceManager().containsInstance(pigeon_instanceArg)) {
            new BasicMessageChannel(getPigeonRegistrar().getBinaryMessenger(), "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageCommitVisible", getPigeonRegistrar().getCodec()).send(G4.l.f(pigeon_instanceArg, viewArg, urlArg), new v(callback, 15));
        } else {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("missing-instance-error", "Callback to `WebViewClient.onPageCommitVisible` failed because native instance was not in the instance manager.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        }
    }

    public final void onPageFinished(WebViewClient pigeon_instanceArg, WebView webViewArg, String urlArg, R4.l callback) {
        kotlin.jvm.internal.l.f(pigeon_instanceArg, "pigeon_instanceArg");
        kotlin.jvm.internal.l.f(webViewArg, "webViewArg");
        kotlin.jvm.internal.l.f(urlArg, "urlArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        if (getPigeonRegistrar().getIgnoreCallsToDart()) {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("ignore-calls-error", "Calls to Dart are being ignored.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        } else if (getPigeonRegistrar().getInstanceManager().containsInstance(pigeon_instanceArg)) {
            new BasicMessageChannel(getPigeonRegistrar().getBinaryMessenger(), "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageFinished", getPigeonRegistrar().getCodec()).send(G4.l.f(pigeon_instanceArg, webViewArg, urlArg), new v(callback, 17));
        } else {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("missing-instance-error", "Callback to `WebViewClient.onPageFinished` failed because native instance was not in the instance manager.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        }
    }

    public final void onPageStarted(WebViewClient pigeon_instanceArg, WebView webViewArg, String urlArg, R4.l callback) {
        kotlin.jvm.internal.l.f(pigeon_instanceArg, "pigeon_instanceArg");
        kotlin.jvm.internal.l.f(webViewArg, "webViewArg");
        kotlin.jvm.internal.l.f(urlArg, "urlArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        if (getPigeonRegistrar().getIgnoreCallsToDart()) {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("ignore-calls-error", "Calls to Dart are being ignored.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        } else if (getPigeonRegistrar().getInstanceManager().containsInstance(pigeon_instanceArg)) {
            new BasicMessageChannel(getPigeonRegistrar().getBinaryMessenger(), "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageStarted", getPigeonRegistrar().getCodec()).send(G4.l.f(pigeon_instanceArg, webViewArg, urlArg), new v(callback, 13));
        } else {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("missing-instance-error", "Callback to `WebViewClient.onPageStarted` failed because native instance was not in the instance manager.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        }
    }

    public final void onReceivedClientCertRequest(WebViewClient pigeon_instanceArg, WebView viewArg, ClientCertRequest requestArg, R4.l callback) {
        kotlin.jvm.internal.l.f(pigeon_instanceArg, "pigeon_instanceArg");
        kotlin.jvm.internal.l.f(viewArg, "viewArg");
        kotlin.jvm.internal.l.f(requestArg, "requestArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        if (getPigeonRegistrar().getIgnoreCallsToDart()) {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("ignore-calls-error", "Calls to Dart are being ignored.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        } else if (getPigeonRegistrar().getInstanceManager().containsInstance(pigeon_instanceArg)) {
            new BasicMessageChannel(getPigeonRegistrar().getBinaryMessenger(), "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedClientCertRequest", getPigeonRegistrar().getCodec()).send(G4.l.f(pigeon_instanceArg, viewArg, requestArg), new v(callback, 14));
        } else {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("missing-instance-error", "Callback to `WebViewClient.onReceivedClientCertRequest` failed because native instance was not in the instance manager.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        }
    }

    public final void onReceivedHttpAuthRequest(WebViewClient pigeon_instanceArg, WebView webViewArg, HttpAuthHandler handlerArg, String hostArg, String realmArg, R4.l callback) {
        kotlin.jvm.internal.l.f(pigeon_instanceArg, "pigeon_instanceArg");
        kotlin.jvm.internal.l.f(webViewArg, "webViewArg");
        kotlin.jvm.internal.l.f(handlerArg, "handlerArg");
        kotlin.jvm.internal.l.f(hostArg, "hostArg");
        kotlin.jvm.internal.l.f(realmArg, "realmArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        if (getPigeonRegistrar().getIgnoreCallsToDart()) {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("ignore-calls-error", "Calls to Dart are being ignored.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        } else if (getPigeonRegistrar().getInstanceManager().containsInstance(pigeon_instanceArg)) {
            new BasicMessageChannel(getPigeonRegistrar().getBinaryMessenger(), "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpAuthRequest", getPigeonRegistrar().getCodec()).send(G4.l.f(pigeon_instanceArg, webViewArg, handlerArg, hostArg, realmArg), new v(callback, 18));
        } else {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("missing-instance-error", "Callback to `WebViewClient.onReceivedHttpAuthRequest` failed because native instance was not in the instance manager.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        }
    }

    public final void onReceivedHttpError(WebViewClient pigeon_instanceArg, WebView webViewArg, WebResourceRequest requestArg, WebResourceResponse responseArg, R4.l callback) {
        kotlin.jvm.internal.l.f(pigeon_instanceArg, "pigeon_instanceArg");
        kotlin.jvm.internal.l.f(webViewArg, "webViewArg");
        kotlin.jvm.internal.l.f(requestArg, "requestArg");
        kotlin.jvm.internal.l.f(responseArg, "responseArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        if (getPigeonRegistrar().getIgnoreCallsToDart()) {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("ignore-calls-error", "Calls to Dart are being ignored.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        } else if (getPigeonRegistrar().getInstanceManager().containsInstance(pigeon_instanceArg)) {
            new BasicMessageChannel(getPigeonRegistrar().getBinaryMessenger(), "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpError", getPigeonRegistrar().getCodec()).send(G4.l.f(pigeon_instanceArg, webViewArg, requestArg, responseArg), new v(callback, 10));
        } else {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("missing-instance-error", "Callback to `WebViewClient.onReceivedHttpError` failed because native instance was not in the instance manager.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        }
    }

    public final void onReceivedLoginRequest(WebViewClient pigeon_instanceArg, WebView viewArg, String realmArg, String str, String argsArg, R4.l callback) {
        kotlin.jvm.internal.l.f(pigeon_instanceArg, "pigeon_instanceArg");
        kotlin.jvm.internal.l.f(viewArg, "viewArg");
        kotlin.jvm.internal.l.f(realmArg, "realmArg");
        kotlin.jvm.internal.l.f(argsArg, "argsArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        if (getPigeonRegistrar().getIgnoreCallsToDart()) {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("ignore-calls-error", "Calls to Dart are being ignored.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        } else if (getPigeonRegistrar().getInstanceManager().containsInstance(pigeon_instanceArg)) {
            new BasicMessageChannel(getPigeonRegistrar().getBinaryMessenger(), "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedLoginRequest", getPigeonRegistrar().getCodec()).send(G4.l.f(pigeon_instanceArg, viewArg, realmArg, str, argsArg), new v(callback, 12));
        } else {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("missing-instance-error", "Callback to `WebViewClient.onReceivedLoginRequest` failed because native instance was not in the instance manager.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        }
    }

    public final void onReceivedRequestError(WebViewClient pigeon_instanceArg, WebView webViewArg, WebResourceRequest requestArg, WebResourceError errorArg, R4.l callback) {
        kotlin.jvm.internal.l.f(pigeon_instanceArg, "pigeon_instanceArg");
        kotlin.jvm.internal.l.f(webViewArg, "webViewArg");
        kotlin.jvm.internal.l.f(requestArg, "requestArg");
        kotlin.jvm.internal.l.f(errorArg, "errorArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        if (getPigeonRegistrar().getIgnoreCallsToDart()) {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("ignore-calls-error", "Calls to Dart are being ignored.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        } else if (getPigeonRegistrar().getInstanceManager().containsInstance(pigeon_instanceArg)) {
            new BasicMessageChannel(getPigeonRegistrar().getBinaryMessenger(), "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedRequestError", getPigeonRegistrar().getCodec()).send(G4.l.f(pigeon_instanceArg, webViewArg, requestArg, errorArg), new v(callback, 16));
        } else {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("missing-instance-error", "Callback to `WebViewClient.onReceivedRequestError` failed because native instance was not in the instance manager.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        }
    }

    public final void onReceivedRequestErrorCompat(WebViewClient pigeon_instanceArg, WebView webViewArg, WebResourceRequest requestArg, AbstractC1441a errorArg, R4.l lVar) {
        kotlin.jvm.internal.l.f(pigeon_instanceArg, "pigeon_instanceArg");
        kotlin.jvm.internal.l.f(webViewArg, "webViewArg");
        kotlin.jvm.internal.l.f(requestArg, "requestArg");
        kotlin.jvm.internal.l.f(errorArg, "errorArg");
        throw null;
    }

    public final void onReceivedSslError(WebViewClient pigeon_instanceArg, WebView viewArg, SslErrorHandler handlerArg, SslError errorArg, R4.l callback) {
        kotlin.jvm.internal.l.f(pigeon_instanceArg, "pigeon_instanceArg");
        kotlin.jvm.internal.l.f(viewArg, "viewArg");
        kotlin.jvm.internal.l.f(handlerArg, "handlerArg");
        kotlin.jvm.internal.l.f(errorArg, "errorArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        if (getPigeonRegistrar().getIgnoreCallsToDart()) {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("ignore-calls-error", "Calls to Dart are being ignored.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        } else if (getPigeonRegistrar().getInstanceManager().containsInstance(pigeon_instanceArg)) {
            new BasicMessageChannel(getPigeonRegistrar().getBinaryMessenger(), "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedSslError", getPigeonRegistrar().getCodec()).send(G4.l.f(pigeon_instanceArg, viewArg, handlerArg, errorArg), new v(callback, 21));
        } else {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("missing-instance-error", "Callback to `WebViewClient.onReceivedSslError` failed because native instance was not in the instance manager.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        }
    }

    public final void onScaleChanged(WebViewClient pigeon_instanceArg, WebView viewArg, double d4, double d6, R4.l callback) {
        kotlin.jvm.internal.l.f(pigeon_instanceArg, "pigeon_instanceArg");
        kotlin.jvm.internal.l.f(viewArg, "viewArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        if (getPigeonRegistrar().getIgnoreCallsToDart()) {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("ignore-calls-error", "Calls to Dart are being ignored.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        } else if (getPigeonRegistrar().getInstanceManager().containsInstance(pigeon_instanceArg)) {
            new BasicMessageChannel(getPigeonRegistrar().getBinaryMessenger(), "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onScaleChanged", getPigeonRegistrar().getCodec()).send(G4.l.f(pigeon_instanceArg, viewArg, Double.valueOf(d4), Double.valueOf(d6)), new v(callback, 22));
        } else {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("missing-instance-error", "Callback to `WebViewClient.onScaleChanged` failed because native instance was not in the instance manager.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        }
    }

    public abstract WebViewClient pigeon_defaultConstructor();

    public final void pigeon_newInstance(WebViewClient pigeon_instanceArg, R4.l callback) {
        kotlin.jvm.internal.l.f(pigeon_instanceArg, "pigeon_instanceArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        if (getPigeonRegistrar().getIgnoreCallsToDart()) {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("ignore-calls-error", "Calls to Dart are being ignored.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        } else if (getPigeonRegistrar().getInstanceManager().containsInstance(pigeon_instanceArg)) {
            android.support.v4.media.session.a.r(F4.p.f1660a, callback);
        } else {
            new BasicMessageChannel(getPigeonRegistrar().getBinaryMessenger(), "dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_newInstance", getPigeonRegistrar().getCodec()).send(G4.l.e(Long.valueOf(getPigeonRegistrar().getInstanceManager().addHostCreatedInstance(pigeon_instanceArg))), new v(callback, 20));
        }
    }

    public final void requestLoading(WebViewClient pigeon_instanceArg, WebView webViewArg, WebResourceRequest requestArg, R4.l callback) {
        kotlin.jvm.internal.l.f(pigeon_instanceArg, "pigeon_instanceArg");
        kotlin.jvm.internal.l.f(webViewArg, "webViewArg");
        kotlin.jvm.internal.l.f(requestArg, "requestArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        if (getPigeonRegistrar().getIgnoreCallsToDart()) {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("ignore-calls-error", "Calls to Dart are being ignored.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        } else if (getPigeonRegistrar().getInstanceManager().containsInstance(pigeon_instanceArg)) {
            new BasicMessageChannel(getPigeonRegistrar().getBinaryMessenger(), "dev.flutter.pigeon.webview_flutter_android.WebViewClient.requestLoading", getPigeonRegistrar().getCodec()).send(G4.l.f(pigeon_instanceArg, webViewArg, requestArg), new v(callback, 8));
        } else {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("missing-instance-error", "Callback to `WebViewClient.requestLoading` failed because native instance was not in the instance manager.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        }
    }

    public abstract void setSynchronousReturnValueForShouldOverrideUrlLoading(WebViewClient webViewClient, boolean z2);

    public final void urlLoading(WebViewClient pigeon_instanceArg, WebView webViewArg, String urlArg, R4.l callback) {
        kotlin.jvm.internal.l.f(pigeon_instanceArg, "pigeon_instanceArg");
        kotlin.jvm.internal.l.f(webViewArg, "webViewArg");
        kotlin.jvm.internal.l.f(urlArg, "urlArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        if (getPigeonRegistrar().getIgnoreCallsToDart()) {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("ignore-calls-error", "Calls to Dart are being ignored.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        } else if (getPigeonRegistrar().getInstanceManager().containsInstance(pigeon_instanceArg)) {
            new BasicMessageChannel(getPigeonRegistrar().getBinaryMessenger(), "dev.flutter.pigeon.webview_flutter_android.WebViewClient.urlLoading", getPigeonRegistrar().getCodec()).send(G4.l.f(pigeon_instanceArg, webViewArg, urlArg), new v(callback, 23));
        } else {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("missing-instance-error", "Callback to `WebViewClient.urlLoading` failed because native instance was not in the instance manager.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        }
    }
}
