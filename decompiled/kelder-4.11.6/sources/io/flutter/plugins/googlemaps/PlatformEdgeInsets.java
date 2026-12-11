package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformEdgeInsets {
    public static final Companion Companion = new Companion(null);
    private final double bottom;
    private final double left;
    private final double right;
    private final double top;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformEdgeInsets fromList(List<? extends Object> list) {
            double doubleValue = ((Double) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.Double")).doubleValue();
            Object obj = list.get(1);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.Double");
            double doubleValue2 = ((Double) obj).doubleValue();
            Object obj2 = list.get(2);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.Double");
            double doubleValue3 = ((Double) obj2).doubleValue();
            Object obj3 = list.get(3);
            kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.Double");
            return new PlatformEdgeInsets(doubleValue, doubleValue2, doubleValue3, ((Double) obj3).doubleValue());
        }

        private Companion() {
        }
    }

    public PlatformEdgeInsets(double d4, double d6, double d7, double d8) {
        this.top = d4;
        this.bottom = d6;
        this.left = d7;
        this.right = d8;
    }

    public static /* synthetic */ PlatformEdgeInsets copy$default(PlatformEdgeInsets platformEdgeInsets, double d4, double d6, double d7, double d8, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            d4 = platformEdgeInsets.top;
        }
        double d9 = d4;
        if ((i5 & 2) != 0) {
            d6 = platformEdgeInsets.bottom;
        }
        double d10 = d6;
        if ((i5 & 4) != 0) {
            d7 = platformEdgeInsets.left;
        }
        return platformEdgeInsets.copy(d9, d10, d7, (i5 & 8) != 0 ? platformEdgeInsets.right : d8);
    }

    public final double component1() {
        return this.top;
    }

    public final double component2() {
        return this.bottom;
    }

    public final double component3() {
        return this.left;
    }

    public final double component4() {
        return this.right;
    }

    public final PlatformEdgeInsets copy(double d4, double d6, double d7, double d8) {
        return new PlatformEdgeInsets(d4, d6, d7, d8);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformEdgeInsets.class)) {
            if (this == obj) {
                return true;
            }
            PlatformEdgeInsets platformEdgeInsets = (PlatformEdgeInsets) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(Double.valueOf(this.top), Double.valueOf(platformEdgeInsets.top)) && messagesPigeonUtils.deepEquals(Double.valueOf(this.bottom), Double.valueOf(platformEdgeInsets.bottom)) && messagesPigeonUtils.deepEquals(Double.valueOf(this.left), Double.valueOf(platformEdgeInsets.left)) && messagesPigeonUtils.deepEquals(Double.valueOf(this.right), Double.valueOf(platformEdgeInsets.right))) {
                return true;
            }
        }
        return false;
    }

    public final double getBottom() {
        return this.bottom;
    }

    public final double getLeft() {
        return this.left;
    }

    public final double getRight() {
        return this.right;
    }

    public final double getTop() {
        return this.top;
    }

    public int hashCode() {
        int hashCode = PlatformEdgeInsets.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((hashCode + messagesPigeonUtils.deepHash(Double.valueOf(this.top))) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.bottom))) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.left))) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.right));
    }

    public final List<Object> toList() {
        return G4.l.f(Double.valueOf(this.top), Double.valueOf(this.bottom), Double.valueOf(this.left), Double.valueOf(this.right));
    }

    public String toString() {
        return "PlatformEdgeInsets(top=" + this.top + ", bottom=" + this.bottom + ", left=" + this.left + ", right=" + this.right + ")";
    }
}
