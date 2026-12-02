package H;

import P2.AbstractC0522q;
import y5.InterfaceC1928a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class N0 {
    private static final /* synthetic */ InterfaceC1928a $ENTRIES;
    private static final /* synthetic */ N0[] $VALUES;
    public static final N0 JPEG;
    public static final N0 JPEG_R;
    public static final N0 PRIV;
    public static final N0 RAW;
    public static final N0 YUV;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, H.N0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, H.N0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, H.N0] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, H.N0] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, H.N0] */
    static {
        ?? r02 = new Enum("PRIV", 0);
        PRIV = r02;
        ?? r12 = new Enum("YUV", 1);
        YUV = r12;
        ?? r22 = new Enum("JPEG", 2);
        JPEG = r22;
        ?? r32 = new Enum("JPEG_R", 3);
        JPEG_R = r32;
        ?? r42 = new Enum("RAW", 4);
        RAW = r42;
        N0[] n0Arr = {r02, r12, r22, r32, r42};
        $VALUES = n0Arr;
        $ENTRIES = AbstractC0522q.a(n0Arr);
    }

    public static N0 valueOf(String str) {
        return (N0) Enum.valueOf(N0.class, str);
    }

    public static N0[] values() {
        return (N0[]) $VALUES.clone();
    }
}
