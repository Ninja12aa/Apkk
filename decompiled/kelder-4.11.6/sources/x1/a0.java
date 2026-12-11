package x1;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: T, reason: collision with root package name */
    public static final C1870q f12500T;

    /* renamed from: U, reason: collision with root package name */
    public static final a0 f12501U;

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ a0[] f12502V;

    /* renamed from: S, reason: collision with root package name */
    public final int f12503S;

    static {
        a0 a0Var = new a0("HIGHER", 0, 0);
        a0 a0Var2 = new a0("LOWER", 1, 1);
        f12501U = a0Var2;
        a0[] a0VarArr = {a0Var, a0Var2};
        f12502V = a0VarArr;
        E2.a(a0VarArr);
        f12500T = new C1870q();
    }

    public a0(String str, int i5, int i6) {
        this.f12503S = i6;
    }

    public static a0 valueOf(String str) {
        return (a0) Enum.valueOf(a0.class, str);
    }

    public static a0[] values() {
        return (a0[]) f12502V.clone();
    }
}
