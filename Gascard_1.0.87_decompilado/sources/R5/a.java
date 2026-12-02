package R5;

import P2.AbstractC0522q;
import y5.InterfaceC1928a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a {
    private static final /* synthetic */ InterfaceC1928a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a DROP_LATEST;
    public static final a DROP_OLDEST;
    public static final a SUSPEND;

    /* JADX WARN: Type inference failed for: r0v0, types: [R5.a, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [R5.a, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [R5.a, java.lang.Enum] */
    static {
        ?? r02 = new Enum("SUSPEND", 0);
        SUSPEND = r02;
        ?? r12 = new Enum("DROP_OLDEST", 1);
        DROP_OLDEST = r12;
        ?? r22 = new Enum("DROP_LATEST", 2);
        DROP_LATEST = r22;
        a[] aVarArr = {r02, r12, r22};
        $VALUES = aVarArr;
        $ENTRIES = AbstractC0522q.a(aVarArr);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }
}
