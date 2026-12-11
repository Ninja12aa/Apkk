package io.flutter.plugins.webviewflutter;

import X2.AbstractC0323t;
import android.webkit.SslErrorHandler;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugins.webviewflutter.PigeonApiSslErrorHandler;
import java.util.List;

/* loaded from: classes.dex */
public abstract class PigeonApiSslErrorHandler {
    public static final Companion Companion = new Companion(null);
    private final AndroidWebkitLibraryPigeonProxyApiRegistrar pigeonRegistrar;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$1$lambda$0(PigeonApiSslErrorHandler pigeonApiSslErrorHandler, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type android.webkit.SslErrorHandler");
            try {
                pigeonApiSslErrorHandler.cancel((SslErrorHandler) obj2);
                wrapError = G4.l.e(null);
            } catch (Throwable th) {
                wrapError = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$3$lambda$2(PigeonApiSslErrorHandler pigeonApiSslErrorHandler, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type android.webkit.SslErrorHandler");
            try {
                pigeonApiSslErrorHandler.proceed((SslErrorHandler) obj2);
                wrapError = G4.l.e(null);
            } catch (Throwable th) {
                wrapError = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        public final void setUpMessageHandlers(BinaryMessenger binaryMessenger, final PigeonApiSslErrorHandler pigeonApiSslErrorHandler) {
            MessageCodec<Object> androidWebkitLibraryPigeonCodec;
            AndroidWebkitLibraryPigeonProxyApiRegistrar pigeonRegistrar;
            kotlin.jvm.internal.l.f(binaryMessenger, "binaryMessenger");
            if (pigeonApiSslErrorHandler == null || (pigeonRegistrar = pigeonApiSslErrorHandler.getPigeonRegistrar()) == null || (androidWebkitLibraryPigeonCodec = pigeonRegistrar.getCodec()) == null) {
                androidWebkitLibraryPigeonCodec = new AndroidWebkitLibraryPigeonCodec();
            }
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.cancel", androidWebkitLibraryPigeonCodec);
            if (pigeonApiSslErrorHandler != null) {
                final int i5 = 0;
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.webviewflutter.t
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i5) {
                            case 0:
                                PigeonApiSslErrorHandler.Companion.setUpMessageHandlers$lambda$1$lambda$0(pigeonApiSslErrorHandler, obj, reply);
                                break;
                            default:
                                PigeonApiSslErrorHandler.Companion.setUpMessageHandlers$lambda$3$lambda$2(pigeonApiSslErrorHandler, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.proceed", androidWebkitLibraryPigeonCodec);
            if (pigeonApiSslErrorHandler == null) {
                basicMessageChannel2.setMessageHandler(null);
            } else {
                final int i6 = 1;
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.webviewflutter.t
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i6) {
                            case 0:
                                PigeonApiSslErrorHandler.Companion.setUpMessageHandlers$lambda$1$lambda$0(pigeonApiSslErrorHandler, obj, reply);
                                break;
                            default:
                                PigeonApiSslErrorHandler.Companion.setUpMessageHandlers$lambda$3$lambda$2(pigeonApiSslErrorHandler, obj, reply);
                                break;
                        }
                    }
                });
            }
        }

        private Companion() {
        }
    }

    public PigeonApiSslErrorHandler(AndroidWebkitLibraryPigeonProxyApiRegistrar pigeonRegistrar) {
        kotlin.jvm.internal.l.f(pigeonRegistrar, "pigeonRegistrar");
        this.pigeonRegistrar = pigeonRegistrar;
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

    public abstract void cancel(SslErrorHandler sslErrorHandler);

    public AndroidWebkitLibraryPigeonProxyApiRegistrar getPigeonRegistrar() {
        return this.pigeonRegistrar;
    }

    public final void pigeon_newInstance(SslErrorHandler pigeon_instanceArg, R4.l callback) {
        kotlin.jvm.internal.l.f(pigeon_instanceArg, "pigeon_instanceArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        if (getPigeonRegistrar().getIgnoreCallsToDart()) {
            android.support.v4.media.session.a.q(android.support.v4.media.session.a.g("ignore-calls-error", "Calls to Dart are being ignored.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), callback);
        } else if (getPigeonRegistrar().getInstanceManager().containsInstance(pigeon_instanceArg)) {
            android.support.v4.media.session.a.r(F4.p.f1660a, callback);
        } else {
            new BasicMessageChannel(getPigeonRegistrar().getBinaryMessenger(), "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.pigeon_newInstance", getPigeonRegistrar().getCodec()).send(G4.l.e(Long.valueOf(getPigeonRegistrar().getInstanceManager().addHostCreatedInstance(pigeon_instanceArg))), new C1455b(callback, 18));
        }
    }

    public abstract void proceed(SslErrorHandler sslErrorHandler);
}
