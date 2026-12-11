package io.flutter.plugins.googlemaps;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class PlatformRendererType {
    private static final /* synthetic */ L4.a $ENTRIES;
    private static final /* synthetic */ PlatformRendererType[] $VALUES;
    public static final Companion Companion;
    private final int raw;
    public static final PlatformRendererType LEGACY = new PlatformRendererType("LEGACY", 0, 0);
    public static final PlatformRendererType LATEST = new PlatformRendererType("LATEST", 1, 1);

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformRendererType ofRaw(int i5) {
            for (PlatformRendererType platformRendererType : PlatformRendererType.values()) {
                if (platformRendererType.getRaw() == i5) {
                    return platformRendererType;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ PlatformRendererType[] $values() {
        return new PlatformRendererType[]{LEGACY, LATEST};
    }

    static {
        PlatformRendererType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = E2.a($values);
        Companion = new Companion(null);
    }

    private PlatformRendererType(String str, int i5, int i6) {
        this.raw = i6;
    }

    public static L4.a getEntries() {
        return $ENTRIES;
    }

    public static PlatformRendererType valueOf(String str) {
        return (PlatformRendererType) Enum.valueOf(PlatformRendererType.class, str);
    }

    public static PlatformRendererType[] values() {
        return (PlatformRendererType[]) $VALUES.clone();
    }

    public final int getRaw() {
        return this.raw;
    }
}
