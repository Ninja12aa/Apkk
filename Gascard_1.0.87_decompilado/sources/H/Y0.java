package H;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Y0 {
    private static final /* synthetic */ Y0[] $VALUES;
    public static final Y0 IMAGE_ANALYSIS;
    public static final Y0 IMAGE_CAPTURE;
    public static final Y0 METERING_REPEATING;
    public static final Y0 PREVIEW;
    public static final Y0 STREAM_SHARING;
    public static final Y0 VIDEO_CAPTURE;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, H.Y0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, H.Y0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, H.Y0] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, H.Y0] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, H.Y0] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, H.Y0] */
    static {
        ?? r02 = new Enum("IMAGE_CAPTURE", 0);
        IMAGE_CAPTURE = r02;
        ?? r12 = new Enum("PREVIEW", 1);
        PREVIEW = r12;
        ?? r22 = new Enum("IMAGE_ANALYSIS", 2);
        IMAGE_ANALYSIS = r22;
        ?? r32 = new Enum("VIDEO_CAPTURE", 3);
        VIDEO_CAPTURE = r32;
        ?? r42 = new Enum("STREAM_SHARING", 4);
        STREAM_SHARING = r42;
        ?? r52 = new Enum("METERING_REPEATING", 5);
        METERING_REPEATING = r52;
        $VALUES = new Y0[]{r02, r12, r22, r32, r42, r52};
    }

    public static Y0 valueOf(String str) {
        return (Y0) Enum.valueOf(Y0.class, str);
    }

    public static Y0[] values() {
        return (Y0[]) $VALUES.clone();
    }
}
