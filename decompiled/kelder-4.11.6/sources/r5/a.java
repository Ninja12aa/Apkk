package r5;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: S, reason: collision with root package name */
    public static final a f11701S;

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ a[] f11702T;

    static {
        a aVar = new a("NONE", 0);
        a aVar2 = new a("ALL_JSON_OBJECTS", 1);
        a aVar3 = new a("POLYMORPHIC", 2);
        f11701S = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f11702T = aVarArr;
        E2.a(aVarArr);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f11702T.clone();
    }
}
