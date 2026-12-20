package io.flutter.plugins.googlemaps;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import java.util.List;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0002\bf\u0018\u0000 =2\u00020\u0001:\u0001=J\"\u0010\u0002\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J2\u0010\n\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\fH&J2\u0010\u0011\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00120\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00120\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\fH&J$\u0010\u0013\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00140\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\fH&J2\u0010\u0015\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00160\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00160\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\fH&J2\u0010\u0017\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00180\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00180\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\fH&J2\u0010\u0019\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u001a0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u001a0\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\fH&J2\u0010\u001b\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u001c0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u001c0\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\fH&J2\u0010\u001d\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u001e0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u001e0\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\fH&J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H&J\u0010\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020 H&J\b\u0010%\u001a\u00020&H&J\u0010\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020)H&J\u001f\u0010*\u001a\u00020\u00032\u0006\u0010(\u001a\u00020)2\b\u0010+\u001a\u0004\u0018\u00010,H&¢\u0006\u0002\u0010-J\b\u0010.\u001a\u00020/H&J\u0010\u00100\u001a\u00020\u00032\u0006\u00101\u001a\u00020\u0010H&J\u0010\u00102\u001a\u00020\u00032\u0006\u00101\u001a\u00020\u0010H&J\u0010\u00103\u001a\u0002042\u0006\u00101\u001a\u00020\u0010H&J\u0010\u00105\u001a\u0002042\u0006\u00106\u001a\u00020\u0010H&J\b\u00107\u001a\u000204H&J\b\u00108\u001a\u000204H&J\u0010\u00109\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u0010H&J\"\u0010;\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&¨\u0006>À\u0006\u0003"}, d2 = {"Lio/flutter/plugins/googlemaps/MapsApi;", "", "waitForMap", "", "callback", "Lkotlin/Function1;", "Lkotlin/Result;", "updateMapConfiguration", "configuration", "Lio/flutter/plugins/googlemaps/PlatformMapConfiguration;", "updateCircles", "toAdd", "", "Lio/flutter/plugins/googlemaps/PlatformCircle;", "toChange", "idsToRemove", "", "updateHeatmaps", "Lio/flutter/plugins/googlemaps/PlatformHeatmap;", "updateClusterManagers", "Lio/flutter/plugins/googlemaps/PlatformClusterManager;", "updateMarkers", "Lio/flutter/plugins/googlemaps/PlatformMarker;", "updatePolygons", "Lio/flutter/plugins/googlemaps/PlatformPolygon;", "updatePolylines", "Lio/flutter/plugins/googlemaps/PlatformPolyline;", "updateTileOverlays", "Lio/flutter/plugins/googlemaps/PlatformTileOverlay;", "updateGroundOverlays", "Lio/flutter/plugins/googlemaps/PlatformGroundOverlay;", "getScreenCoordinate", "Lio/flutter/plugins/googlemaps/PlatformPoint;", "latLng", "Lio/flutter/plugins/googlemaps/PlatformLatLng;", "getLatLng", "screenCoordinate", "getVisibleRegion", "Lio/flutter/plugins/googlemaps/PlatformLatLngBounds;", "moveCamera", "cameraUpdate", "Lio/flutter/plugins/googlemaps/PlatformCameraUpdate;", "animateCamera", "durationMilliseconds", "", "(Lio/flutter/plugins/googlemaps/PlatformCameraUpdate;Ljava/lang/Long;)V", "getZoomLevel", "", "showInfoWindow", "markerId", "hideInfoWindow", "isInfoWindowShown", "", "setStyle", "style", "didLastStyleSucceed", "isAdvancedMarkersAvailable", "clearTileCache", "tileOverlayId", "takeSnapshot", "", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MapsApi {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0007R#\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lio/flutter/plugins/googlemaps/MapsApi$Companion;", "", "<init>", "()V", "codec", "Lio/flutter/plugin/common/MessageCodec;", "getCodec", "()Lio/flutter/plugin/common/MessageCodec;", "codec$delegate", "Lkotlin/Lazy;", "setUp", "", "binaryMessenger", "Lio/flutter/plugin/common/BinaryMessenger;", "api", "Lio/flutter/plugins/googlemaps/MapsApi;", "messageChannelSuffix", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final kotlin.l<MessagesPigeonCodec> codec$delegate = kotlin.m.b(new k(0));

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MessagesPigeonCodec codec_delegate$lambda$0() {
            return new MessagesPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, MapsApi mapsApi, String str, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, mapsApi, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$0$0(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            mapsApi.waitForMap(new v(reply, 1));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$0$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thB = Result.b(result.f10351a);
            if (thB != null) {
                reply.reply(MessagesPigeonUtils.INSTANCE.wrapError(thB));
            } else {
                reply.reply(MessagesPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.f31176a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$1$0(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
            try {
                mapsApi.updateMapConfiguration((PlatformMapConfiguration) obj2);
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$10$0(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
            try {
                listWrapError = C2979o.c(mapsApi.getScreenCoordinate((PlatformLatLng) obj2));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$11$0(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPoint");
            try {
                listWrapError = C2979o.c(mapsApi.getLatLng((PlatformPoint) obj2));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$12$0(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                listWrapError = C2979o.c(mapsApi.getVisibleRegion());
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$13$0(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
            try {
                mapsApi.moveCamera((PlatformCameraUpdate) obj2);
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$14$0(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
            try {
                mapsApi.animateCamera((PlatformCameraUpdate) obj2, (Long) list.get(1));
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$15$0(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                listWrapError = C2979o.c(Double.valueOf(mapsApi.getZoomLevel()));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$16$0(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
            try {
                mapsApi.showInfoWindow((String) obj2);
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$17$0(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
            try {
                mapsApi.hideInfoWindow((String) obj2);
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$18$0(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
            try {
                listWrapError = C2979o.c(Boolean.valueOf(mapsApi.isInfoWindowShown((String) obj2)));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$19$0(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
            try {
                listWrapError = C2979o.c(Boolean.valueOf(mapsApi.setStyle((String) obj2)));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$2$0(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
            List<PlatformCircle> list2 = (List) obj2;
            Object obj3 = list.get(1);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
            List<PlatformCircle> list3 = (List) obj3;
            Object obj4 = list.get(2);
            Intrinsics.d(obj4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            try {
                mapsApi.updateCircles(list2, list3, (List) obj4);
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$20$0(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                listWrapError = C2979o.c(Boolean.valueOf(mapsApi.didLastStyleSucceed()));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$21$0(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            try {
                listWrapError = C2979o.c(Boolean.valueOf(mapsApi.isAdvancedMarkersAvailable()));
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$22$0(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
            try {
                mapsApi.clearTileCache((String) obj2);
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$23$0(MapsApi mapsApi, Object obj, final BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            mapsApi.takeSnapshot(new Function1() { // from class: io.flutter.plugins.googlemaps.l
                @Override // p174kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return MapsApi.Companion.setUp$lambda$23$0$0(reply, (Result) obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$23$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thB = Result.b(result.f10351a);
            if (thB != null) {
                reply.reply(MessagesPigeonUtils.INSTANCE.wrapError(thB));
            } else {
                Object obj = result.f10351a;
                if (obj instanceof Result.b) {
                    obj = null;
                }
                reply.reply(MessagesPigeonUtils.INSTANCE.wrapResult((byte[]) obj));
            }
            return Unit.f31176a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$3$0(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
            List<PlatformHeatmap> list2 = (List) obj2;
            Object obj3 = list.get(1);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
            List<PlatformHeatmap> list3 = (List) obj3;
            Object obj4 = list.get(2);
            Intrinsics.d(obj4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            try {
                mapsApi.updateHeatmaps(list2, list3, (List) obj4);
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$4$0(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
            List<PlatformClusterManager> list2 = (List) obj2;
            Object obj3 = list.get(1);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            try {
                mapsApi.updateClusterManagers(list2, (List) obj3);
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$5$0(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
            List<PlatformMarker> list2 = (List) obj2;
            Object obj3 = list.get(1);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
            List<PlatformMarker> list3 = (List) obj3;
            Object obj4 = list.get(2);
            Intrinsics.d(obj4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            try {
                mapsApi.updateMarkers(list2, list3, (List) obj4);
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$6$0(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
            List<PlatformPolygon> list2 = (List) obj2;
            Object obj3 = list.get(1);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
            List<PlatformPolygon> list3 = (List) obj3;
            Object obj4 = list.get(2);
            Intrinsics.d(obj4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            try {
                mapsApi.updatePolygons(list2, list3, (List) obj4);
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$7$0(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
            List<PlatformPolyline> list2 = (List) obj2;
            Object obj3 = list.get(1);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
            List<PlatformPolyline> list3 = (List) obj3;
            Object obj4 = list.get(2);
            Intrinsics.d(obj4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            try {
                mapsApi.updatePolylines(list2, list3, (List) obj4);
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$8$0(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
            List<PlatformTileOverlay> list2 = (List) obj2;
            Object obj3 = list.get(1);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
            List<PlatformTileOverlay> list3 = (List) obj3;
            Object obj4 = list.get(2);
            Intrinsics.d(obj4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            try {
                mapsApi.updateTileOverlays(list2, list3, (List) obj4);
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$9$0(MapsApi mapsApi, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
            List<PlatformGroundOverlay> list2 = (List) obj2;
            Object obj3 = list.get(1);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
            List<PlatformGroundOverlay> list3 = (List) obj3;
            Object obj4 = list.get(2);
            Intrinsics.d(obj4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            try {
                mapsApi.updateGroundOverlays(list2, list3, (List) obj4);
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = MessagesPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        @NotNull
        public final MessageCodec<Object> getCodec() {
            return codec$delegate.getValue();
        }

        public final void setUp(@NotNull BinaryMessenger binaryMessenger, @Nullable MapsApi mapsApi) {
            Intrinsics.checkNotNullParameter(binaryMessenger, "binaryMessenger");
            setUp$default(this, binaryMessenger, mapsApi, null, 4, null);
        }

        public final void setUp(@NotNull BinaryMessenger binaryMessenger, @Nullable final MapsApi api, @NotNull String messageChannelSuffix) {
            Intrinsics.checkNotNullParameter(binaryMessenger, "binaryMessenger");
            Intrinsics.checkNotNullParameter(messageChannelSuffix, "messageChannelSuffix");
            String strConcat = messageChannelSuffix.length() > 0 ? ".".concat(messageChannelSuffix) : "";
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.waitForMap", strConcat), getCodec());
            if (api != null) {
                final int i10 = 5;
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.i
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i10) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$17$0(api, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$1$0(api, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$22$0(api, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$5$0(api, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$8$0(api, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$0$0(api, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$12$0(api, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$15$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateMapConfiguration", strConcat), getCodec());
            if (api != null) {
                final int i11 = 1;
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.i
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i11) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$17$0(api, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$1$0(api, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$22$0(api, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$5$0(api, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$8$0(api, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$0$0(api, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$12$0(api, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$15$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateCircles", strConcat), getCodec());
            if (api != null) {
                final int i12 = 3;
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.h
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i12) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$16$0(api, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$19$0(api, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$21$0(api, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$2$0(api, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$4$0(api, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$7$0(api, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$11$0(api, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$14$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateHeatmaps", strConcat), getCodec());
            if (api != null) {
                final int i13 = 3;
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.j
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i13) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$18$0(api, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$20$0(api, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$23$0(api, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$3$0(api, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$6$0(api, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$9$0(api, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$10$0(api, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$13$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateClusterManagers", strConcat), getCodec());
            if (api != null) {
                final int i14 = 4;
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.h
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i14) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$16$0(api, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$19$0(api, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$21$0(api, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$2$0(api, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$4$0(api, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$7$0(api, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$11$0(api, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$14$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel5.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateMarkers", strConcat), getCodec());
            if (api != null) {
                final int i15 = 3;
                basicMessageChannel6.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.i
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i15) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$17$0(api, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$1$0(api, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$22$0(api, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$5$0(api, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$8$0(api, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$0$0(api, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$12$0(api, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$15$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel6.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updatePolygons", strConcat), getCodec());
            if (api != null) {
                final int i16 = 4;
                basicMessageChannel7.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.j
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i16) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$18$0(api, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$20$0(api, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$23$0(api, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$3$0(api, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$6$0(api, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$9$0(api, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$10$0(api, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$13$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel7.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updatePolylines", strConcat), getCodec());
            if (api != null) {
                final int i17 = 5;
                basicMessageChannel8.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.h
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i17) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$16$0(api, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$19$0(api, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$21$0(api, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$2$0(api, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$4$0(api, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$7$0(api, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$11$0(api, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$14$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel8.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateTileOverlays", strConcat), getCodec());
            if (api != null) {
                final int i18 = 4;
                basicMessageChannel9.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.i
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i18) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$17$0(api, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$1$0(api, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$22$0(api, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$5$0(api, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$8$0(api, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$0$0(api, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$12$0(api, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$15$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel9.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel10 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateGroundOverlays", strConcat), getCodec());
            if (api != null) {
                final int i19 = 5;
                basicMessageChannel10.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.j
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i19) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$18$0(api, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$20$0(api, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$23$0(api, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$3$0(api, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$6$0(api, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$9$0(api, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$10$0(api, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$13$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel10.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel11 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.getScreenCoordinate", strConcat), getCodec());
            if (api != null) {
                final int i20 = 6;
                basicMessageChannel11.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.j
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i20) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$18$0(api, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$20$0(api, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$23$0(api, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$3$0(api, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$6$0(api, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$9$0(api, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$10$0(api, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$13$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel11.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel12 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.getLatLng", strConcat), getCodec());
            if (api != null) {
                final int i21 = 6;
                basicMessageChannel12.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.h
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i21) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$16$0(api, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$19$0(api, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$21$0(api, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$2$0(api, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$4$0(api, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$7$0(api, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$11$0(api, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$14$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel12.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel13 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.getVisibleRegion", strConcat), getCodec());
            if (api != null) {
                final int i22 = 6;
                basicMessageChannel13.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.i
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i22) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$17$0(api, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$1$0(api, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$22$0(api, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$5$0(api, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$8$0(api, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$0$0(api, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$12$0(api, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$15$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel13.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel14 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.moveCamera", strConcat), getCodec());
            if (api != null) {
                final int i23 = 7;
                basicMessageChannel14.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.j
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i23) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$18$0(api, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$20$0(api, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$23$0(api, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$3$0(api, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$6$0(api, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$9$0(api, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$10$0(api, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$13$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel14.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel15 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.animateCamera", strConcat), getCodec());
            if (api != null) {
                final int i24 = 7;
                basicMessageChannel15.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.h
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i24) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$16$0(api, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$19$0(api, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$21$0(api, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$2$0(api, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$4$0(api, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$7$0(api, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$11$0(api, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$14$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel15.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel16 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.getZoomLevel", strConcat), getCodec());
            if (api != null) {
                final int i25 = 7;
                basicMessageChannel16.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.i
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i25) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$17$0(api, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$1$0(api, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$22$0(api, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$5$0(api, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$8$0(api, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$0$0(api, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$12$0(api, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$15$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel16.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel17 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.showInfoWindow", strConcat), getCodec());
            if (api != null) {
                final int i26 = 0;
                basicMessageChannel17.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.h
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i26) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$16$0(api, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$19$0(api, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$21$0(api, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$2$0(api, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$4$0(api, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$7$0(api, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$11$0(api, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$14$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel17.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel18 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.hideInfoWindow", strConcat), getCodec());
            if (api != null) {
                final int i27 = 0;
                basicMessageChannel18.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.i
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i27) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$17$0(api, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$1$0(api, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$22$0(api, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$5$0(api, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$8$0(api, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$0$0(api, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$12$0(api, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$15$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel18.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel19 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.isInfoWindowShown", strConcat), getCodec());
            if (api != null) {
                final int i28 = 0;
                basicMessageChannel19.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.j
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i28) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$18$0(api, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$20$0(api, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$23$0(api, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$3$0(api, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$6$0(api, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$9$0(api, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$10$0(api, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$13$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel19.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel20 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.setStyle", strConcat), getCodec());
            if (api != null) {
                final int i29 = 1;
                basicMessageChannel20.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.h
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i29) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$16$0(api, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$19$0(api, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$21$0(api, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$2$0(api, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$4$0(api, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$7$0(api, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$11$0(api, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$14$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel20.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel21 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.didLastStyleSucceed", strConcat), getCodec());
            if (api != null) {
                final int i30 = 1;
                basicMessageChannel21.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.j
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i30) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$18$0(api, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$20$0(api, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$23$0(api, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$3$0(api, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$6$0(api, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$9$0(api, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$10$0(api, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$13$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel21.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel22 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.isAdvancedMarkersAvailable", strConcat), getCodec());
            if (api != null) {
                final int i31 = 2;
                basicMessageChannel22.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.h
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i31) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$16$0(api, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$19$0(api, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$21$0(api, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$2$0(api, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$4$0(api, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$7$0(api, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$11$0(api, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$14$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel22.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel23 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.clearTileCache", strConcat), getCodec());
            if (api != null) {
                final int i32 = 2;
                basicMessageChannel23.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.i
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i32) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$17$0(api, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$1$0(api, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$22$0(api, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$5$0(api, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$8$0(api, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$0$0(api, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$12$0(api, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$15$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel23.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel24 = new BasicMessageChannel(binaryMessenger, B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.takeSnapshot", strConcat), getCodec());
            if (api == null) {
                basicMessageChannel24.setMessageHandler(null);
            } else {
                final int i33 = 2;
                basicMessageChannel24.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.googlemaps.j
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i33) {
                            case 0:
                                MapsApi.Companion.setUp$lambda$18$0(api, obj, reply);
                                break;
                            case 1:
                                MapsApi.Companion.setUp$lambda$20$0(api, obj, reply);
                                break;
                            case 2:
                                MapsApi.Companion.setUp$lambda$23$0(api, obj, reply);
                                break;
                            case 3:
                                MapsApi.Companion.setUp$lambda$3$0(api, obj, reply);
                                break;
                            case 4:
                                MapsApi.Companion.setUp$lambda$6$0(api, obj, reply);
                                break;
                            case 5:
                                MapsApi.Companion.setUp$lambda$9$0(api, obj, reply);
                                break;
                            case 6:
                                MapsApi.Companion.setUp$lambda$10$0(api, obj, reply);
                                break;
                            default:
                                MapsApi.Companion.setUp$lambda$13$0(api, obj, reply);
                                break;
                        }
                    }
                });
            }
        }
    }

    void animateCamera(@NotNull PlatformCameraUpdate cameraUpdate, @Nullable Long durationMilliseconds);

    void clearTileCache(@NotNull String tileOverlayId);

    boolean didLastStyleSucceed();

    @NotNull
    PlatformLatLng getLatLng(@NotNull PlatformPoint screenCoordinate);

    @NotNull
    PlatformPoint getScreenCoordinate(@NotNull PlatformLatLng latLng);

    @NotNull
    PlatformLatLngBounds getVisibleRegion();

    double getZoomLevel();

    void hideInfoWindow(@NotNull String markerId);

    boolean isAdvancedMarkersAvailable();

    boolean isInfoWindowShown(@NotNull String markerId);

    void moveCamera(@NotNull PlatformCameraUpdate cameraUpdate);

    boolean setStyle(@NotNull String style);

    void showInfoWindow(@NotNull String markerId);

    void takeSnapshot(@NotNull Function1<? super Result<byte[]>, Unit> callback);

    void updateCircles(@NotNull List<PlatformCircle> toAdd, @NotNull List<PlatformCircle> toChange, @NotNull List<String> idsToRemove);

    void updateClusterManagers(@NotNull List<PlatformClusterManager> toAdd, @NotNull List<String> idsToRemove);

    void updateGroundOverlays(@NotNull List<PlatformGroundOverlay> toAdd, @NotNull List<PlatformGroundOverlay> toChange, @NotNull List<String> idsToRemove);

    void updateHeatmaps(@NotNull List<PlatformHeatmap> toAdd, @NotNull List<PlatformHeatmap> toChange, @NotNull List<String> idsToRemove);

    void updateMapConfiguration(@NotNull PlatformMapConfiguration configuration);

    void updateMarkers(@NotNull List<PlatformMarker> toAdd, @NotNull List<PlatformMarker> toChange, @NotNull List<String> idsToRemove);

    void updatePolygons(@NotNull List<PlatformPolygon> toAdd, @NotNull List<PlatformPolygon> toChange, @NotNull List<String> idsToRemove);

    void updatePolylines(@NotNull List<PlatformPolyline> toAdd, @NotNull List<PlatformPolyline> toChange, @NotNull List<String> idsToRemove);

    void updateTileOverlays(@NotNull List<PlatformTileOverlay> toAdd, @NotNull List<PlatformTileOverlay> toChange, @NotNull List<String> idsToRemove);

    void waitForMap(@NotNull Function1<? super Result<Unit>, Unit> callback);
}
