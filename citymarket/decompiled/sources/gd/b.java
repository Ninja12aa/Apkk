package gd;

/* loaded from: classes3.dex */
public final class b extends wc.a {

    /* renamed from: b, reason: collision with root package name */
    private int f28255b;

    /* renamed from: c, reason: collision with root package name */
    private byte[] f28256c;

    public b(int i10, byte[] bArr) {
        super(false);
        if (bArr.length != c.c(i10)) {
            throw new IllegalArgumentException("invalid key size for security category");
        }
        this.f28255b = i10;
        this.f28256c = xd.a.d(bArr);
    }

    public byte[] a() {
        return xd.a.d(this.f28256c);
    }

    public int b() {
        return this.f28255b;
    }
}
