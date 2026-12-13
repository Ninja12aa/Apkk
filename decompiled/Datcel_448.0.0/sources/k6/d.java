package k6;

/* loaded from: classes.dex */
public abstract class d extends E4.g {
    public final void s(int i9, StringBuilder sb) {
        sb.append("(01)");
        int length = sb.length();
        sb.append('9');
        t(sb, i9, length);
    }

    public final void t(StringBuilder sb, int i9, int i10) {
        for (int i11 = 0; i11 < 4; i11++) {
            int o8 = p2.b.o((i11 * 10) + i9, 10, (Z5.a) ((p2.b) this.f2063b).f14912b);
            if (o8 / 100 == 0) {
                sb.append('0');
            }
            if (o8 / 10 == 0) {
                sb.append('0');
            }
            sb.append(o8);
        }
        int i12 = 0;
        for (int i13 = 0; i13 < 13; i13++) {
            int charAt = sb.charAt(i13 + i10) - '0';
            if ((i13 & 1) == 0) {
                charAt *= 3;
            }
            i12 += charAt;
        }
        int i14 = 10 - (i12 % 10);
        sb.append(i14 != 10 ? i14 : 0);
    }
}
