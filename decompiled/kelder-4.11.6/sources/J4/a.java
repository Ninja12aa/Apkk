package J4;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: S, reason: collision with root package name */
    public static final a f2168S;

    /* renamed from: T, reason: collision with root package name */
    public static final a f2169T;

    /* renamed from: U, reason: collision with root package name */
    public static final a f2170U;

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ a[] f2171V;

    static {
        a aVar = new a("COROUTINE_SUSPENDED", 0);
        f2168S = aVar;
        a aVar2 = new a("UNDECIDED", 1);
        f2169T = aVar2;
        a aVar3 = new a("RESUMED", 2);
        f2170U = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f2171V = aVarArr;
        E2.a(aVarArr);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f2171V.clone();
    }
}
