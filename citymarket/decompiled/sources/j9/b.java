package j9;

import j9.d;

/* loaded from: classes3.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private boolean f29751a = false;

    /* renamed from: b, reason: collision with root package name */
    private boolean f29752b = false;

    /* renamed from: c, reason: collision with root package name */
    private boolean f29753c = false;

    /* renamed from: d, reason: collision with root package name */
    private boolean f29754d = true;

    /* renamed from: e, reason: collision with root package name */
    private boolean f29755e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f29756f = false;

    protected b() {
    }

    public static b h() {
        try {
            return (b) d.c("javax.xml.parsers.DocumentBuilderFactory", "org.apache.xerces.jaxp.DocumentBuilderFactoryImpl");
        } catch (d.a e10) {
            throw new c(e10.a(), e10.getMessage());
        }
    }

    public boolean a() {
        return this.f29756f;
    }

    public boolean b() {
        return this.f29754d;
    }

    public boolean c() {
        return this.f29755e;
    }

    public boolean d() {
        return this.f29753c;
    }

    public boolean e() {
        return this.f29752b;
    }

    public boolean f() {
        return this.f29751a;
    }

    public abstract a g();

    public void i(boolean z10) {
        this.f29752b = z10;
    }
}
