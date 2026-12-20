package gd;

/* loaded from: classes3.dex */
public final class a extends wc.a {

    /* renamed from: b, reason: collision with root package name */
    private int f28253b;

    /* renamed from: c, reason: collision with root package name */
    private byte[] f28254c;

    public a(int i10, byte[] bArr) {
        super(true);
        if (bArr.length != c.b(i10)) {
            throw new IllegalArgumentException("invalid key size for security category");
        }
        this.f28253b = i10;
        this.f28254c = xd.a.d(bArr);
    }

    public byte[] a() {
        return xd.a.d(this.f28254c);
    }

    public int b() {
        return this.f28253b;
    }
}
