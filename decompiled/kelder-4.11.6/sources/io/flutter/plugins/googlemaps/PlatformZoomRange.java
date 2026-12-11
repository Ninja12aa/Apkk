package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformZoomRange {
    public static final Companion Companion = new Companion(null);
    private final Double max;
    private final Double min;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformZoomRange fromList(List<? extends Object> pigeonVar_list) {
            kotlin.jvm.internal.l.f(pigeonVar_list, "pigeonVar_list");
            return new PlatformZoomRange((Double) pigeonVar_list.get(0), (Double) pigeonVar_list.get(1));
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlatformZoomRange() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ PlatformZoomRange copy$default(PlatformZoomRange platformZoomRange, Double d4, Double d6, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            d4 = platformZoomRange.min;
        }
        if ((i5 & 2) != 0) {
            d6 = platformZoomRange.max;
        }
        return platformZoomRange.copy(d4, d6);
    }

    public final Double component1() {
        return this.min;
    }

    public final Double component2() {
        return this.max;
    }

    public final PlatformZoomRange copy(Double d4, Double d6) {
        return new PlatformZoomRange(d4, d6);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformZoomRange.class)) {
            if (this == obj) {
                return true;
            }
            PlatformZoomRange platformZoomRange = (PlatformZoomRange) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.min, platformZoomRange.min) && messagesPigeonUtils.deepEquals(this.max, platformZoomRange.max)) {
                return true;
            }
        }
        return false;
    }

    public final Double getMax() {
        return this.max;
    }

    public final Double getMin() {
        return this.min;
    }

    public int hashCode() {
        int hashCode = PlatformZoomRange.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((hashCode + messagesPigeonUtils.deepHash(this.min)) * 31) + messagesPigeonUtils.deepHash(this.max);
    }

    public final List<Object> toList() {
        return G4.l.f(this.min, this.max);
    }

    public String toString() {
        return "PlatformZoomRange(min=" + this.min + ", max=" + this.max + ")";
    }

    public PlatformZoomRange(Double d4, Double d6) {
        this.min = d4;
        this.max = d6;
    }

    public /* synthetic */ PlatformZoomRange(Double d4, Double d6, int i5, kotlin.jvm.internal.f fVar) {
        this((i5 & 1) != 0 ? null : d4, (i5 & 2) != 0 ? null : d6);
    }
}
