package k6;

/* loaded from: classes.dex */
public final class c extends e {

    /* renamed from: c, reason: collision with root package name */
    public final String f13706c;

    /* renamed from: d, reason: collision with root package name */
    public final String f13707d;

    public c(Z5.a aVar, String str, String str2) {
        super(aVar);
        this.f13706c = str2;
        this.f13707d = str;
    }

    @Override // E4.g
    public final String o() {
        if (((Z5.a) this.f2062a).f8176b != 84) {
            throw V5.i.f7080c;
        }
        StringBuilder sb = new StringBuilder();
        s(8, sb);
        w(sb, 48, 20);
        int o8 = p2.b.o(68, 16, (Z5.a) ((p2.b) this.f2063b).f14912b);
        if (o8 != 38400) {
            sb.append('(');
            sb.append(this.f13706c);
            sb.append(')');
            int i9 = o8 % 32;
            int i10 = o8 / 32;
            int i11 = (i10 % 12) + 1;
            int i12 = i10 / 12;
            if (i12 / 10 == 0) {
                sb.append('0');
            }
            sb.append(i12);
            if (i11 / 10 == 0) {
                sb.append('0');
            }
            sb.append(i11);
            if (i9 / 10 == 0) {
                sb.append('0');
            }
            sb.append(i9);
        }
        return sb.toString();
    }

    @Override // k6.e
    public final void u(int i9, StringBuilder sb) {
        sb.append('(');
        sb.append(this.f13707d);
        sb.append(i9 / 100000);
        sb.append(')');
    }

    @Override // k6.e
    public final int v(int i9) {
        return i9 % 100000;
    }
}
