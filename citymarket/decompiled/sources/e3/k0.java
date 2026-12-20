package e3;

/* loaded from: classes.dex */
public class k0 extends h {

    /* renamed from: q, reason: collision with root package name */
    private final String f27148q;

    /* renamed from: r, reason: collision with root package name */
    private final String f27149r;

    public k0(String str, String str2) {
        super(null);
        str2 = x3.v.d(str2) ? str2 : "in";
        this.f27148q = str;
        this.f27149r = str2;
    }

    @Override // e3.h
    public String getName() {
        return this.f27148q;
    }

    public boolean k1() {
        return "in".equalsIgnoreCase(this.f27149r) || "inout".equalsIgnoreCase(this.f27149r);
    }

    public boolean l1() {
        return "out".equalsIgnoreCase(this.f27149r) || "inout".equalsIgnoreCase(this.f27149r);
    }

    public void m1(t3.b bVar) {
        j.b(this, bVar);
    }

    @Override // e3.h
    public String toString() {
        return String.format("%s:%s (%s)", this.f27149r, this.f27148q, getType());
    }
}
