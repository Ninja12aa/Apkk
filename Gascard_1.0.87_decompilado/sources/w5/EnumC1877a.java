package w5;

import P2.AbstractC0522q;
import y5.InterfaceC1928a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: w5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1877a {
    private static final /* synthetic */ InterfaceC1928a $ENTRIES;
    private static final /* synthetic */ EnumC1877a[] $VALUES;
    public static final EnumC1877a COROUTINE_SUSPENDED;
    public static final EnumC1877a RESUMED;
    public static final EnumC1877a UNDECIDED;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, w5.a] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, w5.a] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, w5.a] */
    static {
        ?? r02 = new Enum("COROUTINE_SUSPENDED", 0);
        COROUTINE_SUSPENDED = r02;
        ?? r12 = new Enum("UNDECIDED", 1);
        UNDECIDED = r12;
        ?? r22 = new Enum("RESUMED", 2);
        RESUMED = r22;
        EnumC1877a[] enumC1877aArr = {r02, r12, r22};
        $VALUES = enumC1877aArr;
        $ENTRIES = AbstractC0522q.a(enumC1877aArr);
    }

    public static EnumC1877a valueOf(String str) {
        return (EnumC1877a) Enum.valueOf(EnumC1877a.class, str);
    }

    public static EnumC1877a[] values() {
        return (EnumC1877a[]) $VALUES.clone();
    }
}
