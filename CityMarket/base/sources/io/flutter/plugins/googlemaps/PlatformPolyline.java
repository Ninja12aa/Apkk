package io.flutter.plugins.googlemaps;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u0000 ?2\u00020\u0001:\u0001?Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000e\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fJ\u0014\u0010-\u001a\u00020\u00052\b\u0010.\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010/\u001a\u000200H\u0096\u0080\u0004J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0007HÆ\u0003J\t\u00104\u001a\u00020\u0005HÆ\u0003J\t\u00105\u001a\u00020\nHÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u000f\u00107\u001a\b\u0012\u0004\u0012\u00020\u000f0\fHÆ\u0003J\t\u00108\u001a\u00020\u0011HÆ\u0003J\t\u00109\u001a\u00020\u0011HÆ\u0003J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\t\u0010;\u001a\u00020\u0015HÆ\u0003J\t\u0010<\u001a\u00020\u0015HÆ\u0003J\u008d\u0001\u0010=\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0015HÆ\u0001J\n\u0010>\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0012\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0011\u0010\u0013\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0016\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*¨\u0006@"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformPolyline;", "", "polylineId", "", "consumesTapEvents", "", "color", "Lio/flutter/plugins/googlemaps/PlatformColor;", "geodesic", "jointType", "Lio/flutter/plugins/googlemaps/PlatformJointType;", "patterns", "", "Lio/flutter/plugins/googlemaps/PlatformPatternItem;", "points", "Lio/flutter/plugins/googlemaps/PlatformLatLng;", "startCap", "Lio/flutter/plugins/googlemaps/PlatformCap;", "endCap", "visible", "width", "", "zIndex", "<init>", "(Ljava/lang/String;ZLio/flutter/plugins/googlemaps/PlatformColor;ZLio/flutter/plugins/googlemaps/PlatformJointType;Ljava/util/List;Ljava/util/List;Lio/flutter/plugins/googlemaps/PlatformCap;Lio/flutter/plugins/googlemaps/PlatformCap;ZJJ)V", "getPolylineId", "()Ljava/lang/String;", "getConsumesTapEvents", "()Z", "getColor", "()Lio/flutter/plugins/googlemaps/PlatformColor;", "getGeodesic", "getJointType", "()Lio/flutter/plugins/googlemaps/PlatformJointType;", "getPatterns", "()Ljava/util/List;", "getPoints", "getStartCap", "()Lio/flutter/plugins/googlemaps/PlatformCap;", "getEndCap", "getVisible", "getWidth", "()J", "getZIndex", "toList", "equals", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "toString", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformPolyline {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final PlatformColor color;
    private final boolean consumesTapEvents;

    @NotNull
    private final PlatformCap endCap;
    private final boolean geodesic;

    @NotNull
    private final PlatformJointType jointType;

    @NotNull
    private final List<PlatformPatternItem> patterns;

    @NotNull
    private final List<PlatformLatLng> points;

    @NotNull
    private final String polylineId;

    @NotNull
    private final PlatformCap startCap;
    private final boolean visible;
    private final long width;
    private final long zIndex;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformPolyline$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformPolyline;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformPolyline fromList(@NotNull List<? extends Object> pigeonVar_list) {
            String str = (String) androidx.camera.camera2.pipe.internal.j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.String");
            Object obj = pigeonVar_list.get(1);
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            Object obj2 = pigeonVar_list.get(2);
            Intrinsics.d(obj2, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformColor");
            PlatformColor platformColor = (PlatformColor) obj2;
            Object obj3 = pigeonVar_list.get(3);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
            Object obj4 = pigeonVar_list.get(4);
            Intrinsics.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformJointType");
            PlatformJointType platformJointType = (PlatformJointType) obj4;
            Object obj5 = pigeonVar_list.get(5);
            Intrinsics.d(obj5, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPatternItem>");
            List list = (List) obj5;
            Object obj6 = pigeonVar_list.get(6);
            Intrinsics.d(obj6, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformLatLng>");
            List list2 = (List) obj6;
            Object obj7 = pigeonVar_list.get(7);
            Intrinsics.d(obj7, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCap");
            Object obj8 = pigeonVar_list.get(8);
            Intrinsics.d(obj8, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCap");
            Object obj9 = pigeonVar_list.get(9);
            Intrinsics.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue3 = ((Boolean) obj9).booleanValue();
            Object obj10 = pigeonVar_list.get(10);
            Intrinsics.d(obj10, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue = ((Long) obj10).longValue();
            Object obj11 = pigeonVar_list.get(11);
            Intrinsics.d(obj11, "null cannot be cast to non-null type kotlin.Long");
            return new PlatformPolyline(str, zBooleanValue, platformColor, zBooleanValue2, platformJointType, list, list2, (PlatformCap) obj7, (PlatformCap) obj8, zBooleanValue3, jLongValue, ((Long) obj11).longValue());
        }
    }

    public PlatformPolyline(@NotNull String polylineId, boolean z10, @NotNull PlatformColor color, boolean z11, @NotNull PlatformJointType jointType, @NotNull List<PlatformPatternItem> patterns, @NotNull List<PlatformLatLng> points, @NotNull PlatformCap startCap, @NotNull PlatformCap endCap, boolean z12, long j10, long j11) {
        Intrinsics.checkNotNullParameter(polylineId, "polylineId");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(jointType, "jointType");
        Intrinsics.checkNotNullParameter(patterns, "patterns");
        Intrinsics.checkNotNullParameter(points, "points");
        Intrinsics.checkNotNullParameter(startCap, "startCap");
        Intrinsics.checkNotNullParameter(endCap, "endCap");
        this.polylineId = polylineId;
        this.consumesTapEvents = z10;
        this.color = color;
        this.geodesic = z11;
        this.jointType = jointType;
        this.patterns = patterns;
        this.points = points;
        this.startCap = startCap;
        this.endCap = endCap;
        this.visible = z12;
        this.width = j10;
        this.zIndex = j11;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPolylineId() {
        return this.polylineId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getVisible() {
        return this.visible;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final long getZIndex() {
        return this.zIndex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getConsumesTapEvents() {
        return this.consumesTapEvents;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PlatformColor getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getGeodesic() {
        return this.geodesic;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PlatformJointType getJointType() {
        return this.jointType;
    }

    @NotNull
    public final List<PlatformPatternItem> component6() {
        return this.patterns;
    }

    @NotNull
    public final List<PlatformLatLng> component7() {
        return this.points;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final PlatformCap getStartCap() {
        return this.startCap;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final PlatformCap getEndCap() {
        return this.endCap;
    }

    @NotNull
    public final PlatformPolyline copy(@NotNull String polylineId, boolean consumesTapEvents, @NotNull PlatformColor color, boolean geodesic, @NotNull PlatformJointType jointType, @NotNull List<PlatformPatternItem> patterns, @NotNull List<PlatformLatLng> points, @NotNull PlatformCap startCap, @NotNull PlatformCap endCap, boolean visible, long width, long zIndex) {
        Intrinsics.checkNotNullParameter(polylineId, "polylineId");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(jointType, "jointType");
        Intrinsics.checkNotNullParameter(patterns, "patterns");
        Intrinsics.checkNotNullParameter(points, "points");
        Intrinsics.checkNotNullParameter(startCap, "startCap");
        Intrinsics.checkNotNullParameter(endCap, "endCap");
        return new PlatformPolyline(polylineId, consumesTapEvents, color, geodesic, jointType, patterns, points, startCap, endCap, visible, width, zIndex);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformPolyline.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        PlatformPolyline platformPolyline = (PlatformPolyline) other;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return messagesPigeonUtils.deepEquals(this.polylineId, platformPolyline.polylineId) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.consumesTapEvents), Boolean.valueOf(platformPolyline.consumesTapEvents)) && messagesPigeonUtils.deepEquals(this.color, platformPolyline.color) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.geodesic), Boolean.valueOf(platformPolyline.geodesic)) && messagesPigeonUtils.deepEquals(this.jointType, platformPolyline.jointType) && messagesPigeonUtils.deepEquals(this.patterns, platformPolyline.patterns) && messagesPigeonUtils.deepEquals(this.points, platformPolyline.points) && messagesPigeonUtils.deepEquals(this.startCap, platformPolyline.startCap) && messagesPigeonUtils.deepEquals(this.endCap, platformPolyline.endCap) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.visible), Boolean.valueOf(platformPolyline.visible)) && messagesPigeonUtils.deepEquals(Long.valueOf(this.width), Long.valueOf(platformPolyline.width)) && messagesPigeonUtils.deepEquals(Long.valueOf(this.zIndex), Long.valueOf(platformPolyline.zIndex));
    }

    @NotNull
    public final PlatformColor getColor() {
        return this.color;
    }

    public final boolean getConsumesTapEvents() {
        return this.consumesTapEvents;
    }

    @NotNull
    public final PlatformCap getEndCap() {
        return this.endCap;
    }

    public final boolean getGeodesic() {
        return this.geodesic;
    }

    @NotNull
    public final PlatformJointType getJointType() {
        return this.jointType;
    }

    @NotNull
    public final List<PlatformPatternItem> getPatterns() {
        return this.patterns;
    }

    @NotNull
    public final List<PlatformLatLng> getPoints() {
        return this.points;
    }

    @NotNull
    public final String getPolylineId() {
        return this.polylineId;
    }

    @NotNull
    public final PlatformCap getStartCap() {
        return this.startCap;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final long getWidth() {
        return this.width;
    }

    public final long getZIndex() {
        return this.zIndex;
    }

    public int hashCode() {
        int iHashCode = PlatformPolyline.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((((((((((((((((iHashCode + messagesPigeonUtils.deepHash(this.polylineId)) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.consumesTapEvents))) * 31) + messagesPigeonUtils.deepHash(this.color)) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.geodesic))) * 31) + messagesPigeonUtils.deepHash(this.jointType)) * 31) + messagesPigeonUtils.deepHash(this.patterns)) * 31) + messagesPigeonUtils.deepHash(this.points)) * 31) + messagesPigeonUtils.deepHash(this.startCap)) * 31) + messagesPigeonUtils.deepHash(this.endCap)) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.visible))) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.width))) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.zIndex));
    }

    @NotNull
    public final List<Object> toList() {
        return p174kotlin.collections.p.g(this.polylineId, Boolean.valueOf(this.consumesTapEvents), this.color, Boolean.valueOf(this.geodesic), this.jointType, this.patterns, this.points, this.startCap, this.endCap, Boolean.valueOf(this.visible), Long.valueOf(this.width), Long.valueOf(this.zIndex));
    }

    @NotNull
    public String toString() {
        return "PlatformPolyline(polylineId=" + this.polylineId + ", consumesTapEvents=" + this.consumesTapEvents + ", color=" + this.color + ", geodesic=" + this.geodesic + ", jointType=" + this.jointType + ", patterns=" + this.patterns + ", points=" + this.points + ", startCap=" + this.startCap + ", endCap=" + this.endCap + ", visible=" + this.visible + ", width=" + this.width + ", zIndex=" + this.zIndex + ")";
    }
}
