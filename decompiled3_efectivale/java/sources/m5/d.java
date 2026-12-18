package m5;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: b, reason: collision with root package name */
    public static final d f13693b = new d("LANGUAGE_VERSION", 0);

    /* renamed from: e, reason: collision with root package name */
    public static final d f13694e = new d("COMPILER_VERSION", 1);

    /* renamed from: f, reason: collision with root package name */
    public static final d f13695f = new d("API_VERSION", 2);

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ d[] f13696g;

    /* renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f13697h;

    static {
        d[] a7 = a();
        f13696g = a7;
        f13697h = l5.a.a(a7);
    }

    private d(String str, int i6) {
    }

    private static final /* synthetic */ d[] a() {
        return new d[]{f13693b, f13694e, f13695f};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f13696g.clone();
    }
}
