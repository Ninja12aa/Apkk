package F4;

import B.AbstractC0025m0;
import O2.A0;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import y4.EnumC1927a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h extends A0 {

    /* renamed from: L, reason: collision with root package name */
    public static final int[] f1007L = {1, 1, 1, 1};

    /* renamed from: M, reason: collision with root package name */
    public static final int[] f1008M = {3, 1, 1};

    /* renamed from: Q, reason: collision with root package name */
    public static final int[][] f1009Q = {new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f1010H;

    public /* synthetic */ h(int i6) {
        this.f1010H = i6;
    }

    public static void d(boolean[] zArr, int i6, int[] iArr) {
        boolean z3;
        int length = iArr.length;
        int i7 = 0;
        while (i7 < length) {
            int i8 = i6 + 1;
            if (iArr[i7] != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            zArr[i6] = z3;
            i7++;
            i6 = i8;
        }
    }

    public static int e(int i6, String str) {
        int i7 = 0;
        int i8 = 1;
        for (int length = str.length() - 1; length >= 0; length--) {
            i7 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(length)) * i8;
            i8++;
            if (i8 > i6) {
                i8 = 1;
            }
        }
        return i7 % 47;
    }

    public static d f(int i6, String str) {
        int length = str.length();
        if (i6 >= length) {
            return d.UNCODABLE;
        }
        char charAt = str.charAt(i6);
        if (charAt == 241) {
            return d.FNC_1;
        }
        if (charAt >= '0' && charAt <= '9') {
            int i7 = i6 + 1;
            if (i7 >= length) {
                return d.ONE_DIGIT;
            }
            char charAt2 = str.charAt(i7);
            if (charAt2 >= '0' && charAt2 <= '9') {
                return d.TWO_DIGITS;
            }
            return d.ONE_DIGIT;
        }
        return d.UNCODABLE;
    }

    public static void g(int[] iArr, int i6) {
        for (int i7 = 0; i7 < 9; i7++) {
            int i8 = 1;
            if (((1 << (8 - i7)) & i6) != 0) {
                i8 = 2;
            }
            iArr[i7] = i8;
        }
    }

    public static void h(int[] iArr, int i6) {
        for (int i7 = 0; i7 < 9; i7++) {
            int i8 = 1;
            if (((1 << (8 - i7)) & i6) == 0) {
                i8 = 0;
            }
            iArr[i7] = i8;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x02a6, code lost:
    
        if (f(r7 + 3, r1) == F4.d.TWO_DIGITS) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x02a8, code lost:
    
        r14 = 99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x02ba, code lost:
    
        if (r12 == F4.d.ONE_DIGIT) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x02c9, code lost:
    
        if (r12 == F4.d.TWO_DIGITS) goto L135;
     */
    @Override // O2.A0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean[] b(String str) {
        int i6;
        d f2;
        char charAt;
        int i7;
        int i8;
        String str2 = str;
        switch (this.f1010H) {
            case 0:
                int length = str2.length();
                if (length % 2 == 0) {
                    if (length <= 80) {
                        boolean[] zArr = new boolean[(length * 9) + 9];
                        int a6 = A0.a(zArr, 0, f1007L, true);
                        for (int i9 = 0; i9 < length; i9 += 2) {
                            int digit = Character.digit(str2.charAt(i9), 10);
                            int digit2 = Character.digit(str2.charAt(i9 + 1), 10);
                            int[] iArr = new int[10];
                            for (int i10 = 0; i10 < 5; i10++) {
                                int i11 = i10 * 2;
                                int[][] iArr2 = f1009Q;
                                iArr[i11] = iArr2[digit][i10];
                                iArr[i11 + 1] = iArr2[digit2][i10];
                            }
                            a6 += A0.a(zArr, a6, iArr, true);
                        }
                        A0.a(zArr, a6, f1008M, true);
                        return zArr;
                    }
                    throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
                }
                throw new IllegalArgumentException("The length of the input should be even");
            case 1:
                int[][] iArr3 = c.f1001a;
                int length2 = str2.length();
                if (length2 > 0 && length2 <= 80) {
                    for (int i12 = 0; i12 < length2; i12++) {
                        char charAt2 = str2.charAt(i12);
                        switch (charAt2) {
                            case 241:
                            case 242:
                            case 243:
                            case 244:
                                break;
                            default:
                                if (charAt2 > 127) {
                                    throw new IllegalArgumentException("Bad character in input: ".concat(String.valueOf(charAt2)));
                                }
                                break;
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    int i13 = 0;
                    int i14 = 0;
                    int i15 = 0;
                    int i16 = 1;
                    while (i13 < length2) {
                        d f6 = f(i13, str2);
                        d dVar = d.ONE_DIGIT;
                        if (f6 == dVar) {
                            i6 = 100;
                        } else {
                            d dVar2 = d.UNCODABLE;
                            if (f6 == dVar2) {
                                if (i13 < str2.length() && ((charAt = str2.charAt(i13)) < ' ' || (i15 == 101 && charAt < '`'))) {
                                    i6 = 101;
                                }
                                i6 = 100;
                            } else {
                                i6 = 99;
                                if (i15 != 99) {
                                    if (i15 == 100) {
                                        d dVar3 = d.FNC_1;
                                        if (f6 != dVar3 && (f2 = f(i13 + 2, str2)) != dVar2 && f2 != dVar) {
                                            if (f2 == dVar3) {
                                                break;
                                            } else {
                                                int i17 = i13 + 4;
                                                while (true) {
                                                    d f7 = f(i17, str2);
                                                    if (f7 != d.TWO_DIGITS) {
                                                        break;
                                                    } else {
                                                        i17 += 2;
                                                    }
                                                }
                                            }
                                        }
                                        i6 = 100;
                                    } else {
                                        if (f6 == d.FNC_1) {
                                            f6 = f(i13 + 1, str2);
                                        }
                                        break;
                                    }
                                }
                            }
                        }
                        if (i6 == i15) {
                            switch (str2.charAt(i13)) {
                                case 241:
                                    i8 = 102;
                                    break;
                                case 242:
                                    i8 = 97;
                                    break;
                                case 243:
                                    i8 = 96;
                                    break;
                                case 244:
                                    if (i15 == 101) {
                                        i8 = 101;
                                        break;
                                    } else {
                                        i8 = 100;
                                        break;
                                    }
                                default:
                                    if (i15 == 100) {
                                        i8 = str2.charAt(i13) - ' ';
                                        break;
                                    } else if (i15 != 101) {
                                        i8 = Integer.parseInt(str2.substring(i13, i13 + 2));
                                        i13++;
                                        break;
                                    } else {
                                        char charAt3 = str2.charAt(i13);
                                        i8 = charAt3 - ' ';
                                        if (i8 < 0) {
                                            i8 = charAt3 + '@';
                                            break;
                                        }
                                    }
                                    break;
                            }
                            i13++;
                        } else {
                            if (i15 == 0) {
                                if (i6 != 100) {
                                    if (i6 != 101) {
                                        i7 = 105;
                                    } else {
                                        i7 = 103;
                                    }
                                } else {
                                    i7 = 104;
                                }
                            } else {
                                i7 = i6;
                            }
                            i15 = i6;
                            i8 = i7;
                        }
                        arrayList.add(iArr3[i8]);
                        i14 += i8 * i16;
                        if (i13 != 0) {
                            i16++;
                        }
                    }
                    arrayList.add(iArr3[i14 % 103]);
                    arrayList.add(iArr3[106]);
                    Iterator it = arrayList.iterator();
                    int i18 = 0;
                    while (it.hasNext()) {
                        for (int i19 : (int[]) it.next()) {
                            i18 += i19;
                        }
                    }
                    boolean[] zArr2 = new boolean[i18];
                    Iterator it2 = arrayList.iterator();
                    int i20 = 0;
                    while (it2.hasNext()) {
                        i20 += A0.a(zArr2, i20, (int[]) it2.next(), true);
                    }
                    return zArr2;
                }
                throw new IllegalArgumentException("Contents length should be between 1 and 80 characters, but got ".concat(String.valueOf(length2)));
            case 2:
                int[] iArr4 = c.f1002b;
                int length3 = str2.length();
                if (length3 <= 80) {
                    int i21 = 0;
                    while (true) {
                        if (i21 < length3) {
                            if ("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str2.charAt(i21)) < 0) {
                                int length4 = str2.length();
                                StringBuilder sb = new StringBuilder();
                                for (int i22 = 0; i22 < length4; i22++) {
                                    char charAt4 = str2.charAt(i22);
                                    if (charAt4 != 0) {
                                        if (charAt4 != ' ') {
                                            if (charAt4 != '@') {
                                                if (charAt4 != '`') {
                                                    if (charAt4 != '-' && charAt4 != '.') {
                                                        if (charAt4 <= 26) {
                                                            sb.append('$');
                                                            sb.append((char) (charAt4 + '@'));
                                                        } else if (charAt4 < ' ') {
                                                            sb.append('%');
                                                            sb.append((char) (charAt4 + '&'));
                                                        } else if (charAt4 > ',' && charAt4 != '/' && charAt4 != ':') {
                                                            if (charAt4 <= '9') {
                                                                sb.append(charAt4);
                                                            } else if (charAt4 <= '?') {
                                                                sb.append('%');
                                                                sb.append((char) (charAt4 + 11));
                                                            } else if (charAt4 <= 'Z') {
                                                                sb.append(charAt4);
                                                            } else if (charAt4 <= '_') {
                                                                sb.append('%');
                                                                sb.append((char) (charAt4 - 16));
                                                            } else if (charAt4 <= 'z') {
                                                                sb.append('+');
                                                                sb.append((char) (charAt4 - ' '));
                                                            } else if (charAt4 <= 127) {
                                                                sb.append('%');
                                                                sb.append((char) (charAt4 - '+'));
                                                            } else {
                                                                throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + str2.charAt(i22) + "'");
                                                            }
                                                        } else {
                                                            sb.append('/');
                                                            sb.append((char) (charAt4 + ' '));
                                                        }
                                                    }
                                                } else {
                                                    sb.append("%W");
                                                }
                                            } else {
                                                sb.append("%V");
                                            }
                                        }
                                        sb.append(charAt4);
                                    } else {
                                        sb.append("%U");
                                    }
                                }
                                str2 = sb.toString();
                                length3 = str2.length();
                                if (length3 > 80) {
                                    throw new IllegalArgumentException(AbstractC0025m0.k("Requested contents should be less than 80 digits long, but got ", length3, " (extended full ASCII mode)"));
                                }
                            } else {
                                i21++;
                            }
                        }
                    }
                    int[] iArr5 = new int[9];
                    int i23 = length3 + 25;
                    for (int i24 = 0; i24 < length3; i24++) {
                        g(iArr5, iArr4["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str2.charAt(i24))]);
                        for (int i25 = 0; i25 < 9; i25++) {
                            i23 += iArr5[i25];
                        }
                    }
                    boolean[] zArr3 = new boolean[i23];
                    g(iArr5, 148);
                    int a7 = A0.a(zArr3, 0, iArr5, true);
                    int[] iArr6 = {1};
                    int a8 = A0.a(zArr3, a7, iArr6, false) + a7;
                    for (int i26 = 0; i26 < length3; i26++) {
                        g(iArr5, iArr4["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str2.charAt(i26))]);
                        int a9 = A0.a(zArr3, a8, iArr5, true) + a8;
                        a8 = A0.a(zArr3, a9, iArr6, false) + a9;
                    }
                    g(iArr5, 148);
                    A0.a(zArr3, a8, iArr5, true);
                    return zArr3;
                }
                throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length3)));
            default:
                int length5 = str2.length();
                if (length5 <= 80) {
                    int i27 = 9;
                    int[] iArr7 = new int[9];
                    int length6 = ((str2.length() + 4) * 9) + 1;
                    h(iArr7, e.f1003a[47]);
                    boolean[] zArr4 = new boolean[length6];
                    d(zArr4, 0, iArr7);
                    for (int i28 = 0; i28 < length5; i28++) {
                        h(iArr7, e.f1003a["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str2.charAt(i28))]);
                        d(zArr4, i27, iArr7);
                        i27 += 9;
                    }
                    int e5 = e(20, str2);
                    int[] iArr8 = e.f1003a;
                    h(iArr7, iArr8[e5]);
                    d(zArr4, i27, iArr7);
                    h(iArr7, iArr8[e(15, str2 + "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".charAt(e5))]);
                    d(zArr4, i27 + 9, iArr7);
                    h(iArr7, iArr8[47]);
                    d(zArr4, i27 + 18, iArr7);
                    zArr4[i27 + 27] = true;
                    return zArr4;
                }
                throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length5)));
        }
    }

    @Override // O2.A0, y4.f
    public final B4.b i(String str, EnumC1927a enumC1927a, EnumMap enumMap) {
        switch (this.f1010H) {
            case 0:
                if (enumC1927a == EnumC1927a.ITF) {
                    return super.i(str, enumC1927a, enumMap);
                }
                throw new IllegalArgumentException("Can only encode ITF, but got ".concat(String.valueOf(enumC1927a)));
            case 1:
                if (enumC1927a == EnumC1927a.CODE_128) {
                    return super.i(str, enumC1927a, enumMap);
                }
                throw new IllegalArgumentException("Can only encode CODE_128, but got ".concat(String.valueOf(enumC1927a)));
            case 2:
                if (enumC1927a == EnumC1927a.CODE_39) {
                    return super.i(str, enumC1927a, enumMap);
                }
                throw new IllegalArgumentException("Can only encode CODE_39, but got ".concat(String.valueOf(enumC1927a)));
            default:
                if (enumC1927a == EnumC1927a.CODE_93) {
                    return super.i(str, enumC1927a, enumMap);
                }
                throw new IllegalArgumentException("Can only encode CODE_93, but got ".concat(String.valueOf(enumC1927a)));
        }
    }
}
