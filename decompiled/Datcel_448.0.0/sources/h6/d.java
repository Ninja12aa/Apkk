package h6;

import V5.m;
import java.util.Arrays;
import java.util.EnumMap;

/* loaded from: classes.dex */
public final class d extends h {

    /* renamed from: c, reason: collision with root package name */
    public static final char[] f12362c = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".toCharArray();

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f12363d;

    /* renamed from: e, reason: collision with root package name */
    public static final int f12364e;

    /* renamed from: a, reason: collision with root package name */
    public final StringBuilder f12365a = new StringBuilder(20);

    /* renamed from: b, reason: collision with root package name */
    public final int[] f12366b = new int[6];

    static {
        int[] iArr = {276, 328, 324, 322, 296, 292, 290, 336, 274, 266, 424, 420, 418, 404, 402, 394, 360, 356, 354, 308, 282, 344, 332, 326, 300, 278, 436, 434, 428, 422, 406, 410, 364, 358, 310, 314, 302, 468, 466, 458, 366, 374, 430, 294, 474, 470, 306, 350};
        f12363d = iArr;
        f12364e = iArr[47];
    }

    public static void h(CharSequence charSequence, int i9, int i10) {
        int i11 = 0;
        int i12 = 1;
        for (int i13 = i9 - 1; i13 >= 0; i13--) {
            i11 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(charSequence.charAt(i13)) * i12;
            i12++;
            if (i12 > i10) {
                i12 = 1;
            }
        }
        if (charSequence.charAt(i9) != f12362c[i11 % 47]) {
            throw V5.b.a();
        }
    }

    public static int i(int[] iArr) {
        int i9 = 0;
        for (int i10 : iArr) {
            i9 += i10;
        }
        int length = iArr.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            int round = Math.round((iArr[i12] * 9.0f) / i9);
            if (round <= 0 || round > 4) {
                return -1;
            }
            if ((i12 & 1) == 0) {
                for (int i13 = 0; i13 < round; i13++) {
                    i11 = (i11 << 1) | 1;
                }
            } else {
                i11 <<= round;
            }
        }
        return i11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x012a, code lost:
    
        if (r6 < 'A') goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x012c, code lost:
    
        if (r6 > 'Z') goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x012e, code lost:
    
        r6 = r6 - '@';
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0139, code lost:
    
        throw V5.e.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x013e, code lost:
    
        throw V5.e.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x013f, code lost:
    
        r2.append(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0145, code lost:
    
        r13 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x016d, code lost:
    
        return new V5.m(r2.toString(), null, new V5.o[]{new V5.o((r15[1] + r15[0]) / 2.0f, r13), new V5.o((r9 / 2.0f) + r1, r13)}, V5.a.f7046d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0170, code lost:
    
        throw V5.i.f7080c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0173, code lost:
    
        throw V5.i.f7080c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
    
        r5 = h6.d.f12362c[r6];
        r4.append(r5);
        r6 = r2.length;
        r7 = 0;
        r9 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005e, code lost:
    
        if (r7 >= r6) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0060, code lost:
    
        r9 = r9 + r2[r7];
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0066, code lost:
    
        r6 = r14.e(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006c, code lost:
    
        if (r5 != '*') goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006e, code lost:
    
        r4.deleteCharAt(r4.length() - 1);
        r5 = r2.length;
        r7 = 0;
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0079, code lost:
    
        if (r7 >= r5) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007b, code lost:
    
        r9 = r9 + r2[r7];
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0081, code lost:
    
        if (r6 == r3) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0087, code lost:
    
        if (r14.d(r6) == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008d, code lost:
    
        if (r4.length() < 2) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008f, code lost:
    
        r14 = r4.length();
        h(r4, r14 - 2, 20);
        h(r4, r14 - 1, 15);
        r4.setLength(r4.length() - 2);
        r14 = r4.length();
        r2 = new java.lang.StringBuilder(r14);
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b2, code lost:
    
        if (r3 >= r14) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b4, code lost:
    
        r5 = r4.charAt(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ba, code lost:
    
        if (r5 < 'a') goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00be, code lost:
    
        if (r5 > 'd') goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c2, code lost:
    
        if (r3 >= (r14 - 1)) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c4, code lost:
    
        r3 = r3 + 1;
        r6 = r4.charAt(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d0, code lost:
    
        switch(r5) {
            case 97: goto L80;
            case 98: goto L56;
            case 99: goto L49;
            case 100: goto L43;
            default: goto L42;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00d3, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0131, code lost:
    
        r2.append(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0142, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d6, code lost:
    
        if (r6 < 'A') goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d8, code lost:
    
        if (r6 > 'Z') goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00da, code lost:
    
        r6 = r6 + ' ';
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00dc, code lost:
    
        r5 = (char) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00e2, code lost:
    
        throw V5.e.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00e3, code lost:
    
        if (r6 < 'A') goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e5, code lost:
    
        if (r6 > 'O') goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00e7, code lost:
    
        r6 = r6 - ' ';
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00ea, code lost:
    
        if (r6 != 'Z') goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00ec, code lost:
    
        r5 = ':';
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00f3, code lost:
    
        throw V5.e.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00f4, code lost:
    
        if (r6 < 'A') goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00f8, code lost:
    
        if (r6 > 'E') goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00fa, code lost:
    
        r6 = r6 - '&';
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00ff, code lost:
    
        if (r6 < 'F') goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0103, code lost:
    
        if (r6 > 'J') goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0105, code lost:
    
        r6 = r6 - 11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x010a, code lost:
    
        if (r6 < 'K') goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x010c, code lost:
    
        if (r6 > 'O') goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x010e, code lost:
    
        r6 = r6 + 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0113, code lost:
    
        if (r6 < 'P') goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0117, code lost:
    
        if (r6 > 'S') goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0119, code lost:
    
        r6 = r6 + '+';
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x011e, code lost:
    
        if (r6 < 'T') goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0120, code lost:
    
        if (r6 > 'Z') goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0122, code lost:
    
        r5 = 127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0129, code lost:
    
        throw V5.e.a();
     */
    @Override // h6.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final m c(int i9, Z5.a aVar, EnumMap enumMap) {
        int e9;
        int i10 = aVar.f8176b;
        int e10 = aVar.e(0);
        int[] iArr = this.f12366b;
        Arrays.fill(iArr, 0);
        int length = iArr.length;
        boolean z8 = false;
        int i11 = 0;
        int i12 = e10;
        while (e10 < i10) {
            if (aVar.d(e10) != z8) {
                iArr[i11] = iArr[i11] + 1;
            } else {
                if (i11 != length - 1) {
                    i11++;
                } else if (i(iArr) == f12364e) {
                    int e11 = aVar.e(new int[]{i12, e10}[1]);
                    int i13 = aVar.f8176b;
                    Arrays.fill(iArr, 0);
                    StringBuilder sb = this.f12365a;
                    sb.setLength(0);
                    while (true) {
                        h.f(e11, aVar, iArr);
                        int i14 = i(iArr);
                        if (i14 < 0) {
                            throw V5.i.f7080c;
                        }
                        int i15 = 0;
                        while (true) {
                            int[] iArr2 = f12363d;
                            if (i15 >= iArr2.length) {
                                throw V5.i.f7080c;
                            }
                            if (iArr2[i15] == i14) {
                                break;
                            }
                            i15++;
                        }
                        e11 = e9;
                    }
                } else {
                    i12 += iArr[0] + iArr[1];
                    int i16 = i11 - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i16);
                    iArr[i16] = 0;
                    iArr[i11] = 0;
                    i11--;
                }
                iArr[i11] = 1;
                z8 = !z8;
            }
            e10++;
        }
        throw V5.i.f7080c;
    }
}
