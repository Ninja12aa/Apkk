package kotlin.time;

import java.util.concurrent.TimeUnit;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: e, reason: collision with root package name */
    public static final d f13396e = new d("NANOSECONDS", 0, TimeUnit.NANOSECONDS);

    /* renamed from: f, reason: collision with root package name */
    public static final d f13397f = new d("MICROSECONDS", 1, TimeUnit.MICROSECONDS);

    /* renamed from: g, reason: collision with root package name */
    public static final d f13398g = new d("MILLISECONDS", 2, TimeUnit.MILLISECONDS);

    /* renamed from: h, reason: collision with root package name */
    public static final d f13399h = new d("SECONDS", 3, TimeUnit.SECONDS);

    /* renamed from: i, reason: collision with root package name */
    public static final d f13400i = new d("MINUTES", 4, TimeUnit.MINUTES);

    /* renamed from: j, reason: collision with root package name */
    public static final d f13401j = new d("HOURS", 5, TimeUnit.HOURS);

    /* renamed from: k, reason: collision with root package name */
    public static final d f13402k = new d("DAYS", 6, TimeUnit.DAYS);

    /* renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ d[] f13403l;

    /* renamed from: m, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f13404m;

    /* renamed from: b, reason: collision with root package name */
    private final TimeUnit f13405b;

    static {
        d[] a7 = a();
        f13403l = a7;
        f13404m = l5.a.a(a7);
    }

    private d(String str, int i6, TimeUnit timeUnit) {
        this.f13405b = timeUnit;
    }

    private static final /* synthetic */ d[] a() {
        return new d[]{f13396e, f13397f, f13398g, f13399h, f13400i, f13401j, f13402k};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f13403l.clone();
    }

    public final TimeUnit b() {
        return this.f13405b;
    }
}
