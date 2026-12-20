package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class P0 extends N0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f17626a;

    static {
        String property;
        try {
            property = System.getProperty("line.separator");
            if (!property.matches("\\n|\\r(?:\\n)?")) {
                property = "\n";
            }
        } catch (SecurityException unused) {
        }
        f17626a = property;
    }

    public static int d(int i10, String str) {
        while (i10 < str.length()) {
            int i11 = i10 + 1;
            if (str.charAt(i10) != '%') {
                i10 = i11;
            } else {
                if (i11 >= str.length()) {
                    throw O0.c(i10, "trailing unquoted '%' character", str);
                }
                char cCharAt = str.charAt(i11);
                if (cCharAt != '%' && cCharAt != 'n') {
                    return i10;
                }
                i10 += 2;
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x009a  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b7 A[LOOP:2: B:42:0x0094->B:47:0x00b7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ba A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.N0
    public final void a(A a10) {
        int i10;
        char cCharAt;
        int i11;
        int i12;
        int i13;
        int i14;
        String str = a10.f17557a.f18018b;
        int iD = d(0, str);
        int i15 = 0;
        int i16 = -1;
        while (iD >= 0) {
            int i17 = iD + 1;
            int i18 = i17;
            int i19 = 0;
            while (true) {
                if (i18 >= str.length()) {
                    throw O0.c(iD, "unterminated parameter", str);
                }
                i10 = i18 + 1;
                cCharAt = str.charAt(i18);
                char c10 = (char) (cCharAt - '0');
                if (c10 < '\n') {
                    i19 = (i19 * 10) + c10;
                    if (i19 >= 1000000) {
                        throw O0.a(iD, i10, "index too large", str);
                    }
                    i18 = i10;
                }
            }
            if (cCharAt != '$') {
                if (cCharAt != '<') {
                    i11 = i15;
                    i15++;
                    i12 = i17;
                } else {
                    if (i16 == -1) {
                        throw O0.a(iD, i10, "invalid relative parameter", str);
                    }
                    if (i10 == str.length()) {
                        throw O0.c(iD, "unterminated parameter", str);
                    }
                    i13 = i18 + 2;
                    str.charAt(i10);
                    i11 = i16;
                }
                i14 = i10 - 1;
                while (true) {
                    if (i14 < str.length()) {
                        throw O0.c(iD, "unterminated parameter", str);
                    }
                    if (((char) ((str.charAt(i14) & (-33)) - 65)) < 26) {
                        break;
                    } else {
                        i14++;
                    }
                }
                iD = d(c(a10, i11, str, iD, i12, i14), str);
                i15 = i15;
                i16 = i11;
            } else {
                if (i18 - i17 == 0) {
                    throw O0.a(iD, i10, "missing index", str);
                }
                if (str.charAt(i17) == '0') {
                    throw O0.a(iD, i10, "index has leading zero", str);
                }
                int i20 = i19 - 1;
                if (i10 == str.length()) {
                    throw O0.c(iD, "unterminated parameter", str);
                }
                i13 = i18 + 2;
                str.charAt(i10);
                i11 = i20;
            }
            i12 = i10;
            i10 = i13;
            i14 = i10 - 1;
            while (true) {
                if (i14 < str.length()) {
                    throw O0.c(iD, "unterminated parameter", str);
                }
                if (((char) ((str.charAt(i14) & (-33)) - 65)) < 26) {
                    break;
                } else {
                    i14++;
                }
            }
            iD = d(c(a10, i11, str, iD, i12, i14), str);
            i15 = i15;
            i16 = i11;
        }
    }

    @Override // com.google.android.gms.internal.measurement.N0
    public final void b(int i10, int i11, String str, StringBuilder sb2) {
        int i12 = i10;
        while (i10 < i11) {
            int i13 = i10 + 1;
            if (str.charAt(i10) == '%') {
                if (i13 == i11) {
                    break;
                }
                char cCharAt = str.charAt(i13);
                if (cCharAt == '%') {
                    sb2.append((CharSequence) str, i12, i13);
                } else if (cCharAt == 'n') {
                    sb2.append((CharSequence) str, i12, i10);
                    sb2.append(f17626a);
                }
                i12 = i10 + 2;
                i10 = i12;
            }
            i10 = i13;
        }
        if (i12 < i11) {
            sb2.append((CharSequence) str, i12, i11);
        }
    }

    public abstract int c(A a10, int i10, String str, int i11, int i12, int i13);
}
