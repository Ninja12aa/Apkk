package V3;

/* loaded from: classes.dex */
public final class a extends f {

    /* renamed from: c, reason: collision with root package name */
    public final short f3534c;

    /* renamed from: d, reason: collision with root package name */
    public final short f3535d;

    public a(f fVar, int i5, int i6) {
        super(fVar);
        this.f3534c = (short) i5;
        this.f3535d = (short) i6;
    }

    @Override // V3.f
    public final void a(W3.a aVar, byte[] bArr) {
        int i5 = 0;
        while (true) {
            short s6 = this.f3535d;
            if (i5 >= s6) {
                return;
            }
            if (i5 == 0 || (i5 == 31 && s6 <= 62)) {
                aVar.e(31, 5);
                if (s6 > 62) {
                    aVar.e(s6 - 31, 16);
                } else if (i5 == 0) {
                    aVar.e(Math.min((int) s6, 31), 5);
                } else {
                    aVar.e(s6 - 31, 5);
                }
            }
            aVar.e(bArr[this.f3534c + i5], 8);
            i5++;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("<");
        sb.append((int) this.f3534c);
        sb.append("::");
        sb.append((r1 + this.f3535d) - 1);
        sb.append('>');
        return sb.toString();
    }
}
