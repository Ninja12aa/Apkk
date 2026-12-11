package H1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class K {

    /* renamed from: S, reason: collision with root package name */
    public static final K f1861S;

    /* renamed from: T, reason: collision with root package name */
    public static final K f1862T;

    /* renamed from: U, reason: collision with root package name */
    public static final K f1863U;

    /* renamed from: V, reason: collision with root package name */
    public static final K f1864V;

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ K[] f1865W;

    static {
        K k6 = new K("REQUESTS", 0);
        f1861S = k6;
        K k7 = new K("INCLUDE_ACCESS_TOKENS", 1);
        K k8 = new K("INCLUDE_RAW_RESPONSES", 2);
        f1862T = k8;
        K k9 = new K("CACHE", 3);
        K k10 = new K("APP_EVENTS", 4);
        f1863U = k10;
        K k11 = new K("DEVELOPER_ERRORS", 5);
        f1864V = k11;
        f1865W = new K[]{k6, k7, k8, k9, k10, k11, new K("GRAPH_API_DEBUG_WARNING", 6), new K("GRAPH_API_DEBUG_INFO", 7)};
    }

    public static K valueOf(String str) {
        return (K) Enum.valueOf(K.class, str);
    }

    public static K[] values() {
        return (K[]) f1865W.clone();
    }
}
