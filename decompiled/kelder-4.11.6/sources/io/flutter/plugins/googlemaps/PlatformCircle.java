package io.flutter.plugins.googlemaps;

import java.util.List;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class PlatformCircle {
    public static final Companion Companion = new Companion(null);
    private final PlatformLatLng center;
    private final String circleId;
    private final boolean consumeTapEvents;
    private final PlatformColor fillColor;
    private final double radius;
    private final PlatformColor strokeColor;
    private final long strokeWidth;
    private final boolean visible;
    private final double zIndex;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformCircle fromList(List<? extends Object> list) {
            boolean booleanValue = ((Boolean) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.Boolean")).booleanValue();
            Object obj = list.get(1);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformColor");
            PlatformColor platformColor = (PlatformColor) obj;
            Object obj2 = list.get(2);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformColor");
            PlatformColor platformColor2 = (PlatformColor) obj2;
            Object obj3 = list.get(3);
            kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue2 = ((Boolean) obj3).booleanValue();
            Object obj4 = list.get(4);
            kotlin.jvm.internal.l.d(obj4, "null cannot be cast to non-null type kotlin.Long");
            long longValue = ((Long) obj4).longValue();
            Object obj5 = list.get(5);
            kotlin.jvm.internal.l.d(obj5, "null cannot be cast to non-null type kotlin.Double");
            double doubleValue = ((Double) obj5).doubleValue();
            Object obj6 = list.get(6);
            kotlin.jvm.internal.l.d(obj6, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
            PlatformLatLng platformLatLng = (PlatformLatLng) obj6;
            Object obj7 = list.get(7);
            kotlin.jvm.internal.l.d(obj7, "null cannot be cast to non-null type kotlin.Double");
            double doubleValue2 = ((Double) obj7).doubleValue();
            Object obj8 = list.get(8);
            kotlin.jvm.internal.l.d(obj8, "null cannot be cast to non-null type kotlin.String");
            return new PlatformCircle(booleanValue, platformColor, platformColor2, booleanValue2, longValue, doubleValue, platformLatLng, doubleValue2, (String) obj8);
        }

        private Companion() {
        }
    }

    public PlatformCircle(boolean z2, PlatformColor fillColor, PlatformColor strokeColor, boolean z6, long j, double d4, PlatformLatLng center, double d6, String circleId) {
        kotlin.jvm.internal.l.f(fillColor, "fillColor");
        kotlin.jvm.internal.l.f(strokeColor, "strokeColor");
        kotlin.jvm.internal.l.f(center, "center");
        kotlin.jvm.internal.l.f(circleId, "circleId");
        this.consumeTapEvents = z2;
        this.fillColor = fillColor;
        this.strokeColor = strokeColor;
        this.visible = z6;
        this.strokeWidth = j;
        this.zIndex = d4;
        this.center = center;
        this.radius = d6;
        this.circleId = circleId;
    }

    public static /* synthetic */ PlatformCircle copy$default(PlatformCircle platformCircle, boolean z2, PlatformColor platformColor, PlatformColor platformColor2, boolean z6, long j, double d4, PlatformLatLng platformLatLng, double d6, String str, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z2 = platformCircle.consumeTapEvents;
        }
        if ((i5 & 2) != 0) {
            platformColor = platformCircle.fillColor;
        }
        if ((i5 & 4) != 0) {
            platformColor2 = platformCircle.strokeColor;
        }
        if ((i5 & 8) != 0) {
            z6 = platformCircle.visible;
        }
        if ((i5 & 16) != 0) {
            j = platformCircle.strokeWidth;
        }
        if ((i5 & 32) != 0) {
            d4 = platformCircle.zIndex;
        }
        if ((i5 & 64) != 0) {
            platformLatLng = platformCircle.center;
        }
        if ((i5 & 128) != 0) {
            d6 = platformCircle.radius;
        }
        if ((i5 & 256) != 0) {
            str = platformCircle.circleId;
        }
        PlatformLatLng platformLatLng2 = platformLatLng;
        double d7 = d4;
        long j6 = j;
        PlatformColor platformColor3 = platformColor2;
        boolean z7 = z6;
        return platformCircle.copy(z2, platformColor, platformColor3, z7, j6, d7, platformLatLng2, d6, str);
    }

    public final boolean component1() {
        return this.consumeTapEvents;
    }

    public final PlatformColor component2() {
        return this.fillColor;
    }

    public final PlatformColor component3() {
        return this.strokeColor;
    }

    public final boolean component4() {
        return this.visible;
    }

    public final long component5() {
        return this.strokeWidth;
    }

    public final double component6() {
        return this.zIndex;
    }

    public final PlatformLatLng component7() {
        return this.center;
    }

    public final double component8() {
        return this.radius;
    }

    public final String component9() {
        return this.circleId;
    }

    public final PlatformCircle copy(boolean z2, PlatformColor fillColor, PlatformColor strokeColor, boolean z6, long j, double d4, PlatformLatLng center, double d6, String circleId) {
        kotlin.jvm.internal.l.f(fillColor, "fillColor");
        kotlin.jvm.internal.l.f(strokeColor, "strokeColor");
        kotlin.jvm.internal.l.f(center, "center");
        kotlin.jvm.internal.l.f(circleId, "circleId");
        return new PlatformCircle(z2, fillColor, strokeColor, z6, j, d4, center, d6, circleId);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformCircle.class)) {
            if (this == obj) {
                return true;
            }
            PlatformCircle platformCircle = (PlatformCircle) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(Boolean.valueOf(this.consumeTapEvents), Boolean.valueOf(platformCircle.consumeTapEvents)) && messagesPigeonUtils.deepEquals(this.fillColor, platformCircle.fillColor) && messagesPigeonUtils.deepEquals(this.strokeColor, platformCircle.strokeColor) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.visible), Boolean.valueOf(platformCircle.visible)) && messagesPigeonUtils.deepEquals(Long.valueOf(this.strokeWidth), Long.valueOf(platformCircle.strokeWidth)) && messagesPigeonUtils.deepEquals(Double.valueOf(this.zIndex), Double.valueOf(platformCircle.zIndex)) && messagesPigeonUtils.deepEquals(this.center, platformCircle.center) && messagesPigeonUtils.deepEquals(Double.valueOf(this.radius), Double.valueOf(platformCircle.radius)) && messagesPigeonUtils.deepEquals(this.circleId, platformCircle.circleId)) {
                return true;
            }
        }
        return false;
    }

    public final PlatformLatLng getCenter() {
        return this.center;
    }

    public final String getCircleId() {
        return this.circleId;
    }

    public final boolean getConsumeTapEvents() {
        return this.consumeTapEvents;
    }

    public final PlatformColor getFillColor() {
        return this.fillColor;
    }

    public final double getRadius() {
        return this.radius;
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

    public final double getZIndex() {
        return this.zIndex;
    }

    public int hashCode() {
        int hashCode = PlatformCircle.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((((((((((hashCode + messagesPigeonUtils.deepHash(Boolean.valueOf(this.consumeTapEvents))) * 31) + messagesPigeonUtils.deepHash(this.fillColor)) * 31) + messagesPigeonUtils.deepHash(this.strokeColor)) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.visible))) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.strokeWidth))) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.zIndex))) * 31) + messagesPigeonUtils.deepHash(this.center)) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.radius))) * 31) + messagesPigeonUtils.deepHash(this.circleId);
    }

    public final List<Object> toList() {
        return G4.l.f(Boolean.valueOf(this.consumeTapEvents), this.fillColor, this.strokeColor, Boolean.valueOf(this.visible), Long.valueOf(this.strokeWidth), Double.valueOf(this.zIndex), this.center, Double.valueOf(this.radius), this.circleId);
    }

    public String toString() {
        boolean z2 = this.consumeTapEvents;
        PlatformColor platformColor = this.fillColor;
        PlatformColor platformColor2 = this.strokeColor;
        boolean z6 = this.visible;
        long j = this.strokeWidth;
        double d4 = this.zIndex;
        PlatformLatLng platformLatLng = this.center;
        double d6 = this.radius;
        String str = this.circleId;
        StringBuilder sb = new StringBuilder("PlatformCircle(consumeTapEvents=");
        sb.append(z2);
        sb.append(", fillColor=");
        sb.append(platformColor);
        sb.append(", strokeColor=");
        sb.append(platformColor2);
        sb.append(", visible=");
        sb.append(z6);
        sb.append(", strokeWidth=");
        sb.append(j);
        sb.append(", zIndex=");
        sb.append(d4);
        sb.append(", center=");
        sb.append(platformLatLng);
        sb.append(", radius=");
        sb.append(d6);
        return AbstractC1781v.f(sb, ", circleId=", str, ")");
    }
}
