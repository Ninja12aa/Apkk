package E;

import P2.AbstractC0522q;
import y5.InterfaceC1928a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e {
    private static final /* synthetic */ InterfaceC1928a $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;
    public static final e OFF;
    public static final e ON;
    public static final e PREVIEW;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, E.e] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, E.e] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, E.e] */
    static {
        ?? r02 = new Enum("OFF", 0);
        OFF = r02;
        ?? r12 = new Enum("ON", 1);
        ON = r12;
        ?? r22 = new Enum("PREVIEW", 2);
        PREVIEW = r22;
        e[] eVarArr = {r02, r12, r22};
        $VALUES = eVarArr;
        $ENTRIES = AbstractC0522q.a(eVarArr);
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }
}
