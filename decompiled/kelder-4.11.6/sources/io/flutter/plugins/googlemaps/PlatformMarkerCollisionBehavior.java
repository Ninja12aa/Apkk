package io.flutter.plugins.googlemaps;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class PlatformMarkerCollisionBehavior {
    private static final /* synthetic */ L4.a $ENTRIES;
    private static final /* synthetic */ PlatformMarkerCollisionBehavior[] $VALUES;
    public static final Companion Companion;
    private final int raw;
    public static final PlatformMarkerCollisionBehavior REQUIRED_DISPLAY = new PlatformMarkerCollisionBehavior("REQUIRED_DISPLAY", 0, 0);
    public static final PlatformMarkerCollisionBehavior OPTIONAL_AND_HIDES_LOWER_PRIORITY = new PlatformMarkerCollisionBehavior("OPTIONAL_AND_HIDES_LOWER_PRIORITY", 1, 1);
    public static final PlatformMarkerCollisionBehavior REQUIRED_AND_HIDES_OPTIONAL = new PlatformMarkerCollisionBehavior("REQUIRED_AND_HIDES_OPTIONAL", 2, 2);

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformMarkerCollisionBehavior ofRaw(int i5) {
            for (PlatformMarkerCollisionBehavior platformMarkerCollisionBehavior : PlatformMarkerCollisionBehavior.values()) {
                if (platformMarkerCollisionBehavior.getRaw() == i5) {
                    return platformMarkerCollisionBehavior;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ PlatformMarkerCollisionBehavior[] $values() {
        return new PlatformMarkerCollisionBehavior[]{REQUIRED_DISPLAY, OPTIONAL_AND_HIDES_LOWER_PRIORITY, REQUIRED_AND_HIDES_OPTIONAL};
    }

    static {
        PlatformMarkerCollisionBehavior[] $values = $values();
        $VALUES = $values;
        $ENTRIES = E2.a($values);
        Companion = new Companion(null);
    }

    private PlatformMarkerCollisionBehavior(String str, int i5, int i6) {
        this.raw = i6;
    }

    public static L4.a getEntries() {
        return $ENTRIES;
    }

    public static PlatformMarkerCollisionBehavior valueOf(String str) {
        return (PlatformMarkerCollisionBehavior) Enum.valueOf(PlatformMarkerCollisionBehavior.class, str);
    }

    public static PlatformMarkerCollisionBehavior[] values() {
        return (PlatformMarkerCollisionBehavior[]) $VALUES.clone();
    }

    public final int getRaw() {
        return this.raw;
    }
}
