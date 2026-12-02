package j$.time.format;

import com.google.android.libraries.barhopper.RecognitionOptions;

/* loaded from: classes2.dex */
public final class i implements e {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f10605d = {"+HH", "+HHmm", "+HH:mm", "+HHMM", "+HH:MM", "+HHMMss", "+HH:MM:ss", "+HHMMSS", "+HH:MM:SS", "+HHmmss", "+HH:mm:ss", "+H", "+Hmm", "+H:mm", "+HMM", "+H:MM", "+HMMss", "+H:MM:ss", "+HMMSS", "+H:MM:SS", "+Hmmss", "+H:mm:ss"};

    /* renamed from: e, reason: collision with root package name */
    public static final i f10606e = new i("+HH:MM:ss", "Z");

    /* renamed from: f, reason: collision with root package name */
    public static final i f10607f = new i("+HH:MM:ss", "0");

    /* renamed from: a, reason: collision with root package name */
    public final String f10608a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10609b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10610c;

    public i(String str, String str2) {
        for (int i6 = 0; i6 < 22; i6++) {
            if (f10605d[i6].equals(str)) {
                this.f10609b = i6;
                this.f10610c = i6 % 11;
                this.f10608a = str2;
                return;
            }
        }
        throw new IllegalArgumentException("Invalid zone offset pattern: ".concat(str));
    }

    @Override // j$.time.format.e
    public final boolean s(s sVar, StringBuilder sb) {
        Long a6 = sVar.a(j$.time.temporal.a.OFFSET_SECONDS);
        boolean z3 = false;
        if (a6 == null) {
            return false;
        }
        long longValue = a6.longValue();
        int i6 = (int) longValue;
        if (i6 != longValue) {
            throw new ArithmeticException("integer overflow");
        }
        String str = this.f10608a;
        if (i6 == 0) {
            sb.append(str);
            return true;
        }
        int abs = Math.abs((i6 / 3600) % 100);
        int abs2 = Math.abs((i6 / 60) % 60);
        int abs3 = Math.abs(i6 % 60);
        int length = sb.length();
        sb.append(i6 < 0 ? "-" : "+");
        if (this.f10609b < 11 || abs >= 10) {
            a(false, abs, sb);
        } else {
            sb.append((char) (abs + 48));
        }
        int i7 = this.f10610c;
        if ((i7 >= 3 && i7 <= 8) || ((i7 >= 9 && abs3 > 0) || (i7 >= 1 && abs2 > 0))) {
            a(i7 > 0 && i7 % 2 == 0, abs2, sb);
            abs += abs2;
            if (i7 == 7 || i7 == 8 || (i7 >= 5 && abs3 > 0)) {
                if (i7 > 0 && i7 % 2 == 0) {
                    z3 = true;
                }
                a(z3, abs3, sb);
                abs += abs3;
            }
        }
        if (abs == 0) {
            sb.setLength(length);
            sb.append(str);
        }
        return true;
    }

    public static void a(boolean z3, int i6, StringBuilder sb) {
        sb.append(z3 ? ":" : "");
        sb.append((char) ((i6 / 10) + 48));
        sb.append((char) ((i6 % 10) + 48));
    }

    @Override // j$.time.format.e
    public final int A(p pVar, CharSequence charSequence, int i6) {
        CharSequence charSequence2;
        int i7;
        int i8;
        int i9;
        int i10;
        int length = charSequence.length();
        int length2 = this.f10608a.length();
        if (length2 == 0) {
            if (i6 == length) {
                return pVar.f(j$.time.temporal.a.OFFSET_SECONDS, 0L, i6, i6);
            }
            charSequence2 = charSequence;
        } else {
            if (i6 == length) {
                return ~i6;
            }
            charSequence2 = charSequence;
            if (pVar.g(charSequence2, i6, this.f10608a, 0, length2)) {
                return pVar.f(j$.time.temporal.a.OFFSET_SECONDS, 0L, i6, i6 + length2);
            }
        }
        char charAt = charSequence.charAt(i6);
        if (charAt == '+' || charAt == '-') {
            int i11 = charAt == '-' ? -1 : 1;
            int i12 = this.f10610c;
            boolean z3 = i12 > 0 && i12 % 2 == 0;
            int i13 = this.f10609b;
            boolean z4 = i13 < 11;
            int[] iArr = new int[4];
            iArr[0] = i6 + 1;
            if (!pVar.f10630c) {
                if (z4) {
                    if (z3 || (i13 == 0 && length > (i10 = i6 + 3) && charSequence2.charAt(i10) == ':')) {
                        i13 = 10;
                        z3 = true;
                    } else {
                        i13 = 9;
                    }
                } else if (z3 || (i13 == 11 && length > (i9 = i6 + 3) && (charSequence2.charAt(i6 + 2) == ':' || charSequence2.charAt(i9) == ':'))) {
                    i13 = 21;
                    z3 = true;
                } else {
                    i13 = 20;
                }
            }
            switch (i13) {
                case 0:
                case 11:
                    c(charSequence2, z4, iArr);
                    break;
                case 1:
                case 2:
                case 13:
                    c(charSequence2, z4, iArr);
                    d(charSequence2, z3, false, iArr);
                    break;
                case 3:
                case 4:
                case 15:
                    c(charSequence2, z4, iArr);
                    d(charSequence2, z3, true, iArr);
                    break;
                case 5:
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                case 17:
                    c(charSequence2, z4, iArr);
                    d(charSequence2, z3, true, iArr);
                    b(charSequence2, z3, 3, iArr);
                    break;
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                case 8:
                case 19:
                    c(charSequence2, z4, iArr);
                    d(charSequence2, z3, true, iArr);
                    if (!b(charSequence2, z3, 3, iArr)) {
                        iArr[0] = ~iArr[0];
                        break;
                    }
                    break;
                case 9:
                case 10:
                case 21:
                    c(charSequence2, z4, iArr);
                    if (b(charSequence2, z3, 2, iArr)) {
                        b(charSequence2, z3, 3, iArr);
                        break;
                    }
                    break;
                case 12:
                    e(charSequence2, 1, 4, iArr);
                    break;
                case 14:
                    e(charSequence2, 3, 4, iArr);
                    break;
                case RecognitionOptions.DATA_MATRIX /* 16 */:
                    e(charSequence2, 3, 6, iArr);
                    break;
                case 18:
                    e(charSequence2, 5, 6, iArr);
                    break;
                case 20:
                    e(charSequence2, 1, 6, iArr);
                    break;
            }
            int i14 = iArr[0];
            if (i14 > 0) {
                int i15 = iArr[1];
                if (i15 > 23 || (i7 = iArr[2]) > 59 || (i8 = iArr[3]) > 59) {
                    throw new RuntimeException("Value out of range: Hour[0-23], Minute[0-59], Second[0-59]");
                }
                return pVar.f(j$.time.temporal.a.OFFSET_SECONDS, ((i7 * 60) + (i15 * 3600) + i8) * i11, i6, i14);
            }
        }
        return length2 == 0 ? pVar.f(j$.time.temporal.a.OFFSET_SECONDS, 0L, i6, i6) : ~i6;
    }

    public static void c(CharSequence charSequence, boolean z3, int[] iArr) {
        if (z3) {
            if (b(charSequence, false, 1, iArr)) {
                return;
            }
            iArr[0] = ~iArr[0];
            return;
        }
        e(charSequence, 1, 2, iArr);
    }

    public static void d(CharSequence charSequence, boolean z3, boolean z4, int[] iArr) {
        if (b(charSequence, z3, 2, iArr) || !z4) {
            return;
        }
        iArr[0] = ~iArr[0];
    }

    public static boolean b(CharSequence charSequence, boolean z3, int i6, int[] iArr) {
        int i7 = iArr[0];
        if (i7 < 0) {
            return true;
        }
        if (z3 && i6 != 1) {
            int i8 = i7 + 1;
            if (i8 <= charSequence.length() && charSequence.charAt(i7) == ':') {
                i7 = i8;
            }
            return false;
        }
        int i9 = i7 + 2;
        if (i9 <= charSequence.length()) {
            int i10 = i7 + 1;
            char charAt = charSequence.charAt(i7);
            char charAt2 = charSequence.charAt(i10);
            if (charAt >= '0' && charAt <= '9' && charAt2 >= '0' && charAt2 <= '9') {
                int i11 = (charAt2 - '0') + ((charAt - '0') * 10);
                if (i11 >= 0 && i11 <= 59) {
                    iArr[i6] = i11;
                    iArr[0] = i9;
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        r12[0] = ~r12[0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void e(CharSequence charSequence, int i6, int i7, int[] iArr) {
        int i8;
        char charAt;
        int i9 = iArr[0];
        char[] cArr = new char[i7];
        int i10 = 0;
        int i11 = 0;
        while (i10 < i7 && (i8 = i9 + 1) <= charSequence.length() && (charAt = charSequence.charAt(i9)) >= '0' && charAt <= '9') {
            cArr[i10] = charAt;
            i11++;
            i10++;
            i9 = i8;
        }
        switch (i11) {
            case 1:
                iArr[1] = cArr[0] - '0';
                break;
            case 2:
                iArr[1] = (cArr[1] - '0') + ((cArr[0] - '0') * 10);
                break;
            case 3:
                iArr[1] = cArr[0] - '0';
                iArr[2] = (cArr[2] - '0') + ((cArr[1] - '0') * 10);
                break;
            case 4:
                iArr[1] = (cArr[1] - '0') + ((cArr[0] - '0') * 10);
                iArr[2] = (cArr[3] - '0') + ((cArr[2] - '0') * 10);
                break;
            case 5:
                iArr[1] = cArr[0] - '0';
                iArr[2] = (cArr[2] - '0') + ((cArr[1] - '0') * 10);
                iArr[3] = (cArr[4] - '0') + ((cArr[3] - '0') * 10);
                break;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                iArr[1] = (cArr[1] - '0') + ((cArr[0] - '0') * 10);
                iArr[2] = (cArr[3] - '0') + ((cArr[2] - '0') * 10);
                iArr[3] = (cArr[5] - '0') + ((cArr[4] - '0') * 10);
                break;
        }
        iArr[0] = i9;
    }

    public final String toString() {
        String replace = this.f10608a.replace("'", "''");
        return "Offset(" + f10605d[this.f10609b] + ",'" + replace + "')";
    }
}
