package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformLatLngBounds {
    public static final Companion Companion = new Companion(null);
    private final PlatformLatLng northeast;
    private final PlatformLatLng southwest;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformLatLngBounds fromList(List<? extends Object> list) {
            PlatformLatLng platformLatLng = (PlatformLatLng) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
            Object obj = list.get(1);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
            return new PlatformLatLngBounds(platformLatLng, (PlatformLatLng) obj);
        }

        private Companion() {
        }
    }

    public PlatformLatLngBounds(PlatformLatLng northeast, PlatformLatLng southwest) {
        kotlin.jvm.internal.l.f(northeast, "northeast");
        kotlin.jvm.internal.l.f(southwest, "southwest");
        this.northeast = northeast;
        this.southwest = southwest;
    }

    public static /* synthetic */ PlatformLatLngBounds copy$default(PlatformLatLngBounds platformLatLngBounds, PlatformLatLng platformLatLng, PlatformLatLng platformLatLng2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            platformLatLng = platformLatLngBounds.northeast;
        }
        if ((i5 & 2) != 0) {
            platformLatLng2 = platformLatLngBounds.southwest;
        }
        return platformLatLngBounds.copy(platformLatLng, platformLatLng2);
    }

    public final PlatformLatLng component1() {
        return this.northeast;
    }

    public final PlatformLatLng component2() {
        return this.southwest;
    }

    public final PlatformLatLngBounds copy(PlatformLatLng northeast, PlatformLatLng southwest) {
        kotlin.jvm.internal.l.f(northeast, "northeast");
        kotlin.jvm.internal.l.f(southwest, "southwest");
        return new PlatformLatLngBounds(northeast, southwest);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformLatLngBounds.class)) {
            if (this == obj) {
                return true;
            }
            PlatformLatLngBounds platformLatLngBounds = (PlatformLatLngBounds) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.northeast, platformLatLngBounds.northeast) && messagesPigeonUtils.deepEquals(this.southwest, platformLatLngBounds.southwest)) {
                return true;
            }
        }
        return false;
    }

    public final PlatformLatLng getNortheast() {
        return this.northeast;
    }

    public final PlatformLatLng getSouthwest() {
        return this.southwest;
    }

    public int hashCode() {
        int hashCode = PlatformLatLngBounds.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((hashCode + messagesPigeonUtils.deepHash(this.northeast)) * 31) + messagesPigeonUtils.deepHash(this.southwest);
    }

    public final List<Object> toList() {
        return G4.l.f(this.northeast, this.southwest);
    }

    public String toString() {
        return "PlatformLatLngBounds(northeast=" + this.northeast + ", southwest=" + this.southwest + ")";
    }
}
