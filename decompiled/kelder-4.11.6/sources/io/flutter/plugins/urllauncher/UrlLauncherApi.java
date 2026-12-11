package io.flutter.plugins.urllauncher;

import F4.d;
import X2.AbstractC0317s;
import com.google.firebase.crashlytics.internal.concurrency.b;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.l;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public interface UrlLauncherApi {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final d codec$delegate = AbstractC0317s.b(new b(9));

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MessagesPigeonCodec codec_delegate$lambda$0() {
            return new MessagesPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, UrlLauncherApi urlLauncherApi, String str, int i5, Object obj) {
            if ((i5 & 4) != 0) {
                str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            }
            companion.setUp(binaryMessenger, urlLauncherApi, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$10$lambda$9(UrlLauncherApi urlLauncherApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            l.f(reply, "reply");
            try {
                urlLauncherApi.closeWebView();
                wrapError = G4.l.e(null);
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$2$lambda$1(UrlLauncherApi urlLauncherApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            l.f(reply, "reply");
            l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            l.d(obj2, "null cannot be cast to non-null type kotlin.String");
            try {
                wrapError = G4.l.e(Boolean.valueOf(urlLauncherApi.canLaunchUrl((String) obj2)));
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$4$lambda$3(UrlLauncherApi urlLauncherApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            l.f(reply, "reply");
            l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            l.d(obj2, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj2;
            Object obj3 = list.get(1);
            l.d(obj3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
            Map<String, String> map = (Map) obj3;
            Object obj4 = list.get(2);
            l.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
            try {
                wrapError = G4.l.e(Boolean.valueOf(urlLauncherApi.launchUrl(str, map, ((Boolean) obj4).booleanValue())));
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$6$lambda$5(UrlLauncherApi urlLauncherApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            l.f(reply, "reply");
            l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            l.d(obj2, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj2;
            Object obj3 = list.get(1);
            l.d(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue = ((Boolean) obj3).booleanValue();
            Object obj4 = list.get(2);
            l.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.urllauncher.WebViewOptions");
            WebViewOptions webViewOptions = (WebViewOptions) obj4;
            Object obj5 = list.get(3);
            l.d(obj5, "null cannot be cast to non-null type io.flutter.plugins.urllauncher.BrowserOptions");
            try {
                wrapError = G4.l.e(Boolean.valueOf(urlLauncherApi.openUrlInApp(str, booleanValue, webViewOptions, (BrowserOptions) obj5)));
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$8$lambda$7(UrlLauncherApi urlLauncherApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            l.f(reply, "reply");
            try {
                wrapError = G4.l.e(Boolean.valueOf(urlLauncherApi.supportsCustomTabs()));
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec$delegate.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, UrlLauncherApi urlLauncherApi) {
            l.f(binaryMessenger, "binaryMessenger");
            setUp$default(this, binaryMessenger, urlLauncherApi, null, 4, null);
        }

        public final void setUp(BinaryMessenger binaryMessenger, UrlLauncherApi urlLauncherApi, String messageChannelSuffix) {
            l.f(binaryMessenger, "binaryMessenger");
            l.f(messageChannelSuffix, "messageChannelSuffix");
            String concat = messageChannelSuffix.length() > 0 ? ".".concat(messageChannelSuffix) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.canLaunchUrl", concat), getCodec());
            if (urlLauncherApi != null) {
                basicMessageChannel.setMessageHandler(new a(0, urlLauncherApi));
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.launchUrl", concat), getCodec());
            if (urlLauncherApi != null) {
                basicMessageChannel2.setMessageHandler(new a(1, urlLauncherApi));
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.openUrlInApp", concat), getCodec());
            if (urlLauncherApi != null) {
                basicMessageChannel3.setMessageHandler(new a(2, urlLauncherApi));
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.supportsCustomTabs", concat), getCodec());
            if (urlLauncherApi != null) {
                basicMessageChannel4.setMessageHandler(new a(3, urlLauncherApi));
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.closeWebView", concat), getCodec());
            if (urlLauncherApi != null) {
                basicMessageChannel5.setMessageHandler(new a(4, urlLauncherApi));
            } else {
                basicMessageChannel5.setMessageHandler(null);
            }
        }
    }

    boolean canLaunchUrl(String str);

    void closeWebView();

    boolean launchUrl(String str, Map<String, String> map, boolean z2);

    boolean openUrlInApp(String str, boolean z2, WebViewOptions webViewOptions, BrowserOptions browserOptions);

    boolean supportsCustomTabs();
}
