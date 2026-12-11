package g3;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final String f9743a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9744b;

    /* renamed from: c, reason: collision with root package name */
    public final long f9745c;

    /* renamed from: d, reason: collision with root package name */
    public final long f9746d;

    /* renamed from: e, reason: collision with root package name */
    public final long f9747e;

    /* renamed from: f, reason: collision with root package name */
    public final long f9748f;

    /* renamed from: g, reason: collision with root package name */
    public final long f9749g;

    /* renamed from: h, reason: collision with root package name */
    public final Long f9750h;

    /* renamed from: i, reason: collision with root package name */
    public final Long f9751i;
    public final Long j;

    /* renamed from: k, reason: collision with root package name */
    public final Boolean f9752k;

    public r(String str, String str2, long j, long j6, long j7, long j8, long j9, Long l6, Long l7, Long l8, Boolean bool) {
        F2.C.e(str);
        F2.C.e(str2);
        F2.C.a(j >= 0);
        F2.C.a(j6 >= 0);
        F2.C.a(j7 >= 0);
        F2.C.a(j9 >= 0);
        this.f9743a = str;
        this.f9744b = str2;
        this.f9745c = j;
        this.f9746d = j6;
        this.f9747e = j7;
        this.f9748f = j8;
        this.f9749g = j9;
        this.f9750h = l6;
        this.f9751i = l7;
        this.j = l8;
        this.f9752k = bool;
    }

    public final r a(long j) {
        return new r(this.f9743a, this.f9744b, this.f9745c, this.f9746d, this.f9747e, j, this.f9749g, this.f9750h, this.f9751i, this.j, this.f9752k);
    }

    public final r b(Long l6, Long l7, Boolean bool) {
        return new r(this.f9743a, this.f9744b, this.f9745c, this.f9746d, this.f9747e, this.f9748f, this.f9749g, this.f9750h, l6, l7, bool);
    }
}
