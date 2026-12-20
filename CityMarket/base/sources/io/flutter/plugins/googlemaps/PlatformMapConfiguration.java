package io.flutter.plugins.googlemaps;

import java.util.List;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001a\b\u0086\b\u0018\u0000 [2\u00020\u0001:\u0001[Bÿ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u000e\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010>J\u0014\u0010?\u001a\u00020\u00032\b\u0010@\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010A\u001a\u00020BH\u0096\u0080\u0004J\u0010\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010!J\u000b\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010!J\u000b\u0010P\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u0010\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010!J\t\u0010U\u001a\u00020\u001aHÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\u0088\u0002\u0010X\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÆ\u0001¢\u0006\u0002\u0010YJ\n\u0010Z\u001a\u00020\u001cHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b)\u0010!R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b*\u0010!R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b+\u0010!R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b,\u0010!R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b-\u0010!R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b.\u0010!R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b/\u0010!R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b0\u0010!R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b1\u0010!R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b4\u0010!R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b5\u0010!R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b6\u0010!R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b7\u0010!R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b<\u0010;¨\u0006\\"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformMapConfiguration;", "", "compassEnabled", "", "cameraTargetBounds", "Lio/flutter/plugins/googlemaps/PlatformCameraTargetBounds;", "mapType", "Lio/flutter/plugins/googlemaps/PlatformMapType;", "minMaxZoomPreference", "Lio/flutter/plugins/googlemaps/PlatformZoomRange;", "mapToolbarEnabled", "rotateGesturesEnabled", "scrollGesturesEnabled", "tiltGesturesEnabled", "trackCameraPosition", "zoomControlsEnabled", "zoomGesturesEnabled", "myLocationEnabled", "myLocationButtonEnabled", "padding", "Lio/flutter/plugins/googlemaps/PlatformEdgeInsets;", "indoorViewEnabled", "trafficEnabled", "buildingsEnabled", "liteModeEnabled", "markerType", "Lio/flutter/plugins/googlemaps/PlatformMarkerType;", "mapId", "", "style", "<init>", "(Ljava/lang/Boolean;Lio/flutter/plugins/googlemaps/PlatformCameraTargetBounds;Lio/flutter/plugins/googlemaps/PlatformMapType;Lio/flutter/plugins/googlemaps/PlatformZoomRange;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lio/flutter/plugins/googlemaps/PlatformEdgeInsets;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lio/flutter/plugins/googlemaps/PlatformMarkerType;Ljava/lang/String;Ljava/lang/String;)V", "getCompassEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCameraTargetBounds", "()Lio/flutter/plugins/googlemaps/PlatformCameraTargetBounds;", "getMapType", "()Lio/flutter/plugins/googlemaps/PlatformMapType;", "getMinMaxZoomPreference", "()Lio/flutter/plugins/googlemaps/PlatformZoomRange;", "getMapToolbarEnabled", "getRotateGesturesEnabled", "getScrollGesturesEnabled", "getTiltGesturesEnabled", "getTrackCameraPosition", "getZoomControlsEnabled", "getZoomGesturesEnabled", "getMyLocationEnabled", "getMyLocationButtonEnabled", "getPadding", "()Lio/flutter/plugins/googlemaps/PlatformEdgeInsets;", "getIndoorViewEnabled", "getTrafficEnabled", "getBuildingsEnabled", "getLiteModeEnabled", "getMarkerType", "()Lio/flutter/plugins/googlemaps/PlatformMarkerType;", "getMapId", "()Ljava/lang/String;", "getStyle", "toList", "", "equals", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "(Ljava/lang/Boolean;Lio/flutter/plugins/googlemaps/PlatformCameraTargetBounds;Lio/flutter/plugins/googlemaps/PlatformMapType;Lio/flutter/plugins/googlemaps/PlatformZoomRange;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lio/flutter/plugins/googlemaps/PlatformEdgeInsets;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lio/flutter/plugins/googlemaps/PlatformMarkerType;Ljava/lang/String;Ljava/lang/String;)Lio/flutter/plugins/googlemaps/PlatformMapConfiguration;", "toString", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformMapConfiguration {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final Boolean buildingsEnabled;

    @Nullable
    private final PlatformCameraTargetBounds cameraTargetBounds;

    @Nullable
    private final Boolean compassEnabled;

    @Nullable
    private final Boolean indoorViewEnabled;

    @Nullable
    private final Boolean liteModeEnabled;

    @Nullable
    private final String mapId;

    @Nullable
    private final Boolean mapToolbarEnabled;

    @Nullable
    private final PlatformMapType mapType;

    @NotNull
    private final PlatformMarkerType markerType;

    @Nullable
    private final PlatformZoomRange minMaxZoomPreference;

    @Nullable
    private final Boolean myLocationButtonEnabled;

    @Nullable
    private final Boolean myLocationEnabled;

    @Nullable
    private final PlatformEdgeInsets padding;

    @Nullable
    private final Boolean rotateGesturesEnabled;

    @Nullable
    private final Boolean scrollGesturesEnabled;

    @Nullable
    private final String style;

    @Nullable
    private final Boolean tiltGesturesEnabled;

    @Nullable
    private final Boolean trackCameraPosition;

    @Nullable
    private final Boolean trafficEnabled;

    @Nullable
    private final Boolean zoomControlsEnabled;

    @Nullable
    private final Boolean zoomGesturesEnabled;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformMapConfiguration$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformMapConfiguration;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformMapConfiguration fromList(@NotNull List<? extends Object> pigeonVar_list) {
            Intrinsics.checkNotNullParameter(pigeonVar_list, "pigeonVar_list");
            Boolean bool = (Boolean) pigeonVar_list.get(0);
            PlatformCameraTargetBounds platformCameraTargetBounds = (PlatformCameraTargetBounds) pigeonVar_list.get(1);
            PlatformMapType platformMapType = (PlatformMapType) pigeonVar_list.get(2);
            PlatformZoomRange platformZoomRange = (PlatformZoomRange) pigeonVar_list.get(3);
            Boolean bool2 = (Boolean) pigeonVar_list.get(4);
            Boolean bool3 = (Boolean) pigeonVar_list.get(5);
            Boolean bool4 = (Boolean) pigeonVar_list.get(6);
            Boolean bool5 = (Boolean) pigeonVar_list.get(7);
            Boolean bool6 = (Boolean) pigeonVar_list.get(8);
            Boolean bool7 = (Boolean) pigeonVar_list.get(9);
            Boolean bool8 = (Boolean) pigeonVar_list.get(10);
            Boolean bool9 = (Boolean) pigeonVar_list.get(11);
            Boolean bool10 = (Boolean) pigeonVar_list.get(12);
            PlatformEdgeInsets platformEdgeInsets = (PlatformEdgeInsets) pigeonVar_list.get(13);
            Boolean bool11 = (Boolean) pigeonVar_list.get(14);
            Boolean bool12 = (Boolean) pigeonVar_list.get(15);
            Boolean bool13 = (Boolean) pigeonVar_list.get(16);
            Boolean bool14 = (Boolean) pigeonVar_list.get(17);
            Object obj = pigeonVar_list.get(18);
            Intrinsics.d(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMarkerType");
            return new PlatformMapConfiguration(bool, platformCameraTargetBounds, platformMapType, platformZoomRange, bool2, bool3, bool4, bool5, bool6, bool7, bool8, bool9, bool10, platformEdgeInsets, bool11, bool12, bool13, bool14, (PlatformMarkerType) obj, (String) pigeonVar_list.get(19), (String) pigeonVar_list.get(20));
        }
    }

    public PlatformMapConfiguration(@Nullable Boolean bool, @Nullable PlatformCameraTargetBounds platformCameraTargetBounds, @Nullable PlatformMapType platformMapType, @Nullable PlatformZoomRange platformZoomRange, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Boolean bool5, @Nullable Boolean bool6, @Nullable Boolean bool7, @Nullable Boolean bool8, @Nullable Boolean bool9, @Nullable Boolean bool10, @Nullable PlatformEdgeInsets platformEdgeInsets, @Nullable Boolean bool11, @Nullable Boolean bool12, @Nullable Boolean bool13, @Nullable Boolean bool14, @NotNull PlatformMarkerType markerType, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(markerType, "markerType");
        this.compassEnabled = bool;
        this.cameraTargetBounds = platformCameraTargetBounds;
        this.mapType = platformMapType;
        this.minMaxZoomPreference = platformZoomRange;
        this.mapToolbarEnabled = bool2;
        this.rotateGesturesEnabled = bool3;
        this.scrollGesturesEnabled = bool4;
        this.tiltGesturesEnabled = bool5;
        this.trackCameraPosition = bool6;
        this.zoomControlsEnabled = bool7;
        this.zoomGesturesEnabled = bool8;
        this.myLocationEnabled = bool9;
        this.myLocationButtonEnabled = bool10;
        this.padding = platformEdgeInsets;
        this.indoorViewEnabled = bool11;
        this.trafficEnabled = bool12;
        this.buildingsEnabled = bool13;
        this.liteModeEnabled = bool14;
        this.markerType = markerType;
        this.mapId = str;
        this.style = str2;
    }

    public /* synthetic */ PlatformMapConfiguration(Boolean bool, PlatformCameraTargetBounds platformCameraTargetBounds, PlatformMapType platformMapType, PlatformZoomRange platformZoomRange, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, PlatformEdgeInsets platformEdgeInsets, Boolean bool11, Boolean bool12, Boolean bool13, Boolean bool14, PlatformMarkerType platformMarkerType, String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : platformCameraTargetBounds, (i10 & 4) != 0 ? null : platformMapType, (i10 & 8) != 0 ? null : platformZoomRange, (i10 & 16) != 0 ? null : bool2, (i10 & 32) != 0 ? null : bool3, (i10 & 64) != 0 ? null : bool4, (i10 & 128) != 0 ? null : bool5, (i10 & 256) != 0 ? null : bool6, (i10 & 512) != 0 ? null : bool7, (i10 & 1024) != 0 ? null : bool8, (i10 & 2048) != 0 ? null : bool9, (i10 & 4096) != 0 ? null : bool10, (i10 & Segment.SIZE) != 0 ? null : platformEdgeInsets, (i10 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : bool11, (32768 & i10) != 0 ? null : bool12, (65536 & i10) != 0 ? null : bool13, (131072 & i10) != 0 ? null : bool14, platformMarkerType, (524288 & i10) != 0 ? null : str, (i10 & 1048576) != 0 ? null : str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getCompassEnabled() {
        return this.compassEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getZoomControlsEnabled() {
        return this.zoomControlsEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getZoomGesturesEnabled() {
        return this.zoomGesturesEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getMyLocationEnabled() {
        return this.myLocationEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getMyLocationButtonEnabled() {
        return this.myLocationButtonEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final PlatformEdgeInsets getPadding() {
        return this.padding;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Boolean getIndoorViewEnabled() {
        return this.indoorViewEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Boolean getTrafficEnabled() {
        return this.trafficEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Boolean getBuildingsEnabled() {
        return this.buildingsEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Boolean getLiteModeEnabled() {
        return this.liteModeEnabled;
    }

    @NotNull
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final PlatformMarkerType getMarkerType() {
        return this.markerType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlatformCameraTargetBounds getCameraTargetBounds() {
        return this.cameraTargetBounds;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getMapId() {
        return this.mapId;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getStyle() {
        return this.style;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PlatformMapType getMapType() {
        return this.mapType;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PlatformZoomRange getMinMaxZoomPreference() {
        return this.minMaxZoomPreference;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getMapToolbarEnabled() {
        return this.mapToolbarEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getRotateGesturesEnabled() {
        return this.rotateGesturesEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getScrollGesturesEnabled() {
        return this.scrollGesturesEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getTiltGesturesEnabled() {
        return this.tiltGesturesEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getTrackCameraPosition() {
        return this.trackCameraPosition;
    }

    @NotNull
    public final PlatformMapConfiguration copy(@Nullable Boolean compassEnabled, @Nullable PlatformCameraTargetBounds cameraTargetBounds, @Nullable PlatformMapType mapType, @Nullable PlatformZoomRange minMaxZoomPreference, @Nullable Boolean mapToolbarEnabled, @Nullable Boolean rotateGesturesEnabled, @Nullable Boolean scrollGesturesEnabled, @Nullable Boolean tiltGesturesEnabled, @Nullable Boolean trackCameraPosition, @Nullable Boolean zoomControlsEnabled, @Nullable Boolean zoomGesturesEnabled, @Nullable Boolean myLocationEnabled, @Nullable Boolean myLocationButtonEnabled, @Nullable PlatformEdgeInsets padding, @Nullable Boolean indoorViewEnabled, @Nullable Boolean trafficEnabled, @Nullable Boolean buildingsEnabled, @Nullable Boolean liteModeEnabled, @NotNull PlatformMarkerType markerType, @Nullable String mapId, @Nullable String style) {
        Intrinsics.checkNotNullParameter(markerType, "markerType");
        return new PlatformMapConfiguration(compassEnabled, cameraTargetBounds, mapType, minMaxZoomPreference, mapToolbarEnabled, rotateGesturesEnabled, scrollGesturesEnabled, tiltGesturesEnabled, trackCameraPosition, zoomControlsEnabled, zoomGesturesEnabled, myLocationEnabled, myLocationButtonEnabled, padding, indoorViewEnabled, trafficEnabled, buildingsEnabled, liteModeEnabled, markerType, mapId, style);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformMapConfiguration.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        PlatformMapConfiguration platformMapConfiguration = (PlatformMapConfiguration) other;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return messagesPigeonUtils.deepEquals(this.compassEnabled, platformMapConfiguration.compassEnabled) && messagesPigeonUtils.deepEquals(this.cameraTargetBounds, platformMapConfiguration.cameraTargetBounds) && messagesPigeonUtils.deepEquals(this.mapType, platformMapConfiguration.mapType) && messagesPigeonUtils.deepEquals(this.minMaxZoomPreference, platformMapConfiguration.minMaxZoomPreference) && messagesPigeonUtils.deepEquals(this.mapToolbarEnabled, platformMapConfiguration.mapToolbarEnabled) && messagesPigeonUtils.deepEquals(this.rotateGesturesEnabled, platformMapConfiguration.rotateGesturesEnabled) && messagesPigeonUtils.deepEquals(this.scrollGesturesEnabled, platformMapConfiguration.scrollGesturesEnabled) && messagesPigeonUtils.deepEquals(this.tiltGesturesEnabled, platformMapConfiguration.tiltGesturesEnabled) && messagesPigeonUtils.deepEquals(this.trackCameraPosition, platformMapConfiguration.trackCameraPosition) && messagesPigeonUtils.deepEquals(this.zoomControlsEnabled, platformMapConfiguration.zoomControlsEnabled) && messagesPigeonUtils.deepEquals(this.zoomGesturesEnabled, platformMapConfiguration.zoomGesturesEnabled) && messagesPigeonUtils.deepEquals(this.myLocationEnabled, platformMapConfiguration.myLocationEnabled) && messagesPigeonUtils.deepEquals(this.myLocationButtonEnabled, platformMapConfiguration.myLocationButtonEnabled) && messagesPigeonUtils.deepEquals(this.padding, platformMapConfiguration.padding) && messagesPigeonUtils.deepEquals(this.indoorViewEnabled, platformMapConfiguration.indoorViewEnabled) && messagesPigeonUtils.deepEquals(this.trafficEnabled, platformMapConfiguration.trafficEnabled) && messagesPigeonUtils.deepEquals(this.buildingsEnabled, platformMapConfiguration.buildingsEnabled) && messagesPigeonUtils.deepEquals(this.liteModeEnabled, platformMapConfiguration.liteModeEnabled) && messagesPigeonUtils.deepEquals(this.markerType, platformMapConfiguration.markerType) && messagesPigeonUtils.deepEquals(this.mapId, platformMapConfiguration.mapId) && messagesPigeonUtils.deepEquals(this.style, platformMapConfiguration.style);
    }

    @Nullable
    public final Boolean getBuildingsEnabled() {
        return this.buildingsEnabled;
    }

    @Nullable
    public final PlatformCameraTargetBounds getCameraTargetBounds() {
        return this.cameraTargetBounds;
    }

    @Nullable
    public final Boolean getCompassEnabled() {
        return this.compassEnabled;
    }

    @Nullable
    public final Boolean getIndoorViewEnabled() {
        return this.indoorViewEnabled;
    }

    @Nullable
    public final Boolean getLiteModeEnabled() {
        return this.liteModeEnabled;
    }

    @Nullable
    public final String getMapId() {
        return this.mapId;
    }

    @Nullable
    public final Boolean getMapToolbarEnabled() {
        return this.mapToolbarEnabled;
    }

    @Nullable
    public final PlatformMapType getMapType() {
        return this.mapType;
    }

    @NotNull
    public final PlatformMarkerType getMarkerType() {
        return this.markerType;
    }

    @Nullable
    public final PlatformZoomRange getMinMaxZoomPreference() {
        return this.minMaxZoomPreference;
    }

    @Nullable
    public final Boolean getMyLocationButtonEnabled() {
        return this.myLocationButtonEnabled;
    }

    @Nullable
    public final Boolean getMyLocationEnabled() {
        return this.myLocationEnabled;
    }

    @Nullable
    public final PlatformEdgeInsets getPadding() {
        return this.padding;
    }

    @Nullable
    public final Boolean getRotateGesturesEnabled() {
        return this.rotateGesturesEnabled;
    }

    @Nullable
    public final Boolean getScrollGesturesEnabled() {
        return this.scrollGesturesEnabled;
    }

    @Nullable
    public final String getStyle() {
        return this.style;
    }

    @Nullable
    public final Boolean getTiltGesturesEnabled() {
        return this.tiltGesturesEnabled;
    }

    @Nullable
    public final Boolean getTrackCameraPosition() {
        return this.trackCameraPosition;
    }

    @Nullable
    public final Boolean getTrafficEnabled() {
        return this.trafficEnabled;
    }

    @Nullable
    public final Boolean getZoomControlsEnabled() {
        return this.zoomControlsEnabled;
    }

    @Nullable
    public final Boolean getZoomGesturesEnabled() {
        return this.zoomGesturesEnabled;
    }

    public int hashCode() {
        int iHashCode = PlatformMapConfiguration.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((((((((((((((((((((((((((((((((((iHashCode + messagesPigeonUtils.deepHash(this.compassEnabled)) * 31) + messagesPigeonUtils.deepHash(this.cameraTargetBounds)) * 31) + messagesPigeonUtils.deepHash(this.mapType)) * 31) + messagesPigeonUtils.deepHash(this.minMaxZoomPreference)) * 31) + messagesPigeonUtils.deepHash(this.mapToolbarEnabled)) * 31) + messagesPigeonUtils.deepHash(this.rotateGesturesEnabled)) * 31) + messagesPigeonUtils.deepHash(this.scrollGesturesEnabled)) * 31) + messagesPigeonUtils.deepHash(this.tiltGesturesEnabled)) * 31) + messagesPigeonUtils.deepHash(this.trackCameraPosition)) * 31) + messagesPigeonUtils.deepHash(this.zoomControlsEnabled)) * 31) + messagesPigeonUtils.deepHash(this.zoomGesturesEnabled)) * 31) + messagesPigeonUtils.deepHash(this.myLocationEnabled)) * 31) + messagesPigeonUtils.deepHash(this.myLocationButtonEnabled)) * 31) + messagesPigeonUtils.deepHash(this.padding)) * 31) + messagesPigeonUtils.deepHash(this.indoorViewEnabled)) * 31) + messagesPigeonUtils.deepHash(this.trafficEnabled)) * 31) + messagesPigeonUtils.deepHash(this.buildingsEnabled)) * 31) + messagesPigeonUtils.deepHash(this.liteModeEnabled)) * 31) + messagesPigeonUtils.deepHash(this.markerType)) * 31) + messagesPigeonUtils.deepHash(this.mapId)) * 31) + messagesPigeonUtils.deepHash(this.style);
    }

    @NotNull
    public final List<Object> toList() {
        return p174kotlin.collections.p.g(this.compassEnabled, this.cameraTargetBounds, this.mapType, this.minMaxZoomPreference, this.mapToolbarEnabled, this.rotateGesturesEnabled, this.scrollGesturesEnabled, this.tiltGesturesEnabled, this.trackCameraPosition, this.zoomControlsEnabled, this.zoomGesturesEnabled, this.myLocationEnabled, this.myLocationButtonEnabled, this.padding, this.indoorViewEnabled, this.trafficEnabled, this.buildingsEnabled, this.liteModeEnabled, this.markerType, this.mapId, this.style);
    }

    @NotNull
    public String toString() {
        Boolean bool = this.compassEnabled;
        PlatformCameraTargetBounds platformCameraTargetBounds = this.cameraTargetBounds;
        PlatformMapType platformMapType = this.mapType;
        PlatformZoomRange platformZoomRange = this.minMaxZoomPreference;
        Boolean bool2 = this.mapToolbarEnabled;
        Boolean bool3 = this.rotateGesturesEnabled;
        Boolean bool4 = this.scrollGesturesEnabled;
        Boolean bool5 = this.tiltGesturesEnabled;
        Boolean bool6 = this.trackCameraPosition;
        Boolean bool7 = this.zoomControlsEnabled;
        Boolean bool8 = this.zoomGesturesEnabled;
        Boolean bool9 = this.myLocationEnabled;
        Boolean bool10 = this.myLocationButtonEnabled;
        PlatformEdgeInsets platformEdgeInsets = this.padding;
        Boolean bool11 = this.indoorViewEnabled;
        Boolean bool12 = this.trafficEnabled;
        Boolean bool13 = this.buildingsEnabled;
        Boolean bool14 = this.liteModeEnabled;
        PlatformMarkerType platformMarkerType = this.markerType;
        String str = this.mapId;
        String str2 = this.style;
        StringBuilder sb2 = new StringBuilder("PlatformMapConfiguration(compassEnabled=");
        sb2.append(bool);
        sb2.append(", cameraTargetBounds=");
        sb2.append(platformCameraTargetBounds);
        sb2.append(", mapType=");
        sb2.append(platformMapType);
        sb2.append(", minMaxZoomPreference=");
        sb2.append(platformZoomRange);
        sb2.append(", mapToolbarEnabled=");
        sb2.append(bool2);
        sb2.append(", rotateGesturesEnabled=");
        sb2.append(bool3);
        sb2.append(", scrollGesturesEnabled=");
        sb2.append(bool4);
        sb2.append(", tiltGesturesEnabled=");
        sb2.append(bool5);
        sb2.append(", trackCameraPosition=");
        sb2.append(bool6);
        sb2.append(", zoomControlsEnabled=");
        sb2.append(bool7);
        sb2.append(", zoomGesturesEnabled=");
        sb2.append(bool8);
        sb2.append(", myLocationEnabled=");
        sb2.append(bool9);
        sb2.append(", myLocationButtonEnabled=");
        sb2.append(bool10);
        sb2.append(", padding=");
        sb2.append(platformEdgeInsets);
        sb2.append(", indoorViewEnabled=");
        sb2.append(bool11);
        sb2.append(", trafficEnabled=");
        sb2.append(bool12);
        sb2.append(", buildingsEnabled=");
        sb2.append(bool13);
        sb2.append(", liteModeEnabled=");
        sb2.append(bool14);
        sb2.append(", markerType=");
        sb2.append(platformMarkerType);
        sb2.append(", mapId=");
        sb2.append(str);
        sb2.append(", style=");
        return p246p8.a.h(str2, ")", sb2);
    }
}
