package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformPolygon {
    public static final Companion Companion = new Companion(null);
    private final boolean consumesTapEvents;
    private final PlatformColor fillColor;
    private final boolean geodesic;
    private final List<List<PlatformLatLng>> holes;
    private final List<PlatformLatLng> points;
    private final String polygonId;
    private final PlatformColor strokeColor;
    private final long strokeWidth;
    private final boolean visible;
    private final long zIndex;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformPolygon fromList(List<? extends Object> list) {
            String str = (String) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.String");
            Object obj = list.get(1);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue = ((Boolean) obj).booleanValue();
            Object obj2 = list.get(2);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformColor");
            Object obj3 = list.get(3);
            kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue2 = ((Boolean) obj3).booleanValue();
            Object obj4 = list.get(4);
            kotlin.jvm.internal.l.d(obj4, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformLatLng>");
            Object obj5 = list.get(5);
            kotlin.jvm.internal.l.d(obj5, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformLatLng>>");
            Object obj6 = list.get(6);
            kotlin.jvm.internal.l.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue3 = ((Boolean) obj6).booleanValue();
            Object obj7 = list.get(7);
            kotlin.jvm.internal.l.d(obj7, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformColor");
            PlatformColor platformColor = (PlatformColor) obj7;
            Object obj8 = list.get(8);
            kotlin.jvm.internal.l.d(obj8, "null cannot be cast to non-null type kotlin.Long");
            long longValue = ((Long) obj8).longValue();
            Object obj9 = list.get(9);
            kotlin.jvm.internal.l.d(obj9, "null cannot be cast to non-null type kotlin.Long");
            return new PlatformPolygon(str, booleanValue, (PlatformColor) obj2, booleanValue2, (List) obj4, (List) obj5, booleanValue3, platformColor, longValue, ((Long) obj9).longValue());
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlatformPolygon(String polygonId, boolean z2, PlatformColor fillColor, boolean z6, List<PlatformLatLng> points, List<? extends List<PlatformLatLng>> holes, boolean z7, PlatformColor strokeColor, long j, long j6) {
        kotlin.jvm.internal.l.f(polygonId, "polygonId");
        kotlin.jvm.internal.l.f(fillColor, "fillColor");
        kotlin.jvm.internal.l.f(points, "points");
        kotlin.jvm.internal.l.f(holes, "holes");
        kotlin.jvm.internal.l.f(strokeColor, "strokeColor");
        this.polygonId = polygonId;
        this.consumesTapEvents = z2;
        this.fillColor = fillColor;
        this.geodesic = z6;
        this.points = points;
        this.holes = holes;
        this.visible = z7;
        this.strokeColor = strokeColor;
        this.strokeWidth = j;
        this.zIndex = j6;
    }

    public static /* synthetic */ PlatformPolygon copy$default(PlatformPolygon platformPolygon, String str, boolean z2, PlatformColor platformColor, boolean z6, List list, List list2, boolean z7, PlatformColor platformColor2, long j, long j6, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = platformPolygon.polygonId;
        }
        if ((i5 & 2) != 0) {
            z2 = platformPolygon.consumesTapEvents;
        }
        if ((i5 & 4) != 0) {
            platformColor = platformPolygon.fillColor;
        }
        if ((i5 & 8) != 0) {
            z6 = platformPolygon.geodesic;
        }
        if ((i5 & 16) != 0) {
            list = platformPolygon.points;
        }
        if ((i5 & 32) != 0) {
            list2 = platformPolygon.holes;
        }
        if ((i5 & 64) != 0) {
            z7 = platformPolygon.visible;
        }
        if ((i5 & 128) != 0) {
            platformColor2 = platformPolygon.strokeColor;
        }
        if ((i5 & 256) != 0) {
            j = platformPolygon.strokeWidth;
        }
        if ((i5 & 512) != 0) {
            j6 = platformPolygon.zIndex;
        }
        long j7 = j6;
        long j8 = j;
        boolean z8 = z7;
        PlatformColor platformColor3 = platformColor2;
        List list3 = list;
        List list4 = list2;
        return platformPolygon.copy(str, z2, platformColor, z6, list3, list4, z8, platformColor3, j8, j7);
    }

    public final String component1() {
        return this.polygonId;
    }

    public final long component10() {
        return this.zIndex;
    }

    public final boolean component2() {
        return this.consumesTapEvents;
    }

    public final PlatformColor component3() {
        return this.fillColor;
    }

    public final boolean component4() {
        return this.geodesic;
    }

    public final List<PlatformLatLng> component5() {
        return this.points;
    }

    public final List<List<PlatformLatLng>> component6() {
        return this.holes;
    }

    public final boolean component7() {
        return this.visible;
    }

    public final PlatformColor component8() {
        return this.strokeColor;
    }

    public final long component9() {
        return this.strokeWidth;
    }

    public final PlatformPolygon copy(String polygonId, boolean z2, PlatformColor fillColor, boolean z6, List<PlatformLatLng> points, List<? extends List<PlatformLatLng>> holes, boolean z7, PlatformColor strokeColor, long j, long j6) {
        kotlin.jvm.internal.l.f(polygonId, "polygonId");
        kotlin.jvm.internal.l.f(fillColor, "fillColor");
        kotlin.jvm.internal.l.f(points, "points");
        kotlin.jvm.internal.l.f(holes, "holes");
        kotlin.jvm.internal.l.f(strokeColor, "strokeColor");
        return new PlatformPolygon(polygonId, z2, fillColor, z6, points, holes, z7, strokeColor, j, j6);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformPolygon.class)) {
            if (this == obj) {
                return true;
            }
            PlatformPolygon platformPolygon = (PlatformPolygon) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.polygonId, platformPolygon.polygonId) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.consumesTapEvents), Boolean.valueOf(platformPolygon.consumesTapEvents)) && messagesPigeonUtils.deepEquals(this.fillColor, platformPolygon.fillColor) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.geodesic), Boolean.valueOf(platformPolygon.geodesic)) && messagesPigeonUtils.deepEquals(this.points, platformPolygon.points) && messagesPigeonUtils.deepEquals(this.holes, platformPolygon.holes) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.visible), Boolean.valueOf(platformPolygon.visible)) && messagesPigeonUtils.deepEquals(this.strokeColor, platformPolygon.strokeColor) && messagesPigeonUtils.deepEquals(Long.valueOf(this.strokeWidth), Long.valueOf(platformPolygon.strokeWidth)) && messagesPigeonUtils.deepEquals(Long.valueOf(this.zIndex), Long.valueOf(platformPolygon.zIndex))) {
                return true;
            }
        }
        return false;
    }

    public final boolean getConsumesTapEvents() {
        return this.consumesTapEvents;
    }

    public final PlatformColor getFillColor() {
        return this.fillColor;
    }

    public final boolean getGeodesic() {
        return this.geodesic;
    }

    public final List<List<PlatformLatLng>> getHoles() {
        return this.holes;
    }

    public final List<PlatformLatLng> getPoints() {
        return this.points;
    }

    public final String getPolygonId() {
        return this.polygonId;
    }

    public final PlatformColor getStrokeColor() {
        return this.strokeColor;
    }

    public final long getStrokeWidth() {
        return this.strokeWidth;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final long getZIndex() {
        return this.zIndex;
    }

    public int hashCode() {
        int hashCode = PlatformPolygon.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((((((((((((hashCode + messagesPigeonUtils.deepHash(this.polygonId)) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.consumesTapEvents))) * 31) + messagesPigeonUtils.deepHash(this.fillColor)) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.geodesic))) * 31) + messagesPigeonUtils.deepHash(this.points)) * 31) + messagesPigeonUtils.deepHash(this.holes)) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.visible))) * 31) + messagesPigeonUtils.deepHash(this.strokeColor)) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.strokeWidth))) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.zIndex));
    }

    public final List<Object> toList() {
        return G4.l.f(this.polygonId, Boolean.valueOf(this.consumesTapEvents), this.fillColor, Boolean.valueOf(this.geodesic), this.points, this.holes, Boolean.valueOf(this.visible), this.strokeColor, Long.valueOf(this.strokeWidth), Long.valueOf(this.zIndex));
    }

    public String toString() {
        return "PlatformPolygon(polygonId=" + this.polygonId + ", consumesTapEvents=" + this.consumesTapEvents + ", fillColor=" + this.fillColor + ", geodesic=" + this.geodesic + ", points=" + this.points + ", holes=" + this.holes + ", visible=" + this.visible + ", strokeColor=" + this.strokeColor + ", strokeWidth=" + this.strokeWidth + ", zIndex=" + this.zIndex + ")";
    }
}
