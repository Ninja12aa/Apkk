package e5;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: S, reason: collision with root package name */
    public static final a f8747S;

    /* renamed from: T, reason: collision with root package name */
    public static final a f8748T;

    /* renamed from: U, reason: collision with root package name */
    public static final a f8749U;

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ a[] f8750V;

    static {
        a aVar = new a("SUSPEND", 0);
        f8747S = aVar;
        a aVar2 = new a("DROP_OLDEST", 1);
        f8748T = aVar2;
        a aVar3 = new a("DROP_LATEST", 2);
        f8749U = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f8750V = aVarArr;
        E2.a(aVarArr);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f8750V.clone();
    }
}
