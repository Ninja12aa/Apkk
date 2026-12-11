package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformCameraUpdateZoomBy {
    public static final Companion Companion = new Companion(null);
    private final double amount;
    private final PlatformDoublePair focus;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformCameraUpdateZoomBy fromList(List<? extends Object> list) {
            return new PlatformCameraUpdateZoomBy(((Double) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.Double")).doubleValue(), (PlatformDoublePair) list.get(1));
        }

        private Companion() {
        }
    }

    public PlatformCameraUpdateZoomBy(double d4, PlatformDoublePair platformDoublePair) {
        this.amount = d4;
        this.focus = platformDoublePair;
    }

    public static /* synthetic */ PlatformCameraUpdateZoomBy copy$default(PlatformCameraUpdateZoomBy platformCameraUpdateZoomBy, double d4, PlatformDoublePair platformDoublePair, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            d4 = platformCameraUpdateZoomBy.amount;
        }
        if ((i5 & 2) != 0) {
            platformDoublePair = platformCameraUpdateZoomBy.focus;
        }
        return platformCameraUpdateZoomBy.copy(d4, platformDoublePair);
    }

    public final double component1() {
        return this.amount;
    }

    public final PlatformDoublePair component2() {
        return this.focus;
    }

    public final PlatformCameraUpdateZoomBy copy(double d4, PlatformDoublePair platformDoublePair) {
        return new PlatformCameraUpdateZoomBy(d4, platformDoublePair);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformCameraUpdateZoomBy.class)) {
            if (this == obj) {
                return true;
            }
            PlatformCameraUpdateZoomBy platformCameraUpdateZoomBy = (PlatformCameraUpdateZoomBy) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(Double.valueOf(this.amount), Double.valueOf(platformCameraUpdateZoomBy.amount)) && messagesPigeonUtils.deepEquals(this.focus, platformCameraUpdateZoomBy.focus)) {
                return true;
            }
        }
        return false;
    }

    public final double getAmount() {
        return this.amount;
    }

    public final PlatformDoublePair getFocus() {
        return this.focus;
    }

    public int hashCode() {
        int hashCode = PlatformCameraUpdateZoomBy.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((hashCode + messagesPigeonUtils.deepHash(Double.valueOf(this.amount))) * 31) + messagesPigeonUtils.deepHash(this.focus);
    }

    public final List<Object> toList() {
        return G4.l.f(Double.valueOf(this.amount), this.focus);
    }

    public String toString() {
        return "PlatformCameraUpdateZoomBy(amount=" + this.amount + ", focus=" + this.focus + ")";
    }

    public /* synthetic */ PlatformCameraUpdateZoomBy(double d4, PlatformDoublePair platformDoublePair, int i5, kotlin.jvm.internal.f fVar) {
        this(d4, (i5 & 2) != 0 ? null : platformDoublePair);
    }
}
