package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformLatLng {
    public static final Companion Companion = new Companion(null);
    private final double latitude;
    private final double longitude;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformLatLng fromList(List<? extends Object> list) {
            double doubleValue = ((Double) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.Double")).doubleValue();
            Object obj = list.get(1);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.Double");
            return new PlatformLatLng(doubleValue, ((Double) obj).doubleValue());
        }

        private Companion() {
        }
    }

    public PlatformLatLng(double d4, double d6) {
        this.latitude = d4;
        this.longitude = d6;
    }

    public static /* synthetic */ PlatformLatLng copy$default(PlatformLatLng platformLatLng, double d4, double d6, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            d4 = platformLatLng.latitude;
        }
        if ((i5 & 2) != 0) {
            d6 = platformLatLng.longitude;
        }
        return platformLatLng.copy(d4, d6);
    }

    public final double component1() {
        return this.latitude;
    }

    public final double component2() {
        return this.longitude;
    }

    public final PlatformLatLng copy(double d4, double d6) {
        return new PlatformLatLng(d4, d6);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformLatLng.class)) {
            if (this == obj) {
                return true;
            }
            PlatformLatLng platformLatLng = (PlatformLatLng) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(Double.valueOf(this.latitude), Double.valueOf(platformLatLng.latitude)) && messagesPigeonUtils.deepEquals(Double.valueOf(this.longitude), Double.valueOf(platformLatLng.longitude))) {
                return true;
            }
        }
        return false;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public int hashCode() {
        int hashCode = PlatformLatLng.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((hashCode + messagesPigeonUtils.deepHash(Double.valueOf(this.latitude))) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.longitude));
    }

    public final List<Object> toList() {
        return G4.l.f(Double.valueOf(this.latitude), Double.valueOf(this.longitude));
    }

    public String toString() {
        return "PlatformLatLng(latitude=" + this.latitude + ", longitude=" + this.longitude + ")";
    }
}
