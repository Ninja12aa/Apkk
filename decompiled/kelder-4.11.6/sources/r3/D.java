package r3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class D {

    /* renamed from: S, reason: collision with root package name */
    public static final D f11611S;

    /* renamed from: T, reason: collision with root package name */
    public static final D f11612T;

    /* renamed from: U, reason: collision with root package name */
    public static final D f11613U;

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ D[] f11614V;

    static {
        D d4 = new D("NOT_RUN", 0);
        f11611S = d4;
        D d6 = new D("CANCELLED", 1);
        f11612T = d6;
        D d7 = new D("STARTED", 2);
        f11613U = d7;
        f11614V = new D[]{d4, d6, d7};
    }

    public static D valueOf(String str) {
        return (D) Enum.valueOf(D.class, str);
    }

    public static D[] values() {
        return (D[]) f11614V.clone();
    }
}
