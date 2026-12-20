package io.flutter.plugins.googlemaps;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.C2979o;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eJ\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\u000f\u0010\n\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0012H&J\b\u0010\u0016\u001a\u00020\u0017H&J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001b\u001a\u00020\u0012H&J\b\u0010\u001c\u001a\u00020\u001dH&¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lio/flutter/plugins/googlemaps/MapsInspectorApi;", "", "areBuildingsEnabled", "", "areRotateGesturesEnabled", "areZoomControlsEnabled", "areScrollGesturesEnabled", "areTiltGesturesEnabled", "areZoomGesturesEnabled", "isCompassEnabled", "isLiteModeEnabled", "()Ljava/lang/Boolean;", "isMapToolbarEnabled", "isMyLocationButtonEnabled", "isTrafficEnabled", "getTileOverlayInfo", "Lio/flutter/plugins/googlemaps/PlatformTileLayer;", "tileOverlayId", "", "getGroundOverlayInfo", "Lio/flutter/plugins/googlemaps/PlatformGroundOverlay;", "groundOverlayId", "getZoomRange", "Lio/flutter/plugins/googlemaps/PlatformZoomRange;", "getClusters", "", "Lio/flutter/plugins/googlemaps/PlatformCluster;", "clusterManagerId", "getCameraPosition", "Lio/flutter/plugins/googlemaps/PlatformCameraPosition;", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MapsInspectorApi {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0007R#\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lio/flutter/plugins/googlemaps/MapsInspectorApi$Companion;", "", "<init>", "()V", "codec", "Lio/flutter/plugin/common/MessageCodec;", "getCodec", "()Lio/flutter/plugin/common/MessageCodec;", "codec$delegate", "Lkotlin/Lazy;", "setUp", "", "binaryMessenger", "Lio/flutter/plugin/common/BinaryMessenger;", "api", "Lio/flutter/plugins/googlemaps/MapsInspectorApi;", "messageChannelSuffix", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final kotlin.l<MessagesPigeonCodec> codec$delegate = kotlin.m.b(new k(1));

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MessagesPigeonCodec codec_delegate$lambda$0() {
            return new MessagesPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, MapsInspectorApi mapsInspectorApi, String str, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, mapsInspectorApi, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$0$0(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                listWrapError = C2979o.c(Boolean.valueOf(mapsInspectorApi.areBuildingsEnabled()));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$1$0(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                listWrapError = C2979o.c(Boolean.valueOf(mapsInspectorApi.areRotateGesturesEnabled()));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$10$0(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                listWrapError = C2979o.c(Boolean.valueOf(mapsInspectorApi.isTrafficEnabled()));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$11$0(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
            try {
                listWrapError = C2979o.c(mapsInspectorApi.getTileOverlayInfo((String) obj2));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$12$0(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
            try {
                listWrapError = C2979o.c(mapsInspectorApi.getGroundOverlayInfo((String) obj2));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$13$0(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                listWrapError = C2979o.c(mapsInspectorApi.getZoomRange());
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$14$0(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
            try {
                listWrapError = C2979o.c(mapsInspectorApi.getClusters((String) obj2));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$15$0(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                listWrapError = C2979o.c(mapsInspectorApi.getCameraPosition());
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$2$0(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                listWrapError = C2979o.c(Boolean.valueOf(mapsInspectorApi.areZoomControlsEnabled()));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$3$0(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                listWrapError = C2979o.c(Boolean.valueOf(mapsInspectorApi.areScrollGesturesEnabled()));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$4$0(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                listWrapError = C2979o.c(Boolean.valueOf(mapsInspectorApi.areTiltGesturesEnabled()));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$5$0(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                listWrapError = C2979o.c(Boolean.valueOf(mapsInspectorApi.areZoomGesturesEnabled()));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$6$0(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                listWrapError = C2979o.c(Boolean.valueOf(mapsInspectorApi.isCompassEnabled()));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$7$0(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                listWrapError = C2979o.c(mapsInspectorApi.isLiteModeEnabled());
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$8$0(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                listWrapError = C2979o.c(Boolean.valueOf(mapsInspectorApi.isMapToolbarEnabled()));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$9$0(MapsInspectorApi mapsInspectorApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                listWrapError = C2979o.c(Boolean.valueOf(mapsInspectorApi.isMyLocationButtonEnabled()));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        @NotNull
        public final MessageCodec<Object> getCodec() {
            return codec$delegate.getValue();
        }

        public final void setUp(@NotNull BinaryMessenger binaryMessenger, @Nullable MapsInspectorApi mapsInspectorApi) {
            Intrinsics.checkNotNullParameter(binaryMessenger, "binaryMessenger");
            setUp$default(this, binaryMessenger, mapsInspectorApi, null, 4, null);
        }

        public final void setUp(@NotNull BinaryMessenger binaryMessenger, @Nullable final MapsInspectorApi api, @NotNull String messageChannelSuffix) {
            Intrinsics.checkNotNullParameter(binaryMessenger, "binaryMessenger");
            Intrinsics.checkNotNullParameter(messageChannelSuffix, "messageChannelSuffix");
            String strConcat = messageChannelSuffix.length() > 0 ? ".".concat(messageChannelSuffix) : "";
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areBuildingsEnabled", strConcat), getCodec());
            if (api != null) {
                final int i10 = 0;
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.p
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i10) {
                            case 0:
                                MapsInspectorApi.Companion.setUp$lambda$0$0(api, obj, reply);
                                break;
                            case 1:
                                MapsInspectorApi.Companion.setUp$lambda$6$0(api, obj, reply);
                                break;
                            case 2:
                                MapsInspectorApi.Companion.setUp$lambda$9$0(api, obj, reply);
                                break;
                            case 3:
                                MapsInspectorApi.Companion.setUp$lambda$11$0(api, obj, reply);
                                break;
                            case 4:
                                MapsInspectorApi.Companion.setUp$lambda$14$0(api, obj, reply);
                                break;
                            default:
                                MapsInspectorApi.Companion.setUp$lambda$2$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areRotateGesturesEnabled", strConcat), getCodec());
            if (api != null) {
                basicMessageChannel2.setMessageHandler(new C2865r(api, 4));
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areZoomControlsEnabled", strConcat), getCodec());
            if (api != null) {
                final int i11 = 5;
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.p
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i11) {
                            case 0:
                                MapsInspectorApi.Companion.setUp$lambda$0$0(api, obj, reply);
                                break;
                            case 1:
                                MapsInspectorApi.Companion.setUp$lambda$6$0(api, obj, reply);
                                break;
                            case 2:
                                MapsInspectorApi.Companion.setUp$lambda$9$0(api, obj, reply);
                                break;
                            case 3:
                                MapsInspectorApi.Companion.setUp$lambda$11$0(api, obj, reply);
                                break;
                            case 4:
                                MapsInspectorApi.Companion.setUp$lambda$14$0(api, obj, reply);
                                break;
                            default:
                                MapsInspectorApi.Companion.setUp$lambda$2$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areScrollGesturesEnabled", strConcat), getCodec());
            if (api != null) {
                final int i12 = 4;
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.q
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i12) {
                            case 0:
                                MapsInspectorApi.Companion.setUp$lambda$4$0(api, obj, reply);
                                break;
                            case 1:
                                MapsInspectorApi.Companion.setUp$lambda$7$0(api, obj, reply);
                                break;
                            case 2:
                                MapsInspectorApi.Companion.setUp$lambda$12$0(api, obj, reply);
                                break;
                            case 3:
                                MapsInspectorApi.Companion.setUp$lambda$15$0(api, obj, reply);
                                break;
                            default:
                                MapsInspectorApi.Companion.setUp$lambda$3$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areTiltGesturesEnabled", strConcat), getCodec());
            if (api != null) {
                final int i13 = 0;
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.q
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i13) {
                            case 0:
                                MapsInspectorApi.Companion.setUp$lambda$4$0(api, obj, reply);
                                break;
                            case 1:
                                MapsInspectorApi.Companion.setUp$lambda$7$0(api, obj, reply);
                                break;
                            case 2:
                                MapsInspectorApi.Companion.setUp$lambda$12$0(api, obj, reply);
                                break;
                            case 3:
                                MapsInspectorApi.Companion.setUp$lambda$15$0(api, obj, reply);
                                break;
                            default:
                                MapsInspectorApi.Companion.setUp$lambda$3$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel5.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areZoomGesturesEnabled", strConcat), getCodec());
            if (api != null) {
                basicMessageChannel6.setMessageHandler(new C2865r(api, 0));
            } else {
                basicMessageChannel6.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isCompassEnabled", strConcat), getCodec());
            if (api != null) {
                final int i14 = 1;
                basicMessageChannel7.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.p
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i14) {
                            case 0:
                                MapsInspectorApi.Companion.setUp$lambda$0$0(api, obj, reply);
                                break;
                            case 1:
                                MapsInspectorApi.Companion.setUp$lambda$6$0(api, obj, reply);
                                break;
                            case 2:
                                MapsInspectorApi.Companion.setUp$lambda$9$0(api, obj, reply);
                                break;
                            case 3:
                                MapsInspectorApi.Companion.setUp$lambda$11$0(api, obj, reply);
                                break;
                            case 4:
                                MapsInspectorApi.Companion.setUp$lambda$14$0(api, obj, reply);
                                break;
                            default:
                                MapsInspectorApi.Companion.setUp$lambda$2$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel7.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isLiteModeEnabled", strConcat), getCodec());
            if (api != null) {
                final int i15 = 1;
                basicMessageChannel8.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.q
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i15) {
                            case 0:
                                MapsInspectorApi.Companion.setUp$lambda$4$0(api, obj, reply);
                                break;
                            case 1:
                                MapsInspectorApi.Companion.setUp$lambda$7$0(api, obj, reply);
                                break;
                            case 2:
                                MapsInspectorApi.Companion.setUp$lambda$12$0(api, obj, reply);
                                break;
                            case 3:
                                MapsInspectorApi.Companion.setUp$lambda$15$0(api, obj, reply);
                                break;
                            default:
                                MapsInspectorApi.Companion.setUp$lambda$3$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel8.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isMapToolbarEnabled", strConcat), getCodec());
            if (api != null) {
                basicMessageChannel9.setMessageHandler(new C2865r(api, 1));
            } else {
                basicMessageChannel9.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel10 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isMyLocationButtonEnabled", strConcat), getCodec());
            if (api != null) {
                final int i16 = 2;
                basicMessageChannel10.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.p
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i16) {
                            case 0:
                                MapsInspectorApi.Companion.setUp$lambda$0$0(api, obj, reply);
                                break;
                            case 1:
                                MapsInspectorApi.Companion.setUp$lambda$6$0(api, obj, reply);
                                break;
                            case 2:
                                MapsInspectorApi.Companion.setUp$lambda$9$0(api, obj, reply);
                                break;
                            case 3:
                                MapsInspectorApi.Companion.setUp$lambda$11$0(api, obj, reply);
                                break;
                            case 4:
                                MapsInspectorApi.Companion.setUp$lambda$14$0(api, obj, reply);
                                break;
                            default:
                                MapsInspectorApi.Companion.setUp$lambda$2$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel10.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel11 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isTrafficEnabled", strConcat), getCodec());
            if (api != null) {
                basicMessageChannel11.setMessageHandler(new C2865r(api, 2));
            } else {
                basicMessageChannel11.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel12 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getTileOverlayInfo", strConcat), getCodec());
            if (api != null) {
                final int i17 = 3;
                basicMessageChannel12.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.p
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i17) {
                            case 0:
                                MapsInspectorApi.Companion.setUp$lambda$0$0(api, obj, reply);
                                break;
                            case 1:
                                MapsInspectorApi.Companion.setUp$lambda$6$0(api, obj, reply);
                                break;
                            case 2:
                                MapsInspectorApi.Companion.setUp$lambda$9$0(api, obj, reply);
                                break;
                            case 3:
                                MapsInspectorApi.Companion.setUp$lambda$11$0(api, obj, reply);
                                break;
                            case 4:
                                MapsInspectorApi.Companion.setUp$lambda$14$0(api, obj, reply);
                                break;
                            default:
                                MapsInspectorApi.Companion.setUp$lambda$2$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel12.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel13 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getGroundOverlayInfo", strConcat), getCodec());
            if (api != null) {
                final int i18 = 2;
                basicMessageChannel13.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.q
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i18) {
                            case 0:
                                MapsInspectorApi.Companion.setUp$lambda$4$0(api, obj, reply);
                                break;
                            case 1:
                                MapsInspectorApi.Companion.setUp$lambda$7$0(api, obj, reply);
                                break;
                            case 2:
                                MapsInspectorApi.Companion.setUp$lambda$12$0(api, obj, reply);
                                break;
                            case 3:
                                MapsInspectorApi.Companion.setUp$lambda$15$0(api, obj, reply);
                                break;
                            default:
                                MapsInspectorApi.Companion.setUp$lambda$3$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel13.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel14 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getZoomRange", strConcat), getCodec());
            if (api != null) {
                basicMessageChannel14.setMessageHandler(new C2865r(api, 3));
            } else {
                basicMessageChannel14.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel15 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getClusters", strConcat), getCodec());
            if (api != null) {
                final int i19 = 4;
                basicMessageChannel15.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.p
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i19) {
                            case 0:
                                MapsInspectorApi.Companion.setUp$lambda$0$0(api, obj, reply);
                                break;
                            case 1:
                                MapsInspectorApi.Companion.setUp$lambda$6$0(api, obj, reply);
                                break;
                            case 2:
                                MapsInspectorApi.Companion.setUp$lambda$9$0(api, obj, reply);
                                break;
                            case 3:
                                MapsInspectorApi.Companion.setUp$lambda$11$0(api, obj, reply);
                                break;
                            case 4:
                                MapsInspectorApi.Companion.setUp$lambda$14$0(api, obj, reply);
                                break;
                            default:
                                MapsInspectorApi.Companion.setUp$lambda$2$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel15.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel16 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getCameraPosition", strConcat), getCodec());
            if (api == null) {
                basicMessageChannel16.setMessageHandler(null);
            } else {
                final int i20 = 3;
                basicMessageChannel16.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.q
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i20) {
                            case 0:
                                MapsInspectorApi.Companion.setUp$lambda$4$0(api, obj, reply);
                                break;
                            case 1:
                                MapsInspectorApi.Companion.setUp$lambda$7$0(api, obj, reply);
                                break;
                            case 2:
                                MapsInspectorApi.Companion.setUp$lambda$12$0(api, obj, reply);
                                break;
                            case 3:
                                MapsInspectorApi.Companion.setUp$lambda$15$0(api, obj, reply);
                                break;
                            default:
                                MapsInspectorApi.Companion.setUp$lambda$3$0(api, obj, reply);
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

    @NotNull
    PlatformCameraPosition getCameraPosition();

    @NotNull
    List<PlatformCluster> getClusters(@NotNull String clusterManagerId);

    @Nullable
    PlatformGroundOverlay getGroundOverlayInfo(@NotNull String groundOverlayId);

    @Nullable
    PlatformTileLayer getTileOverlayInfo(@NotNull String tileOverlayId);

    @NotNull
    PlatformZoomRange getZoomRange();

    boolean isCompassEnabled();

    @Nullable
    Boolean isLiteModeEnabled();

    boolean isMapToolbarEnabled();

    boolean isMyLocationButtonEnabled();

    boolean isTrafficEnabled();
}
