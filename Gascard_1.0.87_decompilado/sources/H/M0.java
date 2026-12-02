package H;

import P2.AbstractC0522q;
import y5.InterfaceC1928a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class M0 {
    private static final /* synthetic */ InterfaceC1928a $ENTRIES;
    private static final /* synthetic */ M0[] $VALUES;
    public static final M0 CAPTURE_SESSION_TABLES;
    public static final M0 FEATURE_COMBINATION_TABLE;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, H.M0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, H.M0] */
    static {
        ?? r02 = new Enum("FEATURE_COMBINATION_TABLE", 0);
        FEATURE_COMBINATION_TABLE = r02;
        ?? r12 = new Enum("CAPTURE_SESSION_TABLES", 1);
        CAPTURE_SESSION_TABLES = r12;
        M0[] m0Arr = {r02, r12};
        $VALUES = m0Arr;
        $ENTRIES = AbstractC0522q.a(m0Arr);
    }

    public static M0 valueOf(String str) {
        return (M0) Enum.valueOf(M0.class, str);
    }

    public static M0[] values() {
        return (M0[]) $VALUES.clone();
    }
}
