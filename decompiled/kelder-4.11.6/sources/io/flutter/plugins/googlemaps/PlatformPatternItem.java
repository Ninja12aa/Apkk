package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformPatternItem {
    public static final Companion Companion = new Companion(null);
    private final Double length;
    private final PlatformPatternItemType type;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformPatternItem fromList(List<? extends Object> list) {
            return new PlatformPatternItem((PlatformPatternItemType) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPatternItemType"), (Double) list.get(1));
        }

        private Companion() {
        }
    }

    public PlatformPatternItem(PlatformPatternItemType type, Double d4) {
        kotlin.jvm.internal.l.f(type, "type");
        this.type = type;
        this.length = d4;
    }

    public static /* synthetic */ PlatformPatternItem copy$default(PlatformPatternItem platformPatternItem, PlatformPatternItemType platformPatternItemType, Double d4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            platformPatternItemType = platformPatternItem.type;
        }
        if ((i5 & 2) != 0) {
            d4 = platformPatternItem.length;
        }
        return platformPatternItem.copy(platformPatternItemType, d4);
    }

    public final PlatformPatternItemType component1() {
        return this.type;
    }

    public final Double component2() {
        return this.length;
    }

    public final PlatformPatternItem copy(PlatformPatternItemType type, Double d4) {
        kotlin.jvm.internal.l.f(type, "type");
        return new PlatformPatternItem(type, d4);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformPatternItem.class)) {
            if (this == obj) {
                return true;
            }
            PlatformPatternItem platformPatternItem = (PlatformPatternItem) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.type, platformPatternItem.type) && messagesPigeonUtils.deepEquals(this.length, platformPatternItem.length)) {
                return true;
            }
        }
        return false;
    }

    public final Double getLength() {
        return this.length;
    }

    public final PlatformPatternItemType getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = PlatformPatternItem.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((hashCode + messagesPigeonUtils.deepHash(this.type)) * 31) + messagesPigeonUtils.deepHash(this.length);
    }

    public final List<Object> toList() {
        return G4.l.f(this.type, this.length);
    }

    public String toString() {
        return "PlatformPatternItem(type=" + this.type + ", length=" + this.length + ")";
    }

    public /* synthetic */ PlatformPatternItem(PlatformPatternItemType platformPatternItemType, Double d4, int i5, kotlin.jvm.internal.f fVar) {
        this(platformPatternItemType, (i5 & 2) != 0 ? null : d4);
    }
}
