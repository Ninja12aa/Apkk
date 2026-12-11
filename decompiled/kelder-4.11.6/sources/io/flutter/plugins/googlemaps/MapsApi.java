package io.flutter.plugins.googlemaps;

import F4.p;
import X2.AbstractC0317s;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.Build;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugins.googlemaps.MapsApi;
import java.util.List;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public interface MapsApi {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final F4.d codec$delegate = AbstractC0317s.b(new f(0));

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MessagesPigeonCodec codec_delegate$lambda$0() {
            return new MessagesPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, MapsApi mapsApi, String str, int i5, Object obj) {
            if ((i5 & 4) != 0) {
                str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            }
            companion.setUp(binaryMessenger, mapsApi, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$11$lambda$10(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
            List<PlatformClusterManager> list2 = (List) obj2;
            Object obj3 = list.get(1);
            kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            try {
                mapsApi.updateClusterManagers(list2, (List) obj3);
                wrapError = G4.l.e(null);
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$13$lambda$12(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
            List<PlatformMarker> list2 = (List) obj2;
            Object obj3 = list.get(1);
            kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
            List<PlatformMarker> list3 = (List) obj3;
            Object obj4 = list.get(2);
            kotlin.jvm.internal.l.d(obj4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            try {
                mapsApi.updateMarkers(list2, list3, (List) obj4);
                wrapError = G4.l.e(null);
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$15$lambda$14(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
            List<PlatformPolygon> list2 = (List) obj2;
            Object obj3 = list.get(1);
            kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
            List<PlatformPolygon> list3 = (List) obj3;
            Object obj4 = list.get(2);
            kotlin.jvm.internal.l.d(obj4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            try {
                mapsApi.updatePolygons(list2, list3, (List) obj4);
                wrapError = G4.l.e(null);
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$17$lambda$16(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
            List<PlatformPolyline> list2 = (List) obj2;
            Object obj3 = list.get(1);
            kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
            List<PlatformPolyline> list3 = (List) obj3;
            Object obj4 = list.get(2);
            kotlin.jvm.internal.l.d(obj4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            try {
                mapsApi.updatePolylines(list2, list3, (List) obj4);
                wrapError = G4.l.e(null);
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$19$lambda$18(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
            List<PlatformTileOverlay> list2 = (List) obj2;
            Object obj3 = list.get(1);
            kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
            List<PlatformTileOverlay> list3 = (List) obj3;
            Object obj4 = list.get(2);
            kotlin.jvm.internal.l.d(obj4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            try {
                mapsApi.updateTileOverlays(list2, list3, (List) obj4);
                wrapError = G4.l.e(null);
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$21$lambda$20(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
            List<PlatformGroundOverlay> list2 = (List) obj2;
            Object obj3 = list.get(1);
            kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
            List<PlatformGroundOverlay> list3 = (List) obj3;
            Object obj4 = list.get(2);
            kotlin.jvm.internal.l.d(obj4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            try {
                mapsApi.updateGroundOverlays(list2, list3, (List) obj4);
                wrapError = G4.l.e(null);
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$23$lambda$22(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
            try {
                wrapError = G4.l.e(mapsApi.getScreenCoordinate((PlatformLatLng) obj2));
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$25$lambda$24(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPoint");
            try {
                wrapError = G4.l.e(mapsApi.getLatLng((PlatformPoint) obj2));
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$27$lambda$26(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            try {
                wrapError = G4.l.e(mapsApi.getVisibleRegion());
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$29$lambda$28(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
            try {
                mapsApi.moveCamera((PlatformCameraUpdate) obj2);
                wrapError = G4.l.e(null);
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$3$lambda$2(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            kotlin.jvm.internal.l.f(reply, "reply");
            mapsApi.waitForMap(new d(reply, 1));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p setUp$lambda$3$lambda$2$lambda$1(BasicMessageChannel.Reply reply, F4.j jVar) {
            Throwable a3 = F4.j.a(jVar.f1649S);
            if (a3 != null) {
                reply.reply(MessagesPigeonUtils.INSTANCE.wrapError(a3));
            } else {
                reply.reply(MessagesPigeonUtils.INSTANCE.wrapResult(null));
            }
            return p.f1660a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$31$lambda$30(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
            try {
                mapsApi.animateCamera((PlatformCameraUpdate) obj2, (Long) list.get(1));
                wrapError = G4.l.e(null);
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$33$lambda$32(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            try {
                wrapError = G4.l.e(Double.valueOf(mapsApi.getZoomLevel()));
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$35$lambda$34(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
            try {
                mapsApi.showInfoWindow((String) obj2);
                wrapError = G4.l.e(null);
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$37$lambda$36(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
            try {
                mapsApi.hideInfoWindow((String) obj2);
                wrapError = G4.l.e(null);
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$39$lambda$38(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
            try {
                wrapError = G4.l.e(Boolean.valueOf(mapsApi.isInfoWindowShown((String) obj2)));
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$41$lambda$40(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
            try {
                wrapError = G4.l.e(Boolean.valueOf(mapsApi.setStyle((String) obj2)));
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$43$lambda$42(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            try {
                wrapError = G4.l.e(Boolean.valueOf(mapsApi.didLastStyleSucceed()));
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$45$lambda$44(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            try {
                wrapError = G4.l.e(Boolean.valueOf(mapsApi.isAdvancedMarkersAvailable()));
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$47$lambda$46(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
            try {
                mapsApi.clearTileCache((String) obj2);
                wrapError = G4.l.e(null);
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$5$lambda$4(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
            try {
                mapsApi.updateMapConfiguration((PlatformMapConfiguration) obj2);
                wrapError = G4.l.e(null);
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$50$lambda$49(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            kotlin.jvm.internal.l.f(reply, "reply");
            mapsApi.takeSnapshot(new d(reply, 0));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p setUp$lambda$50$lambda$49$lambda$48(BasicMessageChannel.Reply reply, F4.j jVar) {
            Throwable a3 = F4.j.a(jVar.f1649S);
            if (a3 != null) {
                reply.reply(MessagesPigeonUtils.INSTANCE.wrapError(a3));
            } else {
                Object obj = jVar.f1649S;
                if (obj instanceof F4.i) {
                    obj = null;
                }
                reply.reply(MessagesPigeonUtils.INSTANCE.wrapResult((byte[]) obj));
            }
            return p.f1660a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$7$lambda$6(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
            List<PlatformCircle> list2 = (List) obj2;
            Object obj3 = list.get(1);
            kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
            List<PlatformCircle> list3 = (List) obj3;
            Object obj4 = list.get(2);
            kotlin.jvm.internal.l.d(obj4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            try {
                mapsApi.updateCircles(list2, list3, (List) obj4);
                wrapError = G4.l.e(null);
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$9$lambda$8(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> wrapError;
            kotlin.jvm.internal.l.f(reply, "reply");
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
            List<PlatformHeatmap> list2 = (List) obj2;
            Object obj3 = list.get(1);
            kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
            List<PlatformHeatmap> list3 = (List) obj3;
            Object obj4 = list.get(2);
            kotlin.jvm.internal.l.d(obj4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            try {
                mapsApi.updateHeatmaps(list2, list3, (List) obj4);
                wrapError = G4.l.e(null);
            } catch (Throwable th) {
                wrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(wrapError);
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec$delegate.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, MapsApi mapsApi) {
            kotlin.jvm.internal.l.f(binaryMessenger, "binaryMessenger");
            setUp$default(this, binaryMessenger, mapsApi, null, 4, null);
        }

        public final void setUp(BinaryMessenger binaryMessenger, final MapsApi mapsApi, String messageChannelSuffix) {
            kotlin.jvm.internal.l.f(binaryMessenger, "binaryMessenger");
            kotlin.jvm.internal.l.f(messageChannelSuffix, "messageChannelSuffix");
            String concat = messageChannelSuffix.length() > 0 ? ".".concat(messageChannelSuffix) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.waitForMap", concat), getCodec());
            if (mapsApi != null) {
                final int i5 = 17;
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i5) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$35$lambda$34(mapsApi, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$37$lambda$36(mapsApi, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$39$lambda$38(mapsApi, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$41$lambda$40(mapsApi, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$5$lambda$4(mapsApi, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$43$lambda$42(mapsApi, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$45$lambda$44(mapsApi, obj, reply);
                                break;
                            case 7:
                                MapsApi.Companion.setUp$lambda$47$lambda$46(mapsApi, obj, reply);
                                break;
                            case 8:
                                MapsApi.Companion.setUp$lambda$50$lambda$49(mapsApi, obj, reply);
                                break;
                            case 9:
                                MapsApi.Companion.setUp$lambda$7$lambda$6(mapsApi, obj, reply);
                                break;
                            case 10:
                                MapsApi.Companion.setUp$lambda$9$lambda$8(mapsApi, obj, reply);
                                break;
                            case 11:
                                MapsApi.Companion.setUp$lambda$11$lambda$10(mapsApi, obj, reply);
                                break;
                            case 12:
                                MapsApi.Companion.setUp$lambda$13$lambda$12(mapsApi, obj, reply);
                                break;
                            case 13:
                                MapsApi.Companion.setUp$lambda$15$lambda$14(mapsApi, obj, reply);
                                break;
                            case 14:
                                MapsApi.Companion.setUp$lambda$17$lambda$16(mapsApi, obj, reply);
                                break;
                            case 15:
                                MapsApi.Companion.setUp$lambda$19$lambda$18(mapsApi, obj, reply);
                                break;
                            case 16:
                                MapsApi.Companion.setUp$lambda$21$lambda$20(mapsApi, obj, reply);
                                break;
                            case 17:
                                MapsApi.Companion.setUp$lambda$3$lambda$2(mapsApi, obj, reply);
                                break;
                            case IWLAN_VALUE:
                                MapsApi.Companion.setUp$lambda$23$lambda$22(mapsApi, obj, reply);
                                break;
                            case LTE_CA_VALUE:
                                MapsApi.Companion.setUp$lambda$25$lambda$24(mapsApi, obj, reply);
                                break;
                            case 20:
                                MapsApi.Companion.setUp$lambda$27$lambda$26(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_21 /* 21 */:
                                MapsApi.Companion.setUp$lambda$29$lambda$28(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_22 /* 22 */:
                                MapsApi.Companion.setUp$lambda$31$lambda$30(mapsApi, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$33$lambda$32(mapsApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateMapConfiguration", concat), getCodec());
            if (mapsApi != null) {
                final int i6 = 4;
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i6) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$35$lambda$34(mapsApi, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$37$lambda$36(mapsApi, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$39$lambda$38(mapsApi, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$41$lambda$40(mapsApi, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$5$lambda$4(mapsApi, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$43$lambda$42(mapsApi, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$45$lambda$44(mapsApi, obj, reply);
                                break;
                            case 7:
                                MapsApi.Companion.setUp$lambda$47$lambda$46(mapsApi, obj, reply);
                                break;
                            case 8:
                                MapsApi.Companion.setUp$lambda$50$lambda$49(mapsApi, obj, reply);
                                break;
                            case 9:
                                MapsApi.Companion.setUp$lambda$7$lambda$6(mapsApi, obj, reply);
                                break;
                            case 10:
                                MapsApi.Companion.setUp$lambda$9$lambda$8(mapsApi, obj, reply);
                                break;
                            case 11:
                                MapsApi.Companion.setUp$lambda$11$lambda$10(mapsApi, obj, reply);
                                break;
                            case 12:
                                MapsApi.Companion.setUp$lambda$13$lambda$12(mapsApi, obj, reply);
                                break;
                            case 13:
                                MapsApi.Companion.setUp$lambda$15$lambda$14(mapsApi, obj, reply);
                                break;
                            case 14:
                                MapsApi.Companion.setUp$lambda$17$lambda$16(mapsApi, obj, reply);
                                break;
                            case 15:
                                MapsApi.Companion.setUp$lambda$19$lambda$18(mapsApi, obj, reply);
                                break;
                            case 16:
                                MapsApi.Companion.setUp$lambda$21$lambda$20(mapsApi, obj, reply);
                                break;
                            case 17:
                                MapsApi.Companion.setUp$lambda$3$lambda$2(mapsApi, obj, reply);
                                break;
                            case IWLAN_VALUE:
                                MapsApi.Companion.setUp$lambda$23$lambda$22(mapsApi, obj, reply);
                                break;
                            case LTE_CA_VALUE:
                                MapsApi.Companion.setUp$lambda$25$lambda$24(mapsApi, obj, reply);
                                break;
                            case 20:
                                MapsApi.Companion.setUp$lambda$27$lambda$26(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_21 /* 21 */:
                                MapsApi.Companion.setUp$lambda$29$lambda$28(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_22 /* 22 */:
                                MapsApi.Companion.setUp$lambda$31$lambda$30(mapsApi, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$33$lambda$32(mapsApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateCircles", concat), getCodec());
            if (mapsApi != null) {
                final int i7 = 9;
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i7) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$35$lambda$34(mapsApi, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$37$lambda$36(mapsApi, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$39$lambda$38(mapsApi, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$41$lambda$40(mapsApi, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$5$lambda$4(mapsApi, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$43$lambda$42(mapsApi, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$45$lambda$44(mapsApi, obj, reply);
                                break;
                            case 7:
                                MapsApi.Companion.setUp$lambda$47$lambda$46(mapsApi, obj, reply);
                                break;
                            case 8:
                                MapsApi.Companion.setUp$lambda$50$lambda$49(mapsApi, obj, reply);
                                break;
                            case 9:
                                MapsApi.Companion.setUp$lambda$7$lambda$6(mapsApi, obj, reply);
                                break;
                            case 10:
                                MapsApi.Companion.setUp$lambda$9$lambda$8(mapsApi, obj, reply);
                                break;
                            case 11:
                                MapsApi.Companion.setUp$lambda$11$lambda$10(mapsApi, obj, reply);
                                break;
                            case 12:
                                MapsApi.Companion.setUp$lambda$13$lambda$12(mapsApi, obj, reply);
                                break;
                            case 13:
                                MapsApi.Companion.setUp$lambda$15$lambda$14(mapsApi, obj, reply);
                                break;
                            case 14:
                                MapsApi.Companion.setUp$lambda$17$lambda$16(mapsApi, obj, reply);
                                break;
                            case 15:
                                MapsApi.Companion.setUp$lambda$19$lambda$18(mapsApi, obj, reply);
                                break;
                            case 16:
                                MapsApi.Companion.setUp$lambda$21$lambda$20(mapsApi, obj, reply);
                                break;
                            case 17:
                                MapsApi.Companion.setUp$lambda$3$lambda$2(mapsApi, obj, reply);
                                break;
                            case IWLAN_VALUE:
                                MapsApi.Companion.setUp$lambda$23$lambda$22(mapsApi, obj, reply);
                                break;
                            case LTE_CA_VALUE:
                                MapsApi.Companion.setUp$lambda$25$lambda$24(mapsApi, obj, reply);
                                break;
                            case 20:
                                MapsApi.Companion.setUp$lambda$27$lambda$26(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_21 /* 21 */:
                                MapsApi.Companion.setUp$lambda$29$lambda$28(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_22 /* 22 */:
                                MapsApi.Companion.setUp$lambda$31$lambda$30(mapsApi, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$33$lambda$32(mapsApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateHeatmaps", concat), getCodec());
            if (mapsApi != null) {
                final int i8 = 10;
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i8) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$35$lambda$34(mapsApi, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$37$lambda$36(mapsApi, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$39$lambda$38(mapsApi, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$41$lambda$40(mapsApi, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$5$lambda$4(mapsApi, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$43$lambda$42(mapsApi, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$45$lambda$44(mapsApi, obj, reply);
                                break;
                            case 7:
                                MapsApi.Companion.setUp$lambda$47$lambda$46(mapsApi, obj, reply);
                                break;
                            case 8:
                                MapsApi.Companion.setUp$lambda$50$lambda$49(mapsApi, obj, reply);
                                break;
                            case 9:
                                MapsApi.Companion.setUp$lambda$7$lambda$6(mapsApi, obj, reply);
                                break;
                            case 10:
                                MapsApi.Companion.setUp$lambda$9$lambda$8(mapsApi, obj, reply);
                                break;
                            case 11:
                                MapsApi.Companion.setUp$lambda$11$lambda$10(mapsApi, obj, reply);
                                break;
                            case 12:
                                MapsApi.Companion.setUp$lambda$13$lambda$12(mapsApi, obj, reply);
                                break;
                            case 13:
                                MapsApi.Companion.setUp$lambda$15$lambda$14(mapsApi, obj, reply);
                                break;
                            case 14:
                                MapsApi.Companion.setUp$lambda$17$lambda$16(mapsApi, obj, reply);
                                break;
                            case 15:
                                MapsApi.Companion.setUp$lambda$19$lambda$18(mapsApi, obj, reply);
                                break;
                            case 16:
                                MapsApi.Companion.setUp$lambda$21$lambda$20(mapsApi, obj, reply);
                                break;
                            case 17:
                                MapsApi.Companion.setUp$lambda$3$lambda$2(mapsApi, obj, reply);
                                break;
                            case IWLAN_VALUE:
                                MapsApi.Companion.setUp$lambda$23$lambda$22(mapsApi, obj, reply);
                                break;
                            case LTE_CA_VALUE:
                                MapsApi.Companion.setUp$lambda$25$lambda$24(mapsApi, obj, reply);
                                break;
                            case 20:
                                MapsApi.Companion.setUp$lambda$27$lambda$26(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_21 /* 21 */:
                                MapsApi.Companion.setUp$lambda$29$lambda$28(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_22 /* 22 */:
                                MapsApi.Companion.setUp$lambda$31$lambda$30(mapsApi, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$33$lambda$32(mapsApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateClusterManagers", concat), getCodec());
            if (mapsApi != null) {
                final int i9 = 11;
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i9) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$35$lambda$34(mapsApi, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$37$lambda$36(mapsApi, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$39$lambda$38(mapsApi, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$41$lambda$40(mapsApi, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$5$lambda$4(mapsApi, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$43$lambda$42(mapsApi, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$45$lambda$44(mapsApi, obj, reply);
                                break;
                            case 7:
                                MapsApi.Companion.setUp$lambda$47$lambda$46(mapsApi, obj, reply);
                                break;
                            case 8:
                                MapsApi.Companion.setUp$lambda$50$lambda$49(mapsApi, obj, reply);
                                break;
                            case 9:
                                MapsApi.Companion.setUp$lambda$7$lambda$6(mapsApi, obj, reply);
                                break;
                            case 10:
                                MapsApi.Companion.setUp$lambda$9$lambda$8(mapsApi, obj, reply);
                                break;
                            case 11:
                                MapsApi.Companion.setUp$lambda$11$lambda$10(mapsApi, obj, reply);
                                break;
                            case 12:
                                MapsApi.Companion.setUp$lambda$13$lambda$12(mapsApi, obj, reply);
                                break;
                            case 13:
                                MapsApi.Companion.setUp$lambda$15$lambda$14(mapsApi, obj, reply);
                                break;
                            case 14:
                                MapsApi.Companion.setUp$lambda$17$lambda$16(mapsApi, obj, reply);
                                break;
                            case 15:
                                MapsApi.Companion.setUp$lambda$19$lambda$18(mapsApi, obj, reply);
                                break;
                            case 16:
                                MapsApi.Companion.setUp$lambda$21$lambda$20(mapsApi, obj, reply);
                                break;
                            case 17:
                                MapsApi.Companion.setUp$lambda$3$lambda$2(mapsApi, obj, reply);
                                break;
                            case IWLAN_VALUE:
                                MapsApi.Companion.setUp$lambda$23$lambda$22(mapsApi, obj, reply);
                                break;
                            case LTE_CA_VALUE:
                                MapsApi.Companion.setUp$lambda$25$lambda$24(mapsApi, obj, reply);
                                break;
                            case 20:
                                MapsApi.Companion.setUp$lambda$27$lambda$26(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_21 /* 21 */:
                                MapsApi.Companion.setUp$lambda$29$lambda$28(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_22 /* 22 */:
                                MapsApi.Companion.setUp$lambda$31$lambda$30(mapsApi, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$33$lambda$32(mapsApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel5.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateMarkers", concat), getCodec());
            if (mapsApi != null) {
                final int i10 = 12;
                basicMessageChannel6.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i10) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$35$lambda$34(mapsApi, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$37$lambda$36(mapsApi, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$39$lambda$38(mapsApi, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$41$lambda$40(mapsApi, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$5$lambda$4(mapsApi, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$43$lambda$42(mapsApi, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$45$lambda$44(mapsApi, obj, reply);
                                break;
                            case 7:
                                MapsApi.Companion.setUp$lambda$47$lambda$46(mapsApi, obj, reply);
                                break;
                            case 8:
                                MapsApi.Companion.setUp$lambda$50$lambda$49(mapsApi, obj, reply);
                                break;
                            case 9:
                                MapsApi.Companion.setUp$lambda$7$lambda$6(mapsApi, obj, reply);
                                break;
                            case 10:
                                MapsApi.Companion.setUp$lambda$9$lambda$8(mapsApi, obj, reply);
                                break;
                            case 11:
                                MapsApi.Companion.setUp$lambda$11$lambda$10(mapsApi, obj, reply);
                                break;
                            case 12:
                                MapsApi.Companion.setUp$lambda$13$lambda$12(mapsApi, obj, reply);
                                break;
                            case 13:
                                MapsApi.Companion.setUp$lambda$15$lambda$14(mapsApi, obj, reply);
                                break;
                            case 14:
                                MapsApi.Companion.setUp$lambda$17$lambda$16(mapsApi, obj, reply);
                                break;
                            case 15:
                                MapsApi.Companion.setUp$lambda$19$lambda$18(mapsApi, obj, reply);
                                break;
                            case 16:
                                MapsApi.Companion.setUp$lambda$21$lambda$20(mapsApi, obj, reply);
                                break;
                            case 17:
                                MapsApi.Companion.setUp$lambda$3$lambda$2(mapsApi, obj, reply);
                                break;
                            case IWLAN_VALUE:
                                MapsApi.Companion.setUp$lambda$23$lambda$22(mapsApi, obj, reply);
                                break;
                            case LTE_CA_VALUE:
                                MapsApi.Companion.setUp$lambda$25$lambda$24(mapsApi, obj, reply);
                                break;
                            case 20:
                                MapsApi.Companion.setUp$lambda$27$lambda$26(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_21 /* 21 */:
                                MapsApi.Companion.setUp$lambda$29$lambda$28(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_22 /* 22 */:
                                MapsApi.Companion.setUp$lambda$31$lambda$30(mapsApi, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$33$lambda$32(mapsApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel6.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updatePolygons", concat), getCodec());
            if (mapsApi != null) {
                final int i11 = 13;
                basicMessageChannel7.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i11) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$35$lambda$34(mapsApi, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$37$lambda$36(mapsApi, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$39$lambda$38(mapsApi, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$41$lambda$40(mapsApi, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$5$lambda$4(mapsApi, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$43$lambda$42(mapsApi, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$45$lambda$44(mapsApi, obj, reply);
                                break;
                            case 7:
                                MapsApi.Companion.setUp$lambda$47$lambda$46(mapsApi, obj, reply);
                                break;
                            case 8:
                                MapsApi.Companion.setUp$lambda$50$lambda$49(mapsApi, obj, reply);
                                break;
                            case 9:
                                MapsApi.Companion.setUp$lambda$7$lambda$6(mapsApi, obj, reply);
                                break;
                            case 10:
                                MapsApi.Companion.setUp$lambda$9$lambda$8(mapsApi, obj, reply);
                                break;
                            case 11:
                                MapsApi.Companion.setUp$lambda$11$lambda$10(mapsApi, obj, reply);
                                break;
                            case 12:
                                MapsApi.Companion.setUp$lambda$13$lambda$12(mapsApi, obj, reply);
                                break;
                            case 13:
                                MapsApi.Companion.setUp$lambda$15$lambda$14(mapsApi, obj, reply);
                                break;
                            case 14:
                                MapsApi.Companion.setUp$lambda$17$lambda$16(mapsApi, obj, reply);
                                break;
                            case 15:
                                MapsApi.Companion.setUp$lambda$19$lambda$18(mapsApi, obj, reply);
                                break;
                            case 16:
                                MapsApi.Companion.setUp$lambda$21$lambda$20(mapsApi, obj, reply);
                                break;
                            case 17:
                                MapsApi.Companion.setUp$lambda$3$lambda$2(mapsApi, obj, reply);
                                break;
                            case IWLAN_VALUE:
                                MapsApi.Companion.setUp$lambda$23$lambda$22(mapsApi, obj, reply);
                                break;
                            case LTE_CA_VALUE:
                                MapsApi.Companion.setUp$lambda$25$lambda$24(mapsApi, obj, reply);
                                break;
                            case 20:
                                MapsApi.Companion.setUp$lambda$27$lambda$26(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_21 /* 21 */:
                                MapsApi.Companion.setUp$lambda$29$lambda$28(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_22 /* 22 */:
                                MapsApi.Companion.setUp$lambda$31$lambda$30(mapsApi, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$33$lambda$32(mapsApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel7.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updatePolylines", concat), getCodec());
            if (mapsApi != null) {
                final int i12 = 14;
                basicMessageChannel8.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i12) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$35$lambda$34(mapsApi, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$37$lambda$36(mapsApi, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$39$lambda$38(mapsApi, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$41$lambda$40(mapsApi, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$5$lambda$4(mapsApi, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$43$lambda$42(mapsApi, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$45$lambda$44(mapsApi, obj, reply);
                                break;
                            case 7:
                                MapsApi.Companion.setUp$lambda$47$lambda$46(mapsApi, obj, reply);
                                break;
                            case 8:
                                MapsApi.Companion.setUp$lambda$50$lambda$49(mapsApi, obj, reply);
                                break;
                            case 9:
                                MapsApi.Companion.setUp$lambda$7$lambda$6(mapsApi, obj, reply);
                                break;
                            case 10:
                                MapsApi.Companion.setUp$lambda$9$lambda$8(mapsApi, obj, reply);
                                break;
                            case 11:
                                MapsApi.Companion.setUp$lambda$11$lambda$10(mapsApi, obj, reply);
                                break;
                            case 12:
                                MapsApi.Companion.setUp$lambda$13$lambda$12(mapsApi, obj, reply);
                                break;
                            case 13:
                                MapsApi.Companion.setUp$lambda$15$lambda$14(mapsApi, obj, reply);
                                break;
                            case 14:
                                MapsApi.Companion.setUp$lambda$17$lambda$16(mapsApi, obj, reply);
                                break;
                            case 15:
                                MapsApi.Companion.setUp$lambda$19$lambda$18(mapsApi, obj, reply);
                                break;
                            case 16:
                                MapsApi.Companion.setUp$lambda$21$lambda$20(mapsApi, obj, reply);
                                break;
                            case 17:
                                MapsApi.Companion.setUp$lambda$3$lambda$2(mapsApi, obj, reply);
                                break;
                            case IWLAN_VALUE:
                                MapsApi.Companion.setUp$lambda$23$lambda$22(mapsApi, obj, reply);
                                break;
                            case LTE_CA_VALUE:
                                MapsApi.Companion.setUp$lambda$25$lambda$24(mapsApi, obj, reply);
                                break;
                            case 20:
                                MapsApi.Companion.setUp$lambda$27$lambda$26(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_21 /* 21 */:
                                MapsApi.Companion.setUp$lambda$29$lambda$28(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_22 /* 22 */:
                                MapsApi.Companion.setUp$lambda$31$lambda$30(mapsApi, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$33$lambda$32(mapsApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel8.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateTileOverlays", concat), getCodec());
            if (mapsApi != null) {
                final int i13 = 15;
                basicMessageChannel9.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i13) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$35$lambda$34(mapsApi, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$37$lambda$36(mapsApi, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$39$lambda$38(mapsApi, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$41$lambda$40(mapsApi, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$5$lambda$4(mapsApi, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$43$lambda$42(mapsApi, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$45$lambda$44(mapsApi, obj, reply);
                                break;
                            case 7:
                                MapsApi.Companion.setUp$lambda$47$lambda$46(mapsApi, obj, reply);
                                break;
                            case 8:
                                MapsApi.Companion.setUp$lambda$50$lambda$49(mapsApi, obj, reply);
                                break;
                            case 9:
                                MapsApi.Companion.setUp$lambda$7$lambda$6(mapsApi, obj, reply);
                                break;
                            case 10:
                                MapsApi.Companion.setUp$lambda$9$lambda$8(mapsApi, obj, reply);
                                break;
                            case 11:
                                MapsApi.Companion.setUp$lambda$11$lambda$10(mapsApi, obj, reply);
                                break;
                            case 12:
                                MapsApi.Companion.setUp$lambda$13$lambda$12(mapsApi, obj, reply);
                                break;
                            case 13:
                                MapsApi.Companion.setUp$lambda$15$lambda$14(mapsApi, obj, reply);
                                break;
                            case 14:
                                MapsApi.Companion.setUp$lambda$17$lambda$16(mapsApi, obj, reply);
                                break;
                            case 15:
                                MapsApi.Companion.setUp$lambda$19$lambda$18(mapsApi, obj, reply);
                                break;
                            case 16:
                                MapsApi.Companion.setUp$lambda$21$lambda$20(mapsApi, obj, reply);
                                break;
                            case 17:
                                MapsApi.Companion.setUp$lambda$3$lambda$2(mapsApi, obj, reply);
                                break;
                            case IWLAN_VALUE:
                                MapsApi.Companion.setUp$lambda$23$lambda$22(mapsApi, obj, reply);
                                break;
                            case LTE_CA_VALUE:
                                MapsApi.Companion.setUp$lambda$25$lambda$24(mapsApi, obj, reply);
                                break;
                            case 20:
                                MapsApi.Companion.setUp$lambda$27$lambda$26(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_21 /* 21 */:
                                MapsApi.Companion.setUp$lambda$29$lambda$28(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_22 /* 22 */:
                                MapsApi.Companion.setUp$lambda$31$lambda$30(mapsApi, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$33$lambda$32(mapsApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel9.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel10 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateGroundOverlays", concat), getCodec());
            if (mapsApi != null) {
                final int i14 = 16;
                basicMessageChannel10.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i14) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$35$lambda$34(mapsApi, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$37$lambda$36(mapsApi, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$39$lambda$38(mapsApi, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$41$lambda$40(mapsApi, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$5$lambda$4(mapsApi, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$43$lambda$42(mapsApi, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$45$lambda$44(mapsApi, obj, reply);
                                break;
                            case 7:
                                MapsApi.Companion.setUp$lambda$47$lambda$46(mapsApi, obj, reply);
                                break;
                            case 8:
                                MapsApi.Companion.setUp$lambda$50$lambda$49(mapsApi, obj, reply);
                                break;
                            case 9:
                                MapsApi.Companion.setUp$lambda$7$lambda$6(mapsApi, obj, reply);
                                break;
                            case 10:
                                MapsApi.Companion.setUp$lambda$9$lambda$8(mapsApi, obj, reply);
                                break;
                            case 11:
                                MapsApi.Companion.setUp$lambda$11$lambda$10(mapsApi, obj, reply);
                                break;
                            case 12:
                                MapsApi.Companion.setUp$lambda$13$lambda$12(mapsApi, obj, reply);
                                break;
                            case 13:
                                MapsApi.Companion.setUp$lambda$15$lambda$14(mapsApi, obj, reply);
                                break;
                            case 14:
                                MapsApi.Companion.setUp$lambda$17$lambda$16(mapsApi, obj, reply);
                                break;
                            case 15:
                                MapsApi.Companion.setUp$lambda$19$lambda$18(mapsApi, obj, reply);
                                break;
                            case 16:
                                MapsApi.Companion.setUp$lambda$21$lambda$20(mapsApi, obj, reply);
                                break;
                            case 17:
                                MapsApi.Companion.setUp$lambda$3$lambda$2(mapsApi, obj, reply);
                                break;
                            case IWLAN_VALUE:
                                MapsApi.Companion.setUp$lambda$23$lambda$22(mapsApi, obj, reply);
                                break;
                            case LTE_CA_VALUE:
                                MapsApi.Companion.setUp$lambda$25$lambda$24(mapsApi, obj, reply);
                                break;
                            case 20:
                                MapsApi.Companion.setUp$lambda$27$lambda$26(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_21 /* 21 */:
                                MapsApi.Companion.setUp$lambda$29$lambda$28(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_22 /* 22 */:
                                MapsApi.Companion.setUp$lambda$31$lambda$30(mapsApi, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$33$lambda$32(mapsApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel10.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel11 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.getScreenCoordinate", concat), getCodec());
            if (mapsApi != null) {
                final int i15 = 18;
                basicMessageChannel11.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i15) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$35$lambda$34(mapsApi, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$37$lambda$36(mapsApi, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$39$lambda$38(mapsApi, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$41$lambda$40(mapsApi, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$5$lambda$4(mapsApi, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$43$lambda$42(mapsApi, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$45$lambda$44(mapsApi, obj, reply);
                                break;
                            case 7:
                                MapsApi.Companion.setUp$lambda$47$lambda$46(mapsApi, obj, reply);
                                break;
                            case 8:
                                MapsApi.Companion.setUp$lambda$50$lambda$49(mapsApi, obj, reply);
                                break;
                            case 9:
                                MapsApi.Companion.setUp$lambda$7$lambda$6(mapsApi, obj, reply);
                                break;
                            case 10:
                                MapsApi.Companion.setUp$lambda$9$lambda$8(mapsApi, obj, reply);
                                break;
                            case 11:
                                MapsApi.Companion.setUp$lambda$11$lambda$10(mapsApi, obj, reply);
                                break;
                            case 12:
                                MapsApi.Companion.setUp$lambda$13$lambda$12(mapsApi, obj, reply);
                                break;
                            case 13:
                                MapsApi.Companion.setUp$lambda$15$lambda$14(mapsApi, obj, reply);
                                break;
                            case 14:
                                MapsApi.Companion.setUp$lambda$17$lambda$16(mapsApi, obj, reply);
                                break;
                            case 15:
                                MapsApi.Companion.setUp$lambda$19$lambda$18(mapsApi, obj, reply);
                                break;
                            case 16:
                                MapsApi.Companion.setUp$lambda$21$lambda$20(mapsApi, obj, reply);
                                break;
                            case 17:
                                MapsApi.Companion.setUp$lambda$3$lambda$2(mapsApi, obj, reply);
                                break;
                            case IWLAN_VALUE:
                                MapsApi.Companion.setUp$lambda$23$lambda$22(mapsApi, obj, reply);
                                break;
                            case LTE_CA_VALUE:
                                MapsApi.Companion.setUp$lambda$25$lambda$24(mapsApi, obj, reply);
                                break;
                            case 20:
                                MapsApi.Companion.setUp$lambda$27$lambda$26(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_21 /* 21 */:
                                MapsApi.Companion.setUp$lambda$29$lambda$28(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_22 /* 22 */:
                                MapsApi.Companion.setUp$lambda$31$lambda$30(mapsApi, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$33$lambda$32(mapsApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel11.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel12 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.getLatLng", concat), getCodec());
            if (mapsApi != null) {
                final int i16 = 19;
                basicMessageChannel12.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i16) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$35$lambda$34(mapsApi, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$37$lambda$36(mapsApi, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$39$lambda$38(mapsApi, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$41$lambda$40(mapsApi, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$5$lambda$4(mapsApi, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$43$lambda$42(mapsApi, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$45$lambda$44(mapsApi, obj, reply);
                                break;
                            case 7:
                                MapsApi.Companion.setUp$lambda$47$lambda$46(mapsApi, obj, reply);
                                break;
                            case 8:
                                MapsApi.Companion.setUp$lambda$50$lambda$49(mapsApi, obj, reply);
                                break;
                            case 9:
                                MapsApi.Companion.setUp$lambda$7$lambda$6(mapsApi, obj, reply);
                                break;
                            case 10:
                                MapsApi.Companion.setUp$lambda$9$lambda$8(mapsApi, obj, reply);
                                break;
                            case 11:
                                MapsApi.Companion.setUp$lambda$11$lambda$10(mapsApi, obj, reply);
                                break;
                            case 12:
                                MapsApi.Companion.setUp$lambda$13$lambda$12(mapsApi, obj, reply);
                                break;
                            case 13:
                                MapsApi.Companion.setUp$lambda$15$lambda$14(mapsApi, obj, reply);
                                break;
                            case 14:
                                MapsApi.Companion.setUp$lambda$17$lambda$16(mapsApi, obj, reply);
                                break;
                            case 15:
                                MapsApi.Companion.setUp$lambda$19$lambda$18(mapsApi, obj, reply);
                                break;
                            case 16:
                                MapsApi.Companion.setUp$lambda$21$lambda$20(mapsApi, obj, reply);
                                break;
                            case 17:
                                MapsApi.Companion.setUp$lambda$3$lambda$2(mapsApi, obj, reply);
                                break;
                            case IWLAN_VALUE:
                                MapsApi.Companion.setUp$lambda$23$lambda$22(mapsApi, obj, reply);
                                break;
                            case LTE_CA_VALUE:
                                MapsApi.Companion.setUp$lambda$25$lambda$24(mapsApi, obj, reply);
                                break;
                            case 20:
                                MapsApi.Companion.setUp$lambda$27$lambda$26(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_21 /* 21 */:
                                MapsApi.Companion.setUp$lambda$29$lambda$28(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_22 /* 22 */:
                                MapsApi.Companion.setUp$lambda$31$lambda$30(mapsApi, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$33$lambda$32(mapsApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel12.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel13 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.getVisibleRegion", concat), getCodec());
            if (mapsApi != null) {
                final int i17 = 20;
                basicMessageChannel13.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i17) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$35$lambda$34(mapsApi, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$37$lambda$36(mapsApi, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$39$lambda$38(mapsApi, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$41$lambda$40(mapsApi, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$5$lambda$4(mapsApi, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$43$lambda$42(mapsApi, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$45$lambda$44(mapsApi, obj, reply);
                                break;
                            case 7:
                                MapsApi.Companion.setUp$lambda$47$lambda$46(mapsApi, obj, reply);
                                break;
                            case 8:
                                MapsApi.Companion.setUp$lambda$50$lambda$49(mapsApi, obj, reply);
                                break;
                            case 9:
                                MapsApi.Companion.setUp$lambda$7$lambda$6(mapsApi, obj, reply);
                                break;
                            case 10:
                                MapsApi.Companion.setUp$lambda$9$lambda$8(mapsApi, obj, reply);
                                break;
                            case 11:
                                MapsApi.Companion.setUp$lambda$11$lambda$10(mapsApi, obj, reply);
                                break;
                            case 12:
                                MapsApi.Companion.setUp$lambda$13$lambda$12(mapsApi, obj, reply);
                                break;
                            case 13:
                                MapsApi.Companion.setUp$lambda$15$lambda$14(mapsApi, obj, reply);
                                break;
                            case 14:
                                MapsApi.Companion.setUp$lambda$17$lambda$16(mapsApi, obj, reply);
                                break;
                            case 15:
                                MapsApi.Companion.setUp$lambda$19$lambda$18(mapsApi, obj, reply);
                                break;
                            case 16:
                                MapsApi.Companion.setUp$lambda$21$lambda$20(mapsApi, obj, reply);
                                break;
                            case 17:
                                MapsApi.Companion.setUp$lambda$3$lambda$2(mapsApi, obj, reply);
                                break;
                            case IWLAN_VALUE:
                                MapsApi.Companion.setUp$lambda$23$lambda$22(mapsApi, obj, reply);
                                break;
                            case LTE_CA_VALUE:
                                MapsApi.Companion.setUp$lambda$25$lambda$24(mapsApi, obj, reply);
                                break;
                            case 20:
                                MapsApi.Companion.setUp$lambda$27$lambda$26(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_21 /* 21 */:
                                MapsApi.Companion.setUp$lambda$29$lambda$28(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_22 /* 22 */:
                                MapsApi.Companion.setUp$lambda$31$lambda$30(mapsApi, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$33$lambda$32(mapsApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel13.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel14 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.moveCamera", concat), getCodec());
            if (mapsApi != null) {
                final int i18 = 21;
                basicMessageChannel14.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i18) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$35$lambda$34(mapsApi, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$37$lambda$36(mapsApi, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$39$lambda$38(mapsApi, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$41$lambda$40(mapsApi, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$5$lambda$4(mapsApi, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$43$lambda$42(mapsApi, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$45$lambda$44(mapsApi, obj, reply);
                                break;
                            case 7:
                                MapsApi.Companion.setUp$lambda$47$lambda$46(mapsApi, obj, reply);
                                break;
                            case 8:
                                MapsApi.Companion.setUp$lambda$50$lambda$49(mapsApi, obj, reply);
                                break;
                            case 9:
                                MapsApi.Companion.setUp$lambda$7$lambda$6(mapsApi, obj, reply);
                                break;
                            case 10:
                                MapsApi.Companion.setUp$lambda$9$lambda$8(mapsApi, obj, reply);
                                break;
                            case 11:
                                MapsApi.Companion.setUp$lambda$11$lambda$10(mapsApi, obj, reply);
                                break;
                            case 12:
                                MapsApi.Companion.setUp$lambda$13$lambda$12(mapsApi, obj, reply);
                                break;
                            case 13:
                                MapsApi.Companion.setUp$lambda$15$lambda$14(mapsApi, obj, reply);
                                break;
                            case 14:
                                MapsApi.Companion.setUp$lambda$17$lambda$16(mapsApi, obj, reply);
                                break;
                            case 15:
                                MapsApi.Companion.setUp$lambda$19$lambda$18(mapsApi, obj, reply);
                                break;
                            case 16:
                                MapsApi.Companion.setUp$lambda$21$lambda$20(mapsApi, obj, reply);
                                break;
                            case 17:
                                MapsApi.Companion.setUp$lambda$3$lambda$2(mapsApi, obj, reply);
                                break;
                            case IWLAN_VALUE:
                                MapsApi.Companion.setUp$lambda$23$lambda$22(mapsApi, obj, reply);
                                break;
                            case LTE_CA_VALUE:
                                MapsApi.Companion.setUp$lambda$25$lambda$24(mapsApi, obj, reply);
                                break;
                            case 20:
                                MapsApi.Companion.setUp$lambda$27$lambda$26(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_21 /* 21 */:
                                MapsApi.Companion.setUp$lambda$29$lambda$28(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_22 /* 22 */:
                                MapsApi.Companion.setUp$lambda$31$lambda$30(mapsApi, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$33$lambda$32(mapsApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel14.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel15 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.animateCamera", concat), getCodec());
            if (mapsApi != null) {
                final int i19 = 22;
                basicMessageChannel15.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i19) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$35$lambda$34(mapsApi, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$37$lambda$36(mapsApi, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$39$lambda$38(mapsApi, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$41$lambda$40(mapsApi, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$5$lambda$4(mapsApi, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$43$lambda$42(mapsApi, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$45$lambda$44(mapsApi, obj, reply);
                                break;
                            case 7:
                                MapsApi.Companion.setUp$lambda$47$lambda$46(mapsApi, obj, reply);
                                break;
                            case 8:
                                MapsApi.Companion.setUp$lambda$50$lambda$49(mapsApi, obj, reply);
                                break;
                            case 9:
                                MapsApi.Companion.setUp$lambda$7$lambda$6(mapsApi, obj, reply);
                                break;
                            case 10:
                                MapsApi.Companion.setUp$lambda$9$lambda$8(mapsApi, obj, reply);
                                break;
                            case 11:
                                MapsApi.Companion.setUp$lambda$11$lambda$10(mapsApi, obj, reply);
                                break;
                            case 12:
                                MapsApi.Companion.setUp$lambda$13$lambda$12(mapsApi, obj, reply);
                                break;
                            case 13:
                                MapsApi.Companion.setUp$lambda$15$lambda$14(mapsApi, obj, reply);
                                break;
                            case 14:
                                MapsApi.Companion.setUp$lambda$17$lambda$16(mapsApi, obj, reply);
                                break;
                            case 15:
                                MapsApi.Companion.setUp$lambda$19$lambda$18(mapsApi, obj, reply);
                                break;
                            case 16:
                                MapsApi.Companion.setUp$lambda$21$lambda$20(mapsApi, obj, reply);
                                break;
                            case 17:
                                MapsApi.Companion.setUp$lambda$3$lambda$2(mapsApi, obj, reply);
                                break;
                            case IWLAN_VALUE:
                                MapsApi.Companion.setUp$lambda$23$lambda$22(mapsApi, obj, reply);
                                break;
                            case LTE_CA_VALUE:
                                MapsApi.Companion.setUp$lambda$25$lambda$24(mapsApi, obj, reply);
                                break;
                            case 20:
                                MapsApi.Companion.setUp$lambda$27$lambda$26(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_21 /* 21 */:
                                MapsApi.Companion.setUp$lambda$29$lambda$28(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_22 /* 22 */:
                                MapsApi.Companion.setUp$lambda$31$lambda$30(mapsApi, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$33$lambda$32(mapsApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel15.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel16 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.getZoomLevel", concat), getCodec());
            if (mapsApi != null) {
                final int i20 = 23;
                basicMessageChannel16.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i20) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$35$lambda$34(mapsApi, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$37$lambda$36(mapsApi, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$39$lambda$38(mapsApi, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$41$lambda$40(mapsApi, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$5$lambda$4(mapsApi, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$43$lambda$42(mapsApi, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$45$lambda$44(mapsApi, obj, reply);
                                break;
                            case 7:
                                MapsApi.Companion.setUp$lambda$47$lambda$46(mapsApi, obj, reply);
                                break;
                            case 8:
                                MapsApi.Companion.setUp$lambda$50$lambda$49(mapsApi, obj, reply);
                                break;
                            case 9:
                                MapsApi.Companion.setUp$lambda$7$lambda$6(mapsApi, obj, reply);
                                break;
                            case 10:
                                MapsApi.Companion.setUp$lambda$9$lambda$8(mapsApi, obj, reply);
                                break;
                            case 11:
                                MapsApi.Companion.setUp$lambda$11$lambda$10(mapsApi, obj, reply);
                                break;
                            case 12:
                                MapsApi.Companion.setUp$lambda$13$lambda$12(mapsApi, obj, reply);
                                break;
                            case 13:
                                MapsApi.Companion.setUp$lambda$15$lambda$14(mapsApi, obj, reply);
                                break;
                            case 14:
                                MapsApi.Companion.setUp$lambda$17$lambda$16(mapsApi, obj, reply);
                                break;
                            case 15:
                                MapsApi.Companion.setUp$lambda$19$lambda$18(mapsApi, obj, reply);
                                break;
                            case 16:
                                MapsApi.Companion.setUp$lambda$21$lambda$20(mapsApi, obj, reply);
                                break;
                            case 17:
                                MapsApi.Companion.setUp$lambda$3$lambda$2(mapsApi, obj, reply);
                                break;
                            case IWLAN_VALUE:
                                MapsApi.Companion.setUp$lambda$23$lambda$22(mapsApi, obj, reply);
                                break;
                            case LTE_CA_VALUE:
                                MapsApi.Companion.setUp$lambda$25$lambda$24(mapsApi, obj, reply);
                                break;
                            case 20:
                                MapsApi.Companion.setUp$lambda$27$lambda$26(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_21 /* 21 */:
                                MapsApi.Companion.setUp$lambda$29$lambda$28(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_22 /* 22 */:
                                MapsApi.Companion.setUp$lambda$31$lambda$30(mapsApi, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$33$lambda$32(mapsApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel16.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel17 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.showInfoWindow", concat), getCodec());
            if (mapsApi != null) {
                final int i21 = 0;
                basicMessageChannel17.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i21) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$35$lambda$34(mapsApi, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$37$lambda$36(mapsApi, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$39$lambda$38(mapsApi, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$41$lambda$40(mapsApi, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$5$lambda$4(mapsApi, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$43$lambda$42(mapsApi, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$45$lambda$44(mapsApi, obj, reply);
                                break;
                            case 7:
                                MapsApi.Companion.setUp$lambda$47$lambda$46(mapsApi, obj, reply);
                                break;
                            case 8:
                                MapsApi.Companion.setUp$lambda$50$lambda$49(mapsApi, obj, reply);
                                break;
                            case 9:
                                MapsApi.Companion.setUp$lambda$7$lambda$6(mapsApi, obj, reply);
                                break;
                            case 10:
                                MapsApi.Companion.setUp$lambda$9$lambda$8(mapsApi, obj, reply);
                                break;
                            case 11:
                                MapsApi.Companion.setUp$lambda$11$lambda$10(mapsApi, obj, reply);
                                break;
                            case 12:
                                MapsApi.Companion.setUp$lambda$13$lambda$12(mapsApi, obj, reply);
                                break;
                            case 13:
                                MapsApi.Companion.setUp$lambda$15$lambda$14(mapsApi, obj, reply);
                                break;
                            case 14:
                                MapsApi.Companion.setUp$lambda$17$lambda$16(mapsApi, obj, reply);
                                break;
                            case 15:
                                MapsApi.Companion.setUp$lambda$19$lambda$18(mapsApi, obj, reply);
                                break;
                            case 16:
                                MapsApi.Companion.setUp$lambda$21$lambda$20(mapsApi, obj, reply);
                                break;
                            case 17:
                                MapsApi.Companion.setUp$lambda$3$lambda$2(mapsApi, obj, reply);
                                break;
                            case IWLAN_VALUE:
                                MapsApi.Companion.setUp$lambda$23$lambda$22(mapsApi, obj, reply);
                                break;
                            case LTE_CA_VALUE:
                                MapsApi.Companion.setUp$lambda$25$lambda$24(mapsApi, obj, reply);
                                break;
                            case 20:
                                MapsApi.Companion.setUp$lambda$27$lambda$26(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_21 /* 21 */:
                                MapsApi.Companion.setUp$lambda$29$lambda$28(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_22 /* 22 */:
                                MapsApi.Companion.setUp$lambda$31$lambda$30(mapsApi, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$33$lambda$32(mapsApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel17.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel18 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.hideInfoWindow", concat), getCodec());
            if (mapsApi != null) {
                final int i22 = 1;
                basicMessageChannel18.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i22) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$35$lambda$34(mapsApi, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$37$lambda$36(mapsApi, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$39$lambda$38(mapsApi, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$41$lambda$40(mapsApi, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$5$lambda$4(mapsApi, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$43$lambda$42(mapsApi, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$45$lambda$44(mapsApi, obj, reply);
                                break;
                            case 7:
                                MapsApi.Companion.setUp$lambda$47$lambda$46(mapsApi, obj, reply);
                                break;
                            case 8:
                                MapsApi.Companion.setUp$lambda$50$lambda$49(mapsApi, obj, reply);
                                break;
                            case 9:
                                MapsApi.Companion.setUp$lambda$7$lambda$6(mapsApi, obj, reply);
                                break;
                            case 10:
                                MapsApi.Companion.setUp$lambda$9$lambda$8(mapsApi, obj, reply);
                                break;
                            case 11:
                                MapsApi.Companion.setUp$lambda$11$lambda$10(mapsApi, obj, reply);
                                break;
                            case 12:
                                MapsApi.Companion.setUp$lambda$13$lambda$12(mapsApi, obj, reply);
                                break;
                            case 13:
                                MapsApi.Companion.setUp$lambda$15$lambda$14(mapsApi, obj, reply);
                                break;
                            case 14:
                                MapsApi.Companion.setUp$lambda$17$lambda$16(mapsApi, obj, reply);
                                break;
                            case 15:
                                MapsApi.Companion.setUp$lambda$19$lambda$18(mapsApi, obj, reply);
                                break;
                            case 16:
                                MapsApi.Companion.setUp$lambda$21$lambda$20(mapsApi, obj, reply);
                                break;
                            case 17:
                                MapsApi.Companion.setUp$lambda$3$lambda$2(mapsApi, obj, reply);
                                break;
                            case IWLAN_VALUE:
                                MapsApi.Companion.setUp$lambda$23$lambda$22(mapsApi, obj, reply);
                                break;
                            case LTE_CA_VALUE:
                                MapsApi.Companion.setUp$lambda$25$lambda$24(mapsApi, obj, reply);
                                break;
                            case 20:
                                MapsApi.Companion.setUp$lambda$27$lambda$26(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_21 /* 21 */:
                                MapsApi.Companion.setUp$lambda$29$lambda$28(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_22 /* 22 */:
                                MapsApi.Companion.setUp$lambda$31$lambda$30(mapsApi, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$33$lambda$32(mapsApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel18.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel19 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.isInfoWindowShown", concat), getCodec());
            if (mapsApi != null) {
                final int i23 = 2;
                basicMessageChannel19.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i23) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$35$lambda$34(mapsApi, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$37$lambda$36(mapsApi, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$39$lambda$38(mapsApi, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$41$lambda$40(mapsApi, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$5$lambda$4(mapsApi, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$43$lambda$42(mapsApi, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$45$lambda$44(mapsApi, obj, reply);
                                break;
                            case 7:
                                MapsApi.Companion.setUp$lambda$47$lambda$46(mapsApi, obj, reply);
                                break;
                            case 8:
                                MapsApi.Companion.setUp$lambda$50$lambda$49(mapsApi, obj, reply);
                                break;
                            case 9:
                                MapsApi.Companion.setUp$lambda$7$lambda$6(mapsApi, obj, reply);
                                break;
                            case 10:
                                MapsApi.Companion.setUp$lambda$9$lambda$8(mapsApi, obj, reply);
                                break;
                            case 11:
                                MapsApi.Companion.setUp$lambda$11$lambda$10(mapsApi, obj, reply);
                                break;
                            case 12:
                                MapsApi.Companion.setUp$lambda$13$lambda$12(mapsApi, obj, reply);
                                break;
                            case 13:
                                MapsApi.Companion.setUp$lambda$15$lambda$14(mapsApi, obj, reply);
                                break;
                            case 14:
                                MapsApi.Companion.setUp$lambda$17$lambda$16(mapsApi, obj, reply);
                                break;
                            case 15:
                                MapsApi.Companion.setUp$lambda$19$lambda$18(mapsApi, obj, reply);
                                break;
                            case 16:
                                MapsApi.Companion.setUp$lambda$21$lambda$20(mapsApi, obj, reply);
                                break;
                            case 17:
                                MapsApi.Companion.setUp$lambda$3$lambda$2(mapsApi, obj, reply);
                                break;
                            case IWLAN_VALUE:
                                MapsApi.Companion.setUp$lambda$23$lambda$22(mapsApi, obj, reply);
                                break;
                            case LTE_CA_VALUE:
                                MapsApi.Companion.setUp$lambda$25$lambda$24(mapsApi, obj, reply);
                                break;
                            case 20:
                                MapsApi.Companion.setUp$lambda$27$lambda$26(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_21 /* 21 */:
                                MapsApi.Companion.setUp$lambda$29$lambda$28(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_22 /* 22 */:
                                MapsApi.Companion.setUp$lambda$31$lambda$30(mapsApi, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$33$lambda$32(mapsApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel19.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel20 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.setStyle", concat), getCodec());
            if (mapsApi != null) {
                final int i24 = 3;
                basicMessageChannel20.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i24) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$35$lambda$34(mapsApi, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$37$lambda$36(mapsApi, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$39$lambda$38(mapsApi, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$41$lambda$40(mapsApi, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$5$lambda$4(mapsApi, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$43$lambda$42(mapsApi, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$45$lambda$44(mapsApi, obj, reply);
                                break;
                            case 7:
                                MapsApi.Companion.setUp$lambda$47$lambda$46(mapsApi, obj, reply);
                                break;
                            case 8:
                                MapsApi.Companion.setUp$lambda$50$lambda$49(mapsApi, obj, reply);
                                break;
                            case 9:
                                MapsApi.Companion.setUp$lambda$7$lambda$6(mapsApi, obj, reply);
                                break;
                            case 10:
                                MapsApi.Companion.setUp$lambda$9$lambda$8(mapsApi, obj, reply);
                                break;
                            case 11:
                                MapsApi.Companion.setUp$lambda$11$lambda$10(mapsApi, obj, reply);
                                break;
                            case 12:
                                MapsApi.Companion.setUp$lambda$13$lambda$12(mapsApi, obj, reply);
                                break;
                            case 13:
                                MapsApi.Companion.setUp$lambda$15$lambda$14(mapsApi, obj, reply);
                                break;
                            case 14:
                                MapsApi.Companion.setUp$lambda$17$lambda$16(mapsApi, obj, reply);
                                break;
                            case 15:
                                MapsApi.Companion.setUp$lambda$19$lambda$18(mapsApi, obj, reply);
                                break;
                            case 16:
                                MapsApi.Companion.setUp$lambda$21$lambda$20(mapsApi, obj, reply);
                                break;
                            case 17:
                                MapsApi.Companion.setUp$lambda$3$lambda$2(mapsApi, obj, reply);
                                break;
                            case IWLAN_VALUE:
                                MapsApi.Companion.setUp$lambda$23$lambda$22(mapsApi, obj, reply);
                                break;
                            case LTE_CA_VALUE:
                                MapsApi.Companion.setUp$lambda$25$lambda$24(mapsApi, obj, reply);
                                break;
                            case 20:
                                MapsApi.Companion.setUp$lambda$27$lambda$26(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_21 /* 21 */:
                                MapsApi.Companion.setUp$lambda$29$lambda$28(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_22 /* 22 */:
                                MapsApi.Companion.setUp$lambda$31$lambda$30(mapsApi, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$33$lambda$32(mapsApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel20.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel21 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.didLastStyleSucceed", concat), getCodec());
            if (mapsApi != null) {
                final int i25 = 5;
                basicMessageChannel21.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i25) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$35$lambda$34(mapsApi, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$37$lambda$36(mapsApi, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$39$lambda$38(mapsApi, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$41$lambda$40(mapsApi, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$5$lambda$4(mapsApi, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$43$lambda$42(mapsApi, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$45$lambda$44(mapsApi, obj, reply);
                                break;
                            case 7:
                                MapsApi.Companion.setUp$lambda$47$lambda$46(mapsApi, obj, reply);
                                break;
                            case 8:
                                MapsApi.Companion.setUp$lambda$50$lambda$49(mapsApi, obj, reply);
                                break;
                            case 9:
                                MapsApi.Companion.setUp$lambda$7$lambda$6(mapsApi, obj, reply);
                                break;
                            case 10:
                                MapsApi.Companion.setUp$lambda$9$lambda$8(mapsApi, obj, reply);
                                break;
                            case 11:
                                MapsApi.Companion.setUp$lambda$11$lambda$10(mapsApi, obj, reply);
                                break;
                            case 12:
                                MapsApi.Companion.setUp$lambda$13$lambda$12(mapsApi, obj, reply);
                                break;
                            case 13:
                                MapsApi.Companion.setUp$lambda$15$lambda$14(mapsApi, obj, reply);
                                break;
                            case 14:
                                MapsApi.Companion.setUp$lambda$17$lambda$16(mapsApi, obj, reply);
                                break;
                            case 15:
                                MapsApi.Companion.setUp$lambda$19$lambda$18(mapsApi, obj, reply);
                                break;
                            case 16:
                                MapsApi.Companion.setUp$lambda$21$lambda$20(mapsApi, obj, reply);
                                break;
                            case 17:
                                MapsApi.Companion.setUp$lambda$3$lambda$2(mapsApi, obj, reply);
                                break;
                            case IWLAN_VALUE:
                                MapsApi.Companion.setUp$lambda$23$lambda$22(mapsApi, obj, reply);
                                break;
                            case LTE_CA_VALUE:
                                MapsApi.Companion.setUp$lambda$25$lambda$24(mapsApi, obj, reply);
                                break;
                            case 20:
                                MapsApi.Companion.setUp$lambda$27$lambda$26(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_21 /* 21 */:
                                MapsApi.Companion.setUp$lambda$29$lambda$28(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_22 /* 22 */:
                                MapsApi.Companion.setUp$lambda$31$lambda$30(mapsApi, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$33$lambda$32(mapsApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel21.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel22 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.isAdvancedMarkersAvailable", concat), getCodec());
            if (mapsApi != null) {
                final int i26 = 6;
                basicMessageChannel22.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i26) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$35$lambda$34(mapsApi, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$37$lambda$36(mapsApi, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$39$lambda$38(mapsApi, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$41$lambda$40(mapsApi, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$5$lambda$4(mapsApi, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$43$lambda$42(mapsApi, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$45$lambda$44(mapsApi, obj, reply);
                                break;
                            case 7:
                                MapsApi.Companion.setUp$lambda$47$lambda$46(mapsApi, obj, reply);
                                break;
                            case 8:
                                MapsApi.Companion.setUp$lambda$50$lambda$49(mapsApi, obj, reply);
                                break;
                            case 9:
                                MapsApi.Companion.setUp$lambda$7$lambda$6(mapsApi, obj, reply);
                                break;
                            case 10:
                                MapsApi.Companion.setUp$lambda$9$lambda$8(mapsApi, obj, reply);
                                break;
                            case 11:
                                MapsApi.Companion.setUp$lambda$11$lambda$10(mapsApi, obj, reply);
                                break;
                            case 12:
                                MapsApi.Companion.setUp$lambda$13$lambda$12(mapsApi, obj, reply);
                                break;
                            case 13:
                                MapsApi.Companion.setUp$lambda$15$lambda$14(mapsApi, obj, reply);
                                break;
                            case 14:
                                MapsApi.Companion.setUp$lambda$17$lambda$16(mapsApi, obj, reply);
                                break;
                            case 15:
                                MapsApi.Companion.setUp$lambda$19$lambda$18(mapsApi, obj, reply);
                                break;
                            case 16:
                                MapsApi.Companion.setUp$lambda$21$lambda$20(mapsApi, obj, reply);
                                break;
                            case 17:
                                MapsApi.Companion.setUp$lambda$3$lambda$2(mapsApi, obj, reply);
                                break;
                            case IWLAN_VALUE:
                                MapsApi.Companion.setUp$lambda$23$lambda$22(mapsApi, obj, reply);
                                break;
                            case LTE_CA_VALUE:
                                MapsApi.Companion.setUp$lambda$25$lambda$24(mapsApi, obj, reply);
                                break;
                            case 20:
                                MapsApi.Companion.setUp$lambda$27$lambda$26(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_21 /* 21 */:
                                MapsApi.Companion.setUp$lambda$29$lambda$28(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_22 /* 22 */:
                                MapsApi.Companion.setUp$lambda$31$lambda$30(mapsApi, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$33$lambda$32(mapsApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel22.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel23 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.clearTileCache", concat), getCodec());
            if (mapsApi != null) {
                final int i27 = 7;
                basicMessageChannel23.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i27) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$35$lambda$34(mapsApi, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$37$lambda$36(mapsApi, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$39$lambda$38(mapsApi, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$41$lambda$40(mapsApi, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$5$lambda$4(mapsApi, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$43$lambda$42(mapsApi, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$45$lambda$44(mapsApi, obj, reply);
                                break;
                            case 7:
                                MapsApi.Companion.setUp$lambda$47$lambda$46(mapsApi, obj, reply);
                                break;
                            case 8:
                                MapsApi.Companion.setUp$lambda$50$lambda$49(mapsApi, obj, reply);
                                break;
                            case 9:
                                MapsApi.Companion.setUp$lambda$7$lambda$6(mapsApi, obj, reply);
                                break;
                            case 10:
                                MapsApi.Companion.setUp$lambda$9$lambda$8(mapsApi, obj, reply);
                                break;
                            case 11:
                                MapsApi.Companion.setUp$lambda$11$lambda$10(mapsApi, obj, reply);
                                break;
                            case 12:
                                MapsApi.Companion.setUp$lambda$13$lambda$12(mapsApi, obj, reply);
                                break;
                            case 13:
                                MapsApi.Companion.setUp$lambda$15$lambda$14(mapsApi, obj, reply);
                                break;
                            case 14:
                                MapsApi.Companion.setUp$lambda$17$lambda$16(mapsApi, obj, reply);
                                break;
                            case 15:
                                MapsApi.Companion.setUp$lambda$19$lambda$18(mapsApi, obj, reply);
                                break;
                            case 16:
                                MapsApi.Companion.setUp$lambda$21$lambda$20(mapsApi, obj, reply);
                                break;
                            case 17:
                                MapsApi.Companion.setUp$lambda$3$lambda$2(mapsApi, obj, reply);
                                break;
                            case IWLAN_VALUE:
                                MapsApi.Companion.setUp$lambda$23$lambda$22(mapsApi, obj, reply);
                                break;
                            case LTE_CA_VALUE:
                                MapsApi.Companion.setUp$lambda$25$lambda$24(mapsApi, obj, reply);
                                break;
                            case 20:
                                MapsApi.Companion.setUp$lambda$27$lambda$26(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_21 /* 21 */:
                                MapsApi.Companion.setUp$lambda$29$lambda$28(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_22 /* 22 */:
                                MapsApi.Companion.setUp$lambda$31$lambda$30(mapsApi, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$33$lambda$32(mapsApi, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel23.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel24 = new BasicMessageChannel(binaryMessenger, AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.takeSnapshot", concat), getCodec());
            if (mapsApi == null) {
                basicMessageChannel24.setMessageHandler(null);
            } else {
                final int i28 = 8;
                basicMessageChannel24.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.e
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i28) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$35$lambda$34(mapsApi, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$37$lambda$36(mapsApi, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$39$lambda$38(mapsApi, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$41$lambda$40(mapsApi, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$5$lambda$4(mapsApi, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$43$lambda$42(mapsApi, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$45$lambda$44(mapsApi, obj, reply);
                                break;
                            case 7:
                                MapsApi.Companion.setUp$lambda$47$lambda$46(mapsApi, obj, reply);
                                break;
                            case 8:
                                MapsApi.Companion.setUp$lambda$50$lambda$49(mapsApi, obj, reply);
                                break;
                            case 9:
                                MapsApi.Companion.setUp$lambda$7$lambda$6(mapsApi, obj, reply);
                                break;
                            case 10:
                                MapsApi.Companion.setUp$lambda$9$lambda$8(mapsApi, obj, reply);
                                break;
                            case 11:
                                MapsApi.Companion.setUp$lambda$11$lambda$10(mapsApi, obj, reply);
                                break;
                            case 12:
                                MapsApi.Companion.setUp$lambda$13$lambda$12(mapsApi, obj, reply);
                                break;
                            case 13:
                                MapsApi.Companion.setUp$lambda$15$lambda$14(mapsApi, obj, reply);
                                break;
                            case 14:
                                MapsApi.Companion.setUp$lambda$17$lambda$16(mapsApi, obj, reply);
                                break;
                            case 15:
                                MapsApi.Companion.setUp$lambda$19$lambda$18(mapsApi, obj, reply);
                                break;
                            case 16:
                                MapsApi.Companion.setUp$lambda$21$lambda$20(mapsApi, obj, reply);
                                break;
                            case 17:
                                MapsApi.Companion.setUp$lambda$3$lambda$2(mapsApi, obj, reply);
                                break;
                            case IWLAN_VALUE:
                                MapsApi.Companion.setUp$lambda$23$lambda$22(mapsApi, obj, reply);
                                break;
                            case LTE_CA_VALUE:
                                MapsApi.Companion.setUp$lambda$25$lambda$24(mapsApi, obj, reply);
                                break;
                            case 20:
                                MapsApi.Companion.setUp$lambda$27$lambda$26(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_21 /* 21 */:
                                MapsApi.Companion.setUp$lambda$29$lambda$28(mapsApi, obj, reply);
                                break;
                            case Build.API_LEVELS.API_22 /* 22 */:
                                MapsApi.Companion.setUp$lambda$31$lambda$30(mapsApi, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$33$lambda$32(mapsApi, obj, reply);
                                break;
                        }
                    }
                });
            }
        }
    }

    void animateCamera(PlatformCameraUpdate platformCameraUpdate, Long l6);

    void clearTileCache(String str);

    boolean didLastStyleSucceed();

    PlatformLatLng getLatLng(PlatformPoint platformPoint);

    PlatformPoint getScreenCoordinate(PlatformLatLng platformLatLng);

    PlatformLatLngBounds getVisibleRegion();

    double getZoomLevel();

    void hideInfoWindow(String str);

    boolean isAdvancedMarkersAvailable();

    boolean isInfoWindowShown(String str);

    void moveCamera(PlatformCameraUpdate platformCameraUpdate);

    boolean setStyle(String str);

    void showInfoWindow(String str);

    void takeSnapshot(R4.l lVar);

    void updateCircles(List<PlatformCircle> list, List<PlatformCircle> list2, List<String> list3);

    void updateClusterManagers(List<PlatformClusterManager> list, List<String> list2);

    void updateGroundOverlays(List<PlatformGroundOverlay> list, List<PlatformGroundOverlay> list2, List<String> list3);

    void updateHeatmaps(List<PlatformHeatmap> list, List<PlatformHeatmap> list2, List<String> list3);

    void updateMapConfiguration(PlatformMapConfiguration platformMapConfiguration);

    void updateMarkers(List<PlatformMarker> list, List<PlatformMarker> list2, List<String> list3);

    void updatePolygons(List<PlatformPolygon> list, List<PlatformPolygon> list2, List<String> list3);

    void updatePolylines(List<PlatformPolyline> list, List<PlatformPolyline> list2, List<String> list3);

    void updateTileOverlays(List<PlatformTileOverlay> list, List<PlatformTileOverlay> list2, List<String> list3);

    void waitForMap(R4.l lVar);
}
