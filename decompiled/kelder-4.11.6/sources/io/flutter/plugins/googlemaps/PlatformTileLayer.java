package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformTileLayer {
    public static final Companion Companion = new Companion(null);
    private final boolean fadeIn;
    private final double transparency;
    private final boolean visible;
    private final double zIndex;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformTileLayer fromList(List<? extends Object> list) {
            boolean booleanValue = ((Boolean) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.Boolean")).booleanValue();
            Object obj = list.get(1);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue2 = ((Boolean) obj).booleanValue();
            Object obj2 = list.get(2);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.Double");
            double doubleValue = ((Double) obj2).doubleValue();
            Object obj3 = list.get(3);
            kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.Double");
            return new PlatformTileLayer(booleanValue, booleanValue2, doubleValue, ((Double) obj3).doubleValue());
        }

        private Companion() {
        }
    }

    public PlatformTileLayer(boolean z2, boolean z6, double d4, double d6) {
        this.visible = z2;
        this.fadeIn = z6;
        this.transparency = d4;
        this.zIndex = d6;
    }

    public static /* synthetic */ PlatformTileLayer copy$default(PlatformTileLayer platformTileLayer, boolean z2, boolean z6, double d4, double d6, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z2 = platformTileLayer.visible;
        }
        if ((i5 & 2) != 0) {
            z6 = platformTileLayer.fadeIn;
        }
        if ((i5 & 4) != 0) {
            d4 = platformTileLayer.transparency;
        }
        if ((i5 & 8) != 0) {
            d6 = platformTileLayer.zIndex;
        }
        double d7 = d6;
        return platformTileLayer.copy(z2, z6, d4, d7);
    }

    public final boolean component1() {
        return this.visible;
    }

    public final boolean component2() {
        return this.fadeIn;
    }

    public final double component3() {
        return this.transparency;
    }

    public final double component4() {
        return this.zIndex;
    }

    public final PlatformTileLayer copy(boolean z2, boolean z6, double d4, double d6) {
        return new PlatformTileLayer(z2, z6, d4, d6);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformTileLayer.class)) {
            if (this == obj) {
                return true;
            }
            PlatformTileLayer platformTileLayer = (PlatformTileLayer) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(Boolean.valueOf(this.visible), Boolean.valueOf(platformTileLayer.visible)) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.fadeIn), Boolean.valueOf(platformTileLayer.fadeIn)) && messagesPigeonUtils.deepEquals(Double.valueOf(this.transparency), Double.valueOf(platformTileLayer.transparency)) && messagesPigeonUtils.deepEquals(Double.valueOf(this.zIndex), Double.valueOf(platformTileLayer.zIndex))) {
                return true;
            }
        }
        return false;
    }

    public final boolean getFadeIn() {
        return this.fadeIn;
    }

    public final double getTransparency() {
        return this.transparency;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final double getZIndex() {
        return this.zIndex;
    }

    public int hashCode() {
        int hashCode = PlatformTileLayer.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((hashCode + messagesPigeonUtils.deepHash(Boolean.valueOf(this.visible))) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.fadeIn))) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.transparency))) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.zIndex));
    }

    public final List<Object> toList() {
        return G4.l.f(Boolean.valueOf(this.visible), Boolean.valueOf(this.fadeIn), Double.valueOf(this.transparency), Double.valueOf(this.zIndex));
    }

    public String toString() {
        return "PlatformTileLayer(visible=" + this.visible + ", fadeIn=" + this.fadeIn + ", transparency=" + this.transparency + ", zIndex=" + this.zIndex + ")";
    }
}
