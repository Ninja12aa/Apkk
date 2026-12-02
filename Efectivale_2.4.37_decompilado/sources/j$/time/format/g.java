package j$.time.format;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;

/* loaded from: classes2.dex */
public final class g extends i {

    /* renamed from: g, reason: collision with root package name */
    public final boolean f12214g;

    public g(j$.time.temporal.q qVar, int i6, int i7, boolean z6, int i8) {
        super(qVar, i6, i7, u.NOT_NEGATIVE, i8);
        this.f12214g = z6;
    }

    @Override // j$.time.format.i
    public final i a() {
        if (this.f12221e == -1) {
            return this;
        }
        return new g(this.f12217a, this.f12218b, this.f12219c, this.f12214g, -1);
    }

    @Override // j$.time.format.i
    public final i b(int i6) {
        return new g(this.f12217a, this.f12218b, this.f12219c, this.f12214g, this.f12221e + i6);
    }

    @Override // j$.time.format.i, j$.time.format.f
    public final boolean h(p pVar, StringBuilder sb) {
        j$.time.temporal.q qVar = this.f12217a;
        Long a7 = pVar.a(qVar);
        if (a7 == null) {
            return false;
        }
        s sVar = pVar.f12244b.f12205c;
        long longValue = a7.longValue();
        j$.time.temporal.u j6 = qVar.j();
        j6.b(longValue, qVar);
        BigDecimal valueOf = BigDecimal.valueOf(j6.f12315a);
        BigDecimal add = BigDecimal.valueOf(j6.f12318d).subtract(valueOf).add(BigDecimal.ONE);
        BigDecimal subtract = BigDecimal.valueOf(longValue).subtract(valueOf);
        RoundingMode roundingMode = RoundingMode.FLOOR;
        BigDecimal divide = subtract.divide(add, 9, roundingMode);
        BigDecimal bigDecimal = BigDecimal.ZERO;
        if (divide.compareTo(bigDecimal) != 0) {
            bigDecimal = divide.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : divide.stripTrailingZeros();
        }
        int scale = bigDecimal.scale();
        boolean z6 = this.f12214g;
        int i6 = this.f12218b;
        if (scale != 0) {
            String substring = bigDecimal.setScale(Math.min(Math.max(bigDecimal.scale(), i6), this.f12219c), roundingMode).toPlainString().substring(2);
            sVar.getClass();
            if (z6) {
                sb.append('.');
            }
            sb.append(substring);
            return true;
        }
        if (i6 > 0) {
            if (z6) {
                sVar.getClass();
                sb.append('.');
            }
            for (int i7 = 0; i7 < i6; i7++) {
                sVar.getClass();
                sb.append('0');
            }
        }
        return true;
    }

    @Override // j$.time.format.i
    public final String toString() {
        return "Fraction(" + this.f12217a + "," + this.f12218b + "," + this.f12219c + (this.f12214g ? ",DecimalPoint" : "") + ")";
    }
}
