package y4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: y4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1927a {
    private static final /* synthetic */ EnumC1927a[] $VALUES;
    public static final EnumC1927a AZTEC;
    public static final EnumC1927a CODABAR;
    public static final EnumC1927a CODE_128;
    public static final EnumC1927a CODE_39;
    public static final EnumC1927a CODE_93;
    public static final EnumC1927a DATA_MATRIX;
    public static final EnumC1927a EAN_13;
    public static final EnumC1927a EAN_8;
    public static final EnumC1927a ITF;
    public static final EnumC1927a MAXICODE;
    public static final EnumC1927a PDF_417;
    public static final EnumC1927a QR_CODE;
    public static final EnumC1927a RSS_14;
    public static final EnumC1927a RSS_EXPANDED;
    public static final EnumC1927a UPC_A;
    public static final EnumC1927a UPC_E;
    public static final EnumC1927a UPC_EAN_EXTENSION;

    /* JADX WARN: Type inference failed for: r0v15, types: [java.lang.Enum, y4.a] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Enum, y4.a] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Enum, y4.a] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Enum, y4.a] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Enum, y4.a] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Enum, y4.a] */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Enum, y4.a] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Enum, y4.a] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Enum, y4.a] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Enum, y4.a] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, y4.a] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Enum, y4.a] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, y4.a] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Enum, y4.a] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, y4.a] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Enum, y4.a] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Enum, y4.a] */
    static {
        ?? r12 = new Enum("AZTEC", 0);
        AZTEC = r12;
        ?? r22 = new Enum("CODABAR", 1);
        CODABAR = r22;
        ?? r32 = new Enum("CODE_39", 2);
        CODE_39 = r32;
        ?? r42 = new Enum("CODE_93", 3);
        CODE_93 = r42;
        ?? r52 = new Enum("CODE_128", 4);
        CODE_128 = r52;
        ?? r6 = new Enum("DATA_MATRIX", 5);
        DATA_MATRIX = r6;
        ?? r7 = new Enum("EAN_8", 6);
        EAN_8 = r7;
        ?? r8 = new Enum("EAN_13", 7);
        EAN_13 = r8;
        ?? r9 = new Enum("ITF", 8);
        ITF = r9;
        ?? r10 = new Enum("MAXICODE", 9);
        MAXICODE = r10;
        ?? r11 = new Enum("PDF_417", 10);
        PDF_417 = r11;
        ?? r122 = new Enum("QR_CODE", 11);
        QR_CODE = r122;
        ?? r13 = new Enum("RSS_14", 12);
        RSS_14 = r13;
        ?? r14 = new Enum("RSS_EXPANDED", 13);
        RSS_EXPANDED = r14;
        ?? r15 = new Enum("UPC_A", 14);
        UPC_A = r15;
        ?? r02 = new Enum("UPC_E", 15);
        UPC_E = r02;
        ?? r16 = new Enum("UPC_EAN_EXTENSION", 16);
        UPC_EAN_EXTENSION = r16;
        $VALUES = new EnumC1927a[]{r12, r22, r32, r42, r52, r6, r7, r8, r9, r10, r11, r122, r13, r14, r15, r02, r16};
    }

    public static EnumC1927a valueOf(String str) {
        return (EnumC1927a) Enum.valueOf(EnumC1927a.class, str);
    }

    public static EnumC1927a[] values() {
        return (EnumC1927a[]) $VALUES.clone();
    }
}
