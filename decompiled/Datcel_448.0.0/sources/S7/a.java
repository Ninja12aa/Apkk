package S7;

import o4.AbstractC1032b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f6302a;

    /* renamed from: b, reason: collision with root package name */
    public static final a f6303b;

    /* renamed from: c, reason: collision with root package name */
    public static final a f6304c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f6305d;

    static {
        a aVar = new a("SUSPEND", 0);
        f6302a = aVar;
        a aVar2 = new a("DROP_OLDEST", 1);
        f6303b = aVar2;
        a aVar3 = new a("DROP_LATEST", 2);
        f6304c = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f6305d = aVarArr;
        AbstractC1032b.q(aVarArr);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f6305d.clone();
    }
}
