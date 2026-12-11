package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformPolyline {
    public static final Companion Companion = new Companion(null);
    private final PlatformColor color;
    private final boolean consumesTapEvents;
    private final PlatformCap endCap;
    private final boolean geodesic;
    private final PlatformJointType jointType;
    private final List<PlatformPatternItem> patterns;
    private final List<PlatformLatLng> points;
    private final String polylineId;
    private final PlatformCap startCap;
    private final boolean visible;
    private final long width;
    private final long zIndex;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformPolyline fromList(List<? extends Object> list) {
            String str = (String) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.String");
            Object obj = list.get(1);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue = ((Boolean) obj).booleanValue();
            Object obj2 = list.get(2);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformColor");
            PlatformColor platformColor = (PlatformColor) obj2;
            Object obj3 = list.get(3);
            kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue2 = ((Boolean) obj3).booleanValue();
            Object obj4 = list.get(4);
            kotlin.jvm.internal.l.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformJointType");
            PlatformJointType platformJointType = (PlatformJointType) obj4;
            Object obj5 = list.get(5);
            kotlin.jvm.internal.l.d(obj5, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPatternItem>");
            List list2 = (List) obj5;
            Object obj6 = list.get(6);
            kotlin.jvm.internal.l.d(obj6, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformLatLng>");
            List list3 = (List) obj6;
            Object obj7 = list.get(7);
            kotlin.jvm.internal.l.d(obj7, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCap");
            Object obj8 = list.get(8);
            kotlin.jvm.internal.l.d(obj8, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCap");
            Object obj9 = list.get(9);
            kotlin.jvm.internal.l.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
            Object obj10 = list.get(10);
            kotlin.jvm.internal.l.d(obj10, "null cannot be cast to non-null type kotlin.Long");
            long longValue = ((Long) obj10).longValue();
            Object obj11 = list.get(11);
            kotlin.jvm.internal.l.d(obj11, "null cannot be cast to non-null type kotlin.Long");
            return new PlatformPolyline(str, booleanValue, platformColor, booleanValue2, platformJointType, list2, list3, (PlatformCap) obj7, (PlatformCap) obj8, booleanValue3, longValue, ((Long) obj11).longValue());
        }

        private Companion() {
        }
    }

    public PlatformPolyline(String polylineId, boolean z2, PlatformColor color, boolean z6, PlatformJointType jointType, List<PlatformPatternItem> patterns, List<PlatformLatLng> points, PlatformCap startCap, PlatformCap endCap, boolean z7, long j, long j6) {
        kotlin.jvm.internal.l.f(polylineId, "polylineId");
        kotlin.jvm.internal.l.f(color, "color");
        kotlin.jvm.internal.l.f(jointType, "jointType");
        kotlin.jvm.internal.l.f(patterns, "patterns");
        kotlin.jvm.internal.l.f(points, "points");
        kotlin.jvm.internal.l.f(startCap, "startCap");
        kotlin.jvm.internal.l.f(endCap, "endCap");
        this.polylineId = polylineId;
        this.consumesTapEvents = z2;
        this.color = color;
        this.geodesic = z6;
        this.jointType = jointType;
        this.patterns = patterns;
        this.points = points;
        this.startCap = startCap;
        this.endCap = endCap;
        this.visible = z7;
        this.width = j;
        this.zIndex = j6;
    }

    public final String component1() {
        return this.polylineId;
    }

    public final boolean component10() {
        return this.visible;
    }

    public final long component11() {
        return this.width;
    }

    public final long component12() {
        return this.zIndex;
    }

    public final boolean component2() {
        return this.consumesTapEvents;
    }

    public final PlatformColor component3() {
        return this.color;
    }

    public final boolean component4() {
        return this.geodesic;
    }

    public final PlatformJointType component5() {
        return this.jointType;
    }

    public final List<PlatformPatternItem> component6() {
        return this.patterns;
    }

    public final List<PlatformLatLng> component7() {
        return this.points;
    }

    public final PlatformCap component8() {
        return this.startCap;
    }

    public final PlatformCap component9() {
        return this.endCap;
    }

    public final PlatformPolyline copy(String polylineId, boolean z2, PlatformColor color, boolean z6, PlatformJointType jointType, List<PlatformPatternItem> patterns, List<PlatformLatLng> points, PlatformCap startCap, PlatformCap endCap, boolean z7, long j, long j6) {
        kotlin.jvm.internal.l.f(polylineId, "polylineId");
        kotlin.jvm.internal.l.f(color, "color");
        kotlin.jvm.internal.l.f(jointType, "jointType");
        kotlin.jvm.internal.l.f(patterns, "patterns");
        kotlin.jvm.internal.l.f(points, "points");
        kotlin.jvm.internal.l.f(startCap, "startCap");
        kotlin.jvm.internal.l.f(endCap, "endCap");
        return new PlatformPolyline(polylineId, z2, color, z6, jointType, patterns, points, startCap, endCap, z7, j, j6);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformPolyline.class)) {
            if (this == obj) {
                return true;
            }
            PlatformPolyline platformPolyline = (PlatformPolyline) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.polylineId, platformPolyline.polylineId) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.consumesTapEvents), Boolean.valueOf(platformPolyline.consumesTapEvents)) && messagesPigeonUtils.deepEquals(this.color, platformPolyline.color) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.geodesic), Boolean.valueOf(platformPolyline.geodesic)) && messagesPigeonUtils.deepEquals(this.jointType, platformPolyline.jointType) && messagesPigeonUtils.deepEquals(this.patterns, platformPolyline.patterns) && messagesPigeonUtils.deepEquals(this.points, platformPolyline.points) && messagesPigeonUtils.deepEquals(this.startCap, platformPolyline.startCap) && messagesPigeonUtils.deepEquals(this.endCap, platformPolyline.endCap) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.visible), Boolean.valueOf(platformPolyline.visible)) && messagesPigeonUtils.deepEquals(Long.valueOf(this.width), Long.valueOf(platformPolyline.width)) && messagesPigeonUtils.deepEquals(Long.valueOf(this.zIndex), Long.valueOf(platformPolyline.zIndex))) {
                return true;
            }
        }
        return false;
    }

    public final PlatformColor getColor() {
        return this.color;
    }

    public final boolean getConsumesTapEvents() {
        return this.consumesTapEvents;
    }

    public final PlatformCap getEndCap() {
        return this.endCap;
    }

    public final boolean getGeodesic() {
        return this.geodesic;
    }

    public final PlatformJointType getJointType() {
        return this.jointType;
    }

    public final List<PlatformPatternItem> getPatterns() {
        return this.patterns;
    }

    public final List<PlatformLatLng> getPoints() {
        return this.points;
    }

    public final String getPolylineId() {
        return this.polylineId;
    }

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
        int hashCode = PlatformPolyline.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((((((((((((((((hashCode + messagesPigeonUtils.deepHash(this.polylineId)) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.consumesTapEvents))) * 31) + messagesPigeonUtils.deepHash(this.color)) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.geodesic))) * 31) + messagesPigeonUtils.deepHash(this.jointType)) * 31) + messagesPigeonUtils.deepHash(this.patterns)) * 31) + messagesPigeonUtils.deepHash(this.points)) * 31) + messagesPigeonUtils.deepHash(this.startCap)) * 31) + messagesPigeonUtils.deepHash(this.endCap)) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.visible))) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.width))) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.zIndex));
    }

    public final List<Object> toList() {
        return G4.l.f(this.polylineId, Boolean.valueOf(this.consumesTapEvents), this.color, Boolean.valueOf(this.geodesic), this.jointType, this.patterns, this.points, this.startCap, this.endCap, Boolean.valueOf(this.visible), Long.valueOf(this.width), Long.valueOf(this.zIndex));
    }

    public String toString() {
        return "PlatformPolyline(polylineId=" + this.polylineId + ", consumesTapEvents=" + this.consumesTapEvents + ", color=" + this.color + ", geodesic=" + this.geodesic + ", jointType=" + this.jointType + ", patterns=" + this.patterns + ", points=" + this.points + ", startCap=" + this.startCap + ", endCap=" + this.endCap + ", visible=" + this.visible + ", width=" + this.width + ", zIndex=" + this.zIndex + ")";
    }
}
