package A4;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a extends g {

    /* renamed from: c, reason: collision with root package name */
    public final short f42c;

    /* renamed from: d, reason: collision with root package name */
    public final short f43d;

    public a(g gVar, int i6, int i7) {
        super(gVar);
        this.f42c = (short) i6;
        this.f43d = (short) i7;
    }

    @Override // A4.g
    public final void a(B4.a aVar, byte[] bArr) {
        int i6 = 0;
        while (true) {
            short s6 = this.f43d;
            if (i6 < s6) {
                if (i6 == 0 || (i6 == 31 && s6 <= 62)) {
                    aVar.b(31, 5);
                    if (s6 > 62) {
                        aVar.b(s6 - 31, 16);
                    } else if (i6 == 0) {
                        aVar.b(Math.min((int) s6, 31), 5);
                    } else {
                        aVar.b(s6 - 31, 5);
                    }
                }
                aVar.b(bArr[this.f42c + i6], 8);
                i6++;
            } else {
                return;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("<");
        sb.append((int) this.f42c);
        sb.append("::");
        sb.append((r1 + this.f43d) - 1);
        sb.append('>');
        return sb.toString();
    }
}
