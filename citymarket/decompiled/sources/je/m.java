package je;

/* loaded from: classes3.dex */
public class m extends j {

    /* renamed from: b, reason: collision with root package name */
    private String f29883b;

    /* renamed from: c, reason: collision with root package name */
    private String f29884c;

    /* renamed from: d, reason: collision with root package name */
    private int f29885d;

    /* renamed from: e, reason: collision with root package name */
    private int f29886e;

    public m(String str, String str2, String str3, int i10, int i11, Exception exc) {
        super(str, exc);
        f(str2, str3, i10, i11);
    }

    private void f(String str, String str2, int i10, int i11) {
        this.f29883b = str;
        this.f29884c = str2;
        this.f29885d = i10;
        this.f29886e = i11;
    }

    public int b() {
        return this.f29886e;
    }

    public int c() {
        return this.f29885d;
    }

    public String d() {
        return this.f29883b;
    }

    public String e() {
        return this.f29884c;
    }

    public m(String str, i iVar) {
        super(str);
        if (iVar != null) {
            f(iVar.a(), iVar.c(), iVar.f(), iVar.b());
        } else {
            f(null, null, -1, -1);
        }
    }

    public m(String str, i iVar, Exception exc) {
        super(str, exc);
        if (iVar != null) {
            f(iVar.a(), iVar.c(), iVar.f(), iVar.b());
        } else {
            f(null, null, -1, -1);
        }
    }
}
