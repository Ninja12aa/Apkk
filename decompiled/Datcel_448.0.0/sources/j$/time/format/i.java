package j$.time.format;

import java.math.BigInteger;
import org.apache.tika.pipes.PipesConfigBase;

/* loaded from: classes2.dex */
class i implements f {

    /* renamed from: f, reason: collision with root package name */
    static final long[] f13106f = {0, 10, 100, 1000, 10000, PipesConfigBase.DEFAULT_MAX_FOR_EMIT_BATCH, 1000000, 10000000, 100000000, 1000000000, 10000000000L};

    /* renamed from: a, reason: collision with root package name */
    final Enum f13107a;

    /* renamed from: b, reason: collision with root package name */
    final int f13108b;

    /* renamed from: c, reason: collision with root package name */
    final int f13109c;

    /* renamed from: d, reason: collision with root package name */
    private final z f13110d;

    /* renamed from: e, reason: collision with root package name */
    final int f13111e;

    /* JADX WARN: Multi-variable type inference failed */
    i(j$.time.temporal.p pVar, int i9, int i10, z zVar) {
        this.f13107a = (Enum) pVar;
        this.f13108b = i9;
        this.f13109c = i10;
        this.f13110d = zVar;
        this.f13111e = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected i(j$.time.temporal.p pVar, int i9, int i10, z zVar, int i11) {
        this.f13107a = (Enum) pVar;
        this.f13108b = i9;
        this.f13109c = i10;
        this.f13110d = zVar;
        this.f13111e = i11;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [j$.time.temporal.p, java.lang.Enum] */
    i c() {
        return this.f13111e == -1 ? this : new i(this.f13107a, this.f13108b, this.f13109c, this.f13110d, -1);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [j$.time.temporal.p, java.lang.Enum] */
    i d(int i9) {
        int i10 = this.f13111e + i9;
        return new i(this.f13107a, this.f13108b, this.f13109c, this.f13110d, i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [j$.time.temporal.p, java.lang.Enum, java.lang.Object] */
    @Override // j$.time.format.f
    public boolean q(t tVar, StringBuilder sb) {
        ?? r02 = this.f13107a;
        Long e9 = tVar.e(r02);
        if (e9 == null) {
            return false;
        }
        long longValue = e9.longValue();
        w b9 = tVar.b();
        String l = longValue == Long.MIN_VALUE ? "9223372036854775808" : Long.toString(Math.abs(longValue));
        int length = l.length();
        int i9 = this.f13109c;
        if (length > i9) {
            throw new j$.time.c("Field " + ((Object) r02) + " cannot be printed as the value " + longValue + " exceeds the maximum print width of " + i9);
        }
        b9.getClass();
        int i10 = this.f13108b;
        z zVar = this.f13110d;
        if (longValue >= 0) {
            int i11 = c.f13101a[zVar.ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    sb.append('+');
                }
            } else if (i10 < 19 && longValue >= f13106f[i10]) {
                sb.append('+');
            }
        } else {
            int i12 = c.f13101a[zVar.ordinal()];
            if (i12 == 1 || i12 == 2 || i12 == 3) {
                sb.append('-');
            } else if (i12 == 4) {
                throw new j$.time.c("Field " + ((Object) r02) + " cannot be printed as the value " + longValue + " cannot be negative according to the SignStyle");
            }
        }
        for (int i13 = 0; i13 < i10 - l.length(); i13++) {
            sb.append('0');
        }
        sb.append(l);
        return true;
    }

    boolean b(q qVar) {
        int i9 = this.f13111e;
        if (i9 != -1) {
            return i9 > 0 && this.f13108b == this.f13109c && this.f13110d == z.NOT_NEGATIVE;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0116, code lost:
    
        r7 = r13;
        r4 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0119, code lost:
    
        r2 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0124, code lost:
    
        if (r1 == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0126, code lost:
    
        if (r2 == null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x012e, code lost:
    
        if (r2.equals(java.math.BigInteger.ZERO) == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0134, code lost:
    
        if (r26.k() == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0139, code lost:
    
        return ~(r6 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x013a, code lost:
    
        r2 = r2.negate();
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0167, code lost:
    
        r3 = r25.f13107a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0169, code lost:
    
        if (r2 == null) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0171, code lost:
    
        if (r2.bitLength() <= 63) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0173, code lost:
    
        r2 = r2.divide(java.math.BigInteger.TEN);
        r7 = r7 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0185, code lost:
    
        return r26.n(r3, r2.longValue(), r6, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x018c, code lost:
    
        return r26.n(r3, r4, r6, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0141, code lost:
    
        if (r4 != r21) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0147, code lost:
    
        if (r26.k() == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x014c, code lost:
    
        return ~(r6 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x014d, code lost:
    
        r4 = -r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0151, code lost:
    
        if (r8 != j$.time.format.z.EXCEEDS_PAD) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0157, code lost:
    
        if (r26.k() == false) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0159, code lost:
    
        r1 = r7 - r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x015b, code lost:
    
        if (r3 == false) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x015d, code lost:
    
        if (r1 > r9) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0162, code lost:
    
        return ~(r6 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0163, code lost:
    
        if (r1 <= r9) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0166, code lost:
    
        return ~r6;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v7, types: [j$.time.temporal.p, java.lang.Enum] */
    @Override // j$.time.format.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int s(q qVar, CharSequence charSequence, int i9) {
        int i10;
        boolean z8;
        boolean z9;
        long j9;
        boolean z10;
        int length = charSequence.length();
        if (i9 != length) {
            char charAt = charSequence.charAt(i9);
            qVar.f().getClass();
            boolean z11 = true;
            int i11 = this.f13109c;
            z zVar = this.f13110d;
            int i12 = this.f13108b;
            int i13 = 0;
            if (charAt == '+') {
                boolean k2 = qVar.k();
                boolean z12 = i12 == i11;
                int ordinal = zVar.ordinal();
                if (ordinal == 0 ? k2 : !(ordinal == 1 || ordinal == 4 || (!k2 && !z12))) {
                    return ~i9;
                }
                i10 = i9 + 1;
                z9 = true;
                z8 = false;
            } else {
                qVar.f().getClass();
                if (charAt == '-') {
                    boolean k8 = qVar.k();
                    boolean z13 = i12 == i11;
                    int ordinal2 = zVar.ordinal();
                    if (ordinal2 != 0 && ordinal2 != 1 && ordinal2 != 4 && (k8 || z13)) {
                        return ~i9;
                    }
                    i10 = i9 + 1;
                    z8 = true;
                    z9 = false;
                } else {
                    if (zVar == z.ALWAYS && qVar.k()) {
                        return ~i9;
                    }
                    i10 = i9;
                    z8 = false;
                    z9 = false;
                }
            }
            int i14 = (qVar.k() || b(qVar)) ? i12 : 1;
            int i15 = i10 + i14;
            if (i15 <= length) {
                if (!qVar.k() && !b(qVar)) {
                    i11 = 9;
                }
                int i16 = this.f13111e;
                int max = Math.max(i16, 0) + i11;
                while (true) {
                    BigInteger bigInteger = null;
                    if (i13 >= 2) {
                        j9 = 0;
                        int i17 = i10;
                        long j10 = 0;
                        break;
                    }
                    int min = Math.min(max + i10, length);
                    int i18 = i10;
                    long j11 = 0;
                    while (true) {
                        if (i18 >= min) {
                            z10 = z11;
                            j9 = 0;
                            break;
                        }
                        int i19 = i18 + 1;
                        z10 = z11;
                        j9 = 0;
                        int a2 = qVar.f().a(charSequence.charAt(i18));
                        if (a2 >= 0) {
                            if (i19 - i10 > 18) {
                                if (bigInteger == null) {
                                    bigInteger = BigInteger.valueOf(j11);
                                }
                                bigInteger = bigInteger.multiply(BigInteger.TEN).add(BigInteger.valueOf(a2));
                            } else {
                                j11 = (j11 * 10) + a2;
                            }
                            i18 = i19;
                            z11 = z10;
                        } else if (i18 < i15) {
                            return ~i10;
                        }
                    }
                    if (i16 <= 0 || i13 != 0) {
                        break;
                    }
                    max = Math.max(i14, (i18 - i10) - i16);
                    i13++;
                    z11 = z10;
                }
            } else {
                return ~i10;
            }
        } else {
            return ~i9;
        }
    }

    public String toString() {
        Enum r02 = this.f13107a;
        int i9 = this.f13109c;
        z zVar = this.f13110d;
        int i10 = this.f13108b;
        if (i10 == 1 && i9 == 19 && zVar == z.NORMAL) {
            return "Value(" + r02 + ")";
        }
        if (i10 == i9 && zVar == z.NOT_NEGATIVE) {
            return "Value(" + r02 + "," + i10 + ")";
        }
        return "Value(" + r02 + "," + i10 + "," + i9 + "," + zVar + ")";
    }
}
