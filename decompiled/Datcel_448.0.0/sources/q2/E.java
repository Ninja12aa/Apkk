package q2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class E {

    /* renamed from: a, reason: collision with root package name */
    public static final E f15450a;

    /* renamed from: b, reason: collision with root package name */
    public static final E f15451b;

    /* renamed from: c, reason: collision with root package name */
    public static final E f15452c;

    /* renamed from: d, reason: collision with root package name */
    public static final E f15453d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ E[] f15454e;

    static {
        E e9 = new E("REQUESTS", 0);
        f15450a = e9;
        E e10 = new E("INCLUDE_ACCESS_TOKENS", 1);
        E e11 = new E("INCLUDE_RAW_RESPONSES", 2);
        f15451b = e11;
        E e12 = new E("CACHE", 3);
        E e13 = new E("APP_EVENTS", 4);
        f15452c = e13;
        E e14 = new E("DEVELOPER_ERRORS", 5);
        f15453d = e14;
        f15454e = new E[]{e9, e10, e11, e12, e13, e14, new E("GRAPH_API_DEBUG_WARNING", 6), new E("GRAPH_API_DEBUG_INFO", 7)};
    }

    public static E valueOf(String str) {
        return (E) Enum.valueOf(E.class, str);
    }

    public static E[] values() {
        return (E[]) f15454e.clone();
    }
}
