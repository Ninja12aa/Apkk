package j9;

import j9.d;

/* loaded from: classes3.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    private boolean f29763a = false;

    /* renamed from: b, reason: collision with root package name */
    private boolean f29764b = false;

    protected g() {
    }

    public static g c() {
        try {
            return (g) d.c("javax.xml.parsers.SAXParserFactory", "org.apache.xerces.jaxp.SAXParserFactoryImpl");
        } catch (d.a e10) {
            throw new c(e10.a(), e10.getMessage());
        }
    }

    public boolean a() {
        return this.f29764b;
    }

    public boolean b() {
        return this.f29763a;
    }

    public abstract f d();

    public abstract void e(String str, boolean z10);

    public void f(boolean z10) {
        this.f29764b = z10;
    }

    public void g(boolean z10) {
        this.f29763a = z10;
    }
}
