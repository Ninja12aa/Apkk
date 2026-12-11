package io.flutter.plugins.googlemaps;

import F4.p;
import X2.AbstractC0317s;
import X2.AbstractC0323t;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import java.util.List;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class MapsCallbackApi {
    public static final Companion Companion = new Companion(null);
    private static final F4.d codec$delegate = AbstractC0317s.b(new f(1));
    private final BinaryMessenger binaryMessenger;
    private final String messageChannelSuffix;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) MapsCallbackApi.codec$delegate.getValue();
        }

        private Companion() {
        }
    }

    public MapsCallbackApi(BinaryMessenger binaryMessenger, String messageChannelSuffix) {
        kotlin.jvm.internal.l.f(binaryMessenger, "binaryMessenger");
        kotlin.jvm.internal.l.f(messageChannelSuffix, "messageChannelSuffix");
        this.binaryMessenger = binaryMessenger;
        this.messageChannelSuffix = messageChannelSuffix;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MessagesPigeonCodec codec_delegate$lambda$16() {
        return new MessagesPigeonCodec();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getTileOverlayTile$lambda$15(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() > 1) {
            Object obj2 = list.get(0);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
            Object obj3 = list.get(1);
            kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
            android.support.v4.media.session.a.q(AbstractC0323t.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
            return;
        }
        if (list.get(0) == null) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(new FlutterError("null-error", "Flutter api returned null value for non-null return value.", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING)), lVar);
            return;
        }
        Object obj4 = list.get(0);
        kotlin.jvm.internal.l.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformTile");
        lVar.invoke(new F4.j((PlatformTile) obj4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCameraIdle$lambda$2(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCameraMove$lambda$1(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCameraMoveStarted$lambda$0(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCircleTap$lambda$10(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClusterTap$lambda$11(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGroundOverlayTap$lambda$14(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onInfoWindowTap$lambda$9(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onLongPress$lambda$4(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMarkerDrag$lambda$7(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMarkerDragEnd$lambda$8(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMarkerDragStart$lambda$6(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMarkerTap$lambda$5(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPolygonTap$lambda$12(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPolylineTap$lambda$13(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onTap$lambda$3(R4.l lVar, String str, Object obj) {
        if (!(obj instanceof List)) {
            android.support.v4.media.session.a.q(AbstractC0323t.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            android.support.v4.media.session.a.r(p.f1660a, lVar);
            return;
        }
        Object obj2 = list.get(0);
        kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
        android.support.v4.media.session.a.q(AbstractC0323t.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
    }

    public final void getTileOverlayTile(String tileOverlayIdArg, PlatformPoint locationArg, long j, R4.l callback) {
        kotlin.jvm.internal.l.f(tileOverlayIdArg, "tileOverlayIdArg");
        kotlin.jvm.internal.l.f(locationArg, "locationArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        String d4 = AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.getTileOverlayTile", this.messageChannelSuffix.length() > 0 ? AbstractC1781v.d(".", this.messageChannelSuffix) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        new BasicMessageChannel(this.binaryMessenger, d4, Companion.getCodec()).send(G4.l.f(tileOverlayIdArg, locationArg, Long.valueOf(j)), new g(callback, d4, 8));
    }

    public final void onCameraIdle(R4.l callback) {
        kotlin.jvm.internal.l.f(callback, "callback");
        String d4 = AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onCameraIdle", this.messageChannelSuffix.length() > 0 ? AbstractC1781v.d(".", this.messageChannelSuffix) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        new BasicMessageChannel(this.binaryMessenger, d4, Companion.getCodec()).send(null, new g(callback, d4, 10));
    }

    public final void onCameraMove(PlatformCameraPosition cameraPositionArg, R4.l callback) {
        kotlin.jvm.internal.l.f(cameraPositionArg, "cameraPositionArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        String d4 = AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onCameraMove", this.messageChannelSuffix.length() > 0 ? AbstractC1781v.d(".", this.messageChannelSuffix) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        new BasicMessageChannel(this.binaryMessenger, d4, Companion.getCodec()).send(G4.l.e(cameraPositionArg), new g(callback, d4, 2));
    }

    public final void onCameraMoveStarted(R4.l callback) {
        kotlin.jvm.internal.l.f(callback, "callback");
        String d4 = AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onCameraMoveStarted", this.messageChannelSuffix.length() > 0 ? AbstractC1781v.d(".", this.messageChannelSuffix) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        new BasicMessageChannel(this.binaryMessenger, d4, Companion.getCodec()).send(null, new g(callback, d4, 7));
    }

    public final void onCircleTap(String circleIdArg, R4.l callback) {
        kotlin.jvm.internal.l.f(circleIdArg, "circleIdArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        String d4 = AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onCircleTap", this.messageChannelSuffix.length() > 0 ? AbstractC1781v.d(".", this.messageChannelSuffix) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        new BasicMessageChannel(this.binaryMessenger, d4, Companion.getCodec()).send(G4.l.e(circleIdArg), new g(callback, d4, 13));
    }

    public final void onClusterTap(PlatformCluster clusterArg, R4.l callback) {
        kotlin.jvm.internal.l.f(clusterArg, "clusterArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        String d4 = AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onClusterTap", this.messageChannelSuffix.length() > 0 ? AbstractC1781v.d(".", this.messageChannelSuffix) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        new BasicMessageChannel(this.binaryMessenger, d4, Companion.getCodec()).send(G4.l.e(clusterArg), new g(callback, d4, 12));
    }

    public final void onGroundOverlayTap(String groundOverlayIdArg, R4.l callback) {
        kotlin.jvm.internal.l.f(groundOverlayIdArg, "groundOverlayIdArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        String d4 = AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onGroundOverlayTap", this.messageChannelSuffix.length() > 0 ? AbstractC1781v.d(".", this.messageChannelSuffix) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        new BasicMessageChannel(this.binaryMessenger, d4, Companion.getCodec()).send(G4.l.e(groundOverlayIdArg), new g(callback, d4, 6));
    }

    public final void onInfoWindowTap(String markerIdArg, R4.l callback) {
        kotlin.jvm.internal.l.f(markerIdArg, "markerIdArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        String d4 = AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onInfoWindowTap", this.messageChannelSuffix.length() > 0 ? AbstractC1781v.d(".", this.messageChannelSuffix) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        new BasicMessageChannel(this.binaryMessenger, d4, Companion.getCodec()).send(G4.l.e(markerIdArg), new g(callback, d4, 15));
    }

    public final void onLongPress(PlatformLatLng positionArg, R4.l callback) {
        kotlin.jvm.internal.l.f(positionArg, "positionArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        String d4 = AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onLongPress", this.messageChannelSuffix.length() > 0 ? AbstractC1781v.d(".", this.messageChannelSuffix) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        new BasicMessageChannel(this.binaryMessenger, d4, Companion.getCodec()).send(G4.l.e(positionArg), new g(callback, d4, 4));
    }

    public final void onMarkerDrag(String markerIdArg, PlatformLatLng positionArg, R4.l callback) {
        kotlin.jvm.internal.l.f(markerIdArg, "markerIdArg");
        kotlin.jvm.internal.l.f(positionArg, "positionArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        String d4 = AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onMarkerDrag", this.messageChannelSuffix.length() > 0 ? AbstractC1781v.d(".", this.messageChannelSuffix) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        new BasicMessageChannel(this.binaryMessenger, d4, Companion.getCodec()).send(G4.l.f(markerIdArg, positionArg), new g(callback, d4, 5));
    }

    public final void onMarkerDragEnd(String markerIdArg, PlatformLatLng positionArg, R4.l callback) {
        kotlin.jvm.internal.l.f(markerIdArg, "markerIdArg");
        kotlin.jvm.internal.l.f(positionArg, "positionArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        String d4 = AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onMarkerDragEnd", this.messageChannelSuffix.length() > 0 ? AbstractC1781v.d(".", this.messageChannelSuffix) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        new BasicMessageChannel(this.binaryMessenger, d4, Companion.getCodec()).send(G4.l.f(markerIdArg, positionArg), new g(callback, d4, 1));
    }

    public final void onMarkerDragStart(String markerIdArg, PlatformLatLng positionArg, R4.l callback) {
        kotlin.jvm.internal.l.f(markerIdArg, "markerIdArg");
        kotlin.jvm.internal.l.f(positionArg, "positionArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        String d4 = AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onMarkerDragStart", this.messageChannelSuffix.length() > 0 ? AbstractC1781v.d(".", this.messageChannelSuffix) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        new BasicMessageChannel(this.binaryMessenger, d4, Companion.getCodec()).send(G4.l.f(markerIdArg, positionArg), new g(callback, d4, 11));
    }

    public final void onMarkerTap(String markerIdArg, R4.l callback) {
        kotlin.jvm.internal.l.f(markerIdArg, "markerIdArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        String d4 = AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onMarkerTap", this.messageChannelSuffix.length() > 0 ? AbstractC1781v.d(".", this.messageChannelSuffix) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        new BasicMessageChannel(this.binaryMessenger, d4, Companion.getCodec()).send(G4.l.e(markerIdArg), new g(callback, d4, 0));
    }

    public final void onPolygonTap(String polygonIdArg, R4.l callback) {
        kotlin.jvm.internal.l.f(polygonIdArg, "polygonIdArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        String d4 = AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onPolygonTap", this.messageChannelSuffix.length() > 0 ? AbstractC1781v.d(".", this.messageChannelSuffix) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        new BasicMessageChannel(this.binaryMessenger, d4, Companion.getCodec()).send(G4.l.e(polygonIdArg), new g(callback, d4, 14));
    }

    public final void onPolylineTap(String polylineIdArg, R4.l callback) {
        kotlin.jvm.internal.l.f(polylineIdArg, "polylineIdArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        String d4 = AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onPolylineTap", this.messageChannelSuffix.length() > 0 ? AbstractC1781v.d(".", this.messageChannelSuffix) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        new BasicMessageChannel(this.binaryMessenger, d4, Companion.getCodec()).send(G4.l.e(polylineIdArg), new g(callback, d4, 3));
    }

    public final void onTap(PlatformLatLng positionArg, R4.l callback) {
        kotlin.jvm.internal.l.f(positionArg, "positionArg");
        kotlin.jvm.internal.l.f(callback, "callback");
        String d4 = AbstractC1781v.d("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onTap", this.messageChannelSuffix.length() > 0 ? AbstractC1781v.d(".", this.messageChannelSuffix) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        new BasicMessageChannel(this.binaryMessenger, d4, Companion.getCodec()).send(G4.l.e(positionArg), new g(callback, d4, 9));
    }

    public /* synthetic */ MapsCallbackApi(BinaryMessenger binaryMessenger, String str, int i5, kotlin.jvm.internal.f fVar) {
        this(binaryMessenger, (i5 & 2) != 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : str);
    }
}
