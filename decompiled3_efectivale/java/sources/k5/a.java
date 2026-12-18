package k5;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static final a f13298b = new a("COROUTINE_SUSPENDED", 0);

    /* renamed from: e, reason: collision with root package name */
    public static final a f13299e = new a("UNDECIDED", 1);

    /* renamed from: f, reason: collision with root package name */
    public static final a f13300f = new a("RESUMED", 2);

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ a[] f13301g;

    /* renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f13302h;

    static {
        a[] a7 = a();
        f13301g = a7;
        f13302h = l5.a.a(a7);
    }

    private a(String str, int i6) {
    }

    private static final /* synthetic */ a[] a() {
        return new a[]{f13298b, f13299e, f13300f};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f13301g.clone();
    }
}
