package io.flutter.plugins.imagepicker;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class SourceType {
    private static final /* synthetic */ L4.a $ENTRIES;
    private static final /* synthetic */ SourceType[] $VALUES;
    public static final Companion Companion;
    private final int raw;
    public static final SourceType CAMERA = new SourceType("CAMERA", 0, 0);
    public static final SourceType GALLERY = new SourceType("GALLERY", 1, 1);

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final SourceType ofRaw(int i5) {
            for (SourceType sourceType : SourceType.values()) {
                if (sourceType.getRaw() == i5) {
                    return sourceType;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ SourceType[] $values() {
        return new SourceType[]{CAMERA, GALLERY};
    }

    static {
        SourceType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = E2.a($values);
        Companion = new Companion(null);
    }

    private SourceType(String str, int i5, int i6) {
        this.raw = i6;
    }

    public static L4.a getEntries() {
        return $ENTRIES;
    }

    public static SourceType valueOf(String str) {
        return (SourceType) Enum.valueOf(SourceType.class, str);
    }

    public static SourceType[] values() {
        return (SourceType[]) $VALUES.clone();
    }

    public final int getRaw() {
        return this.raw;
    }
}
