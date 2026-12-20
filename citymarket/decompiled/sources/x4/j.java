package x4;

import java.util.Date;

/* loaded from: classes.dex */
final class j {

    /* renamed from: a, reason: collision with root package name */
    private final String f36114a;

    /* renamed from: b, reason: collision with root package name */
    private final String f36115b;

    /* renamed from: c, reason: collision with root package name */
    private Date f36116c;

    /* renamed from: d, reason: collision with root package name */
    private Date f36117d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f36118e;

    /* renamed from: f, reason: collision with root package name */
    private String f36119f;

    /* renamed from: g, reason: collision with root package name */
    private int f36120g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f36121h;

    public j(String str, String str2, Date date, Date date2, boolean z10, int i10, String str3) {
        this.f36114a = str;
        this.f36115b = str2;
        this.f36116c = date;
        this.f36117d = date2;
        this.f36118e = z10;
        this.f36120g = i10;
        this.f36119f = str3;
    }

    public static j a(j jVar) {
        j jVar2 = new j(jVar.f36114a, jVar.f36115b, null, null, false, 0, "");
        jVar2.f36121h = true;
        return jVar2;
    }

    public String b() {
        return this.f36114a;
    }

    public Date c() {
        return this.f36117d;
    }

    public String d() {
        return this.f36119f;
    }

    public String e() {
        return this.f36115b;
    }

    public int f() {
        return this.f36120g;
    }

    public Date g() {
        return this.f36116c;
    }

    public boolean h() {
        return this.f36121h;
    }

    public boolean i() {
        return this.f36118e;
    }

    void j(Date date) {
        this.f36117d = date;
    }

    void k(boolean z10, Date date, int i10, String str) {
        this.f36118e = z10;
        this.f36116c = date;
        this.f36120g = i10;
        this.f36119f = str;
        this.f36121h = false;
    }

    public j(s3.a aVar) {
        this.f36114a = aVar.f();
        this.f36115b = aVar.i();
    }
}
