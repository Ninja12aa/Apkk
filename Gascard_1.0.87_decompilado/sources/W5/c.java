package W5;

import P2.AbstractC0522q;
import y5.InterfaceC1928a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c {
    private static final /* synthetic */ InterfaceC1928a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final c BLOCKING;
    public static final c CPU_ACQUIRED;
    public static final c DORMANT;
    public static final c PARKING;
    public static final c TERMINATED;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, W5.c] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, W5.c] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, W5.c] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, W5.c] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, W5.c] */
    static {
        ?? r02 = new Enum("CPU_ACQUIRED", 0);
        CPU_ACQUIRED = r02;
        ?? r12 = new Enum("BLOCKING", 1);
        BLOCKING = r12;
        ?? r22 = new Enum("PARKING", 2);
        PARKING = r22;
        ?? r32 = new Enum("DORMANT", 3);
        DORMANT = r32;
        ?? r42 = new Enum("TERMINATED", 4);
        TERMINATED = r42;
        c[] cVarArr = {r02, r12, r22, r32, r42};
        $VALUES = cVarArr;
        $ENTRIES = AbstractC0522q.a(cVarArr);
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }
}
