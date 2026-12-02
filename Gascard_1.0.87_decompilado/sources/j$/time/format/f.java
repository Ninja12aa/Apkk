package j$.time.format;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class f extends h {

    /* renamed from: g, reason: collision with root package name */
    public final boolean f10595g;

    @Override // j$.time.format.h, j$.time.format.e
    public final int A(p pVar, CharSequence charSequence, int i6) {
        boolean z3 = pVar.f10630c;
        DateTimeFormatter dateTimeFormatter = pVar.f10628a;
        int i7 = (z3 || a(pVar)) ? this.f10601b : 0;
        int i8 = (pVar.f10630c || a(pVar)) ? this.f10602c : 9;
        int length = charSequence.length();
        if (i6 != length) {
            if (this.f10595g) {
                char charAt = charSequence.charAt(i6);
                dateTimeFormatter.f10586c.getClass();
                if (charAt == '.') {
                    i6++;
                } else if (i7 > 0) {
                    return ~i6;
                }
            }
            int i9 = i6;
            int i10 = i7 + i9;
            if (i10 > length) {
                return ~i9;
            }
            int min = Math.min(i8 + i9, length);
            int i11 = 0;
            int i12 = i9;
            while (true) {
                if (i12 >= min) {
                    break;
                }
                int i13 = i12 + 1;
                char charAt2 = charSequence.charAt(i12);
                dateTimeFormatter.f10586c.getClass();
                int i14 = charAt2 - '0';
                if (i14 < 0 || i14 > 9) {
                    i14 = -1;
                }
                if (i14 >= 0) {
                    i11 = (i11 * 10) + i14;
                    i12 = i13;
                } else if (i13 < i10) {
                    return ~i9;
                }
            }
            BigDecimal movePointLeft = new BigDecimal(i11).movePointLeft(i12 - i9);
            j$.time.temporal.u I4 = this.f10600a.I();
            BigDecimal valueOf = BigDecimal.valueOf(I4.f10716a);
            return pVar.f(this.f10600a, movePointLeft.multiply(BigDecimal.valueOf(I4.f10719d).subtract(valueOf).add(BigDecimal.ONE)).setScale(0, RoundingMode.FLOOR).add(valueOf).longValueExact(), i9, i12);
        }
        if (i7 > 0) {
            return ~i6;
        }
        return i6;
    }

    @Override // j$.time.format.h
    public final boolean a(p pVar) {
        return pVar.f10630c && this.f10601b == this.f10602c && !this.f10595g;
    }

    public f(j$.time.temporal.q qVar) {
        this(qVar, 0, 9, true, 0);
        Objects.requireNonNull(qVar, "field");
        j$.time.temporal.u I4 = qVar.I();
        if (I4.f10716a != I4.f10717b || I4.f10718c != I4.f10719d) {
            throw new IllegalArgumentException(j$.time.c.a("Field must have a fixed set of values: ", qVar));
        }
    }

    public f(j$.time.temporal.q qVar, int i6, int i7, boolean z3, int i8) {
        super(qVar, i6, i7, y.NOT_NEGATIVE, i8);
        this.f10595g = z3;
    }

    @Override // j$.time.format.h
    public final h b() {
        if (this.f10604e == -1) {
            return this;
        }
        return new f(this.f10600a, this.f10601b, this.f10602c, this.f10595g, -1);
    }

    @Override // j$.time.format.h
    public final h c(int i6) {
        return new f(this.f10600a, this.f10601b, this.f10602c, this.f10595g, this.f10604e + i6);
    }

    @Override // j$.time.format.h, j$.time.format.e
    public final boolean s(s sVar, StringBuilder sb) {
        j$.time.temporal.q qVar = this.f10600a;
        Long a6 = sVar.a(qVar);
        if (a6 == null) {
            return false;
        }
        v vVar = sVar.f10637b.f10586c;
        long longValue = a6.longValue();
        j$.time.temporal.u I4 = qVar.I();
        I4.b(longValue, qVar);
        BigDecimal valueOf = BigDecimal.valueOf(I4.f10716a);
        BigDecimal add = BigDecimal.valueOf(I4.f10719d).subtract(valueOf).add(BigDecimal.ONE);
        BigDecimal subtract = BigDecimal.valueOf(longValue).subtract(valueOf);
        RoundingMode roundingMode = RoundingMode.FLOOR;
        BigDecimal divide = subtract.divide(add, 9, roundingMode);
        BigDecimal bigDecimal = BigDecimal.ZERO;
        if (divide.compareTo(bigDecimal) != 0) {
            bigDecimal = divide.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : divide.stripTrailingZeros();
        }
        int scale = bigDecimal.scale();
        boolean z3 = this.f10595g;
        int i6 = this.f10601b;
        if (scale != 0) {
            String substring = bigDecimal.setScale(Math.min(Math.max(bigDecimal.scale(), i6), this.f10602c), roundingMode).toPlainString().substring(2);
            vVar.getClass();
            if (z3) {
                sb.append('.');
            }
            sb.append(substring);
            return true;
        }
        if (i6 > 0) {
            if (z3) {
                vVar.getClass();
                sb.append('.');
            }
            for (int i7 = 0; i7 < i6; i7++) {
                vVar.getClass();
                sb.append('0');
            }
        }
        return true;
    }

    @Override // j$.time.format.h
    public final String toString() {
        return "Fraction(" + this.f10600a + "," + this.f10601b + "," + this.f10602c + (this.f10595g ? ",DecimalPoint" : "") + ")";
    }
}
