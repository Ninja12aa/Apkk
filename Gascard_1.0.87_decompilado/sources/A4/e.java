package A4;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e extends g {

    /* renamed from: c, reason: collision with root package name */
    public final short f50c;

    /* renamed from: d, reason: collision with root package name */
    public final short f51d;

    public e(g gVar, int i6, int i7) {
        super(gVar);
        this.f50c = (short) i6;
        this.f51d = (short) i7;
    }

    @Override // A4.g
    public final void a(B4.a aVar, byte[] bArr) {
        aVar.b(this.f50c, this.f51d);
    }

    public final String toString() {
        short s6 = this.f51d;
        return "<" + Integer.toBinaryString((1 << s6) | (((1 << s6) - 1) & this.f50c) | (1 << s6)).substring(1) + '>';
    }
}
