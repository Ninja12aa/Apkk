package P5;

import P2.AbstractC0522q;
import y5.InterfaceC1928a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: P5.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0601v {
    private static final /* synthetic */ InterfaceC1928a $ENTRIES;
    private static final /* synthetic */ EnumC0601v[] $VALUES;
    public static final EnumC0601v ATOMIC;
    public static final EnumC0601v DEFAULT;
    public static final EnumC0601v LAZY;
    public static final EnumC0601v UNDISPATCHED;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, P5.v] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, P5.v] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, P5.v] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, P5.v] */
    static {
        ?? r02 = new Enum("DEFAULT", 0);
        DEFAULT = r02;
        ?? r12 = new Enum("LAZY", 1);
        LAZY = r12;
        ?? r22 = new Enum("ATOMIC", 2);
        ATOMIC = r22;
        ?? r32 = new Enum("UNDISPATCHED", 3);
        UNDISPATCHED = r32;
        EnumC0601v[] enumC0601vArr = {r02, r12, r22, r32};
        $VALUES = enumC0601vArr;
        $ENTRIES = AbstractC0522q.a(enumC0601vArr);
    }

    public static EnumC0601v valueOf(String str) {
        return (EnumC0601v) Enum.valueOf(EnumC0601v.class, str);
    }

    public static EnumC0601v[] values() {
        return (EnumC0601v[]) $VALUES.clone();
    }
}
