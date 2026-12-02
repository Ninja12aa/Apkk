package h5;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static final a f11959b = new a("SOURCE", 0);

    /* renamed from: e, reason: collision with root package name */
    public static final a f11960e = new a("BINARY", 1);

    /* renamed from: f, reason: collision with root package name */
    public static final a f11961f = new a("RUNTIME", 2);

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ a[] f11962g;

    /* renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f11963h;

    static {
        a[] a7 = a();
        f11962g = a7;
        f11963h = l5.a.a(a7);
    }

    private a(String str, int i6) {
    }

    private static final /* synthetic */ a[] a() {
        return new a[]{f11959b, f11960e, f11961f};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f11962g.clone();
    }
}
