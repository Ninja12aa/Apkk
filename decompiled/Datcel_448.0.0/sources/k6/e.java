package k6;

/* loaded from: classes.dex */
public abstract class e extends d {
    public abstract void u(int i9, StringBuilder sb);

    public abstract int v(int i9);

    public final void w(StringBuilder sb, int i9, int i10) {
        int o8 = p2.b.o(i9, i10, (Z5.a) ((p2.b) this.f2063b).f14912b);
        u(o8, sb);
        int v9 = v(o8);
        int i11 = 100000;
        for (int i12 = 0; i12 < 5; i12++) {
            if (v9 / i11 == 0) {
                sb.append('0');
            }
            i11 /= 10;
        }
        sb.append(v9);
    }
}
