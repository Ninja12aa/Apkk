package io.flutter.plugins.googlemaps;

import X2.AbstractC0317s;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import java.util.List;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public interface MapsPlatformViewApi {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final F4.d codec$delegate = AbstractC0317s.b(new f(4));

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MessagesPigeonCodec codec_delegate$lambda$0() {
            return new MessagesPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, MapsPlatformViewApi mapsPlatformViewApi, String str, int i5, Object obj) {
            if ((i5 & 4) != 0) {
                str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            }
            companion.setUp(binaryMessenger, mapsPlatformViewApi, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$2$lambda$1(MapsPlatformViewApi mapsPlatformViewApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            try {
                mapsPlatformViewApi.createView((PlatformMapViewCreationParams) ((List) obj).get(0));
                wrapError = G4.l.e(null);
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec$delegate.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, MapsPlatformViewApi mapsPlatformViewApi) {
            kotlin.jvm.internal.l.f(binaryMessenger, "binaryMessenger");
            setUp$default(this, binaryMessenger, mapsPlatformViewApi, null, 4, null);
        }

        public final void setUp(BinaryMessenger binaryMessenger, MapsPlatformViewApi mapsPlatformViewApi, String messageChannelSuffix) {
            kotlin.jvm.internal.l.f(binaryMessenger, "binaryMessenger");
            kotlin.jvm.internal.l.f(messageChannelSuffix, "messageChannelSuffix");
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsPlatformViewApi.createView", messageChannelSuffix.length() > 0 ? ".".concat(messageChannelSuffix) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING), getCodec());
            if (mapsPlatformViewApi != null) {
                basicMessageChannel.setMessageHandler(new c(mapsPlatformViewApi));
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
        }
    }

    void createView(PlatformMapViewCreationParams platformMapViewCreationParams);
}
