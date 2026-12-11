package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformGroundOverlay {
    public static final Companion Companion = new Companion(null);
    private final PlatformDoublePair anchor;
    private final double bearing;
    private final PlatformLatLngBounds bounds;
    private final boolean clickable;
    private final String groundOverlayId;
    private final Double height;
    private final PlatformBitmap image;
    private final PlatformLatLng position;
    private final double transparency;
    private final boolean visible;
    private final Double width;
    private final long zIndex;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformGroundOverlay fromList(List<? extends Object> list) {
            String str = (String) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.String");
            Object obj = list.get(1);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformBitmap");
            PlatformBitmap platformBitmap = (PlatformBitmap) obj;
            PlatformLatLng platformLatLng = (PlatformLatLng) list.get(2);
            PlatformLatLngBounds platformLatLngBounds = (PlatformLatLngBounds) list.get(3);
            Double d4 = (Double) list.get(4);
            Double d6 = (Double) list.get(5);
            PlatformDoublePair platformDoublePair = (PlatformDoublePair) list.get(6);
            Object obj2 = list.get(7);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.Double");
            double doubleValue = ((Double) obj2).doubleValue();
            Object obj3 = list.get(8);
            kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.Double");
            double doubleValue2 = ((Double) obj3).doubleValue();
            Object obj4 = list.get(9);
            kotlin.jvm.internal.l.d(obj4, "null cannot be cast to non-null type kotlin.Long");
            long longValue = ((Long) obj4).longValue();
            Object obj5 = list.get(10);
            kotlin.jvm.internal.l.d(obj5, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue = ((Boolean) obj5).booleanValue();
            Object obj6 = list.get(11);
            kotlin.jvm.internal.l.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
            return new PlatformGroundOverlay(str, platformBitmap, platformLatLng, platformLatLngBounds, d4, d6, platformDoublePair, doubleValue, doubleValue2, longValue, booleanValue, ((Boolean) obj6).booleanValue());
        }

        private Companion() {
        }
    }

    public PlatformGroundOverlay(String groundOverlayId, PlatformBitmap image, PlatformLatLng platformLatLng, PlatformLatLngBounds platformLatLngBounds, Double d4, Double d6, PlatformDoublePair platformDoublePair, double d7, double d8, long j, boolean z2, boolean z6) {
        kotlin.jvm.internal.l.f(groundOverlayId, "groundOverlayId");
        kotlin.jvm.internal.l.f(image, "image");
        this.groundOverlayId = groundOverlayId;
        this.image = image;
        this.position = platformLatLng;
        this.bounds = platformLatLngBounds;
        this.width = d4;
        this.height = d6;
        this.anchor = platformDoublePair;
        this.transparency = d7;
        this.bearing = d8;
        this.zIndex = j;
        this.visible = z2;
        this.clickable = z6;
    }

    public final String component1() {
        return this.groundOverlayId;
    }

    public final long component10() {
        return this.zIndex;
    }

    public final boolean component11() {
        return this.visible;
    }

    public final boolean component12() {
        return this.clickable;
    }

    public final PlatformBitmap component2() {
        return this.image;
    }

    public final PlatformLatLng component3() {
        return this.position;
    }

    public final PlatformLatLngBounds component4() {
        return this.bounds;
    }

    public final Double component5() {
        return this.width;
    }

    public final Double component6() {
        return this.height;
    }

    public final PlatformDoublePair component7() {
        return this.anchor;
    }

    public final double component8() {
        return this.transparency;
    }

    public final double component9() {
        return this.bearing;
    }

    public final PlatformGroundOverlay copy(String groundOverlayId, PlatformBitmap image, PlatformLatLng platformLatLng, PlatformLatLngBounds platformLatLngBounds, Double d4, Double d6, PlatformDoublePair platformDoublePair, double d7, double d8, long j, boolean z2, boolean z6) {
        kotlin.jvm.internal.l.f(groundOverlayId, "groundOverlayId");
        kotlin.jvm.internal.l.f(image, "image");
        return new PlatformGroundOverlay(groundOverlayId, image, platformLatLng, platformLatLngBounds, d4, d6, platformDoublePair, d7, d8, j, z2, z6);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformGroundOverlay.class)) {
            if (this == obj) {
                return true;
            }
            PlatformGroundOverlay platformGroundOverlay = (PlatformGroundOverlay) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.groundOverlayId, platformGroundOverlay.groundOverlayId) && messagesPigeonUtils.deepEquals(this.image, platformGroundOverlay.image) && messagesPigeonUtils.deepEquals(this.position, platformGroundOverlay.position) && messagesPigeonUtils.deepEquals(this.bounds, platformGroundOverlay.bounds) && messagesPigeonUtils.deepEquals(this.width, platformGroundOverlay.width) && messagesPigeonUtils.deepEquals(this.height, platformGroundOverlay.height) && messagesPigeonUtils.deepEquals(this.anchor, platformGroundOverlay.anchor) && messagesPigeonUtils.deepEquals(Double.valueOf(this.transparency), Double.valueOf(platformGroundOverlay.transparency)) && messagesPigeonUtils.deepEquals(Double.valueOf(this.bearing), Double.valueOf(platformGroundOverlay.bearing)) && messagesPigeonUtils.deepEquals(Long.valueOf(this.zIndex), Long.valueOf(platformGroundOverlay.zIndex)) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.visible), Boolean.valueOf(platformGroundOverlay.visible)) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.clickable), Boolean.valueOf(platformGroundOverlay.clickable))) {
                return true;
            }
        }
        return false;
    }

    public final PlatformDoublePair getAnchor() {
        return this.anchor;
    }

    public final double getBearing() {
        return this.bearing;
    }

    public final PlatformLatLngBounds getBounds() {
        return this.bounds;
    }

    public final boolean getClickable() {
        return this.clickable;
    }

    public final String getGroundOverlayId() {
        return this.groundOverlayId;
    }

    public final Double getHeight() {
        return this.height;
    }

    public final PlatformBitmap getImage() {
        return this.image;
    }

    public final PlatformLatLng getPosition() {
        return this.position;
    }

    public final double getTransparency() {
        return this.transparency;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final Double getWidth() {
        return this.width;
    }

    public final long getZIndex() {
        return this.zIndex;
    }

    public int hashCode() {
        int hashCode = PlatformGroundOverlay.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((((((((((((((((hashCode + messagesPigeonUtils.deepHash(this.groundOverlayId)) * 31) + messagesPigeonUtils.deepHash(this.image)) * 31) + messagesPigeonUtils.deepHash(this.position)) * 31) + messagesPigeonUtils.deepHash(this.bounds)) * 31) + messagesPigeonUtils.deepHash(this.width)) * 31) + messagesPigeonUtils.deepHash(this.height)) * 31) + messagesPigeonUtils.deepHash(this.anchor)) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.transparency))) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.bearing))) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.zIndex))) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.visible))) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.clickable));
    }

    public final List<Object> toList() {
        return G4.l.f(this.groundOverlayId, this.image, this.position, this.bounds, this.width, this.height, this.anchor, Double.valueOf(this.transparency), Double.valueOf(this.bearing), Long.valueOf(this.zIndex), Boolean.valueOf(this.visible), Boolean.valueOf(this.clickable));
    }

    public String toString() {
        return "PlatformGroundOverlay(groundOverlayId=" + this.groundOverlayId + ", image=" + this.image + ", position=" + this.position + ", bounds=" + this.bounds + ", width=" + this.width + ", height=" + this.height + ", anchor=" + this.anchor + ", transparency=" + this.transparency + ", bearing=" + this.bearing + ", zIndex=" + this.zIndex + ", visible=" + this.visible + ", clickable=" + this.clickable + ")";
    }

    public /* synthetic */ PlatformGroundOverlay(String str, PlatformBitmap platformBitmap, PlatformLatLng platformLatLng, PlatformLatLngBounds platformLatLngBounds, Double d4, Double d6, PlatformDoublePair platformDoublePair, double d7, double d8, long j, boolean z2, boolean z6, int i5, kotlin.jvm.internal.f fVar) {
        this(str, platformBitmap, (i5 & 4) != 0 ? null : platformLatLng, (i5 & 8) != 0 ? null : platformLatLngBounds, (i5 & 16) != 0 ? null : d4, (i5 & 32) != 0 ? null : d6, (i5 & 64) != 0 ? null : platformDoublePair, d7, d8, j, z2, z6);
    }
}
