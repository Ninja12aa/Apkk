package io.flutter.plugins.googlemaps;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class PlatformJointType {
    private static final /* synthetic */ L4.a $ENTRIES;
    private static final /* synthetic */ PlatformJointType[] $VALUES;
    public static final Companion Companion;
    private final int raw;
    public static final PlatformJointType MITERED = new PlatformJointType("MITERED", 0, 0);
    public static final PlatformJointType BEVEL = new PlatformJointType("BEVEL", 1, 1);
    public static final PlatformJointType ROUND = new PlatformJointType("ROUND", 2, 2);

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformJointType ofRaw(int i5) {
            for (PlatformJointType platformJointType : PlatformJointType.values()) {
                if (platformJointType.getRaw() == i5) {
                    return platformJointType;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ PlatformJointType[] $values() {
        return new PlatformJointType[]{MITERED, BEVEL, ROUND};
    }

    static {
        PlatformJointType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = E2.a($values);
        Companion = new Companion(null);
    }

    private PlatformJointType(String str, int i5, int i6) {
        this.raw = i6;
    }

    public static L4.a getEntries() {
        return $ENTRIES;
    }

    public static PlatformJointType valueOf(String str) {
        return (PlatformJointType) Enum.valueOf(PlatformJointType.class, str);
    }

    public static PlatformJointType[] values() {
        return (PlatformJointType[]) $VALUES.clone();
    }

    public final int getRaw() {
        return this.raw;
    }
}
