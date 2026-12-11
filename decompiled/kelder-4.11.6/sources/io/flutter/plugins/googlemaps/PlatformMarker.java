package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformMarker {
    public static final Companion Companion = new Companion(null);
    private final double alpha;
    private final PlatformDoublePair anchor;
    private final String clusterManagerId;
    private final PlatformMarkerCollisionBehavior collisionBehavior;
    private final boolean consumeTapEvents;
    private final boolean draggable;
    private final boolean flat;
    private final PlatformBitmap icon;
    private final PlatformInfoWindow infoWindow;
    private final String markerId;
    private final PlatformLatLng position;
    private final double rotation;
    private final boolean visible;
    private final double zIndex;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformMarker fromList(List<? extends Object> list) {
            double doubleValue = ((Double) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.Double")).doubleValue();
            Object obj = list.get(1);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformDoublePair");
            PlatformDoublePair platformDoublePair = (PlatformDoublePair) obj;
            Object obj2 = list.get(2);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue = ((Boolean) obj2).booleanValue();
            Object obj3 = list.get(3);
            kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue2 = ((Boolean) obj3).booleanValue();
            Object obj4 = list.get(4);
            kotlin.jvm.internal.l.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue3 = ((Boolean) obj4).booleanValue();
            Object obj5 = list.get(5);
            kotlin.jvm.internal.l.d(obj5, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformBitmap");
            PlatformBitmap platformBitmap = (PlatformBitmap) obj5;
            Object obj6 = list.get(6);
            kotlin.jvm.internal.l.d(obj6, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformInfoWindow");
            PlatformInfoWindow platformInfoWindow = (PlatformInfoWindow) obj6;
            Object obj7 = list.get(7);
            kotlin.jvm.internal.l.d(obj7, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
            PlatformLatLng platformLatLng = (PlatformLatLng) obj7;
            Object obj8 = list.get(8);
            kotlin.jvm.internal.l.d(obj8, "null cannot be cast to non-null type kotlin.Double");
            double doubleValue2 = ((Double) obj8).doubleValue();
            Object obj9 = list.get(9);
            kotlin.jvm.internal.l.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue4 = ((Boolean) obj9).booleanValue();
            Object obj10 = list.get(10);
            kotlin.jvm.internal.l.d(obj10, "null cannot be cast to non-null type kotlin.Double");
            double doubleValue3 = ((Double) obj10).doubleValue();
            Object obj11 = list.get(11);
            kotlin.jvm.internal.l.d(obj11, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj11;
            String str2 = (String) list.get(12);
            Object obj12 = list.get(13);
            kotlin.jvm.internal.l.d(obj12, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMarkerCollisionBehavior");
            return new PlatformMarker(doubleValue, platformDoublePair, booleanValue, booleanValue2, booleanValue3, platformBitmap, platformInfoWindow, platformLatLng, doubleValue2, booleanValue4, doubleValue3, str, str2, (PlatformMarkerCollisionBehavior) obj12);
        }

        private Companion() {
        }
    }

    public PlatformMarker(double d4, PlatformDoublePair anchor, boolean z2, boolean z6, boolean z7, PlatformBitmap icon, PlatformInfoWindow infoWindow, PlatformLatLng position, double d6, boolean z8, double d7, String markerId, String str, PlatformMarkerCollisionBehavior collisionBehavior) {
        kotlin.jvm.internal.l.f(anchor, "anchor");
        kotlin.jvm.internal.l.f(icon, "icon");
        kotlin.jvm.internal.l.f(infoWindow, "infoWindow");
        kotlin.jvm.internal.l.f(position, "position");
        kotlin.jvm.internal.l.f(markerId, "markerId");
        kotlin.jvm.internal.l.f(collisionBehavior, "collisionBehavior");
        this.alpha = d4;
        this.anchor = anchor;
        this.consumeTapEvents = z2;
        this.draggable = z6;
        this.flat = z7;
        this.icon = icon;
        this.infoWindow = infoWindow;
        this.position = position;
        this.rotation = d6;
        this.visible = z8;
        this.zIndex = d7;
        this.markerId = markerId;
        this.clusterManagerId = str;
        this.collisionBehavior = collisionBehavior;
    }

    public final double component1() {
        return this.alpha;
    }

    public final boolean component10() {
        return this.visible;
    }

    public final double component11() {
        return this.zIndex;
    }

    public final String component12() {
        return this.markerId;
    }

    public final String component13() {
        return this.clusterManagerId;
    }

    public final PlatformMarkerCollisionBehavior component14() {
        return this.collisionBehavior;
    }

    public final PlatformDoublePair component2() {
        return this.anchor;
    }

    public final boolean component3() {
        return this.consumeTapEvents;
    }

    public final boolean component4() {
        return this.draggable;
    }

    public final boolean component5() {
        return this.flat;
    }

    public final PlatformBitmap component6() {
        return this.icon;
    }

    public final PlatformInfoWindow component7() {
        return this.infoWindow;
    }

    public final PlatformLatLng component8() {
        return this.position;
    }

    public final double component9() {
        return this.rotation;
    }

    public final PlatformMarker copy(double d4, PlatformDoublePair anchor, boolean z2, boolean z6, boolean z7, PlatformBitmap icon, PlatformInfoWindow infoWindow, PlatformLatLng position, double d6, boolean z8, double d7, String markerId, String str, PlatformMarkerCollisionBehavior collisionBehavior) {
        kotlin.jvm.internal.l.f(anchor, "anchor");
        kotlin.jvm.internal.l.f(icon, "icon");
        kotlin.jvm.internal.l.f(infoWindow, "infoWindow");
        kotlin.jvm.internal.l.f(position, "position");
        kotlin.jvm.internal.l.f(markerId, "markerId");
        kotlin.jvm.internal.l.f(collisionBehavior, "collisionBehavior");
        return new PlatformMarker(d4, anchor, z2, z6, z7, icon, infoWindow, position, d6, z8, d7, markerId, str, collisionBehavior);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformMarker.class)) {
            if (this == obj) {
                return true;
            }
            PlatformMarker platformMarker = (PlatformMarker) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(Double.valueOf(this.alpha), Double.valueOf(platformMarker.alpha)) && messagesPigeonUtils.deepEquals(this.anchor, platformMarker.anchor) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.consumeTapEvents), Boolean.valueOf(platformMarker.consumeTapEvents)) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.draggable), Boolean.valueOf(platformMarker.draggable)) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.flat), Boolean.valueOf(platformMarker.flat)) && messagesPigeonUtils.deepEquals(this.icon, platformMarker.icon) && messagesPigeonUtils.deepEquals(this.infoWindow, platformMarker.infoWindow) && messagesPigeonUtils.deepEquals(this.position, platformMarker.position) && messagesPigeonUtils.deepEquals(Double.valueOf(this.rotation), Double.valueOf(platformMarker.rotation)) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.visible), Boolean.valueOf(platformMarker.visible)) && messagesPigeonUtils.deepEquals(Double.valueOf(this.zIndex), Double.valueOf(platformMarker.zIndex)) && messagesPigeonUtils.deepEquals(this.markerId, platformMarker.markerId) && messagesPigeonUtils.deepEquals(this.clusterManagerId, platformMarker.clusterManagerId) && messagesPigeonUtils.deepEquals(this.collisionBehavior, platformMarker.collisionBehavior)) {
                return true;
            }
        }
        return false;
    }

    public final double getAlpha() {
        return this.alpha;
    }

    public final PlatformDoublePair getAnchor() {
        return this.anchor;
    }

    public final String getClusterManagerId() {
        return this.clusterManagerId;
    }

    public final PlatformMarkerCollisionBehavior getCollisionBehavior() {
        return this.collisionBehavior;
    }

    public final boolean getConsumeTapEvents() {
        return this.consumeTapEvents;
    }

    public final boolean getDraggable() {
        return this.draggable;
    }

    public final boolean getFlat() {
        return this.flat;
    }

    public final PlatformBitmap getIcon() {
        return this.icon;
    }

    public final PlatformInfoWindow getInfoWindow() {
        return this.infoWindow;
    }

    public final String getMarkerId() {
        return this.markerId;
    }

    public final PlatformLatLng getPosition() {
        return this.position;
    }

    public final double getRotation() {
        return this.rotation;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final double getZIndex() {
        return this.zIndex;
    }

    public int hashCode() {
        int hashCode = PlatformMarker.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((((((((((((((((((((hashCode + messagesPigeonUtils.deepHash(Double.valueOf(this.alpha))) * 31) + messagesPigeonUtils.deepHash(this.anchor)) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.consumeTapEvents))) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.draggable))) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.flat))) * 31) + messagesPigeonUtils.deepHash(this.icon)) * 31) + messagesPigeonUtils.deepHash(this.infoWindow)) * 31) + messagesPigeonUtils.deepHash(this.position)) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.rotation))) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.visible))) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.zIndex))) * 31) + messagesPigeonUtils.deepHash(this.markerId)) * 31) + messagesPigeonUtils.deepHash(this.clusterManagerId)) * 31) + messagesPigeonUtils.deepHash(this.collisionBehavior);
    }

    public final List<Object> toList() {
        return G4.l.f(Double.valueOf(this.alpha), this.anchor, Boolean.valueOf(this.consumeTapEvents), Boolean.valueOf(this.draggable), Boolean.valueOf(this.flat), this.icon, this.infoWindow, this.position, Double.valueOf(this.rotation), Boolean.valueOf(this.visible), Double.valueOf(this.zIndex), this.markerId, this.clusterManagerId, this.collisionBehavior);
    }

    public String toString() {
        return "PlatformMarker(alpha=" + this.alpha + ", anchor=" + this.anchor + ", consumeTapEvents=" + this.consumeTapEvents + ", draggable=" + this.draggable + ", flat=" + this.flat + ", icon=" + this.icon + ", infoWindow=" + this.infoWindow + ", position=" + this.position + ", rotation=" + this.rotation + ", visible=" + this.visible + ", zIndex=" + this.zIndex + ", markerId=" + this.markerId + ", clusterManagerId=" + this.clusterManagerId + ", collisionBehavior=" + this.collisionBehavior + ")";
    }

    public /* synthetic */ PlatformMarker(double d4, PlatformDoublePair platformDoublePair, boolean z2, boolean z6, boolean z7, PlatformBitmap platformBitmap, PlatformInfoWindow platformInfoWindow, PlatformLatLng platformLatLng, double d6, boolean z8, double d7, String str, String str2, PlatformMarkerCollisionBehavior platformMarkerCollisionBehavior, int i5, kotlin.jvm.internal.f fVar) {
        this(d4, platformDoublePair, z2, z6, z7, platformBitmap, platformInfoWindow, platformLatLng, d6, z8, d7, str, (i5 & 4096) != 0 ? null : str2, platformMarkerCollisionBehavior);
    }
}
