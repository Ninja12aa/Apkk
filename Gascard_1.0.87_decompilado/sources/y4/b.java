package y4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {
    private static final /* synthetic */ b[] $VALUES;
    public static final b AZTEC_LAYERS;
    public static final b CHARACTER_SET;
    public static final b DATA_MATRIX_SHAPE;
    public static final b ERROR_CORRECTION;
    public static final b GS1_FORMAT;
    public static final b MARGIN;

    @Deprecated
    public static final b MAX_SIZE;

    @Deprecated
    public static final b MIN_SIZE;
    public static final b PDF417_COMPACT;
    public static final b PDF417_COMPACTION;
    public static final b PDF417_DIMENSIONS;
    public static final b QR_VERSION;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, y4.b] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Enum, y4.b] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Enum, y4.b] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, y4.b] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, y4.b] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, y4.b] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, y4.b] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, y4.b] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, y4.b] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Enum, y4.b] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Enum, y4.b] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Enum, y4.b] */
    static {
        ?? r02 = new Enum("ERROR_CORRECTION", 0);
        ERROR_CORRECTION = r02;
        ?? r12 = new Enum("CHARACTER_SET", 1);
        CHARACTER_SET = r12;
        ?? r22 = new Enum("DATA_MATRIX_SHAPE", 2);
        DATA_MATRIX_SHAPE = r22;
        ?? r32 = new Enum("MIN_SIZE", 3);
        MIN_SIZE = r32;
        ?? r42 = new Enum("MAX_SIZE", 4);
        MAX_SIZE = r42;
        ?? r52 = new Enum("MARGIN", 5);
        MARGIN = r52;
        ?? r6 = new Enum("PDF417_COMPACT", 6);
        PDF417_COMPACT = r6;
        ?? r7 = new Enum("PDF417_COMPACTION", 7);
        PDF417_COMPACTION = r7;
        ?? r8 = new Enum("PDF417_DIMENSIONS", 8);
        PDF417_DIMENSIONS = r8;
        ?? r9 = new Enum("AZTEC_LAYERS", 9);
        AZTEC_LAYERS = r9;
        ?? r10 = new Enum("QR_VERSION", 10);
        QR_VERSION = r10;
        ?? r11 = new Enum("GS1_FORMAT", 11);
        GS1_FORMAT = r11;
        $VALUES = new b[]{r02, r12, r22, r32, r42, r52, r6, r7, r8, r9, r10, r11};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }
}
