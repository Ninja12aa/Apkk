package io.flutter.plugins.googlemaps;

import X2.AbstractC0317s;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugins.googlemaps.MapsInspectorApi;
import java.util.List;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public interface MapsInspectorApi {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final F4.d codec$delegate = AbstractC0317s.b(new f(3));

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MessagesPigeonCodec codec_delegate$lambda$0() {
            return new MessagesPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, MapsInspectorApi mapsInspectorApi, String str, int i5, Object obj) {
            if ((i5 & 4) != 0) {
                str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            }
            companion.setUp(binaryMessenger, mapsInspectorApi, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$10$lambda$9(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            try {
                wrapError = G4.l.e(Boolean.valueOf(mapsInspectorApi.areTiltGesturesEnabled()));
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$12$lambda$11(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            try {
                wrapError = G4.l.e(Boolean.valueOf(mapsInspectorApi.areZoomGesturesEnabled()));
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$14$lambda$13(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            try {
                wrapError = G4.l.e(Boolean.valueOf(mapsInspectorApi.isCompassEnabled()));
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$16$lambda$15(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            try {
                wrapError = G4.l.e(mapsInspectorApi.isLiteModeEnabled());
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$18$lambda$17(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            try {
                wrapError = G4.l.e(Boolean.valueOf(mapsInspectorApi.isMapToolbarEnabled()));
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$2$lambda$1(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            try {
                wrapError = G4.l.e(Boolean.valueOf(mapsInspectorApi.areBuildingsEnabled()));
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$20$lambda$19(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            try {
                wrapError = G4.l.e(Boolean.valueOf(mapsInspectorApi.isMyLocationButtonEnabled()));
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$22$lambda$21(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            try {
                wrapError = G4.l.e(Boolean.valueOf(mapsInspectorApi.isTrafficEnabled()));
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$24$lambda$23(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
            try {
                wrapError = G4.l.e(mapsInspectorApi.getTileOverlayInfo((String) obj2));
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$26$lambda$25(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
            try {
                wrapError = G4.l.e(mapsInspectorApi.getGroundOverlayInfo((String) obj2));
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$28$lambda$27(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            try {
                wrapError = G4.l.e(mapsInspectorApi.getZoomRange());
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$30$lambda$29(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
            try {
                wrapError = G4.l.e(mapsInspectorApi.getClusters((String) obj2));
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$32$lambda$31(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            try {
                wrapError = G4.l.e(mapsInspectorApi.getCameraPosition());
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$4$lambda$3(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            try {
                wrapError = G4.l.e(Boolean.valueOf(mapsInspectorApi.areRotateGesturesEnabled()));
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$6$lambda$5(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            try {
                wrapError = G4.l.e(Boolean.valueOf(mapsInspectorApi.areZoomControlsEnabled()));
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$8$lambda$7(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            try {
                wrapError = G4.l.e(Boolean.valueOf(mapsInspectorApi.areScrollGesturesEnabled()));
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec$delegate.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, MapsInspectorApi mapsInspectorApi) {
            kotlin.jvm.internal.l.f(binaryMessenger, "binaryMessenger");
            setUp$default(this, binaryMessenger, mapsInspectorApi, null, 4, null);
        }

        public final void setUp(BinaryMessenger binaryMessenger, final MapsInspectorApi mapsInspectorApi, String messageChannelSuffix) {
            kotlin.jvm.internal.l.f(binaryMessenger, "binaryMessenger");
            kotlin.jvm.internal.l.f(messageChannelSuffix, "messageChannelSuffix");
            String concat = messageChannelSuffix.length() > 0 ? ".".concat(messageChannelSuffix) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areBuildingsEnabled", concat), getCodec());
            if (mapsInspectorApi != null) {
                final int i5 = 0;
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.i
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i5) {
                            case 0:
                                MapsInspectorApi.Companion.setUp$lambda$2$lambda$1(mapsInspectorApi, obj, reply);
                                break;
                            case 1:
                                MapsInspectorApi.Companion.setUp$lambda$10$lambda$9(mapsInspectorApi, obj, reply);
                                break;
                            case 2:
                                MapsInspectorApi.Companion.setUp$lambda$12$lambda$11(mapsInspectorApi, obj, reply);
                                break;
                            case 3:
                                MapsInspectorApi.Companion.setUp$lambda$14$lambda$13(mapsInspectorApi, obj, reply);
                                break;
                            case 4:
                                MapsInspectorApi.Companion.setUp$lambda$16$lambda$15(mapsInspectorApi, obj, reply);
                                break;
                            case 5:
                                MapsInspectorApi.Companion.setUp$lambda$18$lambda$17(mapsInspectorApi, obj, reply);
                                break;
                            case 6:
                                MapsInspectorApi.Companion.setUp$lambda$20$lambda$19(mapsInspectorApi, obj, reply);
                                break;
                            case 7:
                                MapsInspectorApi.Companion.setUp$lambda$22$lambda$21(mapsInspectorApi, obj, reply);
                                break;
                            case 8:
                                MapsInspectorApi.Companion.setUp$lambda$24$lambda$23(mapsInspectorApi, obj, reply);
                                break;
                            case 9:
                                MapsInspectorApi.Companion.setUp$lambda$26$lambda$25(mapsInspectorApi, obj, reply);
                                break;
                            case 10:
                                MapsInspectorApi.Companion.setUp$lambda$28$lambda$27(mapsInspectorApi, obj, reply);
                                break;
                            case 11:
                                MapsInspectorApi.Companion.setUp$lambda$30$lambda$29(mapsInspectorApi, obj, reply);
                                break;
                            case 12:
                                MapsInspectorApi.Companion.setUp$lambda$32$lambda$31(mapsInspectorApi, obj, reply);
                                break;
                            case 13:
                                MapsInspectorApi.Companion.setUp$lambda$4$lambda$3(mapsInspectorApi, obj, reply);
                                break;
                            case 14:
                                MapsInspectorApi.Companion.setUp$lambda$6$lambda$5(mapsInspectorApi, obj, reply);
                                break;
                            default:
                                MapsInspectorApi.Companion.setUp$lambda$8$lambda$7(mapsInspectorApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areRotateGesturesEnabled", concat), getCodec());
            if (mapsInspectorApi != null) {
                final int i6 = 13;
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.i
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i6) {
                            case 0:
                                MapsInspectorApi.Companion.setUp$lambda$2$lambda$1(mapsInspectorApi, obj, reply);
                                break;
                            case 1:
                                MapsInspectorApi.Companion.setUp$lambda$10$lambda$9(mapsInspectorApi, obj, reply);
                                break;
                            case 2:
                                MapsInspectorApi.Companion.setUp$lambda$12$lambda$11(mapsInspectorApi, obj, reply);
                                break;
                            case 3:
                                MapsInspectorApi.Companion.setUp$lambda$14$lambda$13(mapsInspectorApi, obj, reply);
                                break;
                            case 4:
                                MapsInspectorApi.Companion.setUp$lambda$16$lambda$15(mapsInspectorApi, obj, reply);
                                break;
                            case 5:
                                MapsInspectorApi.Companion.setUp$lambda$18$lambda$17(mapsInspectorApi, obj, reply);
                                break;
                            case 6:
                                MapsInspectorApi.Companion.setUp$lambda$20$lambda$19(mapsInspectorApi, obj, reply);
                                break;
                            case 7:
                                MapsInspectorApi.Companion.setUp$lambda$22$lambda$21(mapsInspectorApi, obj, reply);
                                break;
                            case 8:
                                MapsInspectorApi.Companion.setUp$lambda$24$lambda$23(mapsInspectorApi, obj, reply);
                                break;
                            case 9:
                                MapsInspectorApi.Companion.setUp$lambda$26$lambda$25(mapsInspectorApi, obj, reply);
                                break;
                            case 10:
                                MapsInspectorApi.Companion.setUp$lambda$28$lambda$27(mapsInspectorApi, obj, reply);
                                break;
                            case 11:
                                MapsInspectorApi.Companion.setUp$lambda$30$lambda$29(mapsInspectorApi, obj, reply);
                                break;
                            case 12:
                                MapsInspectorApi.Companion.setUp$lambda$32$lambda$31(mapsInspectorApi, obj, reply);
                                break;
                            case 13:
                                MapsInspectorApi.Companion.setUp$lambda$4$lambda$3(mapsInspectorApi, obj, reply);
                                break;
                            case 14:
                                MapsInspectorApi.Companion.setUp$lambda$6$lambda$5(mapsInspectorApi, obj, reply);
                                break;
                            default:
                                MapsInspectorApi.Companion.setUp$lambda$8$lambda$7(mapsInspectorApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areZoomControlsEnabled", concat), getCodec());
            if (mapsInspectorApi != null) {
                final int i7 = 14;
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.i
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i7) {
                            case 0:
                                MapsInspectorApi.Companion.setUp$lambda$2$lambda$1(mapsInspectorApi, obj, reply);
                                break;
                            case 1:
                                MapsInspectorApi.Companion.setUp$lambda$10$lambda$9(mapsInspectorApi, obj, reply);
                                break;
                            case 2:
                                MapsInspectorApi.Companion.setUp$lambda$12$lambda$11(mapsInspectorApi, obj, reply);
                                break;
                            case 3:
                                MapsInspectorApi.Companion.setUp$lambda$14$lambda$13(mapsInspectorApi, obj, reply);
                                break;
                            case 4:
                                MapsInspectorApi.Companion.setUp$lambda$16$lambda$15(mapsInspectorApi, obj, reply);
                                break;
                            case 5:
                                MapsInspectorApi.Companion.setUp$lambda$18$lambda$17(mapsInspectorApi, obj, reply);
                                break;
                            case 6:
                                MapsInspectorApi.Companion.setUp$lambda$20$lambda$19(mapsInspectorApi, obj, reply);
                                break;
                            case 7:
                                MapsInspectorApi.Companion.setUp$lambda$22$lambda$21(mapsInspectorApi, obj, reply);
                                break;
                            case 8:
                                MapsInspectorApi.Companion.setUp$lambda$24$lambda$23(mapsInspectorApi, obj, reply);
                                break;
                            case 9:
                                MapsInspectorApi.Companion.setUp$lambda$26$lambda$25(mapsInspectorApi, obj, reply);
                                break;
                            case 10:
                                MapsInspectorApi.Companion.setUp$lambda$28$lambda$27(mapsInspectorApi, obj, reply);
                                break;
                            case 11:
                                MapsInspectorApi.Companion.setUp$lambda$30$lambda$29(mapsInspectorApi, obj, reply);
                                break;
                            case 12:
                                MapsInspectorApi.Companion.setUp$lambda$32$lambda$31(mapsInspectorApi, obj, reply);
                                break;
                            case 13:
                                MapsInspectorApi.Companion.setUp$lambda$4$lambda$3(mapsInspectorApi, obj, reply);
                                break;
                            case 14:
                                MapsInspectorApi.Companion.setUp$lambda$6$lambda$5(mapsInspectorApi, obj, reply);
                                break;
                            default:
                                MapsInspectorApi.Companion.setUp$lambda$8$lambda$7(mapsInspectorApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areScrollGesturesEnabled", concat), getCodec());
            if (mapsInspectorApi != null) {
                final int i8 = 15;
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.i
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i8) {
                            case 0:
                                MapsInspectorApi.Companion.setUp$lambda$2$lambda$1(mapsInspectorApi, obj, reply);
                                break;
                            case 1:
                                MapsInspectorApi.Companion.setUp$lambda$10$lambda$9(mapsInspectorApi, obj, reply);
                                break;
                            case 2:
                                MapsInspectorApi.Companion.setUp$lambda$12$lambda$11(mapsInspectorApi, obj, reply);
                                break;
                            case 3:
                                MapsInspectorApi.Companion.setUp$lambda$14$lambda$13(mapsInspectorApi, obj, reply);
                                break;
                            case 4:
                                MapsInspectorApi.Companion.setUp$lambda$16$lambda$15(mapsInspectorApi, obj, reply);
                                break;
                            case 5:
                                MapsInspectorApi.Companion.setUp$lambda$18$lambda$17(mapsInspectorApi, obj, reply);
                                break;
                            case 6:
                                MapsInspectorApi.Companion.setUp$lambda$20$lambda$19(mapsInspectorApi, obj, reply);
                                break;
                            case 7:
                                MapsInspectorApi.Companion.setUp$lambda$22$lambda$21(mapsInspectorApi, obj, reply);
                                break;
                            case 8:
                                MapsInspectorApi.Companion.setUp$lambda$24$lambda$23(mapsInspectorApi, obj, reply);
                                break;
                            case 9:
                                MapsInspectorApi.Companion.setUp$lambda$26$lambda$25(mapsInspectorApi, obj, reply);
                                break;
                            case 10:
                                MapsInspectorApi.Companion.setUp$lambda$28$lambda$27(mapsInspectorApi, obj, reply);
                                break;
                            case 11:
                                MapsInspectorApi.Companion.setUp$lambda$30$lambda$29(mapsInspectorApi, obj, reply);
                                break;
                            case 12:
                                MapsInspectorApi.Companion.setUp$lambda$32$lambda$31(mapsInspectorApi, obj, reply);
                                break;
                            case 13:
                                MapsInspectorApi.Companion.setUp$lambda$4$lambda$3(mapsInspectorApi, obj, reply);
                                break;
                            case 14:
                                MapsInspectorApi.Companion.setUp$lambda$6$lambda$5(mapsInspectorApi, obj, reply);
                                break;
                            default:
                                MapsInspectorApi.Companion.setUp$lambda$8$lambda$7(mapsInspectorApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areTiltGesturesEnabled", concat), getCodec());
            if (mapsInspectorApi != null) {
                final int i9 = 1;
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.i
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i9) {
                            case 0:
                                MapsInspectorApi.Companion.setUp$lambda$2$lambda$1(mapsInspectorApi, obj, reply);
                                break;
                            case 1:
                                MapsInspectorApi.Companion.setUp$lambda$10$lambda$9(mapsInspectorApi, obj, reply);
                                break;
                            case 2:
                                MapsInspectorApi.Companion.setUp$lambda$12$lambda$11(mapsInspectorApi, obj, reply);
                                break;
                            case 3:
                                MapsInspectorApi.Companion.setUp$lambda$14$lambda$13(mapsInspectorApi, obj, reply);
                                break;
                            case 4:
                                MapsInspectorApi.Companion.setUp$lambda$16$lambda$15(mapsInspectorApi, obj, reply);
                                break;
                            case 5:
                                MapsInspectorApi.Companion.setUp$lambda$18$lambda$17(mapsInspectorApi, obj, reply);
                                break;
                            case 6:
                                MapsInspectorApi.Companion.setUp$lambda$20$lambda$19(mapsInspectorApi, obj, reply);
                                break;
                            case 7:
                                MapsInspectorApi.Companion.setUp$lambda$22$lambda$21(mapsInspectorApi, obj, reply);
                                break;
                            case 8:
                                MapsInspectorApi.Companion.setUp$lambda$24$lambda$23(mapsInspectorApi, obj, reply);
                                break;
                            case 9:
                                MapsInspectorApi.Companion.setUp$lambda$26$lambda$25(mapsInspectorApi, obj, reply);
                                break;
                            case 10:
                                MapsInspectorApi.Companion.setUp$lambda$28$lambda$27(mapsInspectorApi, obj, reply);
                                break;
                            case 11:
                                MapsInspectorApi.Companion.setUp$lambda$30$lambda$29(mapsInspectorApi, obj, reply);
                                break;
                            case 12:
                                MapsInspectorApi.Companion.setUp$lambda$32$lambda$31(mapsInspectorApi, obj, reply);
                                break;
                            case 13:
                                MapsInspectorApi.Companion.setUp$lambda$4$lambda$3(mapsInspectorApi, obj, reply);
                                break;
                            case 14:
                                MapsInspectorApi.Companion.setUp$lambda$6$lambda$5(mapsInspectorApi, obj, reply);
                                break;
                            default:
                                MapsInspectorApi.Companion.setUp$lambda$8$lambda$7(mapsInspectorApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel5.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areZoomGesturesEnabled", concat), getCodec());
            if (mapsInspectorApi != null) {
                final int i10 = 2;
                basicMessageChannel6.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.i
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i10) {
                            case 0:
                                MapsInspectorApi.Companion.setUp$lambda$2$lambda$1(mapsInspectorApi, obj, reply);
                                break;
                            case 1:
                                MapsInspectorApi.Companion.setUp$lambda$10$lambda$9(mapsInspectorApi, obj, reply);
                                break;
                            case 2:
                                MapsInspectorApi.Companion.setUp$lambda$12$lambda$11(mapsInspectorApi, obj, reply);
                                break;
                            case 3:
                                MapsInspectorApi.Companion.setUp$lambda$14$lambda$13(mapsInspectorApi, obj, reply);
                                break;
                            case 4:
                                MapsInspectorApi.Companion.setUp$lambda$16$lambda$15(mapsInspectorApi, obj, reply);
                                break;
                            case 5:
                                MapsInspectorApi.Companion.setUp$lambda$18$lambda$17(mapsInspectorApi, obj, reply);
                                break;
                            case 6:
                                MapsInspectorApi.Companion.setUp$lambda$20$lambda$19(mapsInspectorApi, obj, reply);
                                break;
                            case 7:
                                MapsInspectorApi.Companion.setUp$lambda$22$lambda$21(mapsInspectorApi, obj, reply);
                                break;
                            case 8:
                                MapsInspectorApi.Companion.setUp$lambda$24$lambda$23(mapsInspectorApi, obj, reply);
                                break;
                            case 9:
                                MapsInspectorApi.Companion.setUp$lambda$26$lambda$25(mapsInspectorApi, obj, reply);
                                break;
                            case 10:
                                MapsInspectorApi.Companion.setUp$lambda$28$lambda$27(mapsInspectorApi, obj, reply);
                                break;
                            case 11:
                                MapsInspectorApi.Companion.setUp$lambda$30$lambda$29(mapsInspectorApi, obj, reply);
                                break;
                            case 12:
                                MapsInspectorApi.Companion.setUp$lambda$32$lambda$31(mapsInspectorApi, obj, reply);
                                break;
                            case 13:
                                MapsInspectorApi.Companion.setUp$lambda$4$lambda$3(mapsInspectorApi, obj, reply);
                                break;
                            case 14:
                                MapsInspectorApi.Companion.setUp$lambda$6$lambda$5(mapsInspectorApi, obj, reply);
                                break;
                            default:
                                MapsInspectorApi.Companion.setUp$lambda$8$lambda$7(mapsInspectorApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel6.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isCompassEnabled", concat), getCodec());
            if (mapsInspectorApi != null) {
                final int i11 = 3;
                basicMessageChannel7.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.i
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i11) {
                            case 0:
                                MapsInspectorApi.Companion.setUp$lambda$2$lambda$1(mapsInspectorApi, obj, reply);
                                break;
                            case 1:
                                MapsInspectorApi.Companion.setUp$lambda$10$lambda$9(mapsInspectorApi, obj, reply);
                                break;
                            case 2:
                                MapsInspectorApi.Companion.setUp$lambda$12$lambda$11(mapsInspectorApi, obj, reply);
                                break;
                            case 3:
                                MapsInspectorApi.Companion.setUp$lambda$14$lambda$13(mapsInspectorApi, obj, reply);
                                break;
                            case 4:
                                MapsInspectorApi.Companion.setUp$lambda$16$lambda$15(mapsInspectorApi, obj, reply);
                                break;
                            case 5:
                                MapsInspectorApi.Companion.setUp$lambda$18$lambda$17(mapsInspectorApi, obj, reply);
                                break;
                            case 6:
                                MapsInspectorApi.Companion.setUp$lambda$20$lambda$19(mapsInspectorApi, obj, reply);
                                break;
                            case 7:
                                MapsInspectorApi.Companion.setUp$lambda$22$lambda$21(mapsInspectorApi, obj, reply);
                                break;
                            case 8:
                                MapsInspectorApi.Companion.setUp$lambda$24$lambda$23(mapsInspectorApi, obj, reply);
                                break;
                            case 9:
                                MapsInspectorApi.Companion.setUp$lambda$26$lambda$25(mapsInspectorApi, obj, reply);
                                break;
                            case 10:
                                MapsInspectorApi.Companion.setUp$lambda$28$lambda$27(mapsInspectorApi, obj, reply);
                                break;
                            case 11:
                                MapsInspectorApi.Companion.setUp$lambda$30$lambda$29(mapsInspectorApi, obj, reply);
                                break;
                            case 12:
                                MapsInspectorApi.Companion.setUp$lambda$32$lambda$31(mapsInspectorApi, obj, reply);
                                break;
                            case 13:
                                MapsInspectorApi.Companion.setUp$lambda$4$lambda$3(mapsInspectorApi, obj, reply);
                                break;
                            case 14:
                                MapsInspectorApi.Companion.setUp$lambda$6$lambda$5(mapsInspectorApi, obj, reply);
                                break;
                            default:
                                MapsInspectorApi.Companion.setUp$lambda$8$lambda$7(mapsInspectorApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel7.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isLiteModeEnabled", concat), getCodec());
            if (mapsInspectorApi != null) {
                final int i12 = 4;
                basicMessageChannel8.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.i
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i12) {
                            case 0:
                                MapsInspectorApi.Companion.setUp$lambda$2$lambda$1(mapsInspectorApi, obj, reply);
                                break;
                            case 1:
                                MapsInspectorApi.Companion.setUp$lambda$10$lambda$9(mapsInspectorApi, obj, reply);
                                break;
                            case 2:
                                MapsInspectorApi.Companion.setUp$lambda$12$lambda$11(mapsInspectorApi, obj, reply);
                                break;
                            case 3:
                                MapsInspectorApi.Companion.setUp$lambda$14$lambda$13(mapsInspectorApi, obj, reply);
                                break;
                            case 4:
                                MapsInspectorApi.Companion.setUp$lambda$16$lambda$15(mapsInspectorApi, obj, reply);
                                break;
                            case 5:
                                MapsInspectorApi.Companion.setUp$lambda$18$lambda$17(mapsInspectorApi, obj, reply);
                                break;
                            case 6:
                                MapsInspectorApi.Companion.setUp$lambda$20$lambda$19(mapsInspectorApi, obj, reply);
                                break;
                            case 7:
                                MapsInspectorApi.Companion.setUp$lambda$22$lambda$21(mapsInspectorApi, obj, reply);
                                break;
                            case 8:
                                MapsInspectorApi.Companion.setUp$lambda$24$lambda$23(mapsInspectorApi, obj, reply);
                                break;
                            case 9:
                                MapsInspectorApi.Companion.setUp$lambda$26$lambda$25(mapsInspectorApi, obj, reply);
                                break;
                            case 10:
                                MapsInspectorApi.Companion.setUp$lambda$28$lambda$27(mapsInspectorApi, obj, reply);
                                break;
                            case 11:
                                MapsInspectorApi.Companion.setUp$lambda$30$lambda$29(mapsInspectorApi, obj, reply);
                                break;
                            case 12:
                                MapsInspectorApi.Companion.setUp$lambda$32$lambda$31(mapsInspectorApi, obj, reply);
                                break;
                            case 13:
                                MapsInspectorApi.Companion.setUp$lambda$4$lambda$3(mapsInspectorApi, obj, reply);
                                break;
                            case 14:
                                MapsInspectorApi.Companion.setUp$lambda$6$lambda$5(mapsInspectorApi, obj, reply);
                                break;
                            default:
                                MapsInspectorApi.Companion.setUp$lambda$8$lambda$7(mapsInspectorApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel8.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isMapToolbarEnabled", concat), getCodec());
            if (mapsInspectorApi != null) {
                final int i13 = 5;
                basicMessageChannel9.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.i
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i13) {
                            case 0:
                                MapsInspectorApi.Companion.setUp$lambda$2$lambda$1(mapsInspectorApi, obj, reply);
                                break;
                            case 1:
                                MapsInspectorApi.Companion.setUp$lambda$10$lambda$9(mapsInspectorApi, obj, reply);
                                break;
                            case 2:
                                MapsInspectorApi.Companion.setUp$lambda$12$lambda$11(mapsInspectorApi, obj, reply);
                                break;
                            case 3:
                                MapsInspectorApi.Companion.setUp$lambda$14$lambda$13(mapsInspectorApi, obj, reply);
                                break;
                            case 4:
                                MapsInspectorApi.Companion.setUp$lambda$16$lambda$15(mapsInspectorApi, obj, reply);
                                break;
                            case 5:
                                MapsInspectorApi.Companion.setUp$lambda$18$lambda$17(mapsInspectorApi, obj, reply);
                                break;
                            case 6:
                                MapsInspectorApi.Companion.setUp$lambda$20$lambda$19(mapsInspectorApi, obj, reply);
                                break;
                            case 7:
                                MapsInspectorApi.Companion.setUp$lambda$22$lambda$21(mapsInspectorApi, obj, reply);
                                break;
                            case 8:
                                MapsInspectorApi.Companion.setUp$lambda$24$lambda$23(mapsInspectorApi, obj, reply);
                                break;
                            case 9:
                                MapsInspectorApi.Companion.setUp$lambda$26$lambda$25(mapsInspectorApi, obj, reply);
                                break;
                            case 10:
                                MapsInspectorApi.Companion.setUp$lambda$28$lambda$27(mapsInspectorApi, obj, reply);
                                break;
                            case 11:
                                MapsInspectorApi.Companion.setUp$lambda$30$lambda$29(mapsInspectorApi, obj, reply);
                                break;
                            case 12:
                                MapsInspectorApi.Companion.setUp$lambda$32$lambda$31(mapsInspectorApi, obj, reply);
                                break;
                            case 13:
                                MapsInspectorApi.Companion.setUp$lambda$4$lambda$3(mapsInspectorApi, obj, reply);
                                break;
                            case 14:
                                MapsInspectorApi.Companion.setUp$lambda$6$lambda$5(mapsInspectorApi, obj, reply);
                                break;
                            default:
                                MapsInspectorApi.Companion.setUp$lambda$8$lambda$7(mapsInspectorApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel9.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel10 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isMyLocationButtonEnabled", concat), getCodec());
            if (mapsInspectorApi != null) {
                final int i14 = 6;
                basicMessageChannel10.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.i
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i14) {
                            case 0:
                                MapsInspectorApi.Companion.setUp$lambda$2$lambda$1(mapsInspectorApi, obj, reply);
                                break;
                            case 1:
                                MapsInspectorApi.Companion.setUp$lambda$10$lambda$9(mapsInspectorApi, obj, reply);
                                break;
                            case 2:
                                MapsInspectorApi.Companion.setUp$lambda$12$lambda$11(mapsInspectorApi, obj, reply);
                                break;
                            case 3:
                                MapsInspectorApi.Companion.setUp$lambda$14$lambda$13(mapsInspectorApi, obj, reply);
                                break;
                            case 4:
                                MapsInspectorApi.Companion.setUp$lambda$16$lambda$15(mapsInspectorApi, obj, reply);
                                break;
                            case 5:
                                MapsInspectorApi.Companion.setUp$lambda$18$lambda$17(mapsInspectorApi, obj, reply);
                                break;
                            case 6:
                                MapsInspectorApi.Companion.setUp$lambda$20$lambda$19(mapsInspectorApi, obj, reply);
                                break;
                            case 7:
                                MapsInspectorApi.Companion.setUp$lambda$22$lambda$21(mapsInspectorApi, obj, reply);
                                break;
                            case 8:
                                MapsInspectorApi.Companion.setUp$lambda$24$lambda$23(mapsInspectorApi, obj, reply);
                                break;
                            case 9:
                                MapsInspectorApi.Companion.setUp$lambda$26$lambda$25(mapsInspectorApi, obj, reply);
                                break;
                            case 10:
                                MapsInspectorApi.Companion.setUp$lambda$28$lambda$27(mapsInspectorApi, obj, reply);
                                break;
                            case 11:
                                MapsInspectorApi.Companion.setUp$lambda$30$lambda$29(mapsInspectorApi, obj, reply);
                                break;
                            case 12:
                                MapsInspectorApi.Companion.setUp$lambda$32$lambda$31(mapsInspectorApi, obj, reply);
                                break;
                            case 13:
                                MapsInspectorApi.Companion.setUp$lambda$4$lambda$3(mapsInspectorApi, obj, reply);
                                break;
                            case 14:
                                MapsInspectorApi.Companion.setUp$lambda$6$lambda$5(mapsInspectorApi, obj, reply);
                                break;
                            default:
                                MapsInspectorApi.Companion.setUp$lambda$8$lambda$7(mapsInspectorApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel10.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel11 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isTrafficEnabled", concat), getCodec());
            if (mapsInspectorApi != null) {
                final int i15 = 7;
                basicMessageChannel11.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.i
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i15) {
                            case 0:
                                MapsInspectorApi.Companion.setUp$lambda$2$lambda$1(mapsInspectorApi, obj, reply);
                                break;
                            case 1:
                                MapsInspectorApi.Companion.setUp$lambda$10$lambda$9(mapsInspectorApi, obj, reply);
                                break;
                            case 2:
                                MapsInspectorApi.Companion.setUp$lambda$12$lambda$11(mapsInspectorApi, obj, reply);
                                break;
                            case 3:
                                MapsInspectorApi.Companion.setUp$lambda$14$lambda$13(mapsInspectorApi, obj, reply);
                                break;
                            case 4:
                                MapsInspectorApi.Companion.setUp$lambda$16$lambda$15(mapsInspectorApi, obj, reply);
                                break;
                            case 5:
                                MapsInspectorApi.Companion.setUp$lambda$18$lambda$17(mapsInspectorApi, obj, reply);
                                break;
                            case 6:
                                MapsInspectorApi.Companion.setUp$lambda$20$lambda$19(mapsInspectorApi, obj, reply);
                                break;
                            case 7:
                                MapsInspectorApi.Companion.setUp$lambda$22$lambda$21(mapsInspectorApi, obj, reply);
                                break;
                            case 8:
                                MapsInspectorApi.Companion.setUp$lambda$24$lambda$23(mapsInspectorApi, obj, reply);
                                break;
                            case 9:
                                MapsInspectorApi.Companion.setUp$lambda$26$lambda$25(mapsInspectorApi, obj, reply);
                                break;
                            case 10:
                                MapsInspectorApi.Companion.setUp$lambda$28$lambda$27(mapsInspectorApi, obj, reply);
                                break;
                            case 11:
                                MapsInspectorApi.Companion.setUp$lambda$30$lambda$29(mapsInspectorApi, obj, reply);
                                break;
                            case 12:
                                MapsInspectorApi.Companion.setUp$lambda$32$lambda$31(mapsInspectorApi, obj, reply);
                                break;
                            case 13:
                                MapsInspectorApi.Companion.setUp$lambda$4$lambda$3(mapsInspectorApi, obj, reply);
                                break;
                            case 14:
                                MapsInspectorApi.Companion.setUp$lambda$6$lambda$5(mapsInspectorApi, obj, reply);
                                break;
                            default:
                                MapsInspectorApi.Companion.setUp$lambda$8$lambda$7(mapsInspectorApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel11.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel12 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getTileOverlayInfo", concat), getCodec());
            if (mapsInspectorApi != null) {
                final int i16 = 8;
                basicMessageChannel12.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.i
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i16) {
                            case 0:
                                MapsInspectorApi.Companion.setUp$lambda$2$lambda$1(mapsInspectorApi, obj, reply);
                                break;
                            case 1:
                                MapsInspectorApi.Companion.setUp$lambda$10$lambda$9(mapsInspectorApi, obj, reply);
                                break;
                            case 2:
                                MapsInspectorApi.Companion.setUp$lambda$12$lambda$11(mapsInspectorApi, obj, reply);
                                break;
                            case 3:
                                MapsInspectorApi.Companion.setUp$lambda$14$lambda$13(mapsInspectorApi, obj, reply);
                                break;
                            case 4:
                                MapsInspectorApi.Companion.setUp$lambda$16$lambda$15(mapsInspectorApi, obj, reply);
                                break;
                            case 5:
                                MapsInspectorApi.Companion.setUp$lambda$18$lambda$17(mapsInspectorApi, obj, reply);
                                break;
                            case 6:
                                MapsInspectorApi.Companion.setUp$lambda$20$lambda$19(mapsInspectorApi, obj, reply);
                                break;
                            case 7:
                                MapsInspectorApi.Companion.setUp$lambda$22$lambda$21(mapsInspectorApi, obj, reply);
                                break;
                            case 8:
                                MapsInspectorApi.Companion.setUp$lambda$24$lambda$23(mapsInspectorApi, obj, reply);
                                break;
                            case 9:
                                MapsInspectorApi.Companion.setUp$lambda$26$lambda$25(mapsInspectorApi, obj, reply);
                                break;
                            case 10:
                                MapsInspectorApi.Companion.setUp$lambda$28$lambda$27(mapsInspectorApi, obj, reply);
                                break;
                            case 11:
                                MapsInspectorApi.Companion.setUp$lambda$30$lambda$29(mapsInspectorApi, obj, reply);
                                break;
                            case 12:
                                MapsInspectorApi.Companion.setUp$lambda$32$lambda$31(mapsInspectorApi, obj, reply);
                                break;
                            case 13:
                                MapsInspectorApi.Companion.setUp$lambda$4$lambda$3(mapsInspectorApi, obj, reply);
                                break;
                            case 14:
                                MapsInspectorApi.Companion.setUp$lambda$6$lambda$5(mapsInspectorApi, obj, reply);
                                break;
                            default:
                                MapsInspectorApi.Companion.setUp$lambda$8$lambda$7(mapsInspectorApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel12.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel13 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getGroundOverlayInfo", concat), getCodec());
            if (mapsInspectorApi != null) {
                final int i17 = 9;
                basicMessageChannel13.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.i
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i17) {
                            case 0:
                                MapsInspectorApi.Companion.setUp$lambda$2$lambda$1(mapsInspectorApi, obj, reply);
                                break;
                            case 1:
                                MapsInspectorApi.Companion.setUp$lambda$10$lambda$9(mapsInspectorApi, obj, reply);
                                break;
                            case 2:
                                MapsInspectorApi.Companion.setUp$lambda$12$lambda$11(mapsInspectorApi, obj, reply);
                                break;
                            case 3:
                                MapsInspectorApi.Companion.setUp$lambda$14$lambda$13(mapsInspectorApi, obj, reply);
                                break;
                            case 4:
                                MapsInspectorApi.Companion.setUp$lambda$16$lambda$15(mapsInspectorApi, obj, reply);
                                break;
                            case 5:
                                MapsInspectorApi.Companion.setUp$lambda$18$lambda$17(mapsInspectorApi, obj, reply);
                                break;
                            case 6:
                                MapsInspectorApi.Companion.setUp$lambda$20$lambda$19(mapsInspectorApi, obj, reply);
                                break;
                            case 7:
                                MapsInspectorApi.Companion.setUp$lambda$22$lambda$21(mapsInspectorApi, obj, reply);
                                break;
                            case 8:
                                MapsInspectorApi.Companion.setUp$lambda$24$lambda$23(mapsInspectorApi, obj, reply);
                                break;
                            case 9:
                                MapsInspectorApi.Companion.setUp$lambda$26$lambda$25(mapsInspectorApi, obj, reply);
                                break;
                            case 10:
                                MapsInspectorApi.Companion.setUp$lambda$28$lambda$27(mapsInspectorApi, obj, reply);
                                break;
                            case 11:
                                MapsInspectorApi.Companion.setUp$lambda$30$lambda$29(mapsInspectorApi, obj, reply);
                                break;
                            case 12:
                                MapsInspectorApi.Companion.setUp$lambda$32$lambda$31(mapsInspectorApi, obj, reply);
                                break;
                            case 13:
                                MapsInspectorApi.Companion.setUp$lambda$4$lambda$3(mapsInspectorApi, obj, reply);
                                break;
                            case 14:
                                MapsInspectorApi.Companion.setUp$lambda$6$lambda$5(mapsInspectorApi, obj, reply);
                                break;
                            default:
                                MapsInspectorApi.Companion.setUp$lambda$8$lambda$7(mapsInspectorApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel13.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel14 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getZoomRange", concat), getCodec());
            if (mapsInspectorApi != null) {
                final int i18 = 10;
                basicMessageChannel14.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.i
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i18) {
                            case 0:
                                MapsInspectorApi.Companion.setUp$lambda$2$lambda$1(mapsInspectorApi, obj, reply);
                                break;
                            case 1:
                                MapsInspectorApi.Companion.setUp$lambda$10$lambda$9(mapsInspectorApi, obj, reply);
                                break;
                            case 2:
                                MapsInspectorApi.Companion.setUp$lambda$12$lambda$11(mapsInspectorApi, obj, reply);
                                break;
                            case 3:
                                MapsInspectorApi.Companion.setUp$lambda$14$lambda$13(mapsInspectorApi, obj, reply);
                                break;
                            case 4:
                                MapsInspectorApi.Companion.setUp$lambda$16$lambda$15(mapsInspectorApi, obj, reply);
                                break;
                            case 5:
                                MapsInspectorApi.Companion.setUp$lambda$18$lambda$17(mapsInspectorApi, obj, reply);
                                break;
                            case 6:
                                MapsInspectorApi.Companion.setUp$lambda$20$lambda$19(mapsInspectorApi, obj, reply);
                                break;
                            case 7:
                                MapsInspectorApi.Companion.setUp$lambda$22$lambda$21(mapsInspectorApi, obj, reply);
                                break;
                            case 8:
                                MapsInspectorApi.Companion.setUp$lambda$24$lambda$23(mapsInspectorApi, obj, reply);
                                break;
                            case 9:
                                MapsInspectorApi.Companion.setUp$lambda$26$lambda$25(mapsInspectorApi, obj, reply);
                                break;
                            case 10:
                                MapsInspectorApi.Companion.setUp$lambda$28$lambda$27(mapsInspectorApi, obj, reply);
                                break;
                            case 11:
                                MapsInspectorApi.Companion.setUp$lambda$30$lambda$29(mapsInspectorApi, obj, reply);
                                break;
                            case 12:
                                MapsInspectorApi.Companion.setUp$lambda$32$lambda$31(mapsInspectorApi, obj, reply);
                                break;
                            case 13:
                                MapsInspectorApi.Companion.setUp$lambda$4$lambda$3(mapsInspectorApi, obj, reply);
                                break;
                            case 14:
                                MapsInspectorApi.Companion.setUp$lambda$6$lambda$5(mapsInspectorApi, obj, reply);
                                break;
                            default:
                                MapsInspectorApi.Companion.setUp$lambda$8$lambda$7(mapsInspectorApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel14.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel15 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getClusters", concat), getCodec());
            if (mapsInspectorApi != null) {
                final int i19 = 11;
                basicMessageChannel15.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.i
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i19) {
                            case 0:
                                MapsInspectorApi.Companion.setUp$lambda$2$lambda$1(mapsInspectorApi, obj, reply);
                                break;
                            case 1:
                                MapsInspectorApi.Companion.setUp$lambda$10$lambda$9(mapsInspectorApi, obj, reply);
                                break;
                            case 2:
                                MapsInspectorApi.Companion.setUp$lambda$12$lambda$11(mapsInspectorApi, obj, reply);
                                break;
                            case 3:
                                MapsInspectorApi.Companion.setUp$lambda$14$lambda$13(mapsInspectorApi, obj, reply);
                                break;
                            case 4:
                                MapsInspectorApi.Companion.setUp$lambda$16$lambda$15(mapsInspectorApi, obj, reply);
                                break;
                            case 5:
                                MapsInspectorApi.Companion.setUp$lambda$18$lambda$17(mapsInspectorApi, obj, reply);
                                break;
                            case 6:
                                MapsInspectorApi.Companion.setUp$lambda$20$lambda$19(mapsInspectorApi, obj, reply);
                                break;
                            case 7:
                                MapsInspectorApi.Companion.setUp$lambda$22$lambda$21(mapsInspectorApi, obj, reply);
                                break;
                            case 8:
                                MapsInspectorApi.Companion.setUp$lambda$24$lambda$23(mapsInspectorApi, obj, reply);
                                break;
                            case 9:
                                MapsInspectorApi.Companion.setUp$lambda$26$lambda$25(mapsInspectorApi, obj, reply);
                                break;
                            case 10:
                                MapsInspectorApi.Companion.setUp$lambda$28$lambda$27(mapsInspectorApi, obj, reply);
                                break;
                            case 11:
                                MapsInspectorApi.Companion.setUp$lambda$30$lambda$29(mapsInspectorApi, obj, reply);
                                break;
                            case 12:
                                MapsInspectorApi.Companion.setUp$lambda$32$lambda$31(mapsInspectorApi, obj, reply);
                                break;
                            case 13:
                                MapsInspectorApi.Companion.setUp$lambda$4$lambda$3(mapsInspectorApi, obj, reply);
                                break;
                            case 14:
                                MapsInspectorApi.Companion.setUp$lambda$6$lambda$5(mapsInspectorApi, obj, reply);
                                break;
                            default:
                                MapsInspectorApi.Companion.setUp$lambda$8$lambda$7(mapsInspectorApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel15.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel16 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getCameraPosition", concat), getCodec());
            if (mapsInspectorApi == null) {
                basicMessageChannel16.setMessageHandler(null);
            } else {
                final int i20 = 12;
                basicMessageChannel16.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.i
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i20) {
                            case 0:
                                MapsInspectorApi.Companion.setUp$lambda$2$lambda$1(mapsInspectorApi, obj, reply);
                                break;
                            case 1:
                                MapsInspectorApi.Companion.setUp$lambda$10$lambda$9(mapsInspectorApi, obj, reply);
                                break;
                            case 2:
                                MapsInspectorApi.Companion.setUp$lambda$12$lambda$11(mapsInspectorApi, obj, reply);
                                break;
                            case 3:
                                MapsInspectorApi.Companion.setUp$lambda$14$lambda$13(mapsInspectorApi, obj, reply);
                                break;
                            case 4:
                                MapsInspectorApi.Companion.setUp$lambda$16$lambda$15(mapsInspectorApi, obj, reply);
                                break;
                            case 5:
                                MapsInspectorApi.Companion.setUp$lambda$18$lambda$17(mapsInspectorApi, obj, reply);
                                break;
                            case 6:
                                MapsInspectorApi.Companion.setUp$lambda$20$lambda$19(mapsInspectorApi, obj, reply);
                                break;
                            case 7:
                                MapsInspectorApi.Companion.setUp$lambda$22$lambda$21(mapsInspectorApi, obj, reply);
                                break;
                            case 8:
                                MapsInspectorApi.Companion.setUp$lambda$24$lambda$23(mapsInspectorApi, obj, reply);
                                break;
                            case 9:
                                MapsInspectorApi.Companion.setUp$lambda$26$lambda$25(mapsInspectorApi, obj, reply);
                                break;
                            case 10:
                                MapsInspectorApi.Companion.setUp$lambda$28$lambda$27(mapsInspectorApi, obj, reply);
                                break;
                            case 11:
                                MapsInspectorApi.Companion.setUp$lambda$30$lambda$29(mapsInspectorApi, obj, reply);
                                break;
                            case 12:
                                MapsInspectorApi.Companion.setUp$lambda$32$lambda$31(mapsInspectorApi, obj, reply);
                                break;
                            case 13:
                                MapsInspectorApi.Companion.setUp$lambda$4$lambda$3(mapsInspectorApi, obj, reply);
                                break;
                            case 14:
                                MapsInspectorApi.Companion.setUp$lambda$6$lambda$5(mapsInspectorApi, obj, reply);
                                break;
                            default:
                                MapsInspectorApi.Companion.setUp$lambda$8$lambda$7(mapsInspectorApi, obj, reply);
                                break;
                        }
                    }
                });
            }
        }
    }

    boolean areBuildingsEnabled();

    boolean areRotateGesturesEnabled();

    boolean areScrollGesturesEnabled();

    boolean areTiltGesturesEnabled();

    boolean areZoomControlsEnabled();

    boolean areZoomGesturesEnabled();

    PlatformCameraPosition getCameraPosition();

    List<PlatformCluster> getClusters(String str);

    PlatformGroundOverlay getGroundOverlayInfo(String str);

    PlatformTileLayer getTileOverlayInfo(String str);

    PlatformZoomRange getZoomRange();

    boolean isCompassEnabled();

    Boolean isLiteModeEnabled();

    boolean isMapToolbarEnabled();

    boolean isMyLocationButtonEnabled();

    boolean isTrafficEnabled();
}
