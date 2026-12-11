package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformBitmapDefaultMarker {
    public static final Companion Companion = new Companion(null);
    private final Double hue;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformBitmapDefaultMarker fromList(List<? extends Object> pigeonVar_list) {
            kotlin.jvm.internal.l.f(pigeonVar_list, "pigeonVar_list");
            return new PlatformBitmapDefaultMarker((Double) pigeonVar_list.get(0));
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlatformBitmapDefaultMarker() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ PlatformBitmapDefaultMarker copy$default(PlatformBitmapDefaultMarker platformBitmapDefaultMarker, Double d4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            d4 = platformBitmapDefaultMarker.hue;
        }
        return platformBitmapDefaultMarker.copy(d4);
    }

    public final Double component1() {
        return this.hue;
    }

    public final PlatformBitmapDefaultMarker copy(Double d4) {
        return new PlatformBitmapDefaultMarker(d4);
    }

    public boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(PlatformBitmapDefaultMarker.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return MessagesPigeonUtils.INSTANCE.deepEquals(this.hue, ((PlatformBitmapDefaultMarker) obj).hue);
    }

    public final Double getHue() {
        return this.hue;
    }

    public int hashCode() {
        return (PlatformBitmapDefaultMarker.class.hashCode() * 31) + MessagesPigeonUtils.INSTANCE.deepHash(this.hue);
    }

    public final List<Object> toList() {
        return G4.l.e(this.hue);
    }

    public String toString() {
        return "PlatformBitmapDefaultMarker(hue=" + this.hue + ")";
    }

    public PlatformBitmapDefaultMarker(Double d4) {
        this.hue = d4;
    }

    public /* synthetic */ PlatformBitmapDefaultMarker(Double d4, int i5, kotlin.jvm.internal.f fVar) {
        this((i5 & 1) != 0 ? null : d4);
    }
}
