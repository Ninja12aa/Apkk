package A7;

import o4.AbstractC1032b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f168a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ a[] f169b;

    static {
        a aVar = new a("COROUTINE_SUSPENDED", 0);
        f168a = aVar;
        a[] aVarArr = {aVar, new a("UNDECIDED", 1), new a("RESUMED", 2)};
        f169b = aVarArr;
        AbstractC1032b.q(aVarArr);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f169b.clone();
    }
}
