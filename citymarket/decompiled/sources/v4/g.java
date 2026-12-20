package v4;

/* loaded from: classes.dex */
public class g implements c3.b {

    /* renamed from: a, reason: collision with root package name */
    private final String f34618a;

    /* renamed from: b, reason: collision with root package name */
    private final b2.g f34619b;

    public g(String str) {
        this.f34618a = str;
        this.f34619b = d.g(str);
    }

    @Override // c3.b
    public c3.g b(r3.k kVar) {
        if (this.f34619b == null) {
            return k.e(this.f34618a);
        }
        k.a();
        try {
            this.f34619b.a(kVar);
            k.c();
            return c3.g.g();
        } catch (Throwable th) {
            k.c();
            throw th;
        }
    }
}
