package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformTileOverlay {
    public static final Companion Companion = new Companion(null);
    private final boolean fadeIn;
    private final String tileOverlayId;
    private final long tileSize;
    private final double transparency;
    private final boolean visible;
    private final long zIndex;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformTileOverlay fromList(List<? extends Object> list) {
            String str = (String) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.String");
            Object obj = list.get(1);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue = ((Boolean) obj).booleanValue();
            Object obj2 = list.get(2);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.Double");
            double doubleValue = ((Double) obj2).doubleValue();
            Object obj3 = list.get(3);
            kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.Long");
            long longValue = ((Long) obj3).longValue();
            Object obj4 = list.get(4);
            kotlin.jvm.internal.l.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue2 = ((Boolean) obj4).booleanValue();
            Object obj5 = list.get(5);
            kotlin.jvm.internal.l.d(obj5, "null cannot be cast to non-null type kotlin.Long");
            return new PlatformTileOverlay(str, booleanValue, doubleValue, longValue, booleanValue2, ((Long) obj5).longValue());
        }

        private Companion() {
        }
    }

    public PlatformTileOverlay(String tileOverlayId, boolean z2, double d4, long j, boolean z6, long j6) {
        kotlin.jvm.internal.l.f(tileOverlayId, "tileOverlayId");
        this.tileOverlayId = tileOverlayId;
        this.fadeIn = z2;
        this.transparency = d4;
        this.zIndex = j;
        this.visible = z6;
        this.tileSize = j6;
    }

    public static /* synthetic */ PlatformTileOverlay copy$default(PlatformTileOverlay platformTileOverlay, String str, boolean z2, double d4, long j, boolean z6, long j6, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = platformTileOverlay.tileOverlayId;
        }
        if ((i5 & 2) != 0) {
            z2 = platformTileOverlay.fadeIn;
        }
        if ((i5 & 4) != 0) {
            d4 = platformTileOverlay.transparency;
        }
        if ((i5 & 8) != 0) {
            j = platformTileOverlay.zIndex;
        }
        if ((i5 & 16) != 0) {
            z6 = platformTileOverlay.visible;
        }
        if ((i5 & 32) != 0) {
            j6 = platformTileOverlay.tileSize;
        }
        boolean z7 = z6;
        long j7 = j;
        double d6 = d4;
        return platformTileOverlay.copy(str, z2, d6, j7, z7, j6);
    }

    public final String component1() {
        return this.tileOverlayId;
    }

    public final boolean component2() {
        return this.fadeIn;
    }

    public final double component3() {
        return this.transparency;
    }

    public final long component4() {
        return this.zIndex;
    }

    public final boolean component5() {
        return this.visible;
    }

    public final long component6() {
        return this.tileSize;
    }

    public final PlatformTileOverlay copy(String tileOverlayId, boolean z2, double d4, long j, boolean z6, long j6) {
        kotlin.jvm.internal.l.f(tileOverlayId, "tileOverlayId");
        return new PlatformTileOverlay(tileOverlayId, z2, d4, j, z6, j6);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformTileOverlay.class)) {
            if (this == obj) {
                return true;
            }
            PlatformTileOverlay platformTileOverlay = (PlatformTileOverlay) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.tileOverlayId, platformTileOverlay.tileOverlayId) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.fadeIn), Boolean.valueOf(platformTileOverlay.fadeIn)) && messagesPigeonUtils.deepEquals(Double.valueOf(this.transparency), Double.valueOf(platformTileOverlay.transparency)) && messagesPigeonUtils.deepEquals(Long.valueOf(this.zIndex), Long.valueOf(platformTileOverlay.zIndex)) && messagesPigeonUtils.deepEquals(Boolean.valueOf(this.visible), Boolean.valueOf(platformTileOverlay.visible)) && messagesPigeonUtils.deepEquals(Long.valueOf(this.tileSize), Long.valueOf(platformTileOverlay.tileSize))) {
                return true;
            }
        }
        return false;
    }

    public final boolean getFadeIn() {
        return this.fadeIn;
    }

    public final String getTileOverlayId() {
        return this.tileOverlayId;
    }

    public final long getTileSize() {
        return this.tileSize;
    }

    public final double getTransparency() {
        return this.transparency;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final long getZIndex() {
        return this.zIndex;
    }

    public int hashCode() {
        int hashCode = PlatformTileOverlay.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((((hashCode + messagesPigeonUtils.deepHash(this.tileOverlayId)) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.fadeIn))) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.transparency))) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.zIndex))) * 31) + messagesPigeonUtils.deepHash(Boolean.valueOf(this.visible))) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.tileSize));
    }

    public final List<Object> toList() {
        return G4.l.f(this.tileOverlayId, Boolean.valueOf(this.fadeIn), Double.valueOf(this.transparency), Long.valueOf(this.zIndex), Boolean.valueOf(this.visible), Long.valueOf(this.tileSize));
    }

    public String toString() {
        return "PlatformTileOverlay(tileOverlayId=" + this.tileOverlayId + ", fadeIn=" + this.fadeIn + ", transparency=" + this.transparency + ", zIndex=" + this.zIndex + ", visible=" + this.visible + ", tileSize=" + this.tileSize + ")";
    }
}
