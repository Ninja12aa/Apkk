package h5;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static final a f11956b = new a("SOURCE", 0);

    /* renamed from: e, reason: collision with root package name */
    public static final a f11957e = new a("BINARY", 1);

    /* renamed from: f, reason: collision with root package name */
    public static final a f11958f = new a("RUNTIME", 2);

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ a[] f11959g;

    /* renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f11960h;

    static {
        a[] a7 = a();
        f11959g = a7;
        f11960h = l5.a.a(a7);
    }

    private a(String str, int i6) {
    }

    private static final /* synthetic */ a[] a() {
        return new a[]{f11956b, f11957e, f11958f};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f11959g.clone();
    }
}
