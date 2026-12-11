package M0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: S, reason: collision with root package name */
    public static final b f2456S;

    /* renamed from: T, reason: collision with root package name */
    public static final b f2457T;

    /* renamed from: U, reason: collision with root package name */
    public static final b f2458U;

    /* renamed from: V, reason: collision with root package name */
    public static final b f2459V;

    /* renamed from: W, reason: collision with root package name */
    public static final b f2460W;

    /* renamed from: X, reason: collision with root package name */
    public static final b f2461X;

    /* renamed from: Y, reason: collision with root package name */
    public static final b f2462Y;

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ b[] f2463Z;

    /* JADX INFO: Fake field, exist only in values array */
    b EF0;

    static {
        b bVar = new b("PENALTY_LOG", 0);
        b bVar2 = new b("PENALTY_DEATH", 1);
        b bVar3 = new b("DETECT_FRAGMENT_REUSE", 2);
        f2456S = bVar3;
        b bVar4 = new b("DETECT_FRAGMENT_TAG_USAGE", 3);
        f2457T = bVar4;
        b bVar5 = new b("DETECT_WRONG_NESTED_HIERARCHY", 4);
        f2458U = bVar5;
        b bVar6 = new b("DETECT_RETAIN_INSTANCE_USAGE", 5);
        f2459V = bVar6;
        b bVar7 = new b("DETECT_SET_USER_VISIBLE_HINT", 6);
        f2460W = bVar7;
        b bVar8 = new b("DETECT_TARGET_FRAGMENT_USAGE", 7);
        f2461X = bVar8;
        b bVar9 = new b("DETECT_WRONG_FRAGMENT_CONTAINER", 8);
        f2462Y = bVar9;
        f2463Z = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, bVar9};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f2463Z.clone();
    }
}
