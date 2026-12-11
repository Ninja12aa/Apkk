package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformCameraUpdateScrollBy {
    public static final Companion Companion = new Companion(null);
    private final double dx;
    private final double dy;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformCameraUpdateScrollBy fromList(List<? extends Object> list) {
            double doubleValue = ((Double) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.Double")).doubleValue();
            Object obj = list.get(1);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.Double");
            return new PlatformCameraUpdateScrollBy(doubleValue, ((Double) obj).doubleValue());
        }

        private Companion() {
        }
    }

    public PlatformCameraUpdateScrollBy(double d4, double d6) {
        this.dx = d4;
        this.dy = d6;
    }

    public static /* synthetic */ PlatformCameraUpdateScrollBy copy$default(PlatformCameraUpdateScrollBy platformCameraUpdateScrollBy, double d4, double d6, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            d4 = platformCameraUpdateScrollBy.dx;
        }
        if ((i5 & 2) != 0) {
            d6 = platformCameraUpdateScrollBy.dy;
        }
        return platformCameraUpdateScrollBy.copy(d4, d6);
    }

    public final double component1() {
        return this.dx;
    }

    public final double component2() {
        return this.dy;
    }

    public final PlatformCameraUpdateScrollBy copy(double d4, double d6) {
        return new PlatformCameraUpdateScrollBy(d4, d6);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformCameraUpdateScrollBy.class)) {
            if (this == obj) {
                return true;
            }
            PlatformCameraUpdateScrollBy platformCameraUpdateScrollBy = (PlatformCameraUpdateScrollBy) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(Double.valueOf(this.dx), Double.valueOf(platformCameraUpdateScrollBy.dx)) && messagesPigeonUtils.deepEquals(Double.valueOf(this.dy), Double.valueOf(platformCameraUpdateScrollBy.dy))) {
                return true;
            }
        }
        return false;
    }

    public final double getDx() {
        return this.dx;
    }

    public final double getDy() {
        return this.dy;
    }

    public int hashCode() {
        int hashCode = PlatformCameraUpdateScrollBy.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((hashCode + messagesPigeonUtils.deepHash(Double.valueOf(this.dx))) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.dy));
    }

    public final List<Object> toList() {
        return G4.l.f(Double.valueOf(this.dx), Double.valueOf(this.dy));
    }

    public String toString() {
        return "PlatformCameraUpdateScrollBy(dx=" + this.dx + ", dy=" + this.dy + ")";
    }
}
