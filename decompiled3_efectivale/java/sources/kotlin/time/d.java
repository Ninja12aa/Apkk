package kotlin.time;

import java.util.concurrent.TimeUnit;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: e, reason: collision with root package name */
    public static final d f13393e = new d("NANOSECONDS", 0, TimeUnit.NANOSECONDS);

    /* renamed from: f, reason: collision with root package name */
    public static final d f13394f = new d("MICROSECONDS", 1, TimeUnit.MICROSECONDS);

    /* renamed from: g, reason: collision with root package name */
    public static final d f13395g = new d("MILLISECONDS", 2, TimeUnit.MILLISECONDS);

    /* renamed from: h, reason: collision with root package name */
    public static final d f13396h = new d("SECONDS", 3, TimeUnit.SECONDS);

    /* renamed from: i, reason: collision with root package name */
    public static final d f13397i = new d("MINUTES", 4, TimeUnit.MINUTES);

    /* renamed from: j, reason: collision with root package name */
    public static final d f13398j = new d("HOURS", 5, TimeUnit.HOURS);

    /* renamed from: k, reason: collision with root package name */
    public static final d f13399k = new d("DAYS", 6, TimeUnit.DAYS);

    /* renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ d[] f13400l;

    /* renamed from: m, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f13401m;

    /* renamed from: b, reason: collision with root package name */
    private final TimeUnit f13402b;

    static {
        d[] a7 = a();
        f13400l = a7;
        f13401m = l5.a.a(a7);
    }

    private d(String str, int i6, TimeUnit timeUnit) {
        this.f13402b = timeUnit;
    }

    private static final /* synthetic */ d[] a() {
        return new d[]{f13393e, f13394f, f13395g, f13396h, f13397i, f13398j, f13399k};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f13400l.clone();
    }

    public final TimeUnit b() {
        return this.f13402b;
    }
}
