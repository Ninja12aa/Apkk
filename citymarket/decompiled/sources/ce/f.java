package ce;

/* loaded from: classes3.dex */
public class f implements b {

    /* renamed from: a, reason: collision with root package name */
    private b f6034a;

    public f() {
        this(null);
    }

    @Override // ce.b
    public String a(String str) {
        String property = System.getProperty(str);
        if (property != null) {
            return property;
        }
        b bVar = this.f6034a;
        if (bVar != null) {
            return bVar.a(str);
        }
        return null;
    }

    public f(b bVar) {
        this.f6034a = bVar;
    }
}
