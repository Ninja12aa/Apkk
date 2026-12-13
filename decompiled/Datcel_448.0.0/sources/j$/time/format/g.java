package j$.time.format;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes2.dex */
final class g extends i {

    /* renamed from: g, reason: collision with root package name */
    private final boolean f13105g;

    g(j$.time.temporal.p pVar, int i9, int i10, boolean z8, int i11) {
        super(pVar, i9, i10, z.NOT_NEGATIVE, i11);
        this.f13105g = z8;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [j$.time.temporal.p, java.lang.Enum] */
    @Override // j$.time.format.i
    final i c() {
        if (this.f13111e == -1) {
            return this;
        }
        return new g(this.f13107a, this.f13108b, this.f13109c, this.f13105g, -1);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [j$.time.temporal.p, java.lang.Enum] */
    @Override // j$.time.format.i
    final i d(int i9) {
        return new g(this.f13107a, this.f13108b, this.f13109c, this.f13105g, this.f13111e + i9);
    }

    @Override // j$.time.format.i
    final boolean b(q qVar) {
        return qVar.k() && this.f13108b == this.f13109c && !this.f13105g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [j$.time.temporal.p, java.lang.Enum] */
    @Override // j$.time.format.i, j$.time.format.f
    public final boolean q(t tVar, StringBuilder sb) {
        ?? r02 = this.f13107a;
        Long e9 = tVar.e(r02);
        if (e9 == null) {
            return false;
        }
        w b9 = tVar.b();
        long longValue = e9.longValue();
        j$.time.temporal.t C8 = r02.C();
        C8.b(longValue, r02);
        BigDecimal valueOf = BigDecimal.valueOf(C8.e());
        BigDecimal add = BigDecimal.valueOf(C8.d()).subtract(valueOf).add(BigDecimal.ONE);
        BigDecimal subtract = BigDecimal.valueOf(longValue).subtract(valueOf);
        RoundingMode roundingMode = RoundingMode.FLOOR;
        BigDecimal divide = subtract.divide(add, 9, roundingMode);
        BigDecimal bigDecimal = BigDecimal.ZERO;
        if (divide.compareTo(bigDecimal) != 0) {
            bigDecimal = divide.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : divide.stripTrailingZeros();
        }
        int scale = bigDecimal.scale();
        boolean z8 = this.f13105g;
        int i9 = this.f13108b;
        if (scale != 0) {
            String substring = bigDecimal.setScale(Math.min(Math.max(bigDecimal.scale(), i9), this.f13109c), roundingMode).toPlainString().substring(2);
            b9.getClass();
            if (z8) {
                sb.append('.');
            }
            sb.append(substring);
            return true;
        }
        if (i9 <= 0) {
            return true;
        }
        if (z8) {
            b9.getClass();
            sb.append('.');
        }
        for (int i10 = 0; i10 < i9; i10++) {
            b9.getClass();
            sb.append('0');
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [j$.time.temporal.p, java.lang.Enum] */
    @Override // j$.time.format.i, j$.time.format.f
    public final int s(q qVar, CharSequence charSequence, int i9) {
        int i10 = (qVar.k() || b(qVar)) ? this.f13108b : 0;
        int i11 = (qVar.k() || b(qVar)) ? this.f13109c : 9;
        int length = charSequence.length();
        if (i9 != length) {
            if (this.f13105g) {
                char charAt = charSequence.charAt(i9);
                qVar.f().getClass();
                if (charAt == '.') {
                    i9++;
                } else if (i10 > 0) {
                    return ~i9;
                }
            }
            int i12 = i9;
            int i13 = i10 + i12;
            if (i13 > length) {
                return ~i12;
            }
            int min = Math.min(i11 + i12, length);
            int i14 = 0;
            int i15 = i12;
            while (true) {
                if (i15 >= min) {
                    break;
                }
                int i16 = i15 + 1;
                int a2 = qVar.f().a(charSequence.charAt(i15));
                if (a2 >= 0) {
                    i14 = (i14 * 10) + a2;
                    i15 = i16;
                } else if (i16 < i13) {
                    return ~i12;
                }
            }
            BigDecimal movePointLeft = new BigDecimal(i14).movePointLeft(i15 - i12);
            ?? r52 = this.f13107a;
            j$.time.temporal.t C8 = r52.C();
            BigDecimal valueOf = BigDecimal.valueOf(C8.e());
            return qVar.n(r52, movePointLeft.multiply(BigDecimal.valueOf(C8.d()).subtract(valueOf).add(BigDecimal.ONE)).setScale(0, RoundingMode.FLOOR).add(valueOf).longValueExact(), i12, i15);
        }
        if (i10 > 0) {
            return ~i9;
        }
        return i9;
    }

    @Override // j$.time.format.i
    public final String toString() {
        return "Fraction(" + this.f13107a + "," + this.f13108b + "," + this.f13109c + (this.f13105g ? ",DecimalPoint" : StringUtils.EMPTY) + ")";
    }
}
