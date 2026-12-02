package j$.time.format;

import java.math.BigInteger;

/* loaded from: classes2.dex */
public class h implements e {

    /* renamed from: f, reason: collision with root package name */
    public static final long[] f10599f = {0, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000, 10000000000L};

    /* renamed from: a, reason: collision with root package name */
    public final j$.time.temporal.q f10600a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10601b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10602c;

    /* renamed from: d, reason: collision with root package name */
    public final y f10603d;

    /* renamed from: e, reason: collision with root package name */
    public final int f10604e;

    public h(j$.time.temporal.q qVar, int i6, int i7, y yVar) {
        this.f10600a = qVar;
        this.f10601b = i6;
        this.f10602c = i7;
        this.f10603d = yVar;
        this.f10604e = 0;
    }

    public h(j$.time.temporal.q qVar, int i6, int i7, y yVar, int i8) {
        this.f10600a = qVar;
        this.f10601b = i6;
        this.f10602c = i7;
        this.f10603d = yVar;
        this.f10604e = i8;
    }

    public h b() {
        if (this.f10604e == -1) {
            return this;
        }
        return new h(this.f10600a, this.f10601b, this.f10602c, this.f10603d, -1);
    }

    public h c(int i6) {
        return new h(this.f10600a, this.f10601b, this.f10602c, this.f10603d, this.f10604e + i6);
    }

    @Override // j$.time.format.e
    public boolean s(s sVar, StringBuilder sb) {
        j$.time.temporal.q qVar = this.f10600a;
        Long a6 = sVar.a(qVar);
        if (a6 == null) {
            return false;
        }
        long longValue = a6.longValue();
        v vVar = sVar.f10637b.f10586c;
        String l4 = longValue == Long.MIN_VALUE ? "9223372036854775808" : Long.toString(Math.abs(longValue));
        int length = l4.length();
        int i6 = this.f10602c;
        if (length > i6) {
            throw new RuntimeException("Field " + qVar + " cannot be printed as the value " + longValue + " exceeds the maximum print width of " + i6);
        }
        vVar.getClass();
        int i7 = this.f10601b;
        y yVar = this.f10603d;
        if (longValue >= 0) {
            int i8 = b.f10591a[yVar.ordinal()];
            if (i8 != 1) {
                if (i8 == 2) {
                    sb.append('+');
                }
            } else if (i7 < 19 && longValue >= f10599f[i7]) {
                sb.append('+');
            }
        } else {
            int i9 = b.f10591a[yVar.ordinal()];
            if (i9 == 1 || i9 == 2 || i9 == 3) {
                sb.append('-');
            } else if (i9 == 4) {
                throw new RuntimeException("Field " + qVar + " cannot be printed as the value " + longValue + " cannot be negative according to the SignStyle");
            }
        }
        for (int i10 = 0; i10 < i7 - l4.length(); i10++) {
            sb.append('0');
        }
        sb.append(l4);
        return true;
    }

    public boolean a(p pVar) {
        int i6 = this.f10604e;
        if (i6 != -1) {
            return i6 > 0 && this.f10601b == this.f10602c && this.f10603d == y.NOT_NEGATIVE;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0135, code lost:
    
        r6 = r12;
        r4 = r20;
     */
    @Override // j$.time.format.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A(p pVar, CharSequence charSequence, int i6) {
        boolean z3;
        boolean z4;
        BigInteger bigInteger;
        boolean z6;
        boolean z7;
        int i7;
        long j;
        int i8;
        DateTimeFormatter dateTimeFormatter;
        boolean z8;
        int i9 = i6;
        int length = charSequence.length();
        if (i9 == length) {
            return ~i9;
        }
        char charAt = charSequence.charAt(i6);
        DateTimeFormatter dateTimeFormatter2 = pVar.f10628a;
        dateTimeFormatter2.f10586c.getClass();
        int i10 = this.f10602c;
        y yVar = this.f10603d;
        int i11 = this.f10601b;
        int i12 = 0;
        boolean z9 = true;
        if (charAt == '+') {
            boolean z10 = pVar.f10630c;
            boolean z11 = i11 == i10;
            int ordinal = yVar.ordinal();
            if (ordinal == 0 ? z10 : !(ordinal == 1 || ordinal == 4 || (!z10 && !z11))) {
                return ~i9;
            }
            i9++;
            z3 = false;
            z4 = true;
        } else {
            dateTimeFormatter2.f10586c.getClass();
            if (charAt == '-') {
                boolean z12 = pVar.f10630c;
                boolean z13 = i11 == i10;
                int ordinal2 = yVar.ordinal();
                if (ordinal2 != 0 && ordinal2 != 1 && ordinal2 != 4 && (z12 || z13)) {
                    return ~i9;
                }
                i9++;
                z4 = false;
                z3 = true;
            } else {
                if (yVar == y.ALWAYS && pVar.f10630c) {
                    return ~i9;
                }
                z3 = false;
                z4 = false;
            }
        }
        int i13 = (pVar.f10630c || a(pVar)) ? i11 : 1;
        int i14 = i9 + i13;
        if (i14 > length) {
            return ~i9;
        }
        if (!pVar.f10630c && !a(pVar)) {
            i10 = 9;
        }
        int i15 = this.f10604e;
        int max = Math.max(i15, 0) + i10;
        while (true) {
            bigInteger = null;
            if (i12 >= 2) {
                z6 = z3;
                z7 = z4;
                i7 = i9;
                j = 0;
                break;
            }
            int min = Math.min(i9 + max, length);
            boolean z14 = z9;
            long j6 = 0;
            int i16 = i9;
            while (true) {
                if (i16 >= min) {
                    i8 = length;
                    z6 = z3;
                    break;
                }
                int i17 = i16 + 1;
                char charAt2 = charSequence.charAt(i16);
                i8 = length;
                dateTimeFormatter2.f10586c.getClass();
                int i18 = charAt2 - '0';
                z6 = z3;
                if (i18 < 0 || i18 > 9) {
                    i18 = -1;
                }
                if (i18 >= 0) {
                    if (i17 - i9 > 18) {
                        if (bigInteger == null) {
                            bigInteger = BigInteger.valueOf(j6);
                        }
                        dateTimeFormatter = dateTimeFormatter2;
                        z8 = z4;
                        bigInteger = bigInteger.multiply(BigInteger.TEN).add(BigInteger.valueOf(i18));
                    } else {
                        dateTimeFormatter = dateTimeFormatter2;
                        z8 = z4;
                        j6 = (j6 * 10) + i18;
                    }
                    i16 = i17;
                    z3 = z6;
                    length = i8;
                    dateTimeFormatter2 = dateTimeFormatter;
                    z4 = z8;
                } else if (i16 < i14) {
                    return ~i9;
                }
            }
            DateTimeFormatter dateTimeFormatter3 = dateTimeFormatter2;
            z7 = z4;
            if (i15 <= 0 || i12 != 0) {
                break;
            }
            int max2 = Math.max(i13, (i16 - i9) - i15);
            i12++;
            z9 = z14;
            z3 = z6;
            dateTimeFormatter2 = dateTimeFormatter3;
            z4 = z7;
            max = max2;
            length = i8;
        }
        BigInteger bigInteger2 = bigInteger;
        if (z6) {
            if (bigInteger2 != null) {
                if (bigInteger2.equals(BigInteger.ZERO) && pVar.f10630c) {
                    return ~(i9 - 1);
                }
                bigInteger2 = bigInteger2.negate();
            } else {
                if (j == 0 && pVar.f10630c) {
                    return ~(i9 - 1);
                }
                j = -j;
            }
        } else if (yVar == y.EXCEEDS_PAD && pVar.f10630c) {
            int i19 = i7 - i9;
            if (z7) {
                if (i19 <= i11) {
                    return ~(i9 - 1);
                }
            } else if (i19 > i11) {
                return ~i9;
            }
        }
        if (bigInteger2 == null) {
            return pVar.f(this.f10600a, j, i9, i7);
        }
        if (bigInteger2.bitLength() > 63) {
            bigInteger2 = bigInteger2.divide(BigInteger.TEN);
            i7--;
        }
        return pVar.f(this.f10600a, bigInteger2.longValue(), i9, i7);
    }

    public String toString() {
        int i6 = this.f10602c;
        j$.time.temporal.q qVar = this.f10600a;
        y yVar = this.f10603d;
        int i7 = this.f10601b;
        if (i7 == 1 && i6 == 19 && yVar == y.NORMAL) {
            return "Value(" + qVar + ")";
        }
        if (i7 == i6 && yVar == y.NOT_NEGATIVE) {
            return "Value(" + qVar + "," + i7 + ")";
        }
        return "Value(" + qVar + "," + i7 + "," + i6 + "," + yVar + ")";
    }
}
