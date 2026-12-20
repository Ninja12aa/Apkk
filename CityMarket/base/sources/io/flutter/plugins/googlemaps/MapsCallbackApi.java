package io.flutter.plugins.googlemaps;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import java.util.List;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 -2\u00020\u0001:\u0001-B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\b\u001a\u00020\t2\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f\u0012\u0004\u0012\u00020\t0\u000bJ(\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f\u0012\u0004\u0012\u00020\t0\u000bJ \u0010\u0010\u001a\u00020\t2\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f\u0012\u0004\u0012\u00020\t0\u000bJ(\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00132\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f\u0012\u0004\u0012\u00020\t0\u000bJ(\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00132\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f\u0012\u0004\u0012\u00020\t0\u000bJ(\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00052\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f\u0012\u0004\u0012\u00020\t0\u000bJ0\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f\u0012\u0004\u0012\u00020\t0\u000bJ0\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f\u0012\u0004\u0012\u00020\t0\u000bJ0\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f\u0012\u0004\u0012\u00020\t0\u000bJ(\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00052\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f\u0012\u0004\u0012\u00020\t0\u000bJ(\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u00052\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f\u0012\u0004\u0012\u00020\t0\u000bJ(\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001f2\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f\u0012\u0004\u0012\u00020\t0\u000bJ(\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\u00052\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f\u0012\u0004\u0012\u00020\t0\u000bJ(\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u00052\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f\u0012\u0004\u0012\u00020\t0\u000bJ(\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u00052\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f\u0012\u0004\u0012\u00020\t0\u000bJ8\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0\f\u0012\u0004\u0012\u00020\t0\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lio/flutter/plugins/googlemaps/MapsCallbackApi;", "", "binaryMessenger", "Lio/flutter/plugin/common/BinaryMessenger;", "messageChannelSuffix", "", "<init>", "(Lio/flutter/plugin/common/BinaryMessenger;Ljava/lang/String;)V", "onCameraMoveStarted", "", "callback", "Lkotlin/Function1;", "Lkotlin/Result;", "onCameraMove", "cameraPositionArg", "Lio/flutter/plugins/googlemaps/PlatformCameraPosition;", "onCameraIdle", "onTap", "positionArg", "Lio/flutter/plugins/googlemaps/PlatformLatLng;", "onLongPress", "onMarkerTap", "markerIdArg", "onMarkerDragStart", "onMarkerDrag", "onMarkerDragEnd", "onInfoWindowTap", "onCircleTap", "circleIdArg", "onClusterTap", "clusterArg", "Lio/flutter/plugins/googlemaps/PlatformCluster;", "onPolygonTap", "polygonIdArg", "onPolylineTap", "polylineIdArg", "onGroundOverlayTap", "groundOverlayIdArg", "getTileOverlayTile", "tileOverlayIdArg", "locationArg", "Lio/flutter/plugins/googlemaps/PlatformPoint;", "zoomArg", "", "Lio/flutter/plugins/googlemaps/PlatformTile;", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MapsCallbackApi {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final kotlin.l<MessagesPigeonCodec> codec$delegate = kotlin.m.b(new n(0));

    @NotNull
    private final BinaryMessenger binaryMessenger;

    @NotNull
    private final String messageChannelSuffix;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lio/flutter/plugins/googlemaps/MapsCallbackApi$Companion;", "", "<init>", "()V", "codec", "Lio/flutter/plugin/common/MessageCodec;", "getCodec", "()Lio/flutter/plugin/common/MessageCodec;", "codec$delegate", "Lkotlin/Lazy;", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) MapsCallbackApi.codec$delegate.getValue();
        }
    }

    public MapsCallbackApi(@NotNull BinaryMessenger binaryMessenger, @NotNull String messageChannelSuffix) {
        Intrinsics.checkNotNullParameter(binaryMessenger, "binaryMessenger");
        Intrinsics.checkNotNullParameter(messageChannelSuffix, "messageChannelSuffix");
        this.binaryMessenger = binaryMessenger;
        this.messageChannelSuffix = messageChannelSuffix;
    }

    public /* synthetic */ MapsCallbackApi(BinaryMessenger binaryMessenger, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(binaryMessenger, (i10 & 2) != 0 ? "" : str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MessagesPigeonCodec codec_delegate$lambda$0() {
        return new MessagesPigeonCodec();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getTileOverlayTile$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.a aVar = Result.f10350b;
            o.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str), function1);
            return;
        }
        List list = (List) obj;
        if (list.size() > 1) {
            Result.a aVar2 = Result.f10350b;
            Object obj2 = list.get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
            Object obj3 = list.get(1);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
            o.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2)), function1);
            return;
        }
        if (list.get(0) == null) {
            Result.a aVar3 = Result.f10350b;
            function1.invoke(Result.a(kotlin.q.a(new FlutterError("null-error", "Flutter api returned null value for non-null return value.", ""))));
        } else {
            Object obj4 = list.get(0);
            Intrinsics.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformTile");
            function1.invoke(Result.a((PlatformTile) obj4));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCameraIdle$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.a aVar = Result.f10350b;
            o.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str), function1);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.a aVar2 = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
            return;
        }
        Result.a aVar3 = Result.f10350b;
        Object obj2 = list.get(0);
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
        o.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2)), function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCameraMove$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.a aVar = Result.f10350b;
            o.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str), function1);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.a aVar2 = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
            return;
        }
        Result.a aVar3 = Result.f10350b;
        Object obj2 = list.get(0);
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
        o.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2)), function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCameraMoveStarted$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.a aVar = Result.f10350b;
            o.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str), function1);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.a aVar2 = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
            return;
        }
        Result.a aVar3 = Result.f10350b;
        Object obj2 = list.get(0);
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
        o.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2)), function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCircleTap$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.a aVar = Result.f10350b;
            o.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str), function1);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.a aVar2 = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
            return;
        }
        Result.a aVar3 = Result.f10350b;
        Object obj2 = list.get(0);
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
        o.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2)), function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClusterTap$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.a aVar = Result.f10350b;
            o.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str), function1);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.a aVar2 = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
            return;
        }
        Result.a aVar3 = Result.f10350b;
        Object obj2 = list.get(0);
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
        o.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2)), function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGroundOverlayTap$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.a aVar = Result.f10350b;
            o.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str), function1);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.a aVar2 = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
            return;
        }
        Result.a aVar3 = Result.f10350b;
        Object obj2 = list.get(0);
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
        o.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2)), function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onInfoWindowTap$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.a aVar = Result.f10350b;
            o.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str), function1);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.a aVar2 = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
            return;
        }
        Result.a aVar3 = Result.f10350b;
        Object obj2 = list.get(0);
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
        o.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2)), function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onLongPress$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.a aVar = Result.f10350b;
            o.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str), function1);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.a aVar2 = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
            return;
        }
        Result.a aVar3 = Result.f10350b;
        Object obj2 = list.get(0);
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
        o.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2)), function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMarkerDrag$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.a aVar = Result.f10350b;
            o.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str), function1);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.a aVar2 = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
            return;
        }
        Result.a aVar3 = Result.f10350b;
        Object obj2 = list.get(0);
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
        o.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2)), function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMarkerDragEnd$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.a aVar = Result.f10350b;
            o.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str), function1);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.a aVar2 = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
            return;
        }
        Result.a aVar3 = Result.f10350b;
        Object obj2 = list.get(0);
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
        o.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2)), function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMarkerDragStart$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.a aVar = Result.f10350b;
            o.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str), function1);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.a aVar2 = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
            return;
        }
        Result.a aVar3 = Result.f10350b;
        Object obj2 = list.get(0);
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
        o.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2)), function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMarkerTap$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.a aVar = Result.f10350b;
            o.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str), function1);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.a aVar2 = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
            return;
        }
        Result.a aVar3 = Result.f10350b;
        Object obj2 = list.get(0);
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
        o.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2)), function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPolygonTap$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.a aVar = Result.f10350b;
            o.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str), function1);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.a aVar2 = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
            return;
        }
        Result.a aVar3 = Result.f10350b;
        Object obj2 = list.get(0);
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
        o.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2)), function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPolylineTap$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.a aVar = Result.f10350b;
            o.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str), function1);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.a aVar2 = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
            return;
        }
        Result.a aVar3 = Result.f10350b;
        Object obj2 = list.get(0);
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
        o.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2)), function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onTap$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.a aVar = Result.f10350b;
            o.a(MessagesPigeonUtils.INSTANCE.createConnectionError(str), function1);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.a aVar2 = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
            return;
        }
        Result.a aVar3 = Result.f10350b;
        Object obj2 = list.get(0);
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
        o.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2)), function1);
    }

    public final void getTileOverlayTile(@NotNull String tileOverlayIdArg, @NotNull PlatformPoint locationArg, long zoomArg, @NotNull Function1<? super Result<PlatformTile>, Unit> callback) {
        Intrinsics.checkNotNullParameter(tileOverlayIdArg, "tileOverlayIdArg");
        Intrinsics.checkNotNullParameter(locationArg, "locationArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strK = B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.getTileOverlayTile", this.messageChannelSuffix.length() > 0 ? B.l.k(".", this.messageChannelSuffix) : "");
        new BasicMessageChannel(this.binaryMessenger, strK, INSTANCE.getCodec()).send(p174kotlin.collections.p.g(tileOverlayIdArg, locationArg, Long.valueOf(zoomArg)), new m(callback, strK, 3));
    }

    public final void onCameraIdle(@NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strK = B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onCameraIdle", this.messageChannelSuffix.length() > 0 ? B.l.k(".", this.messageChannelSuffix) : "");
        new BasicMessageChannel(this.binaryMessenger, strK, INSTANCE.getCodec()).send(null, new com.medallia.digital.medallia_digital.i(callback, strK, 8));
    }

    public final void onCameraMove(@NotNull PlatformCameraPosition cameraPositionArg, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(cameraPositionArg, "cameraPositionArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strK = B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onCameraMove", this.messageChannelSuffix.length() > 0 ? B.l.k(".", this.messageChannelSuffix) : "");
        new BasicMessageChannel(this.binaryMessenger, strK, INSTANCE.getCodec()).send(C2979o.c(cameraPositionArg), new com.medallia.digital.medallia_digital.h(callback, strK, 4));
    }

    public final void onCameraMoveStarted(@NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strK = B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onCameraMoveStarted", this.messageChannelSuffix.length() > 0 ? B.l.k(".", this.messageChannelSuffix) : "");
        new BasicMessageChannel(this.binaryMessenger, strK, INSTANCE.getCodec()).send(null, new com.medallia.digital.medallia_digital.i(callback, strK, 7));
    }

    public final void onCircleTap(@NotNull String circleIdArg, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(circleIdArg, "circleIdArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strK = B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onCircleTap", this.messageChannelSuffix.length() > 0 ? B.l.k(".", this.messageChannelSuffix) : "");
        new BasicMessageChannel(this.binaryMessenger, strK, INSTANCE.getCodec()).send(C2979o.c(circleIdArg), new com.medallia.digital.medallia_digital.i(callback, strK, 9));
    }

    public final void onClusterTap(@NotNull PlatformCluster clusterArg, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(clusterArg, "clusterArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strK = B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onClusterTap", this.messageChannelSuffix.length() > 0 ? B.l.k(".", this.messageChannelSuffix) : "");
        new BasicMessageChannel(this.binaryMessenger, strK, INSTANCE.getCodec()).send(C2979o.c(clusterArg), new com.medallia.digital.medallia_digital.h(callback, strK, 8));
    }

    public final void onGroundOverlayTap(@NotNull String groundOverlayIdArg, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(groundOverlayIdArg, "groundOverlayIdArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strK = B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onGroundOverlayTap", this.messageChannelSuffix.length() > 0 ? B.l.k(".", this.messageChannelSuffix) : "");
        new BasicMessageChannel(this.binaryMessenger, strK, INSTANCE.getCodec()).send(C2979o.c(groundOverlayIdArg), new m(callback, strK, 2));
    }

    public final void onInfoWindowTap(@NotNull String markerIdArg, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(markerIdArg, "markerIdArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strK = B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onInfoWindowTap", this.messageChannelSuffix.length() > 0 ? B.l.k(".", this.messageChannelSuffix) : "");
        new BasicMessageChannel(this.binaryMessenger, strK, INSTANCE.getCodec()).send(C2979o.c(markerIdArg), new com.medallia.digital.medallia_digital.i(callback, strK, 5));
    }

    public final void onLongPress(@NotNull PlatformLatLng positionArg, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(positionArg, "positionArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strK = B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onLongPress", this.messageChannelSuffix.length() > 0 ? B.l.k(".", this.messageChannelSuffix) : "");
        new BasicMessageChannel(this.binaryMessenger, strK, INSTANCE.getCodec()).send(C2979o.c(positionArg), new com.medallia.digital.medallia_digital.h(callback, strK, 5));
    }

    public final void onMarkerDrag(@NotNull String markerIdArg, @NotNull PlatformLatLng positionArg, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(markerIdArg, "markerIdArg");
        Intrinsics.checkNotNullParameter(positionArg, "positionArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strK = B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onMarkerDrag", this.messageChannelSuffix.length() > 0 ? B.l.k(".", this.messageChannelSuffix) : "");
        new BasicMessageChannel(this.binaryMessenger, strK, INSTANCE.getCodec()).send(p174kotlin.collections.p.g(markerIdArg, positionArg), new com.medallia.digital.medallia_digital.i(callback, strK, 6));
    }

    public final void onMarkerDragEnd(@NotNull String markerIdArg, @NotNull PlatformLatLng positionArg, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(markerIdArg, "markerIdArg");
        Intrinsics.checkNotNullParameter(positionArg, "positionArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strK = B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onMarkerDragEnd", this.messageChannelSuffix.length() > 0 ? B.l.k(".", this.messageChannelSuffix) : "");
        new BasicMessageChannel(this.binaryMessenger, strK, INSTANCE.getCodec()).send(p174kotlin.collections.p.g(markerIdArg, positionArg), new m(callback, strK, 0));
    }

    public final void onMarkerDragStart(@NotNull String markerIdArg, @NotNull PlatformLatLng positionArg, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(markerIdArg, "markerIdArg");
        Intrinsics.checkNotNullParameter(positionArg, "positionArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strK = B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onMarkerDragStart", this.messageChannelSuffix.length() > 0 ? B.l.k(".", this.messageChannelSuffix) : "");
        new BasicMessageChannel(this.binaryMessenger, strK, INSTANCE.getCodec()).send(p174kotlin.collections.p.g(markerIdArg, positionArg), new m(callback, strK, 4));
    }

    public final void onMarkerTap(@NotNull String markerIdArg, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(markerIdArg, "markerIdArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strK = B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onMarkerTap", this.messageChannelSuffix.length() > 0 ? B.l.k(".", this.messageChannelSuffix) : "");
        new BasicMessageChannel(this.binaryMessenger, strK, INSTANCE.getCodec()).send(C2979o.c(markerIdArg), new com.medallia.digital.medallia_digital.h(callback, strK, 6));
    }

    public final void onPolygonTap(@NotNull String polygonIdArg, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(polygonIdArg, "polygonIdArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strK = B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onPolygonTap", this.messageChannelSuffix.length() > 0 ? B.l.k(".", this.messageChannelSuffix) : "");
        new BasicMessageChannel(this.binaryMessenger, strK, INSTANCE.getCodec()).send(C2979o.c(polygonIdArg), new m(callback, strK, 5));
    }

    public final void onPolylineTap(@NotNull String polylineIdArg, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(polylineIdArg, "polylineIdArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strK = B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onPolylineTap", this.messageChannelSuffix.length() > 0 ? B.l.k(".", this.messageChannelSuffix) : "");
        new BasicMessageChannel(this.binaryMessenger, strK, INSTANCE.getCodec()).send(C2979o.c(polylineIdArg), new m(callback, strK, 1));
    }

    public final void onTap(@NotNull PlatformLatLng positionArg, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(positionArg, "positionArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strK = B.l.k("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onTap", this.messageChannelSuffix.length() > 0 ? B.l.k(".", this.messageChannelSuffix) : "");
        new BasicMessageChannel(this.binaryMessenger, strK, INSTANCE.getCodec()).send(C2979o.c(positionArg), new com.medallia.digital.medallia_digital.h(callback, strK, 7));
    }
}
