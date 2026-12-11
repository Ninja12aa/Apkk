package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformCap {
    public static final Companion Companion = new Companion(null);
    private final PlatformBitmap bitmapDescriptor;
    private final Double refWidth;
    private final PlatformCapType type;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformCap fromList(List<? extends Object> list) {
            return new PlatformCap((PlatformCapType) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCapType"), (PlatformBitmap) list.get(1), (Double) list.get(2));
        }

        private Companion() {
        }
    }

    public PlatformCap(PlatformCapType type, PlatformBitmap platformBitmap, Double d4) {
        kotlin.jvm.internal.l.f(type, "type");
        this.type = type;
        this.bitmapDescriptor = platformBitmap;
        this.refWidth = d4;
    }

    public static /* synthetic */ PlatformCap copy$default(PlatformCap platformCap, PlatformCapType platformCapType, PlatformBitmap platformBitmap, Double d4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            platformCapType = platformCap.type;
        }
        if ((i5 & 2) != 0) {
            platformBitmap = platformCap.bitmapDescriptor;
        }
        if ((i5 & 4) != 0) {
            d4 = platformCap.refWidth;
        }
        return platformCap.copy(platformCapType, platformBitmap, d4);
    }

    public final PlatformCapType component1() {
        return this.type;
    }

    public final PlatformBitmap component2() {
        return this.bitmapDescriptor;
    }

    public final Double component3() {
        return this.refWidth;
    }

    public final PlatformCap copy(PlatformCapType type, PlatformBitmap platformBitmap, Double d4) {
        kotlin.jvm.internal.l.f(type, "type");
        return new PlatformCap(type, platformBitmap, d4);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformCap.class)) {
            if (this == obj) {
                return true;
            }
            PlatformCap platformCap = (PlatformCap) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.type, platformCap.type) && messagesPigeonUtils.deepEquals(this.bitmapDescriptor, platformCap.bitmapDescriptor) && messagesPigeonUtils.deepEquals(this.refWidth, platformCap.refWidth)) {
                return true;
            }
        }
        return false;
    }

    public final PlatformBitmap getBitmapDescriptor() {
        return this.bitmapDescriptor;
    }

    public final Double getRefWidth() {
        return this.refWidth;
    }

    public final PlatformCapType getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = PlatformCap.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((hashCode + messagesPigeonUtils.deepHash(this.type)) * 31) + messagesPigeonUtils.deepHash(this.bitmapDescriptor)) * 31) + messagesPigeonUtils.deepHash(this.refWidth);
    }

    public final List<Object> toList() {
        return G4.l.f(this.type, this.bitmapDescriptor, this.refWidth);
    }

    public String toString() {
        return "PlatformCap(type=" + this.type + ", bitmapDescriptor=" + this.bitmapDescriptor + ", refWidth=" + this.refWidth + ")";
    }

    public /* synthetic */ PlatformCap(PlatformCapType platformCapType, PlatformBitmap platformBitmap, Double d4, int i5, kotlin.jvm.internal.f fVar) {
        this(platformCapType, (i5 & 2) != 0 ? null : platformBitmap, (i5 & 4) != 0 ? null : d4);
    }
}
