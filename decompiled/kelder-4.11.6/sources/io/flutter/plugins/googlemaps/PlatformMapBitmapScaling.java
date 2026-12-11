package io.flutter.plugins.googlemaps;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class PlatformMapBitmapScaling {
    private static final /* synthetic */ L4.a $ENTRIES;
    private static final /* synthetic */ PlatformMapBitmapScaling[] $VALUES;
    public static final Companion Companion;
    private final int raw;
    public static final PlatformMapBitmapScaling AUTO = new PlatformMapBitmapScaling("AUTO", 0, 0);
    public static final PlatformMapBitmapScaling NONE = new PlatformMapBitmapScaling("NONE", 1, 1);

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformMapBitmapScaling ofRaw(int i5) {
            for (PlatformMapBitmapScaling platformMapBitmapScaling : PlatformMapBitmapScaling.values()) {
                if (platformMapBitmapScaling.getRaw() == i5) {
                    return platformMapBitmapScaling;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ PlatformMapBitmapScaling[] $values() {
        return new PlatformMapBitmapScaling[]{AUTO, NONE};
    }

    static {
        PlatformMapBitmapScaling[] $values = $values();
        $VALUES = $values;
        $ENTRIES = E2.a($values);
        Companion = new Companion(null);
    }

    private PlatformMapBitmapScaling(String str, int i5, int i6) {
        this.raw = i6;
    }

    public static L4.a getEntries() {
        return $ENTRIES;
    }

    public static PlatformMapBitmapScaling valueOf(String str) {
        return (PlatformMapBitmapScaling) Enum.valueOf(PlatformMapBitmapScaling.class, str);
    }

    public static PlatformMapBitmapScaling[] values() {
        return (PlatformMapBitmapScaling[]) $VALUES.clone();
    }

    public final int getRaw() {
        return this.raw;
    }
}
