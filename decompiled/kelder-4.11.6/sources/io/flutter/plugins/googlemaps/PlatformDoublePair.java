package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformDoublePair {
    public static final Companion Companion = new Companion(null);

    /* renamed from: x, reason: collision with root package name */
    private final double f10130x;

    /* renamed from: y, reason: collision with root package name */
    private final double f10131y;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformDoublePair fromList(List<? extends Object> list) {
            double doubleValue = ((Double) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.Double")).doubleValue();
            Object obj = list.get(1);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.Double");
            return new PlatformDoublePair(doubleValue, ((Double) obj).doubleValue());
        }

        private Companion() {
        }
    }

    public PlatformDoublePair(double d4, double d6) {
        this.f10130x = d4;
        this.f10131y = d6;
    }

    public static /* synthetic */ PlatformDoublePair copy$default(PlatformDoublePair platformDoublePair, double d4, double d6, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            d4 = platformDoublePair.f10130x;
        }
        if ((i5 & 2) != 0) {
            d6 = platformDoublePair.f10131y;
        }
        return platformDoublePair.copy(d4, d6);
    }

    public final double component1() {
        return this.f10130x;
    }

    public final double component2() {
        return this.f10131y;
    }

    public final PlatformDoublePair copy(double d4, double d6) {
        return new PlatformDoublePair(d4, d6);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformDoublePair.class)) {
            if (this == obj) {
                return true;
            }
            PlatformDoublePair platformDoublePair = (PlatformDoublePair) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(Double.valueOf(this.f10130x), Double.valueOf(platformDoublePair.f10130x)) && messagesPigeonUtils.deepEquals(Double.valueOf(this.f10131y), Double.valueOf(platformDoublePair.f10131y))) {
                return true;
            }
        }
        return false;
    }

    public final double getX() {
        return this.f10130x;
    }

    public final double getY() {
        return this.f10131y;
    }

    public int hashCode() {
        int hashCode = PlatformDoublePair.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((hashCode + messagesPigeonUtils.deepHash(Double.valueOf(this.f10130x))) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.f10131y));
    }

    public final List<Object> toList() {
        return G4.l.f(Double.valueOf(this.f10130x), Double.valueOf(this.f10131y));
    }

    public String toString() {
        return "PlatformDoublePair(x=" + this.f10130x + ", y=" + this.f10131y + ")";
    }
}
