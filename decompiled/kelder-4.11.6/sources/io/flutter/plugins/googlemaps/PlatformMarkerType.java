package io.flutter.plugins.googlemaps;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class PlatformMarkerType {
    private static final /* synthetic */ L4.a $ENTRIES;
    private static final /* synthetic */ PlatformMarkerType[] $VALUES;
    public static final Companion Companion;
    private final int raw;
    public static final PlatformMarkerType MARKER = new PlatformMarkerType("MARKER", 0, 0);
    public static final PlatformMarkerType ADVANCED_MARKER = new PlatformMarkerType("ADVANCED_MARKER", 1, 1);

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformMarkerType ofRaw(int i5) {
            for (PlatformMarkerType platformMarkerType : PlatformMarkerType.values()) {
                if (platformMarkerType.getRaw() == i5) {
                    return platformMarkerType;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ PlatformMarkerType[] $values() {
        return new PlatformMarkerType[]{MARKER, ADVANCED_MARKER};
    }

    static {
        PlatformMarkerType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = E2.a($values);
        Companion = new Companion(null);
    }

    private PlatformMarkerType(String str, int i5, int i6) {
        this.raw = i6;
    }

    public static L4.a getEntries() {
        return $ENTRIES;
    }

    public static PlatformMarkerType valueOf(String str) {
        return (PlatformMarkerType) Enum.valueOf(PlatformMarkerType.class, str);
    }

    public static PlatformMarkerType[] values() {
        return (PlatformMarkerType[]) $VALUES.clone();
    }

    public final int getRaw() {
        return this.raw;
    }
}
