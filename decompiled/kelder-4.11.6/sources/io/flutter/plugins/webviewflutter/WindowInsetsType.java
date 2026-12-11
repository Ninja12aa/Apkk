package io.flutter.plugins.webviewflutter;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class WindowInsetsType {
    private static final /* synthetic */ L4.a $ENTRIES;
    private static final /* synthetic */ WindowInsetsType[] $VALUES;
    public static final Companion Companion;
    private final int raw;
    public static final WindowInsetsType SYSTEM_BARS = new WindowInsetsType("SYSTEM_BARS", 0, 0);
    public static final WindowInsetsType DISPLAY_CUTOUT = new WindowInsetsType("DISPLAY_CUTOUT", 1, 1);
    public static final WindowInsetsType CAPTION_BAR = new WindowInsetsType("CAPTION_BAR", 2, 2);
    public static final WindowInsetsType IME = new WindowInsetsType("IME", 3, 3);
    public static final WindowInsetsType MANDATORY_SYSTEM_GESTURES = new WindowInsetsType("MANDATORY_SYSTEM_GESTURES", 4, 4);
    public static final WindowInsetsType NAVIGATION_BARS = new WindowInsetsType("NAVIGATION_BARS", 5, 5);
    public static final WindowInsetsType STATUS_BARS = new WindowInsetsType("STATUS_BARS", 6, 6);
    public static final WindowInsetsType SYSTEM_GESTURES = new WindowInsetsType("SYSTEM_GESTURES", 7, 7);
    public static final WindowInsetsType TAPPABLE_ELEMENT = new WindowInsetsType("TAPPABLE_ELEMENT", 8, 8);

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final WindowInsetsType ofRaw(int i5) {
            for (WindowInsetsType windowInsetsType : WindowInsetsType.values()) {
                if (windowInsetsType.getRaw() == i5) {
                    return windowInsetsType;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ WindowInsetsType[] $values() {
        return new WindowInsetsType[]{SYSTEM_BARS, DISPLAY_CUTOUT, CAPTION_BAR, IME, MANDATORY_SYSTEM_GESTURES, NAVIGATION_BARS, STATUS_BARS, SYSTEM_GESTURES, TAPPABLE_ELEMENT};
    }

    static {
        WindowInsetsType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = E2.a($values);
        Companion = new Companion(null);
    }

    private WindowInsetsType(String str, int i5, int i6) {
        this.raw = i6;
    }

    public static L4.a getEntries() {
        return $ENTRIES;
    }

    public static WindowInsetsType valueOf(String str) {
        return (WindowInsetsType) Enum.valueOf(WindowInsetsType.class, str);
    }

    public static WindowInsetsType[] values() {
        return (WindowInsetsType[]) $VALUES.clone();
    }

    public final int getRaw() {
        return this.raw;
    }
}
