package io.flutter.plugins.googlemaps;

import F4.p;
import X2.AbstractC0317s;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugins.googlemaps.MapsInitializerApi;
import java.util.List;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public interface MapsInitializerApi {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final F4.d codec$delegate = AbstractC0317s.b(new f(2));

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MessagesPigeonCodec codec_delegate$lambda$0() {
            return new MessagesPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, MapsInitializerApi mapsInitializerApi, String str, int i5, Object obj) {
            if ((i5 & 4) != 0) {
                str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            }
            companion.setUp(binaryMessenger, mapsInitializerApi, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$3$lambda$2(MapsInitializerApi mapsInitializerApi, Object obj, BasicMessageChannel.Reply reply) {
            kotlin.jvm.internal.l.f(reply, "reply");
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            mapsInitializerApi.initializeWithPreferredRenderer((PlatformRendererType) ((List) obj).get(0), new d(reply, 2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p setUp$lambda$3$lambda$2$lambda$1(BasicMessageChannel.Reply reply, F4.j jVar) {
            Throwable a3 = F4.j.a(jVar.f1649S);
            if (a3 != null) {
                reply.reply(MessagesPigeonUtils.INSTANCE.wrapError(a3));
            } else {
                Object obj = jVar.f1649S;
                if (obj instanceof F4.i) {
                    obj = null;
                }
                reply.reply(MessagesPigeonUtils.INSTANCE.wrapResult((PlatformRendererType) obj));
            }
            return p.f1660a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$5$lambda$4(MapsInitializerApi mapsInitializerApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            try {
                mapsInitializerApi.warmup();
                wrapError = G4.l.e(null);
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec$delegate.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, MapsInitializerApi mapsInitializerApi) {
            kotlin.jvm.internal.l.f(binaryMessenger, "binaryMessenger");
            setUp$default(this, binaryMessenger, mapsInitializerApi, null, 4, null);
        }

        public final void setUp(BinaryMessenger binaryMessenger, final MapsInitializerApi mapsInitializerApi, String messageChannelSuffix) {
            kotlin.jvm.internal.l.f(binaryMessenger, "binaryMessenger");
            kotlin.jvm.internal.l.f(messageChannelSuffix, "messageChannelSuffix");
            String concat = messageChannelSuffix.length() > 0 ? ".".concat(messageChannelSuffix) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsInitializerApi.initializeWithPreferredRenderer", concat), getCodec());
            if (mapsInitializerApi != null) {
                final int i5 = 0;
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.h
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i5) {
                            case 0:
                                MapsInitializerApi.Companion.setUp$lambda$3$lambda$2(mapsInitializerApi, obj, reply);
                                break;
                            default:
                                MapsInitializerApi.Companion.setUp$lambda$5$lambda$4(mapsInitializerApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsInitializerApi.warmup", concat), getCodec());
            if (mapsInitializerApi == null) {
                basicMessageChannel2.setMessageHandler(null);
            } else {
                final int i6 = 1;
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.h
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i6) {
                            case 0:
                                MapsInitializerApi.Companion.setUp$lambda$3$lambda$2(mapsInitializerApi, obj, reply);
                                break;
                            default:
                                MapsInitializerApi.Companion.setUp$lambda$5$lambda$4(mapsInitializerApi, obj, reply);
                                break;
                        }
                    }
                });
            }
        }
    }

    void initializeWithPreferredRenderer(PlatformRendererType platformRendererType, R4.l lVar);

    void warmup();
}
