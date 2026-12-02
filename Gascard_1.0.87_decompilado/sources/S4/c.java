package S4;

import P2.AbstractC0522q;
import y5.InterfaceC1928a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c {
    private static final /* synthetic */ InterfaceC1928a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final c NORMAL;
    public static final c NO_DUPLICATES;
    public static final c UNRESTRICTED;
    private final int intValue;

    static {
        c cVar = new c("NO_DUPLICATES", 0, 0);
        NO_DUPLICATES = cVar;
        c cVar2 = new c("NORMAL", 1, 1);
        NORMAL = cVar2;
        c cVar3 = new c("UNRESTRICTED", 2, 2);
        UNRESTRICTED = cVar3;
        c[] cVarArr = {cVar, cVar2, cVar3};
        $VALUES = cVarArr;
        $ENTRIES = AbstractC0522q.a(cVarArr);
    }

    public c(String str, int i6, int i7) {
        this.intValue = i7;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }
}
