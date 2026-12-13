package q2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public static final D f15447a;

    /* renamed from: b, reason: collision with root package name */
    public static final D f15448b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ D[] f15449c;

    static {
        D d4 = new D("GET", 0);
        f15447a = d4;
        D d7 = new D("POST", 1);
        f15448b = d7;
        f15449c = new D[]{d4, d7, new D("DELETE", 2)};
    }

    public static D valueOf(String str) {
        return (D) Enum.valueOf(D.class, str);
    }

    public static D[] values() {
        return (D[]) f15449c.clone();
    }
}
