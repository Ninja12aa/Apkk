package s5;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: U, reason: collision with root package name */
    public static final k f11765U;

    /* renamed from: V, reason: collision with root package name */
    public static final k f11766V;

    /* renamed from: W, reason: collision with root package name */
    public static final k f11767W;

    /* renamed from: X, reason: collision with root package name */
    public static final k f11768X;

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ k[] f11769Y;

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ L4.b f11770Z;

    /* renamed from: S, reason: collision with root package name */
    public final char f11771S;

    /* renamed from: T, reason: collision with root package name */
    public final char f11772T;

    static {
        k kVar = new k("OBJ", 0, '{', '}');
        f11765U = kVar;
        k kVar2 = new k("LIST", 1, '[', ']');
        f11766V = kVar2;
        k kVar3 = new k("MAP", 2, '{', '}');
        f11767W = kVar3;
        k kVar4 = new k("POLY_OBJ", 3, '[', ']');
        f11768X = kVar4;
        k[] kVarArr = {kVar, kVar2, kVar3, kVar4};
        f11769Y = kVarArr;
        f11770Z = E2.a(kVarArr);
    }

    public k(String str, int i5, char c6, char c7) {
        this.f11771S = c6;
        this.f11772T = c7;
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f11769Y.clone();
    }
}
