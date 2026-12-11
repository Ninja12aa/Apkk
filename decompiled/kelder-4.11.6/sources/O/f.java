package O;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: S, reason: collision with root package name */
    public static final f f2782S;

    /* renamed from: T, reason: collision with root package name */
    public static final f f2783T;

    /* renamed from: U, reason: collision with root package name */
    public static final f f2784U;

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ f[] f2785V;

    static {
        f fVar = new f("UNKNOWN", 0);
        f2782S = fVar;
        f fVar2 = new f("DEFAULT", 1);
        f2783T = fVar2;
        f fVar3 = new f("YUV", 2);
        f2784U = fVar3;
        f2785V = new f[]{fVar, fVar2, fVar3};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f2785V.clone();
    }
}
