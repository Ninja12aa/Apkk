package zb;

/* loaded from: classes3.dex */
public abstract class h extends d {

    /* renamed from: a, reason: collision with root package name */
    String f37009a;

    /* renamed from: b, reason: collision with root package name */
    String f37010b;

    /* renamed from: c, reason: collision with root package name */
    String f37011c;

    /* renamed from: d, reason: collision with root package name */
    String f37012d;

    /* renamed from: e, reason: collision with root package name */
    short f37013e;

    /* renamed from: f, reason: collision with root package name */
    boolean f37014f;

    public h() {
    }

    @Override // he.n
    public String P() {
        return this.f37012d;
    }

    @Override // he.n
    public String T() {
        return this.f37010b;
    }

    @Override // he.n
    public String U() {
        return this.f37011c;
    }

    public boolean d() {
        return this.f37014f;
    }

    public void f(boolean z10, boolean z11) {
        this.f37014f = z10;
    }

    @Override // he.n
    public String g() {
        return this.f37009a;
    }

    @Override // he.n
    public short t0() {
        return this.f37013e;
    }

    public String toString() {
        return "[" + U() + ": " + D() + "]";
    }

    public h(String str, String str2, String str3, String str4, short s10) {
        this.f37009a = str;
        this.f37010b = str2;
        this.f37011c = str3;
        this.f37012d = str4;
        this.f37013e = s10;
    }
}
