package m6;

import java.sql.SQLException;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    protected int f31101a;

    /* renamed from: b, reason: collision with root package name */
    protected String f31102b;

    /* renamed from: c, reason: collision with root package name */
    protected String f31103c;

    /* renamed from: d, reason: collision with root package name */
    boolean f31104d = false;

    /* renamed from: e, reason: collision with root package name */
    protected int f31105e;

    /* renamed from: f, reason: collision with root package name */
    k6.h f31106f;

    public b(String str, String str2, int i10) {
        this.f31102b = str;
        this.f31103c = str2;
        this.f31105e = i10;
    }

    protected void a() {
        throw new SQLException("Close operation is not implemented in " + getClass().getName());
    }

    public String b() {
        return this.f31102b;
    }

    public String c() {
        return this.f31103c;
    }

    public k6.h d() {
        return this.f31106f;
    }

    public boolean e() {
        return false;
    }

    abstract void f(k6.b bVar, k6.a aVar);

    abstract byte[] g(int i10, k6.b bVar, k6.a aVar, Object[] objArr);
}
