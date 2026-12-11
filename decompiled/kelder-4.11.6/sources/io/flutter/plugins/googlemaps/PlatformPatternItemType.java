package io.flutter.plugins.googlemaps;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class PlatformPatternItemType {
    private static final /* synthetic */ L4.a $ENTRIES;
    private static final /* synthetic */ PlatformPatternItemType[] $VALUES;
    public static final Companion Companion;
    private final int raw;
    public static final PlatformPatternItemType DOT = new PlatformPatternItemType("DOT", 0, 0);
    public static final PlatformPatternItemType DASH = new PlatformPatternItemType("DASH", 1, 1);
    public static final PlatformPatternItemType GAP = new PlatformPatternItemType("GAP", 2, 2);

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformPatternItemType ofRaw(int i5) {
            for (PlatformPatternItemType platformPatternItemType : PlatformPatternItemType.values()) {
                if (platformPatternItemType.getRaw() == i5) {
                    return platformPatternItemType;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ PlatformPatternItemType[] $values() {
        return new PlatformPatternItemType[]{DOT, DASH, GAP};
    }

    static {
        PlatformPatternItemType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = E2.a($values);
        Companion = new Companion(null);
    }

    private PlatformPatternItemType(String str, int i5, int i6) {
        this.raw = i6;
    }

    public static L4.a getEntries() {
        return $ENTRIES;
    }

    public static PlatformPatternItemType valueOf(String str) {
        return (PlatformPatternItemType) Enum.valueOf(PlatformPatternItemType.class, str);
    }

    public static PlatformPatternItemType[] values() {
        return (PlatformPatternItemType[]) $VALUES.clone();
    }

    public final int getRaw() {
        return this.raw;
    }
}
