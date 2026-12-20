package zb;

/* loaded from: classes3.dex */
public class a extends h implements he.a {

    /* renamed from: g, reason: collision with root package name */
    he.j f36992g;

    /* renamed from: h, reason: collision with root package name */
    String f36993h;

    public a(he.j jVar, String str, String str2, String str3, String str4, String str5) {
        super(str, str2, str3, str4, (short) 2);
        this.f36992g = jVar;
        this.f36993h = str5;
    }

    @Override // zb.d, he.n
    public String D() {
        return getValue();
    }

    @Override // he.a
    public he.j I() {
        return this.f36992g;
    }

    @Override // he.a
    public String getName() {
        return this.f37011c;
    }

    @Override // he.a
    public String getValue() {
        return this.f36993h;
    }

    @Override // he.a
    public void i0(String str) {
        this.f36993h = str;
    }

    @Override // he.a
    public boolean r() {
        return true;
    }

    @Override // zb.d, he.n
    public he.g r0() {
        return this.f36992g.r0();
    }

    @Override // zb.h
    public String toString() {
        return getName() + "=\"" + getValue() + "\"";
    }
}
