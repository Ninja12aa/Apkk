package io.flutter.plugins.googlemaps;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class PlatformMapType {
    private static final /* synthetic */ L4.a $ENTRIES;
    private static final /* synthetic */ PlatformMapType[] $VALUES;
    public static final Companion Companion;
    private final int raw;
    public static final PlatformMapType NONE = new PlatformMapType("NONE", 0, 0);
    public static final PlatformMapType NORMAL = new PlatformMapType("NORMAL", 1, 1);
    public static final PlatformMapType SATELLITE = new PlatformMapType("SATELLITE", 2, 2);
    public static final PlatformMapType TERRAIN = new PlatformMapType("TERRAIN", 3, 3);
    public static final PlatformMapType HYBRID = new PlatformMapType("HYBRID", 4, 4);

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformMapType ofRaw(int i5) {
            for (PlatformMapType platformMapType : PlatformMapType.values()) {
                if (platformMapType.getRaw() == i5) {
                    return platformMapType;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ PlatformMapType[] $values() {
        return new PlatformMapType[]{NONE, NORMAL, SATELLITE, TERRAIN, HYBRID};
    }

    static {
        PlatformMapType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = E2.a($values);
        Companion = new Companion(null);
    }

    private PlatformMapType(String str, int i5, int i6) {
        this.raw = i6;
    }

    public static L4.a getEntries() {
        return $ENTRIES;
    }

    public static PlatformMapType valueOf(String str) {
        return (PlatformMapType) Enum.valueOf(PlatformMapType.class, str);
    }

    public static PlatformMapType[] values() {
        return (PlatformMapType[]) $VALUES.clone();
    }

    public final int getRaw() {
        return this.raw;
    }
}
