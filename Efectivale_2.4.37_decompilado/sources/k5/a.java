package k5;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static final a f13301b = new a("COROUTINE_SUSPENDED", 0);

    /* renamed from: e, reason: collision with root package name */
    public static final a f13302e = new a("UNDECIDED", 1);

    /* renamed from: f, reason: collision with root package name */
    public static final a f13303f = new a("RESUMED", 2);

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ a[] f13304g;

    /* renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f13305h;

    static {
        a[] a7 = a();
        f13304g = a7;
        f13305h = l5.a.a(a7);
    }

    private a(String str, int i6) {
    }

    private static final /* synthetic */ a[] a() {
        return new a[]{f13301b, f13302e, f13303f};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f13304g.clone();
    }
}
