package nc;

/* loaded from: classes3.dex */
public class c extends s {

    /* renamed from: b, reason: collision with root package name */
    public static final c f31961b = new c((byte) 0);

    /* renamed from: c, reason: collision with root package name */
    public static final c f31962c = new c((byte) -1);

    /* renamed from: a, reason: collision with root package name */
    private final byte f31963a;

    private c(byte b10) {
        this.f31963a = b10;
    }

    static c C(byte[] bArr) {
        if (bArr.length != 1) {
            throw new IllegalArgumentException("BOOLEAN value should have 1 byte in it");
        }
        byte b10 = bArr[0];
        return b10 != -1 ? b10 != 0 ? new c(b10) : f31961b : f31962c;
    }

    @Override // nc.s
    s A() {
        return D() ? f31962c : f31961b;
    }

    public boolean D() {
        return this.f31963a != 0;
    }

    @Override // nc.s, nc.m
    public int hashCode() {
        return D() ? 1 : 0;
    }

    public String toString() {
        return D() ? "TRUE" : "FALSE";
    }

    @Override // nc.s
    boolean u(s sVar) {
        return (sVar instanceof c) && D() == ((c) sVar).D();
    }

    @Override // nc.s
    void v(q qVar, boolean z10) {
        qVar.j(z10, 1, this.f31963a);
    }

    @Override // nc.s
    int w() {
        return 3;
    }

    @Override // nc.s
    boolean z() {
        return false;
    }
}
