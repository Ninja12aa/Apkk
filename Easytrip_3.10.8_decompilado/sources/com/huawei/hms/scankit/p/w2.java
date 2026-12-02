package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.p.b8;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* compiled from: Encoder.java */
/* loaded from: classes5.dex */
public final class w2 {
    private static final int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Encoder.java */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[u4.values().length];
            a = iArr;
            try {
                iArr[u4.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[u4.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[u4.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[u4.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private static int a(c0 c0Var) {
        return r4.a(c0Var) + r4.b(c0Var) + r4.c(c0Var) + r4.d(c0Var);
    }

    static void b(CharSequence charSequence, r rVar) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int charAt = charSequence.charAt(i) - '0';
            int i2 = i + 2;
            if (i2 < length) {
                rVar.a((charAt * 100) + ((charSequence.charAt(i + 1) - '0') * 10) + (charSequence.charAt(i2) - '0'), 10);
                i += 3;
            } else {
                i++;
                if (i < length) {
                    rVar.a((charAt * 10) + (charSequence.charAt(i) - '0'), 7);
                    i = i2;
                } else {
                    rVar.a(charAt, 4);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static h6 a(String str, b3 b3Var, Map<u2, ?> map) throws WriterException {
        String str2;
        b8 a2;
        o0 a3;
        boolean z = map != null && map.containsKey(u2.CHARACTER_SET);
        if (!z) {
            str2 = "ISO-8859-1";
        } else {
            str2 = map.get(u2.CHARACTER_SET).toString();
        }
        u4 a4 = a(str, str2);
        r rVar = new r();
        u4 u4Var = u4.BYTE;
        if (a4 == u4Var && z && (a3 = o0.a(str2)) != null) {
            a(a3, rVar);
        }
        if (map != null && map.containsKey(u2.GS1_FORMAT) && Boolean.valueOf(map.get(u2.GS1_FORMAT).toString()).booleanValue()) {
            a(u4.FNC1_FIRST_POSITION, rVar);
        }
        a(a4, rVar);
        r rVar2 = new r();
        a(str, a4, rVar2, str2);
        if (map != null) {
            u2 u2Var = u2.QR_VERSION;
            if (map.containsKey(u2Var)) {
                a2 = b8.c(Integer.parseInt(map.get(u2Var).toString()));
                if (!a(a(a4, rVar, rVar2, a2), a2, b3Var)) {
                    throw new WriterException("Data too big for requested version");
                }
                r rVar3 = new r();
                rVar3.a(rVar);
                a(a4 != u4Var ? rVar2.f() : str.length(), a2, a4, rVar3);
                rVar3.a(rVar2);
                b8.b a5 = a2.a(b3Var);
                int e = a2.e() - a5.d();
                a(e, rVar3);
                r a6 = a(rVar3, a2.e(), e, a5.c());
                h6 h6Var = new h6();
                h6Var.a(b3Var);
                h6Var.a(a4);
                h6Var.a(a2);
                int d = a2.d();
                c0 c0Var = new c0(d, d);
                int a7 = a(a6, b3Var, a2, c0Var);
                h6Var.b(a7);
                t4.a(a6, b3Var, a2, a7, c0Var);
                h6Var.a(c0Var);
                return h6Var;
            }
        }
        a2 = a(b3Var, a4, rVar, rVar2);
        r rVar32 = new r();
        rVar32.a(rVar);
        a(a4 != u4Var ? rVar2.f() : str.length(), a2, a4, rVar32);
        rVar32.a(rVar2);
        b8.b a52 = a2.a(b3Var);
        int e2 = a2.e() - a52.d();
        a(e2, rVar32);
        r a62 = a(rVar32, a2.e(), e2, a52.c());
        h6 h6Var2 = new h6();
        h6Var2.a(b3Var);
        h6Var2.a(a4);
        h6Var2.a(a2);
        int d2 = a2.d();
        c0 c0Var2 = new c0(d2, d2);
        int a72 = a(a62, b3Var, a2, c0Var2);
        h6Var2.b(a72);
        t4.a(a62, b3Var, a2, a72, c0Var2);
        h6Var2.a(c0Var2);
        return h6Var2;
    }

    private static b8 a(b3 b3Var, u4 u4Var, r rVar, r rVar2) throws WriterException {
        return a(a(u4Var, rVar, rVar2, a(a(u4Var, rVar, rVar2, b8.c(1)), b3Var)), b3Var);
    }

    private static int a(u4 u4Var, r rVar, r rVar2, b8 b8Var) {
        return rVar.e() + u4Var.a(b8Var) + rVar2.e();
    }

    static int a(int i) {
        int[] iArr = a;
        if (i < iArr.length) {
            return iArr[i];
        }
        return -1;
    }

    private static u4 a(String str, String str2) {
        if ("Shift_JIS".equals(str2) && a(str)) {
            return u4.KANJI;
        }
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt >= '0' && charAt <= '9') {
                z2 = true;
            } else {
                if (a(charAt) == -1) {
                    return u4.BYTE;
                }
                z = true;
            }
        }
        if (z) {
            return u4.ALPHANUMERIC;
        }
        if (z2) {
            return u4.NUMERIC;
        }
        return u4.BYTE;
    }

    private static boolean a(String str) {
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            if (length % 2 != 0) {
                return false;
            }
            for (int i = 0; i < length; i += 2) {
                int i2 = bytes[i] & 255;
                if ((i2 < 129 || i2 > 159) && (i2 < 224 || i2 > 235)) {
                    return false;
                }
            }
            return true;
        } catch (UnsupportedEncodingException unused) {
            return false;
        }
    }

    private static int a(r rVar, b3 b3Var, b8 b8Var, c0 c0Var) throws WriterException {
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < 8; i3++) {
            t4.a(rVar, b3Var, b8Var, i3, c0Var);
            int a2 = a(c0Var);
            if (a2 < i) {
                i2 = i3;
                i = a2;
            }
        }
        return i2;
    }

    private static b8 a(int i, b3 b3Var) throws WriterException {
        for (int i2 = 1; i2 <= 40; i2++) {
            b8 c = b8.c(i2);
            if (a(i, c, b3Var)) {
                return c;
            }
        }
        throw new WriterException("Data too big");
    }

    private static boolean a(int i, b8 b8Var, b3 b3Var) {
        return b8Var.e() - b8Var.a(b3Var).d() >= (i + 7) / 8;
    }

    static void a(int i, r rVar) throws WriterException {
        int i2 = i * 8;
        if (rVar.e() <= i2) {
            for (int i3 = 0; i3 < 4 && rVar.e() < i2; i3++) {
                rVar.a(false);
            }
            int e = rVar.e() & 7;
            if (e > 0) {
                while (e < 8) {
                    rVar.a(false);
                    e++;
                }
            }
            int f = i - rVar.f();
            for (int i4 = 0; i4 < f; i4++) {
                rVar.a((i4 & 1) == 0 ? 236 : 17, 8);
            }
            if (rVar.e() != i2) {
                throw new WriterException("Bits size does not equal capacity");
            }
            return;
        }
        throw new WriterException("data bits cannot fit in the QR Code" + rVar.e() + " > " + i2);
    }

    static void a(int i, int i2, int i3, int i4, int[] iArr, int[] iArr2) throws WriterException {
        if (i4 < i3) {
            int i5 = i % i3;
            int i6 = i3 - i5;
            int i7 = i / i3;
            int i8 = i7 + 1;
            int i9 = i2 / i3;
            int i10 = i9 + 1;
            int i11 = i7 - i9;
            int i12 = i8 - i10;
            if (i11 != i12) {
                throw new WriterException("EC bytes mismatch");
            }
            if (i3 != i6 + i5) {
                throw new WriterException("RS blocks mismatch");
            }
            if (i != ((i9 + i11) * i6) + ((i10 + i12) * i5)) {
                throw new WriterException("Total bytes mismatch");
            }
            if (i4 < i6) {
                iArr[0] = i9;
                iArr2[0] = i11;
                return;
            } else {
                iArr[0] = i10;
                iArr2[0] = i12;
                return;
            }
        }
        throw new WriterException("Block ID too large");
    }

    static r a(r rVar, int i, int i2, int i3) throws WriterException {
        if (rVar.f() == i2) {
            ArrayList arrayList = new ArrayList(i3);
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i3; i7++) {
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                a(i, i2, i3, i7, iArr, iArr2);
                int i8 = iArr[0];
                byte[] bArr = new byte[i8];
                rVar.a(i4 * 8, bArr, 0, i8);
                byte[] a2 = a(bArr, iArr2[0]);
                arrayList.add(new y(bArr, a2));
                i6 = Math.max(i6, i8);
                i5 = Math.max(i5, a2.length);
                i4 += iArr[0];
            }
            if (i2 == i4) {
                r rVar2 = new r();
                for (int i9 = 0; i9 < i6; i9++) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        byte[] a3 = ((y) it.next()).a();
                        if (i9 < a3.length) {
                            rVar2.a(a3[i9], 8);
                        }
                    }
                }
                for (int i10 = 0; i10 < i5; i10++) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        byte[] b = ((y) it2.next()).b();
                        if (i10 < b.length) {
                            rVar2.a(b[i10], 8);
                        }
                    }
                }
                if (i == rVar2.f()) {
                    return rVar2;
                }
                throw new WriterException("Interleaving error: " + i + " and " + rVar2.f() + " differ.");
            }
            throw new WriterException("Data bytes does not match offset");
        }
        throw new WriterException("Number of bits and data bytes does not match");
    }

    static byte[] a(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length + i];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        new q6(o3.l).a(iArr, i);
        byte[] bArr2 = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr2[i3] = (byte) iArr[length + i3];
        }
        return bArr2;
    }

    static void a(u4 u4Var, r rVar) {
        rVar.a(u4Var.a(), 4);
    }

    static void a(int i, b8 b8Var, u4 u4Var, r rVar) throws WriterException {
        int a2 = u4Var.a(b8Var);
        int i2 = 1 << a2;
        if (i < i2) {
            rVar.a(i, a2);
            return;
        }
        throw new WriterException(i + " is bigger than " + (i2 - 1));
    }

    static void a(String str, u4 u4Var, r rVar, String str2) throws WriterException {
        int i = a.a[u4Var.ordinal()];
        if (i == 1) {
            b(str, rVar);
            return;
        }
        if (i == 2) {
            a((CharSequence) str, rVar);
            return;
        }
        if (i == 3) {
            a(str, rVar, str2);
        } else {
            if (i != 4) {
                throw new WriterException("Invalid mode: " + u4Var);
            }
            a(str, rVar);
        }
    }

    static void a(CharSequence charSequence, r rVar) throws WriterException {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int a2 = a(charSequence.charAt(i));
            if (a2 == -1) {
                throw new WriterException();
            }
            int i2 = i + 1;
            if (i2 < length) {
                int a3 = a(charSequence.charAt(i2));
                if (a3 != -1) {
                    rVar.a((a2 * 45) + a3, 11);
                    i += 2;
                } else {
                    throw new WriterException();
                }
            } else {
                rVar.a(a2, 6);
                i = i2;
            }
        }
    }

    static void a(String str, r rVar, String str2) throws WriterException {
        try {
            for (byte b : str.getBytes(str2)) {
                rVar.a(b, 8);
            }
        } catch (UnsupportedEncodingException e) {
            throw new WriterException(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0035 A[LOOP:0: B:4:0x0008->B:11:0x0035, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0044 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void a(String str, r rVar) throws WriterException {
        int i;
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            for (int i2 = 0; i2 < length; i2 += 2) {
                int i3 = ((bytes[i2] & 255) << 8) | (bytes[i2 + 1] & 255);
                int i4 = 33088;
                if (i3 < 33088 || i3 > 40956) {
                    if (i3 < 57408 || i3 > 60351) {
                        i = -1;
                        if (i == -1) {
                            rVar.a(((i >> 8) * 192) + (i & 255), 13);
                        } else {
                            throw new WriterException("Invalid byte sequence");
                        }
                    } else {
                        i4 = 49472;
                    }
                }
                i = i3 - i4;
                if (i == -1) {
                }
            }
        } catch (UnsupportedEncodingException e) {
            throw new WriterException(e);
        }
    }

    private static void a(o0 o0Var, r rVar) {
        rVar.a(u4.ECI.a(), 4);
        rVar.a(o0Var.a(), 8);
    }
}
