package m5;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: b, reason: collision with root package name */
    public static final d f13696b = new d("LANGUAGE_VERSION", 0);

    /* renamed from: e, reason: collision with root package name */
    public static final d f13697e = new d("COMPILER_VERSION", 1);

    /* renamed from: f, reason: collision with root package name */
    public static final d f13698f = new d("API_VERSION", 2);

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ d[] f13699g;

    /* renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f13700h;

    static {
        d[] a7 = a();
        f13699g = a7;
        f13700h = l5.a.a(a7);
    }

    private d(String str, int i6) {
    }

    private static final /* synthetic */ d[] a() {
        return new d[]{f13696b, f13697e, f13698f};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f13699g.clone();
    }
}
