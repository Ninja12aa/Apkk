package J0;

import v0.C1369l;

/* loaded from: classes.dex */
public abstract class j implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final String f3339a;

    /* renamed from: b, reason: collision with root package name */
    public final i f3340b;

    /* renamed from: c, reason: collision with root package name */
    public final long f3341c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3342d;

    /* renamed from: e, reason: collision with root package name */
    public final long f3343e;

    /* renamed from: f, reason: collision with root package name */
    public final C1369l f3344f;

    /* renamed from: t, reason: collision with root package name */
    public final String f3345t;

    /* renamed from: u, reason: collision with root package name */
    public final String f3346u;

    /* renamed from: v, reason: collision with root package name */
    public final long f3347v;

    /* renamed from: w, reason: collision with root package name */
    public final long f3348w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f3349x;

    public j(String str, i iVar, long j9, int i9, long j10, C1369l c1369l, String str2, String str3, long j11, long j12, boolean z8) {
        this.f3339a = str;
        this.f3340b = iVar;
        this.f3341c = j9;
        this.f3342d = i9;
        this.f3343e = j10;
        this.f3344f = c1369l;
        this.f3345t = str2;
        this.f3346u = str3;
        this.f3347v = j11;
        this.f3348w = j12;
        this.f3349x = z8;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        Long l = (Long) obj;
        long longValue = l.longValue();
        long j9 = this.f3343e;
        if (j9 > longValue) {
            return 1;
        }
        return j9 < l.longValue() ? -1 : 0;
    }
}
