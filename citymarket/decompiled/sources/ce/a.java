package ce;

/* loaded from: classes3.dex */
public class a implements b {

    /* renamed from: a, reason: collision with root package name */
    private b f6030a;

    public a() {
        this(null);
    }

    @Override // ce.b
    public String a(String str) {
        String str2 = System.getenv(str);
        if (str2 != null) {
            return str2;
        }
        b bVar = this.f6030a;
        if (bVar != null) {
            return bVar.a(str);
        }
        return null;
    }

    public a(b bVar) {
        this.f6030a = bVar;
    }
}
