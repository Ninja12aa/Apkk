package io.flutter.plugins.googlemaps;

import B.AbstractC0020i;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.List;

/* loaded from: classes.dex */
public final class PlatformMapConfiguration {
    public static final Companion Companion = new Companion(null);
    private final Boolean buildingsEnabled;
    private final PlatformCameraTargetBounds cameraTargetBounds;
    private final Boolean compassEnabled;
    private final Boolean indoorViewEnabled;
    private final Boolean liteModeEnabled;
    private final String mapId;
    private final Boolean mapToolbarEnabled;
    private final PlatformMapType mapType;
    private final PlatformMarkerType markerType;
    private final PlatformZoomRange minMaxZoomPreference;
    private final Boolean myLocationButtonEnabled;
    private final Boolean myLocationEnabled;
    private final PlatformEdgeInsets padding;
    private final Boolean rotateGesturesEnabled;
    private final Boolean scrollGesturesEnabled;
    private final String style;
    private final Boolean tiltGesturesEnabled;
    private final Boolean trackCameraPosition;
    private final Boolean trafficEnabled;
    private final Boolean zoomControlsEnabled;
    private final Boolean zoomGesturesEnabled;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformMapConfiguration fromList(List<? extends Object> pigeonVar_list) {
            kotlin.jvm.internal.l.f(pigeonVar_list, "pigeonVar_list");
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
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMarkerType");
            return new PlatformMapConfiguration(bool, platformCameraTargetBounds, platformMapType, platformZoomRange, bool2, bool3, bool4, bool5, bool6, bool7, bool8, bool9, bool10, platformEdgeInsets, bool11, bool12, bool13, bool14, (PlatformMarkerType) obj, (String) pigeonVar_list.get(19), (String) pigeonVar_list.get(20));
        }

        private Companion() {
        }
    }

    public PlatformMapConfiguration(Boolean bool, PlatformCameraTargetBounds platformCameraTargetBounds, PlatformMapType platformMapType, PlatformZoomRange platformZoomRange, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, PlatformEdgeInsets platformEdgeInsets, Boolean bool11, Boolean bool12, Boolean bool13, Boolean bool14, PlatformMarkerType markerType, String str, String str2) {
        kotlin.jvm.internal.l.f(markerType, "markerType");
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

    public static /* synthetic */ PlatformMapConfiguration copy$default(PlatformMapConfiguration platformMapConfiguration, Boolean bool, PlatformCameraTargetBounds platformCameraTargetBounds, PlatformMapType platformMapType, PlatformZoomRange platformZoomRange, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, PlatformEdgeInsets platformEdgeInsets, Boolean bool11, Boolean bool12, Boolean bool13, Boolean bool14, PlatformMarkerType platformMarkerType, String str, String str2, int i5, Object obj) {
        String str3;
        String str4;
        Boolean bool15 = (i5 & 1) != 0 ? platformMapConfiguration.compassEnabled : bool;
        PlatformCameraTargetBounds platformCameraTargetBounds2 = (i5 & 2) != 0 ? platformMapConfiguration.cameraTargetBounds : platformCameraTargetBounds;
        PlatformMapType platformMapType2 = (i5 & 4) != 0 ? platformMapConfiguration.mapType : platformMapType;
        PlatformZoomRange platformZoomRange2 = (i5 & 8) != 0 ? platformMapConfiguration.minMaxZoomPreference : platformZoomRange;
        Boolean bool16 = (i5 & 16) != 0 ? platformMapConfiguration.mapToolbarEnabled : bool2;
        Boolean bool17 = (i5 & 32) != 0 ? platformMapConfiguration.rotateGesturesEnabled : bool3;
        Boolean bool18 = (i5 & 64) != 0 ? platformMapConfiguration.scrollGesturesEnabled : bool4;
        Boolean bool19 = (i5 & 128) != 0 ? platformMapConfiguration.tiltGesturesEnabled : bool5;
        Boolean bool20 = (i5 & 256) != 0 ? platformMapConfiguration.trackCameraPosition : bool6;
        Boolean bool21 = (i5 & 512) != 0 ? platformMapConfiguration.zoomControlsEnabled : bool7;
        Boolean bool22 = (i5 & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0 ? platformMapConfiguration.zoomGesturesEnabled : bool8;
        Boolean bool23 = (i5 & 2048) != 0 ? platformMapConfiguration.myLocationEnabled : bool9;
        Boolean bool24 = (i5 & 4096) != 0 ? platformMapConfiguration.myLocationButtonEnabled : bool10;
        PlatformEdgeInsets platformEdgeInsets2 = (i5 & UserMetadata.MAX_INTERNAL_KEY_SIZE) != 0 ? platformMapConfiguration.padding : platformEdgeInsets;
        Boolean bool25 = bool15;
        Boolean bool26 = (i5 & 16384) != 0 ? platformMapConfiguration.indoorViewEnabled : bool11;
        Boolean bool27 = (i5 & 32768) != 0 ? platformMapConfiguration.trafficEnabled : bool12;
        Boolean bool28 = (i5 & 65536) != 0 ? platformMapConfiguration.buildingsEnabled : bool13;
        Boolean bool29 = (i5 & 131072) != 0 ? platformMapConfiguration.liteModeEnabled : bool14;
        PlatformMarkerType platformMarkerType2 = (i5 & 262144) != 0 ? platformMapConfiguration.markerType : platformMarkerType;
        String str5 = (i5 & 524288) != 0 ? platformMapConfiguration.mapId : str;
        if ((i5 & 1048576) != 0) {
            str4 = str5;
            str3 = platformMapConfiguration.style;
        } else {
            str3 = str2;
            str4 = str5;
        }
        return platformMapConfiguration.copy(bool25, platformCameraTargetBounds2, platformMapType2, platformZoomRange2, bool16, bool17, bool18, bool19, bool20, bool21, bool22, bool23, bool24, platformEdgeInsets2, bool26, bool27, bool28, bool29, platformMarkerType2, str4, str3);
    }

    public final Boolean component1() {
        return this.compassEnabled;
    }

    public final Boolean component10() {
        return this.zoomControlsEnabled;
    }

    public final Boolean component11() {
        return this.zoomGesturesEnabled;
    }

    public final Boolean component12() {
        return this.myLocationEnabled;
    }

    public final Boolean component13() {
        return this.myLocationButtonEnabled;
    }

    public final PlatformEdgeInsets component14() {
        return this.padding;
    }

    public final Boolean component15() {
        return this.indoorViewEnabled;
    }

    public final Boolean component16() {
        return this.trafficEnabled;
    }

    public final Boolean component17() {
        return this.buildingsEnabled;
    }

    public final Boolean component18() {
        return this.liteModeEnabled;
    }

    public final PlatformMarkerType component19() {
        return this.markerType;
    }

    public final PlatformCameraTargetBounds component2() {
        return this.cameraTargetBounds;
    }

    public final String component20() {
        return this.mapId;
    }

    public final String component21() {
        return this.style;
    }

    public final PlatformMapType component3() {
        return this.mapType;
    }

    public final PlatformZoomRange component4() {
        return this.minMaxZoomPreference;
    }

    public final Boolean component5() {
        return this.mapToolbarEnabled;
    }

    public final Boolean component6() {
        return this.rotateGesturesEnabled;
    }

    public final Boolean component7() {
        return this.scrollGesturesEnabled;
    }

    public final Boolean component8() {
        return this.tiltGesturesEnabled;
    }

    public final Boolean component9() {
        return this.trackCameraPosition;
    }

    public final PlatformMapConfiguration copy(Boolean bool, PlatformCameraTargetBounds platformCameraTargetBounds, PlatformMapType platformMapType, PlatformZoomRange platformZoomRange, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, PlatformEdgeInsets platformEdgeInsets, Boolean bool11, Boolean bool12, Boolean bool13, Boolean bool14, PlatformMarkerType markerType, String str, String str2) {
        kotlin.jvm.internal.l.f(markerType, "markerType");
        return new PlatformMapConfiguration(bool, platformCameraTargetBounds, platformMapType, platformZoomRange, bool2, bool3, bool4, bool5, bool6, bool7, bool8, bool9, bool10, platformEdgeInsets, bool11, bool12, bool13, bool14, markerType, str, str2);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformMapConfiguration.class)) {
            if (this == obj) {
                return true;
            }
            PlatformMapConfiguration platformMapConfiguration = (PlatformMapConfiguration) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.compassEnabled, platformMapConfiguration.compassEnabled) && messagesPigeonUtils.deepEquals(this.cameraTargetBounds, platformMapConfiguration.cameraTargetBounds) && messagesPigeonUtils.deepEquals(this.mapType, platformMapConfiguration.mapType) && messagesPigeonUtils.deepEquals(this.minMaxZoomPreference, platformMapConfiguration.minMaxZoomPreference) && messagesPigeonUtils.deepEquals(this.mapToolbarEnabled, platformMapConfiguration.mapToolbarEnabled) && messagesPigeonUtils.deepEquals(this.rotateGesturesEnabled, platformMapConfiguration.rotateGesturesEnabled) && messagesPigeonUtils.deepEquals(this.scrollGesturesEnabled, platformMapConfiguration.scrollGesturesEnabled) && messagesPigeonUtils.deepEquals(this.tiltGesturesEnabled, platformMapConfiguration.tiltGesturesEnabled) && messagesPigeonUtils.deepEquals(this.trackCameraPosition, platformMapConfiguration.trackCameraPosition) && messagesPigeonUtils.deepEquals(this.zoomControlsEnabled, platformMapConfiguration.zoomControlsEnabled) && messagesPigeonUtils.deepEquals(this.zoomGesturesEnabled, platformMapConfiguration.zoomGesturesEnabled) && messagesPigeonUtils.deepEquals(this.myLocationEnabled, platformMapConfiguration.myLocationEnabled) && messagesPigeonUtils.deepEquals(this.myLocationButtonEnabled, platformMapConfiguration.myLocationButtonEnabled) && messagesPigeonUtils.deepEquals(this.padding, platformMapConfiguration.padding) && messagesPigeonUtils.deepEquals(this.indoorViewEnabled, platformMapConfiguration.indoorViewEnabled) && messagesPigeonUtils.deepEquals(this.trafficEnabled, platformMapConfiguration.trafficEnabled) && messagesPigeonUtils.deepEquals(this.buildingsEnabled, platformMapConfiguration.buildingsEnabled) && messagesPigeonUtils.deepEquals(this.liteModeEnabled, platformMapConfiguration.liteModeEnabled) && messagesPigeonUtils.deepEquals(this.markerType, platformMapConfiguration.markerType) && messagesPigeonUtils.deepEquals(this.mapId, platformMapConfiguration.mapId) && messagesPigeonUtils.deepEquals(this.style, platformMapConfiguration.style)) {
                return true;
            }
        }
        return false;
    }

    public final Boolean getBuildingsEnabled() {
        return this.buildingsEnabled;
    }

    public final PlatformCameraTargetBounds getCameraTargetBounds() {
        return this.cameraTargetBounds;
    }

    public final Boolean getCompassEnabled() {
        return this.compassEnabled;
    }

    public final Boolean getIndoorViewEnabled() {
        return this.indoorViewEnabled;
    }

    public final Boolean getLiteModeEnabled() {
        return this.liteModeEnabled;
    }

    public final String getMapId() {
        return this.mapId;
    }

    public final Boolean getMapToolbarEnabled() {
        return this.mapToolbarEnabled;
    }

    public final PlatformMapType getMapType() {
        return this.mapType;
    }

    public final PlatformMarkerType getMarkerType() {
        return this.markerType;
    }

    public final PlatformZoomRange getMinMaxZoomPreference() {
        return this.minMaxZoomPreference;
    }

    public final Boolean getMyLocationButtonEnabled() {
        return this.myLocationButtonEnabled;
    }

    public final Boolean getMyLocationEnabled() {
        return this.myLocationEnabled;
    }

    public final PlatformEdgeInsets getPadding() {
        return this.padding;
    }

    public final Boolean getRotateGesturesEnabled() {
        return this.rotateGesturesEnabled;
    }

    public final Boolean getScrollGesturesEnabled() {
        return this.scrollGesturesEnabled;
    }

    public final String getStyle() {
        return this.style;
    }

    public final Boolean getTiltGesturesEnabled() {
        return this.tiltGesturesEnabled;
    }

    public final Boolean getTrackCameraPosition() {
        return this.trackCameraPosition;
    }

    public final Boolean getTrafficEnabled() {
        return this.trafficEnabled;
    }

    public final Boolean getZoomControlsEnabled() {
        return this.zoomControlsEnabled;
    }

    public final Boolean getZoomGesturesEnabled() {
        return this.zoomGesturesEnabled;
    }

    public int hashCode() {
        int hashCode = PlatformMapConfiguration.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((((((((((((((((((((((((((((((((((hashCode + messagesPigeonUtils.deepHash(this.compassEnabled)) * 31) + messagesPigeonUtils.deepHash(this.cameraTargetBounds)) * 31) + messagesPigeonUtils.deepHash(this.mapType)) * 31) + messagesPigeonUtils.deepHash(this.minMaxZoomPreference)) * 31) + messagesPigeonUtils.deepHash(this.mapToolbarEnabled)) * 31) + messagesPigeonUtils.deepHash(this.rotateGesturesEnabled)) * 31) + messagesPigeonUtils.deepHash(this.scrollGesturesEnabled)) * 31) + messagesPigeonUtils.deepHash(this.tiltGesturesEnabled)) * 31) + messagesPigeonUtils.deepHash(this.trackCameraPosition)) * 31) + messagesPigeonUtils.deepHash(this.zoomControlsEnabled)) * 31) + messagesPigeonUtils.deepHash(this.zoomGesturesEnabled)) * 31) + messagesPigeonUtils.deepHash(this.myLocationEnabled)) * 31) + messagesPigeonUtils.deepHash(this.myLocationButtonEnabled)) * 31) + messagesPigeonUtils.deepHash(this.padding)) * 31) + messagesPigeonUtils.deepHash(this.indoorViewEnabled)) * 31) + messagesPigeonUtils.deepHash(this.trafficEnabled)) * 31) + messagesPigeonUtils.deepHash(this.buildingsEnabled)) * 31) + messagesPigeonUtils.deepHash(this.liteModeEnabled)) * 31) + messagesPigeonUtils.deepHash(this.markerType)) * 31) + messagesPigeonUtils.deepHash(this.mapId)) * 31) + messagesPigeonUtils.deepHash(this.style);
    }

    public final List<Object> toList() {
        return G4.l.f(this.compassEnabled, this.cameraTargetBounds, this.mapType, this.minMaxZoomPreference, this.mapToolbarEnabled, this.rotateGesturesEnabled, this.scrollGesturesEnabled, this.tiltGesturesEnabled, this.trackCameraPosition, this.zoomControlsEnabled, this.zoomGesturesEnabled, this.myLocationEnabled, this.myLocationButtonEnabled, this.padding, this.indoorViewEnabled, this.trafficEnabled, this.buildingsEnabled, this.liteModeEnabled, this.markerType, this.mapId, this.style);
    }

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
        StringBuilder sb = new StringBuilder("PlatformMapConfiguration(compassEnabled=");
        sb.append(bool);
        sb.append(", cameraTargetBounds=");
        sb.append(platformCameraTargetBounds);
        sb.append(", mapType=");
        sb.append(platformMapType);
        sb.append(", minMaxZoomPreference=");
        sb.append(platformZoomRange);
        sb.append(", mapToolbarEnabled=");
        sb.append(bool2);
        sb.append(", rotateGesturesEnabled=");
        sb.append(bool3);
        sb.append(", scrollGesturesEnabled=");
        sb.append(bool4);
        sb.append(", tiltGesturesEnabled=");
        sb.append(bool5);
        sb.append(", trackCameraPosition=");
        sb.append(bool6);
        sb.append(", zoomControlsEnabled=");
        sb.append(bool7);
        sb.append(", zoomGesturesEnabled=");
        sb.append(bool8);
        sb.append(", myLocationEnabled=");
        sb.append(bool9);
        sb.append(", myLocationButtonEnabled=");
        sb.append(bool10);
        sb.append(", padding=");
        sb.append(platformEdgeInsets);
        sb.append(", indoorViewEnabled=");
        sb.append(bool11);
        sb.append(", trafficEnabled=");
        sb.append(bool12);
        sb.append(", buildingsEnabled=");
        sb.append(bool13);
        sb.append(", liteModeEnabled=");
        sb.append(bool14);
        sb.append(", markerType=");
        sb.append(platformMarkerType);
        sb.append(", mapId=");
        sb.append(str);
        sb.append(", style=");
        return AbstractC0020i.m(sb, str2, ")");
    }

    public /* synthetic */ PlatformMapConfiguration(Boolean bool, PlatformCameraTargetBounds platformCameraTargetBounds, PlatformMapType platformMapType, PlatformZoomRange platformZoomRange, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, PlatformEdgeInsets platformEdgeInsets, Boolean bool11, Boolean bool12, Boolean bool13, Boolean bool14, PlatformMarkerType platformMarkerType, String str, String str2, int i5, kotlin.jvm.internal.f fVar) {
        this((i5 & 1) != 0 ? null : bool, (i5 & 2) != 0 ? null : platformCameraTargetBounds, (i5 & 4) != 0 ? null : platformMapType, (i5 & 8) != 0 ? null : platformZoomRange, (i5 & 16) != 0 ? null : bool2, (i5 & 32) != 0 ? null : bool3, (i5 & 64) != 0 ? null : bool4, (i5 & 128) != 0 ? null : bool5, (i5 & 256) != 0 ? null : bool6, (i5 & 512) != 0 ? null : bool7, (i5 & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0 ? null : bool8, (i5 & 2048) != 0 ? null : bool9, (i5 & 4096) != 0 ? null : bool10, (i5 & UserMetadata.MAX_INTERNAL_KEY_SIZE) != 0 ? null : platformEdgeInsets, (i5 & 16384) != 0 ? null : bool11, (32768 & i5) != 0 ? null : bool12, (65536 & i5) != 0 ? null : bool13, (131072 & i5) != 0 ? null : bool14, platformMarkerType, (524288 & i5) != 0 ? null : str, (i5 & 1048576) != 0 ? null : str2);
    }
}
