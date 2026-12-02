package com.huawei.hms.scankit.p;

import com.google.zxing.common.StringUtils;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* compiled from: DecodedBitStreamParser.java */
/* loaded from: classes5.dex */
final class p1 {
    private static final char[] a = "0123456789abcdefghijklmnopqrstuvwxyz !-./:=?T".toCharArray();
    private static final char[] b = "0123456789ABCDEF".toCharArray();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DecodedBitStreamParser.java */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[v4.values().length];
            a = iArr;
            try {
                iArr[v4.TERMINATOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[v4.FNC1_FIRST_POSITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[v4.FNC1_SECOND_POSITION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[v4.STRUCTURED_APPEND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[v4.ECI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[v4.HANZI.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[v4.NUMERIC.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[v4.ALPHANUMERIC.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[v4.HEXADECIMAL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[v4.HEXABYTE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[v4.BYTE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[v4.KANJI.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0035. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0099 A[LOOP:0: B:2:0x001b->B:13:0x0099, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0078 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static w1 a(byte[] bArr, a8 a8Var, c3 c3Var, Map<l1, ?> map) throws com.huawei.hms.scankit.p.a {
        v4 a2;
        int i;
        int i2;
        boolean z;
        w wVar = new w(bArr);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(1);
        int i3 = -1;
        o0 o0Var = null;
        boolean z2 = false;
        int i4 = -1;
        while (true) {
            try {
                if (wVar.a() < 4) {
                    a2 = v4.TERMINATOR;
                } else {
                    a2 = v4.a(wVar.a(4));
                }
                switch (a.a[a2.ordinal()]) {
                    case 1:
                        int i5 = i4;
                        i2 = i3;
                        z = z2;
                        i = i5;
                        if (a2 != v4.TERMINATOR) {
                            return new w1(bArr, sb.toString(), arrayList.isEmpty() ? null : arrayList, c3Var == null ? null : c3Var.toString(), i2, i);
                        }
                        int i6 = i;
                        z2 = z;
                        i3 = i2;
                        i4 = i6;
                    case 2:
                    case 3:
                        i = i4;
                        i2 = i3;
                        z = true;
                        if (a2 != v4.TERMINATOR) {
                        }
                        break;
                    case 4:
                        if (wVar.a() >= 16) {
                            i2 = wVar.a(8);
                            boolean z3 = z2;
                            i = wVar.a(8);
                            z = z3;
                            if (a2 != v4.TERMINATOR) {
                            }
                        } else {
                            throw com.huawei.hms.scankit.p.a.a();
                        }
                        break;
                    case 5:
                        o0Var = a(wVar);
                        int i52 = i4;
                        i2 = i3;
                        z = z2;
                        i = i52;
                        if (a2 != v4.TERMINATOR) {
                        }
                        break;
                    case 6:
                        a(a8Var, wVar, sb, a2);
                        int i522 = i4;
                        i2 = i3;
                        z = z2;
                        i = i522;
                        if (a2 != v4.TERMINATOR) {
                        }
                        break;
                    default:
                        a(a(a8Var, map, wVar, sb), arrayList, o0Var, z2, a2);
                        int i5222 = i4;
                        i2 = i3;
                        z = z2;
                        i = i5222;
                        if (a2 != v4.TERMINATOR) {
                        }
                        break;
                }
            } catch (IllegalArgumentException unused) {
                throw com.huawei.hms.scankit.p.a.a();
            }
        }
    }

    private static void b(w wVar, StringBuilder sb, int i) throws com.huawei.hms.scankit.p.a {
        if (i * 13 <= wVar.a()) {
            byte[] bArr = new byte[i * 2];
            int i2 = 0;
            while (i > 0) {
                int a2 = wVar.a(13);
                int i3 = (a2 % 192) | ((a2 / 192) << 8);
                int i4 = i3 + (i3 < 7936 ? 33088 : 49472);
                bArr[i2] = (byte) (i4 >> 8);
                bArr[i2 + 1] = (byte) i4;
                i2 += 2;
                i--;
            }
            try {
                sb.append(new String(bArr, StringUtils.SHIFT_JIS));
                return;
            } catch (UnsupportedEncodingException unused) {
                throw com.huawei.hms.scankit.p.a.a();
            }
        }
        throw com.huawei.hms.scankit.p.a.a();
    }

    private static void c(w wVar, StringBuilder sb, int i, boolean z) throws com.huawei.hms.scankit.p.a {
        while (i > 1) {
            if (wVar.a() >= 8) {
                int a2 = wVar.a(8);
                sb.append(b(a2 / 16));
                sb.append(b(a2 % 16));
                i -= 2;
            } else {
                throw com.huawei.hms.scankit.p.a.a();
            }
        }
        if (i == 1) {
            if (wVar.a() >= 4) {
                sb.append(b(wVar.a(4)));
            } else {
                throw com.huawei.hms.scankit.p.a.a();
            }
        }
        if (z) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i2 = length + 1;
                        if (sb.charAt(i2) == '%') {
                            sb.deleteCharAt(i2);
                        }
                    }
                    sb.setCharAt(length, (char) 29);
                }
            }
        }
    }

    private static char b(int i) throws com.huawei.hms.scankit.p.a {
        char[] cArr = b;
        if (i < cArr.length) {
            return cArr[i];
        }
        throw com.huawei.hms.scankit.p.a.a();
    }

    private static void b(w wVar, StringBuilder sb, int i, boolean z) throws com.huawei.hms.scankit.p.a {
        while (i > 1) {
            if (wVar.a() >= 8) {
                int a2 = wVar.a(8);
                sb.append(b(a2 / 16));
                sb.append(b(a2 % 16));
                i -= 2;
            } else {
                throw com.huawei.hms.scankit.p.a.a();
            }
        }
        if (i == 1) {
            if (wVar.a() >= 4) {
                sb.append(b(wVar.a(4)));
            } else {
                throw com.huawei.hms.scankit.p.a.a();
            }
        }
        if (z) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i2 = length + 1;
                        if (sb.charAt(i2) == '%') {
                            sb.deleteCharAt(i2);
                        }
                    }
                    sb.setCharAt(length, (char) 29);
                }
            }
        }
    }

    private static void c(w wVar, StringBuilder sb, int i) throws com.huawei.hms.scankit.p.a {
        while (i >= 3) {
            if (wVar.a() >= 10) {
                int a2 = wVar.a(10);
                if (a2 < 1000) {
                    sb.append(a(a2 / 100));
                    sb.append(a((a2 / 10) % 10));
                    sb.append(a(a2 % 10));
                    i -= 3;
                } else {
                    throw com.huawei.hms.scankit.p.a.a();
                }
            } else {
                throw com.huawei.hms.scankit.p.a.a();
            }
        }
        if (i == 2) {
            if (wVar.a() >= 7) {
                int a3 = wVar.a(7);
                if (a3 < 100) {
                    sb.append(a(a3 / 10));
                    sb.append(a(a3 % 10));
                    return;
                }
                throw com.huawei.hms.scankit.p.a.a();
            }
            throw com.huawei.hms.scankit.p.a.a();
        }
        if (i == 1) {
            if (wVar.a() >= 4) {
                int a4 = wVar.a(4);
                if (a4 < 10) {
                    sb.append(a(a4));
                    return;
                }
                throw com.huawei.hms.scankit.p.a.a();
            }
            throw com.huawei.hms.scankit.p.a.a();
        }
    }

    private static int b(w wVar) throws com.huawei.hms.scankit.p.a {
        int a2 = wVar.a(8);
        if ((a2 & 128) == 0) {
            return a2 & 127;
        }
        if ((a2 & 192) == 128) {
            return wVar.a(8) | ((a2 & 63) << 8);
        }
        if ((a2 & 224) == 192) {
            return wVar.a(16) | ((a2 & 31) << 16);
        }
        throw com.huawei.hms.scankit.p.a.a();
    }

    private static z0 a(a8 a8Var, Map<l1, ?> map, w wVar, StringBuilder sb) {
        return new z0(a8Var, map, wVar, sb);
    }

    private static void a(z0 z0Var, List<byte[]> list, o0 o0Var, boolean z, v4 v4Var) throws com.huawei.hms.scankit.p.a {
        a(new h7(z0Var.b, z0Var.c, z0Var.d, list), o0Var, z, v4Var, z0Var.c.a(v4Var.a(z0Var.a)));
    }

    private static o0 a(w wVar) throws com.huawei.hms.scankit.p.a {
        o0 a2 = o0.a(b(wVar));
        a(a2);
        return a2;
    }

    private static void a(o0 o0Var) throws com.huawei.hms.scankit.p.a {
        if (o0Var == null) {
            throw com.huawei.hms.scankit.p.a.a();
        }
    }

    private static void a(a8 a8Var, w wVar, StringBuilder sb, v4 v4Var) throws com.huawei.hms.scankit.p.a {
        int a2 = wVar.a(4);
        int a3 = wVar.a(v4Var.a(a8Var));
        if (a2 == 1) {
            a(wVar, sb, a3);
        }
    }

    private static void a(h7 h7Var, o0 o0Var, boolean z, v4 v4Var, int i) throws com.huawei.hms.scankit.p.a {
        switch (a.a[v4Var.ordinal()]) {
            case 7:
                c(h7Var.b, h7Var.c, i);
                return;
            case 8:
                a(h7Var.b, h7Var.c, i, z);
                return;
            case 9:
                c(h7Var.b, h7Var.c, i, z);
                return;
            case 10:
                b(h7Var.b, h7Var.c, i, z);
                return;
            case 11:
                a(new b0(h7Var.b, h7Var.c), i, o0Var, h7Var.d, h7Var.a);
                return;
            case 12:
                b(h7Var.b, h7Var.c, i);
                return;
            default:
                throw com.huawei.hms.scankit.p.a.a();
        }
    }

    private static void a(w wVar, StringBuilder sb, int i) throws com.huawei.hms.scankit.p.a {
        if (i * 13 <= wVar.a()) {
            byte[] bArr = new byte[i * 2];
            int i2 = 0;
            while (i > 0) {
                int a2 = wVar.a(13);
                int i3 = (a2 % 96) | ((a2 / 96) << 8);
                int i4 = i3 + (i3 < 2560 ? 41377 : 42657);
                bArr[i2] = (byte) ((i4 >> 8) & 255);
                bArr[i2 + 1] = (byte) (i4 & 255);
                i2 += 2;
                i--;
            }
            try {
                sb.append(new String(bArr, StringUtils.GB2312));
                return;
            } catch (UnsupportedEncodingException unused) {
                throw com.huawei.hms.scankit.p.a.a();
            }
        }
        throw com.huawei.hms.scankit.p.a.a();
    }

    private static void a(b0 b0Var, int i, o0 o0Var, Collection<byte[]> collection, Map<l1, ?> map) throws com.huawei.hms.scankit.p.a {
        String name;
        if (i * 8 <= b0Var.a.a()) {
            byte[] bArr = new byte[i];
            for (int i2 = 0; i2 < i; i2++) {
                bArr[i2] = (byte) b0Var.a.a(8);
            }
            if (o0Var == null) {
                name = c7.a(bArr, map);
            } else {
                name = o0Var.name();
            }
            try {
                b0Var.b.append(new String(bArr, name));
                collection.add(bArr);
                return;
            } catch (UnsupportedEncodingException unused) {
                throw com.huawei.hms.scankit.p.a.a();
            }
        }
        throw com.huawei.hms.scankit.p.a.a();
    }

    private static char a(int i) throws com.huawei.hms.scankit.p.a {
        char[] cArr = a;
        if (i < cArr.length) {
            return cArr[i];
        }
        throw com.huawei.hms.scankit.p.a.a();
    }

    private static void a(w wVar, StringBuilder sb, int i, boolean z) throws com.huawei.hms.scankit.p.a {
        while (i > 1) {
            if (wVar.a() >= 11) {
                int a2 = wVar.a(11);
                sb.append(a(a2 / 45));
                sb.append(a(a2 % 45));
                i -= 2;
            } else {
                throw com.huawei.hms.scankit.p.a.a();
            }
        }
        if (i == 1) {
            if (wVar.a() >= 6) {
                sb.append(a(wVar.a(6)));
            } else {
                throw com.huawei.hms.scankit.p.a.a();
            }
        }
        if (z) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i2 = length + 1;
                        if (sb.charAt(i2) == '%') {
                            sb.deleteCharAt(i2);
                        }
                    }
                    sb.setCharAt(length, (char) 29);
                }
            }
        }
    }
}
