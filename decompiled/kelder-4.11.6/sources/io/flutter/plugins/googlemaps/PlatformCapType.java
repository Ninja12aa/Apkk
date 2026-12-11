package io.flutter.plugins.googlemaps;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class PlatformCapType {
    private static final /* synthetic */ L4.a $ENTRIES;
    private static final /* synthetic */ PlatformCapType[] $VALUES;
    public static final Companion Companion;
    private final int raw;
    public static final PlatformCapType BUTT_CAP = new PlatformCapType("BUTT_CAP", 0, 0);
    public static final PlatformCapType ROUND_CAP = new PlatformCapType("ROUND_CAP", 1, 1);
    public static final PlatformCapType SQUARE_CAP = new PlatformCapType("SQUARE_CAP", 2, 2);
    public static final PlatformCapType CUSTOM_CAP = new PlatformCapType("CUSTOM_CAP", 3, 3);

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformCapType ofRaw(int i5) {
            for (PlatformCapType platformCapType : PlatformCapType.values()) {
                if (platformCapType.getRaw() == i5) {
                    return platformCapType;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ PlatformCapType[] $values() {
        return new PlatformCapType[]{BUTT_CAP, ROUND_CAP, SQUARE_CAP, CUSTOM_CAP};
    }

    static {
        PlatformCapType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = E2.a($values);
        Companion = new Companion(null);
    }

    private PlatformCapType(String str, int i5, int i6) {
        this.raw = i6;
    }

    public static L4.a getEntries() {
        return $ENTRIES;
    }

    public static PlatformCapType valueOf(String str) {
        return (PlatformCapType) Enum.valueOf(PlatformCapType.class, str);
    }

    public static PlatformCapType[] values() {
        return (PlatformCapType[]) $VALUES.clone();
    }

    public final int getRaw() {
        return this.raw;
    }
}
