package Z3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: S, reason: collision with root package name */
    public static final g f5096S;

    /* renamed from: T, reason: collision with root package name */
    public static final g f5097T;

    /* renamed from: U, reason: collision with root package name */
    public static final g f5098U;

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ g[] f5099V;

    static {
        g gVar = new g("FORCE_NONE", 0);
        f5096S = gVar;
        g gVar2 = new g("FORCE_SQUARE", 1);
        f5097T = gVar2;
        g gVar3 = new g("FORCE_RECTANGLE", 2);
        f5098U = gVar3;
        f5099V = new g[]{gVar, gVar2, gVar3};
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f5099V.clone();
    }
}
