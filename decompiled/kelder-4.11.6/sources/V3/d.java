package V3;

/* loaded from: classes.dex */
public final class d extends f {

    /* renamed from: c, reason: collision with root package name */
    public final short f3542c;

    /* renamed from: d, reason: collision with root package name */
    public final short f3543d;

    public d(f fVar, int i5, int i6) {
        super(fVar);
        this.f3542c = (short) i5;
        this.f3543d = (short) i6;
    }

    @Override // V3.f
    public final void a(W3.a aVar, byte[] bArr) {
        aVar.e(this.f3542c, this.f3543d);
    }

    public final String toString() {
        short s6 = this.f3543d;
        return "<" + Integer.toBinaryString((1 << s6) | (((1 << s6) - 1) & this.f3542c) | (1 << s6)).substring(1) + '>';
    }
}
