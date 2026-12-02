package H;

import P2.AbstractC0522q;
import y5.InterfaceC1928a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class J0 {
    private static final /* synthetic */ InterfaceC1928a $ENTRIES;
    private static final /* synthetic */ J0[] $VALUES;
    public static final J0 CROPPED_RAW;
    public static final J0 DEFAULT;
    public static final J0 PREVIEW;
    public static final J0 PREVIEW_VIDEO_STILL;
    public static final J0 STILL_CAPTURE;
    public static final J0 VIDEO_CALL;
    public static final J0 VIDEO_RECORD;
    private final long value;

    static {
        J0 j02 = new J0("DEFAULT", 0, 0);
        DEFAULT = j02;
        J0 j03 = new J0("PREVIEW", 1, 1);
        PREVIEW = j03;
        J0 j04 = new J0("VIDEO_RECORD", 2, 3);
        VIDEO_RECORD = j04;
        J0 j05 = new J0("STILL_CAPTURE", 3, 2);
        STILL_CAPTURE = j05;
        J0 j06 = new J0("VIDEO_CALL", 4, 5);
        VIDEO_CALL = j06;
        J0 j07 = new J0("PREVIEW_VIDEO_STILL", 5, 4);
        PREVIEW_VIDEO_STILL = j07;
        J0 j08 = new J0("CROPPED_RAW", 6, 6);
        CROPPED_RAW = j08;
        J0[] j0Arr = {j02, j03, j04, j05, j06, j07, j08};
        $VALUES = j0Arr;
        $ENTRIES = AbstractC0522q.a(j0Arr);
    }

    public J0(String str, int i6, int i7) {
        this.value = i7;
    }

    public static J0 valueOf(String str) {
        return (J0) Enum.valueOf(J0.class, str);
    }

    public static J0[] values() {
        return (J0[]) $VALUES.clone();
    }

    public final long a() {
        return this.value;
    }
}
