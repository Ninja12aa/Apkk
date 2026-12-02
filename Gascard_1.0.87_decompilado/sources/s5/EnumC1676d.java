package s5;

import P2.AbstractC0522q;
import y5.InterfaceC1928a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: s5.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1676d {
    private static final /* synthetic */ InterfaceC1928a $ENTRIES;
    private static final /* synthetic */ EnumC1676d[] $VALUES;
    public static final EnumC1676d NONE;
    public static final EnumC1676d PUBLICATION;
    public static final EnumC1676d SYNCHRONIZED;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, s5.d] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, s5.d] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, s5.d] */
    static {
        ?? r02 = new Enum("SYNCHRONIZED", 0);
        SYNCHRONIZED = r02;
        ?? r12 = new Enum("PUBLICATION", 1);
        PUBLICATION = r12;
        ?? r22 = new Enum("NONE", 2);
        NONE = r22;
        EnumC1676d[] enumC1676dArr = {r02, r12, r22};
        $VALUES = enumC1676dArr;
        $ENTRIES = AbstractC0522q.a(enumC1676dArr);
    }

    public static EnumC1676d valueOf(String str) {
        return (EnumC1676d) Enum.valueOf(EnumC1676d.class, str);
    }

    public static EnumC1676d[] values() {
        return (EnumC1676d[]) $VALUES.clone();
    }
}
