package io.flutter.plugins.imagepicker;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class SourceCamera {
    private static final /* synthetic */ L4.a $ENTRIES;
    private static final /* synthetic */ SourceCamera[] $VALUES;
    public static final Companion Companion;
    private final int raw;
    public static final SourceCamera REAR = new SourceCamera("REAR", 0, 0);
    public static final SourceCamera FRONT = new SourceCamera("FRONT", 1, 1);

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final SourceCamera ofRaw(int i5) {
            for (SourceCamera sourceCamera : SourceCamera.values()) {
                if (sourceCamera.getRaw() == i5) {
                    return sourceCamera;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ SourceCamera[] $values() {
        return new SourceCamera[]{REAR, FRONT};
    }

    static {
        SourceCamera[] $values = $values();
        $VALUES = $values;
        $ENTRIES = E2.a($values);
        Companion = new Companion(null);
    }

    private SourceCamera(String str, int i5, int i6) {
        this.raw = i6;
    }

    public static L4.a getEntries() {
        return $ENTRIES;
    }

    public static SourceCamera valueOf(String str) {
        return (SourceCamera) Enum.valueOf(SourceCamera.class, str);
    }

    public static SourceCamera[] values() {
        return (SourceCamera[]) $VALUES.clone();
    }

    public final int getRaw() {
        return this.raw;
    }
}
