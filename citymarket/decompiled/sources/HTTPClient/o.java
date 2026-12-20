package HTTPClient;

import com.google.common.base.Ascii;
import com.google.common.net.HttpHeaders;
import com.google.common.primitives.SignedBytes;
import com.google.common.primitives.UnsignedBytes;
import com.medallia.digital.mobilesdk.j3;
import com.medallia.digital.mobilesdk.o2;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.util.StringTokenizer;
import java.util.Vector;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes.dex */
public class o implements b {

    /* renamed from: c, reason: collision with root package name */
    private static byte[] f195c = null;

    /* renamed from: e, reason: collision with root package name */
    private static d f197e = null;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f198f = false;

    /* renamed from: a, reason: collision with root package name */
    private static final byte[] f193a = new byte[0];

    /* renamed from: b, reason: collision with root package name */
    private static final byte[] f194b = new byte[24];

    /* renamed from: g, reason: collision with root package name */
    private static n f199g = new n(false);

    /* renamed from: d, reason: collision with root package name */
    private static boolean f196d = true;

    private static final h0[] A(h0[] h0VarArr, String str, String str2) {
        int n10 = n(h0VarArr, str);
        if (n10 == -1) {
            n10 = h0VarArr.length;
            h0VarArr = b1.u(h0VarArr, h0VarArr.length + 1);
        }
        h0VarArr[n10] = new h0(str, str2);
        return h0VarArr;
    }

    private static int[] B(byte[] bArr, int i10) {
        int[] iArr = new int[32];
        int i11 = i10 + 1;
        int i12 = i10 + 2;
        int i13 = i10 + 3;
        int i14 = i10 + 4;
        int i15 = i10 + 5;
        int i16 = i10 + 6;
        byte[] bArr2 = {bArr[i10], (byte) ((bArr[i10] << 7) | ((bArr[i11] & UnsignedBytes.MAX_VALUE) >> 1)), (byte) ((bArr[i11] << 6) | ((bArr[i12] & UnsignedBytes.MAX_VALUE) >> 2)), (byte) ((bArr[i12] << 5) | ((bArr[i13] & UnsignedBytes.MAX_VALUE) >> 3)), (byte) ((bArr[i13] << 4) | ((bArr[i14] & UnsignedBytes.MAX_VALUE) >> 4)), (byte) ((bArr[i14] << 3) | ((bArr[i15] & UnsignedBytes.MAX_VALUE) >> 5)), (byte) ((bArr[i15] << 2) | ((bArr[i16] & UnsignedBytes.MAX_VALUE) >> 6)), (byte) (bArr[i16] << 1)};
        f199g.h(bArr2);
        f199g.g(bArr2, iArr);
        return iArr;
    }

    private static String[] C(String str, String str2) {
        if (str == null) {
            return new String[0];
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, str2);
        int countTokens = stringTokenizer.countTokens();
        String[] strArr = new String[countTokens];
        for (int i10 = 0; i10 < countTokens; i10++) {
            strArr[i10] = stringTokenizer.nextToken().trim();
        }
        return strArr;
    }

    static final byte[] D(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            bArr[i10] = (byte) (Integer.parseInt(str.substring(i10 * 2, i11 * 2), 16) & j3.f23711c);
            i10 = i11;
        }
        return bArr;
    }

    private static int E(String str, byte[] bArr, int i10) {
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char charAt = str.charAt(i11);
            int i12 = i10 + 1;
            bArr[i10] = (byte) charAt;
            i10 += 2;
            bArr[i12] = (byte) (charAt >> '\b');
        }
        return i10;
    }

    private static String e(String str, String[] strArr, h0[] h0VarArr, int i10, int i11, int i12, int i13, int i14, int i15, String str2) {
        StringBuilder sb2;
        h0 h0Var;
        String str3 = (i10 == -1 || !h0VarArr[i10].b().equalsIgnoreCase("MD5-sess")) ? strArr[0] : strArr[1];
        String str4 = str2 + ":" + h0VarArr[i11].b();
        if (i12 != -1 && h0VarArr[i12].b().equalsIgnoreCase("auth-int")) {
            str4 = str4 + ":" + str;
        }
        String d10 = e0.d(str4);
        if (i12 == -1) {
            sb2 = new StringBuilder();
            sb2.append(str3);
            sb2.append(":");
            h0Var = h0VarArr[i13];
        } else {
            sb2 = new StringBuilder();
            sb2.append(str3);
            sb2.append(":");
            sb2.append(h0VarArr[i13].b());
            sb2.append(":");
            sb2.append(h0VarArr[i14].b());
            sb2.append(":");
            sb2.append(h0VarArr[i15].b());
            sb2.append(":");
            h0Var = h0VarArr[i12];
        }
        sb2.append(h0Var.b());
        sb2.append(":");
        sb2.append(d10);
        return e0.d(sb2.toString());
    }

    private static String f(p0 p0Var, String str, String str2) {
        p0Var.getStream();
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        for (int i15 = 0; i15 < p0Var.a().length; i15++) {
            String a10 = p0Var.a()[i15].a();
            if (a10.equalsIgnoreCase("Content-type")) {
                i10 = i15;
            } else if (a10.equalsIgnoreCase(HttpHeaders.CONTENT_ENCODING)) {
                i11 = i15;
            } else if (a10.equalsIgnoreCase(HttpHeaders.LAST_MODIFIED)) {
                i12 = i15;
            } else if (a10.equalsIgnoreCase(HttpHeaders.EXPIRES)) {
                i13 = i15;
            } else if (a10.equalsIgnoreCase(HttpHeaders.DATE)) {
                i14 = i15;
            }
        }
        h0[] a11 = p0Var.a();
        byte[] data = p0Var.getData() == null ? f193a : p0Var.getData();
        String e10 = e0.e(data);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(p0Var.c());
        sb2.append(":");
        sb2.append(i10 == -1 ? "" : a11[i10].b());
        sb2.append(":");
        sb2.append(data.length);
        sb2.append(":");
        sb2.append(i11 == -1 ? "" : a11[i11].b());
        sb2.append(":");
        sb2.append(i12 == -1 ? "" : a11[i12].b());
        sb2.append(":");
        sb2.append(i13 == -1 ? "" : a11[i13].b());
        String d10 = e0.d(sb2.toString());
        StringBuilder sb3 = new StringBuilder();
        sb3.append(str);
        sb3.append(":");
        sb3.append(str2);
        sb3.append(":");
        sb3.append(p0Var.getMethod());
        sb3.append(":");
        sb3.append(i14 == -1 ? "" : a11[i14].b());
        sb3.append(":");
        sb3.append(d10);
        sb3.append(":");
        sb3.append(e10);
        String sb4 = sb3.toString();
        if (b0.a(8)) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append("Auth:  Entity-Info: '");
            sb5.append(p0Var.c());
            sb5.append(":");
            sb5.append(i10 == -1 ? "" : a11[i10].b());
            sb5.append(":");
            sb5.append(data.length);
            sb5.append(":");
            sb5.append(i11 == -1 ? "" : a11[i11].b());
            sb5.append(":");
            sb5.append(i12 == -1 ? "" : a11[i12].b());
            sb5.append(":");
            sb5.append(i13 != -1 ? a11[i13].b() : "");
            sb5.append("'");
            b0.c(8, sb5.toString());
            b0.c(8, "Auth:  Entity-Body: '" + e10 + "'");
            b0.c(8, "Auth:  Entity-Digest: '" + sb4 + "'");
        }
        return e0.d(sb4);
    }

    static byte[] g(String str) {
        String upperCase = str.toUpperCase();
        byte[] bArr = new byte[14];
        upperCase.getBytes(0, Math.min(upperCase.length(), 14), bArr, 0);
        byte[] bArr2 = new byte[21];
        byte[] bArr3 = {75, 71, 83, 33, SignedBytes.MAX_POWER_OF_TWO, 35, 36, 37};
        byte[] bArr4 = new byte[8];
        f199g.d(bArr3, bArr4, B(bArr, 0), true);
        System.arraycopy(bArr4, 0, bArr2, 0, 8);
        f199g.d(bArr3, bArr4, B(bArr, 7), true);
        System.arraycopy(bArr4, 0, bArr2, 8, 8);
        return bArr2;
    }

    static byte[] h(String str) {
        byte[] bArr = new byte[str.length() * 2];
        int i10 = 0;
        for (int i11 = 0; i11 < str.length(); i11++) {
            char charAt = str.charAt(i11);
            int i12 = i10 + 1;
            bArr[i10] = (byte) (charAt & 255);
            i10 += 2;
            bArr[i12] = (byte) (charAt >>> '\b');
        }
        return b1.p(new c0(bArr).f(), 21);
    }

    private static byte[] i(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[24];
        byte[] bArr4 = new byte[8];
        f199g.d(bArr2, bArr4, B(bArr, 0), true);
        System.arraycopy(bArr4, 0, bArr3, 0, 8);
        f199g.d(bArr2, bArr4, B(bArr, 7), true);
        System.arraycopy(bArr4, 0, bArr3, 8, 8);
        f199g.d(bArr2, bArr4, B(bArr, 14), true);
        System.arraycopy(bArr4, 0, bArr3, 16, 8);
        return bArr3;
    }

    private static c j(c cVar, p0 p0Var, q0 q0Var) {
        h0[] t10 = cVar.t();
        for (int i10 = 0; i10 < t10.length; i10++) {
            if (t10[i10].a().equalsIgnoreCase("stale") && t10[i10].b().equalsIgnoreCase("true")) {
                c n10 = c.n(cVar, p0Var, q0Var, false, false);
                return n10 != null ? k(n10, p0Var, cVar, q0Var) : n10;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x0388  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static c k(c cVar, p0 p0Var, c cVar2, q0 q0Var) {
        h0[] h0VarArr;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        h0[] t10;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        String[] strArr;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        String str;
        int i28;
        h0[] h0VarArr2;
        boolean z10;
        c cVar3;
        int i29;
        int i30;
        z0 z0Var;
        c p10;
        int i31;
        int i32;
        if (cVar2 != null) {
            h0VarArr = cVar2.t();
            i10 = -1;
            i11 = -1;
            i12 = -1;
            i13 = -1;
            i14 = -1;
            i15 = -1;
            i16 = -1;
            for (int i33 = 0; i33 < h0VarArr.length; i33++) {
                String lowerCase = h0VarArr[i33].a().toLowerCase();
                if (lowerCase.equals("domain")) {
                    i15 = i33;
                } else if (lowerCase.equals("nonce")) {
                    i11 = i33;
                } else if (lowerCase.equals("opaque")) {
                    i12 = i33;
                } else if (lowerCase.equals("algorithm")) {
                    i10 = i33;
                } else if (lowerCase.equals("stale")) {
                    i14 = i33;
                } else if (lowerCase.equals("digest-required")) {
                    i16 = i33;
                } else if (lowerCase.equals("qop")) {
                    i13 = i33;
                }
            }
        } else {
            h0VarArr = null;
            i10 = -1;
            i11 = -1;
            i12 = -1;
            i13 = -1;
            i14 = -1;
            i15 = -1;
            i16 = -1;
        }
        synchronized (cVar) {
            try {
                t10 = cVar.t();
                int i34 = -1;
                i17 = -1;
                int i35 = -1;
                i18 = -1;
                i19 = -1;
                int i36 = -1;
                int i37 = -1;
                i20 = -1;
                i21 = -1;
                i22 = -1;
                for (int i38 = 0; i38 < t10.length; i38++) {
                    String lowerCase2 = t10[i38].a().toLowerCase();
                    if (lowerCase2.equals("uri")) {
                        i19 = i38;
                    } else if (!lowerCase2.equals("username")) {
                        if (lowerCase2.equals("algorithm")) {
                            i17 = i38;
                        } else if (lowerCase2.equals("nonce")) {
                            i18 = i38;
                        } else if (lowerCase2.equals("cnonce")) {
                            i34 = i38;
                        } else if (lowerCase2.equals("nc")) {
                            i36 = i38;
                        } else if (lowerCase2.equals("response")) {
                            i20 = i38;
                        } else if (lowerCase2.equals("opaque")) {
                            i35 = i38;
                        } else if (lowerCase2.equals("digest")) {
                            i21 = i38;
                        } else if (lowerCase2.equals("digest-required")) {
                            i22 = i38;
                        } else if (lowerCase2.equals("qop")) {
                            i37 = i38;
                        }
                    }
                }
                strArr = (String[]) cVar.r();
                int i39 = -1;
                if (i17 != -1) {
                    if (!t10[i17].b().equalsIgnoreCase(MessageDigestAlgorithms.MD5) && !t10[i17].b().equalsIgnoreCase("MD5-sess")) {
                        throw new a("Digest auth scheme: Algorithm " + t10[i17].b() + " not implemented");
                    }
                    i39 = -1;
                }
                if (i10 != i39 && !h0VarArr[i10].b().equalsIgnoreCase(MessageDigestAlgorithms.MD5) && !h0VarArr[i10].b().equalsIgnoreCase("MD5-sess")) {
                    throw new a("Digest auth scheme: Algorithm " + h0VarArr[i10].b() + " not implemented");
                }
                i23 = i15;
                i24 = i16;
                int i40 = i14;
                t10[i19] = new h0("uri", z0.h(p0Var.c(), z0.E, false));
                String b10 = t10[i18].b();
                if (i11 != -1 && !b10.equals(h0VarArr[i11].b())) {
                    t10[i18] = h0VarArr[i11];
                }
                int i41 = -1;
                if (i12 != -1) {
                    if (i35 == -1) {
                        t10 = b1.u(t10, t10.length + 1);
                        i35 = t10.length - 1;
                    }
                    t10[i35] = h0VarArr[i12];
                    i41 = -1;
                }
                if (i10 != i41) {
                    if (i17 == i41) {
                        t10 = b1.u(t10, t10.length + 1);
                        i17 = t10.length - 1;
                    }
                    t10[i17] = h0VarArr[i10];
                }
                if (i13 != -1 || (i10 != -1 && h0VarArr[i10].b().equalsIgnoreCase("MD5-sess"))) {
                    if (i34 == -1) {
                        t10 = b1.u(t10, t10.length + 1);
                        i34 = t10.length - 1;
                    }
                    if (f195c == null) {
                        f195c = m(20);
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    t10[i34] = new h0("cnonce", e0.f(f195c, new byte[]{(byte) (currentTimeMillis & 255), (byte) ((currentTimeMillis >> 8) & 255), (byte) ((currentTimeMillis >> 16) & 255), (byte) ((currentTimeMillis >> 24) & 255), (byte) ((currentTimeMillis >> 32) & 255), (byte) ((currentTimeMillis >> 40) & 255), (byte) ((currentTimeMillis >> 48) & 255), (byte) ((currentTimeMillis >> 56) & 255)}));
                    i25 = i34;
                    i13 = i13;
                } else {
                    i25 = i34;
                }
                int i42 = -1;
                i26 = i37;
                if (i13 != -1) {
                    if (i26 == -1) {
                        t10 = b1.u(t10, t10.length + 1);
                        i32 = t10.length - 1;
                    } else {
                        i32 = i26;
                    }
                    String b11 = h0VarArr[i13].b();
                    strArr[2] = b11;
                    String[] C = C(b11, ",");
                    int i43 = 0;
                    String str2 = null;
                    while (true) {
                        if (i43 >= C.length) {
                            break;
                        }
                        if (C[i43].equalsIgnoreCase("auth-int")) {
                            p0Var.getStream();
                            str2 = "auth-int";
                            break;
                        }
                        if (C[i43].equalsIgnoreCase("auth")) {
                            str2 = "auth";
                        }
                        i43++;
                    }
                    if (str2 == null) {
                        for (String str3 : C) {
                            if (str3.equalsIgnoreCase("auth-int")) {
                                throw new a("Digest auth scheme: Can't comply with qop option 'auth-int' because an HttpOutputStream is being used and the server doesn't speak HTTP/1.1");
                            }
                        }
                        throw new a("Digest auth scheme: None of the available qop options '" + h0VarArr[i13].b() + "' implemented");
                    }
                    t10[i32] = new h0("qop", str2);
                    i26 = i32;
                    i42 = -1;
                }
                int i44 = i36;
                if (i26 != i42) {
                    if (i44 == i42) {
                        t10 = b1.u(t10, t10.length + 1);
                        int length = t10.length - 1;
                        t10[length] = new h0("nc", "00000001");
                        i27 = length;
                        if (cVar2 != null) {
                            if (i40 != -1) {
                                i31 = h0VarArr[i40].b().equalsIgnoreCase("true") ? -1 : -1;
                            }
                            if (i17 != i31 && t10[i17].b().equalsIgnoreCase("MD5-sess")) {
                                strArr[1] = e0.d(strArr[0] + ":" + t10[i18].b() + ":" + t10[i25].b());
                            }
                        }
                        cVar.D(t10);
                        cVar.C(strArr);
                    } else if (b10.equals(t10[i18].b())) {
                        String hexString = Long.toHexString(Long.parseLong(t10[i44].b(), 16) + 1);
                        t10[i44] = new h0("nc", "00000000".substring(hexString.length()) + hexString);
                    } else {
                        t10[i44] = new h0("nc", "00000001");
                    }
                }
                i27 = i44;
                if (cVar2 != null) {
                }
                cVar.D(t10);
                cVar.C(strArr);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i26 == -1 || !t10[i26].b().equalsIgnoreCase("auth-int")) {
            str = null;
        } else {
            p0Var.getStream();
            str = e0.e(p0Var.getData() == null ? f193a : p0Var.getData());
        }
        p0Var.getStream();
        t10[i20] = new h0("response", e(str, strArr, t10, i17, i19, i26, i18, i27, i25, p0Var.getMethod()));
        boolean z11 = i24 != -1 && (h0VarArr[i24].b() == null || h0VarArr[i24].b().equalsIgnoreCase("true"));
        int i45 = i21;
        if (z11 || i45 != -1) {
            p0Var.getStream();
            if (i45 == -1) {
                h0VarArr2 = b1.u(t10, t10.length + 1);
                i28 = t10.length;
            } else {
                i28 = i45;
                h0VarArr2 = t10;
            }
            z10 = false;
            h0VarArr2[i28] = new h0("digest", f(p0Var, strArr[0], t10[i18].b()));
            if (i22 == -1) {
                int length2 = h0VarArr2.length;
                h0VarArr2 = b1.u(h0VarArr2, h0VarArr2.length + 1);
                h0VarArr2[length2] = new h0("digest-required", "true");
            }
            cVar3 = new c(cVar.s(), cVar.u(), cVar.w(), cVar.v(), h0VarArr2, strArr);
        } else {
            cVar3 = z11 ? null : new c(cVar.s(), cVar.u(), cVar.w(), cVar.v(), t10, strArr);
            z10 = false;
        }
        if (cVar2 == null || !cVar2.s().equalsIgnoreCase(p0Var.getConnection().G())) {
            i29 = i23;
            i30 = -1;
        } else {
            i29 = i23;
            i30 = -1;
            z10 = true;
        }
        if (i29 != i30) {
            try {
                z0Var = new z0(p0Var.getConnection().J(), p0Var.getConnection().G(), p0Var.getConnection().I(), p0Var.c());
            } catch (i0 unused) {
                z0Var = null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(h0VarArr[i29].b());
            while (stringTokenizer.hasMoreTokens()) {
                try {
                    z0 z0Var2 = new z0(z0Var, stringTokenizer.nextToken());
                    if (z0Var2.k() != null) {
                        c p11 = c.p(z0Var2.k(), z0Var2.n(), cVar.w(), cVar.v(), p0Var.getConnection().C());
                        if (p11 == null) {
                            t10[i19] = new h0("uri", z0Var2.m());
                            p11 = new c(z0Var2.k(), z0Var2.n(), cVar.w(), cVar.v(), t10, strArr);
                            c.a(p11);
                        }
                        if (z10) {
                            p11.k(z0Var2.m());
                        }
                    }
                } catch (i0 unused2) {
                }
            }
        } else if (z10 && cVar2 != null && (p10 = c.p(cVar2.s(), cVar2.u(), cVar.w(), cVar.v(), p0Var.getConnection().C())) != null) {
            p10.k(o2.f23978c);
        }
        return cVar3;
    }

    private static c l(String str, int i10, String str2, String str3, String str4, Object obj) {
        h0[] t10;
        String[] strArr = {e0.d(str3 + ":" + str2 + ":" + str4), null, null};
        c p10 = c.p(str, i10, "Digest", str2, obj);
        int i11 = 0;
        if (p10 == null) {
            t10 = new h0[]{new h0("username", str3), new h0("uri", ""), new h0("nonce", ""), new h0("response", "")};
        } else {
            t10 = p10.t();
            while (true) {
                if (i11 >= t10.length) {
                    break;
                }
                if (t10[i11].a().equalsIgnoreCase("username")) {
                    t10[i11] = new h0("username", str3);
                    break;
                }
                i11++;
            }
        }
        return new c(str, i10, "Digest", str2, t10, strArr);
    }

    private static byte[] m(int i10) {
        try {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream("/dev/random"));
            byte[] bArr = new byte[i10];
            dataInputStream.readFully(bArr);
            try {
                dataInputStream.close();
            } catch (IOException unused) {
            }
            return bArr;
        } catch (Throwable unused2) {
            byte[] bArr2 = new byte[i10];
            try {
                long freeMemory = Runtime.getRuntime().freeMemory();
                bArr2[0] = (byte) (freeMemory & 255);
                bArr2[1] = (byte) ((freeMemory >> 8) & 255);
                int hashCode = bArr2.hashCode();
                bArr2[2] = (byte) (hashCode & j3.f23711c);
                bArr2[3] = (byte) ((hashCode >> 8) & j3.f23711c);
                bArr2[4] = (byte) ((hashCode >> 16) & j3.f23711c);
                bArr2[5] = (byte) ((hashCode >> 24) & j3.f23711c);
                long currentTimeMillis = System.currentTimeMillis();
                bArr2[6] = (byte) (currentTimeMillis & 255);
                bArr2[7] = (byte) ((currentTimeMillis >> 8) & 255);
            } catch (ArrayIndexOutOfBoundsException unused3) {
            }
            return bArr2;
        }
    }

    private static final int n(h0[] h0VarArr, String str) {
        int length = h0VarArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (h0VarArr[i10].a().equalsIgnoreCase(str)) {
                return i10;
            }
        }
        return -1;
    }

    private static final String o(h0[] h0VarArr, String str) {
        int length = h0VarArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (h0VarArr[i10].a().equalsIgnoreCase(str)) {
                return h0VarArr[i10].b();
            }
        }
        return null;
    }

    private static void p(String str, String str2, c cVar, m0 m0Var, p0 p0Var, boolean z10) {
        u uVar;
        if (str == null) {
            return;
        }
        Vector l10 = b1.l(str);
        u f10 = b1.f(l10, "nextnonce");
        if (s(cVar, p0Var, f10)) {
            l10.removeElement(f10);
        }
        u f11 = b1.f(l10, "discard");
        if (r(cVar, p0Var, f11)) {
            l10.removeElement(f11);
        }
        if (z10) {
            if (l10 != null) {
                uVar = b1.f(l10, "qop");
                if (uVar != null && uVar.d() != null) {
                    t(cVar, m0Var, p0Var, l10, str2);
                }
            } else {
                uVar = null;
            }
            if (cVar != null && ((b1.j(m0Var.a(HttpHeaders.TRAILER), str2) && u(cVar.t(), "qop", null)) || u(cVar.t(), "qop", "auth-int"))) {
                t(cVar, m0Var, p0Var, null, str2);
            } else if ((l10 != null && uVar == null && l10.contains(new u("digest"))) || (b1.j(m0Var.a(HttpHeaders.TRAILER), str2) && cVar != null && !u(cVar.t(), "qop", null))) {
                q(cVar, m0Var, p0Var, str2);
            }
        }
        if (l10.size() > 0) {
            m0Var.u(str2, b1.a(l10));
        } else {
            m0Var.c(str2);
        }
    }

    private static boolean q(c cVar, m0 m0Var, p0 p0Var, String str) {
        if (cVar == null) {
            return false;
        }
        h0[] t10 = cVar.t();
        c1 c1Var = new c1(((String[]) cVar.r())[0], o(t10, "nonce"), p0Var.getMethod(), o(t10, "uri"), str, m0Var);
        if (m0Var.l()) {
            b0.c(8, "Auth:  pushing md5-check-stream to verify digest from " + str);
            m0Var.f157e = new f0(m0Var.f157e, c1Var);
            return true;
        }
        b0.c(8, "Auth:  verifying digest from " + str);
        c1Var.a(e0.b(f193a), 0L);
        return true;
    }

    private static boolean r(c cVar, p0 p0Var, u uVar) {
        if (uVar == null || cVar == null) {
            return false;
        }
        c.A(cVar, p0Var.getConnection().C());
        return true;
    }

    private static boolean s(c cVar, p0 p0Var, u uVar) {
        if (cVar == null || uVar == null || uVar.d() == null) {
            return false;
        }
        try {
            cVar = c.n(cVar, p0Var, null, false, false);
        } catch (a unused) {
        }
        synchronized (cVar) {
            cVar.D(A(A(cVar.t(), "nonce", uVar.d()), "nc", "00000000"));
        }
        return true;
    }

    private static boolean t(c cVar, m0 m0Var, p0 p0Var, Vector vector, String str) {
        u f10;
        if (cVar == null) {
            return false;
        }
        h0[] t10 = cVar.t();
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        for (int i15 = 0; i15 < t10.length; i15++) {
            String lowerCase = t10[i15].a().toLowerCase();
            if (lowerCase.equals("uri")) {
                i10 = i15;
            } else if (lowerCase.equals("algorithm")) {
                i11 = i15;
            } else if (lowerCase.equals("nonce")) {
                i12 = i15;
            } else if (lowerCase.equals("cnonce")) {
                i13 = i15;
            } else if (lowerCase.equals("nc")) {
                i14 = i15;
            }
        }
        e1 e1Var = new e1(t10[i10].b(), ((String[]) cVar.r())[0], i11 == -1 ? null : t10[i11].b(), t10[i12].b(), i13 == -1 ? "" : t10[i13].b(), i14 != -1 ? t10[i14].b() : "", str, m0Var);
        if (vector == null || (f10 = b1.f(vector, "qop")) == null || f10.d() == null || (!f10.d().equalsIgnoreCase("auth") && (m0Var.l() || !f10.d().equalsIgnoreCase("auth-int")))) {
            b0.c(8, "Auth:  pushing md5-check-stream to verify rspauth from " + str);
            m0Var.f157e = new f0(m0Var.f157e, e1Var);
            return true;
        }
        b0.c(8, "Auth:  verifying rspauth from " + str);
        e1Var.a(e0.b(f193a), 0L);
        return true;
    }

    private static final boolean u(h0[] h0VarArr, String str, String str2) {
        for (int i10 = 0; i10 < h0VarArr.length; i10++) {
            if (h0VarArr[i10].a().equalsIgnoreCase(str) && (str2 == null || h0VarArr[i10].b().equalsIgnoreCase(str2))) {
                return true;
            }
        }
        return false;
    }

    static String v(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 3);
        for (int i10 = 0; i10 < bArr.length; i10++) {
            stringBuffer.append(Character.forDigit((bArr[i10] >> 4) & 15, 16));
            stringBuffer.append(Character.forDigit(bArr[i10] & Ascii.SI, 16));
            stringBuffer.append(':');
        }
        stringBuffer.setLength(stringBuffer.length() - 1);
        return stringBuffer.toString();
    }

    private static c w(c cVar, p0 p0Var, q0 q0Var, boolean z10) {
        String str;
        h0[] a10 = p0Var.a();
        for (int i10 = 0; i10 < a10.length; i10++) {
            if ((z10 && a10[i10].a().equalsIgnoreCase(HttpHeaders.PROXY_AUTHORIZATION)) || (!z10 && a10[i10].a().equalsIgnoreCase(HttpHeaders.AUTHORIZATION))) {
                str = a10[i10].b();
                break;
            }
        }
        str = null;
        c n10 = c.n(cVar, p0Var, q0Var, false, z10);
        if (cVar.q() == null || n10 == null || str == null || !str.startsWith("NTLM TlRMTVNTUAAB")) {
            return null;
        }
        return x(n10, p0Var, cVar, null);
    }

    private static c x(c cVar, p0 p0Var, c cVar2, q0 q0Var) {
        byte[] bArr;
        if (cVar2 == null) {
            return cVar;
        }
        Object[] objArr = (Object[]) cVar.r();
        String str = (String) objArr[0];
        String str2 = (String) objArr[1];
        String str3 = (String) objArr[2];
        byte[] bArr2 = (byte[]) objArr[3];
        byte[] bArr3 = (byte[]) objArr[4];
        if (cVar2.q() == null) {
            bArr = new byte[str2.length() + 32 + str3.length()];
            "NTLMSSP".getBytes(0, 7, bArr, 0);
            bArr[8] = 1;
            bArr[12] = 3;
            bArr[13] = -78;
            int length = str2.length();
            byte b10 = (byte) length;
            bArr[24] = b10;
            byte b11 = (byte) (length >> 8);
            bArr[25] = b11;
            bArr[26] = b10;
            bArr[27] = b11;
            bArr[28] = (byte) 32;
            bArr[29] = (byte) 0;
            str2.getBytes(0, length, bArr, 32);
            int i10 = length + 32;
            int length2 = str3.length();
            byte b12 = (byte) length2;
            bArr[16] = b12;
            byte b13 = (byte) (length2 >> 8);
            bArr[17] = b13;
            bArr[18] = b12;
            bArr[19] = b13;
            bArr[20] = (byte) i10;
            bArr[21] = (byte) (i10 >> 8);
            str3.getBytes(0, length2, bArr, i10);
        } else {
            String q10 = cVar2.q();
            int length3 = q10.length();
            byte[] bArr4 = new byte[length3];
            q10.getBytes(0, length3, bArr4, 0);
            byte[] b14 = j.b(bArr4);
            if (b14.length < 32 || b14[8] != 2 || b14[16] != b14.length) {
                throw new a("NTLM auth scheme: received invalid message");
            }
            byte[] bArr5 = new byte[8];
            System.arraycopy(b14, 24, bArr5, 0, 8);
            byte[] bArr6 = new byte[(str3.length() * 2) + 64 + (str.length() * 2) + (str2.length() * 2) + 48];
            "NTLMSSP".getBytes(0, 7, bArr6, 0);
            bArr6[8] = 3;
            bArr6[60] = 1;
            bArr6[61] = -126;
            int length4 = str3.length() * 2;
            byte b15 = (byte) length4;
            bArr6[28] = b15;
            byte b16 = (byte) (length4 >> 8);
            bArr6[29] = b16;
            bArr6[30] = b15;
            bArr6[29] = b16;
            bArr6[32] = (byte) 64;
            bArr6[33] = (byte) 0;
            int E = E(str3, bArr6, 64);
            int length5 = str.length() * 2;
            byte b17 = (byte) length5;
            bArr6[36] = b17;
            byte b18 = (byte) (length5 >> 8);
            bArr6[37] = b18;
            bArr6[38] = b17;
            bArr6[39] = b18;
            bArr6[40] = (byte) E;
            bArr6[41] = (byte) (E >> 8);
            int E2 = E(str, bArr6, E);
            int length6 = str2.length() * 2;
            byte b19 = (byte) length6;
            bArr6[44] = b19;
            byte b20 = (byte) (length6 >> 8);
            bArr6[45] = b20;
            bArr6[46] = b19;
            bArr6[47] = b20;
            bArr6[48] = (byte) E2;
            bArr6[49] = (byte) (E2 >> 8);
            int E3 = E(str2, bArr6, E2);
            bArr6[12] = Ascii.CAN;
            bArr6[13] = 0;
            bArr6[14] = Ascii.CAN;
            bArr6[15] = 0;
            bArr6[16] = (byte) E3;
            bArr6[17] = (byte) (E3 >> 8);
            if (f196d) {
                System.arraycopy(i(bArr2, bArr5), 0, bArr6, E3, 24);
            } else {
                System.arraycopy(f194b, 0, bArr6, E3, 24);
            }
            int i11 = E3 + 24;
            bArr6[20] = Ascii.CAN;
            bArr6[21] = 0;
            bArr6[22] = Ascii.CAN;
            bArr6[23] = 0;
            bArr6[24] = (byte) i11;
            bArr6[25] = (byte) (i11 >> 8);
            System.arraycopy(i(bArr3, bArr5), 0, bArr6, i11, 24);
            int i12 = E3 + 48;
            bArr6[56] = (byte) i12;
            bArr6[57] = (byte) (i12 >> 8);
            bArr = bArr6;
        }
        String str4 = new String(j.d(bArr), 0);
        c cVar3 = new c(cVar2.s(), cVar2.u(), cVar2.w(), cVar2.v(), str4);
        cVar3.C(objArr);
        cVar.B(str4);
        return cVar3;
    }

    private static c y(c cVar, h0 h0Var, p0 p0Var) {
        String str;
        String str2;
        byte[] g10 = g(h0Var.b());
        byte[] h10 = h(h0Var.b());
        try {
            str = System.getProperty("HTTPClient.defAuthHandler.NTLM.host");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            try {
                str = InetAddress.getLocalHost().getHostName();
            } catch (Exception unused2) {
            }
        }
        if (str == null) {
            str = "localhost";
        }
        int indexOf = str.indexOf(46);
        if (indexOf != -1) {
            str = str.substring(0, indexOf);
        }
        int indexOf2 = h0Var.a().indexOf(92);
        if (indexOf2 != -1) {
            str2 = h0Var.a().substring(0, indexOf2);
        } else {
            try {
                str2 = System.getProperty("HTTPClient.defAuthHandler.NTLM.domain");
            } catch (SecurityException unused3) {
                str2 = null;
            }
            if (str2 == null) {
                str2 = str;
            }
        }
        return x(new c(cVar.s(), cVar.u(), cVar.w(), cVar.v(), null, new Object[]{h0Var.a().substring(indexOf2 + 1), str.toUpperCase().trim(), str2.toUpperCase().trim(), g10, h10}), p0Var, cVar, null);
    }

    private static void z() {
        f197e = new t0();
    }

    @Override // HTTPClient.b
    public c a(c cVar, p0 p0Var, q0 q0Var, boolean z10) {
        c w10;
        c k10;
        if (b0.a(8)) {
            b0.c(8, "Auth:  Requesting Authorization for host " + cVar.s() + ":" + cVar.u() + "; scheme: " + cVar.w() + "; realm: " + cVar.v());
        }
        if (!cVar.w().equalsIgnoreCase("Basic") && !cVar.w().equalsIgnoreCase("Digest") && !cVar.w().equalsIgnoreCase("NTLM") && !cVar.w().equalsIgnoreCase("SOCKS5")) {
            return null;
        }
        if (cVar.w().equalsIgnoreCase("Digest")) {
            c j10 = j(cVar, p0Var, q0Var);
            if (j10 != null) {
                return j10;
            }
        } else if (cVar.w().equalsIgnoreCase("NTLM") && (w10 = w(cVar, p0Var, q0Var, z10)) != null) {
            return w10;
        }
        synchronized (getClass()) {
            try {
                if (p0Var.b() && (!f198f || f197e != null)) {
                    if (f197e == null) {
                        z();
                    }
                    h0 a10 = f197e.a(cVar, q0Var.getStatusCode() == 407);
                    if (a10 == null) {
                        return null;
                    }
                    if (cVar.w().equalsIgnoreCase("basic")) {
                        k10 = new c(cVar.s(), cVar.u(), cVar.w(), cVar.v(), j.c(a10.a() + ":" + a10.b()));
                    } else {
                        k10 = cVar.w().equalsIgnoreCase("Digest") ? k(l(cVar.s(), cVar.u(), cVar.v(), a10.a(), a10.b(), p0Var.getConnection().C()), p0Var, cVar, null) : cVar.w().equalsIgnoreCase("NTLM") ? y(cVar, a10, p0Var) : new c(cVar.s(), cVar.u(), cVar.w(), cVar.v(), new h0[]{a10}, null);
                    }
                    System.gc();
                    b0.c(8, "Auth:  Got Authorization");
                    return k10;
                }
                return null;
            } finally {
            }
        }
    }

    @Override // HTTPClient.b
    public void b(m0 m0Var, p0 p0Var, c cVar, c cVar2) {
        String a10 = m0Var.a("Authentication-Info");
        String a11 = m0Var.a("Proxy-Authentication-Info");
        if (a10 == null && cVar != null && u(cVar.t(), "qop", "auth-int")) {
            a10 = "";
        }
        String str = (a11 == null && cVar2 != null && u(cVar2.t(), "qop", "auth-int")) ? "" : a11;
        try {
            p(a10, "Authentication-Info", cVar, m0Var, p0Var, true);
            p(str, "Proxy-Authentication-Info", cVar2, m0Var, p0Var, true);
        } catch (i0 e10) {
            throw new IOException(e10.toString());
        }
    }

    @Override // HTTPClient.b
    public c c(c cVar, p0 p0Var, c cVar2, q0 q0Var) {
        if (cVar.w().equalsIgnoreCase("Basic") || cVar.w().equalsIgnoreCase("SOCKS5")) {
            return cVar;
        }
        if (!cVar.w().equalsIgnoreCase("Digest") && !cVar.w().equalsIgnoreCase("NTLM")) {
            throw new a(cVar.w());
        }
        if (b0.a(8)) {
            b0.c(8, "Auth:  fixing up Authorization for host " + cVar.s() + ":" + cVar.u() + "; scheme: " + cVar.w() + "; realm: " + cVar.v());
        }
        return cVar.w().equalsIgnoreCase("Digest") ? k(cVar, p0Var, cVar2, q0Var) : x(cVar, p0Var, cVar2, q0Var);
    }

    @Override // HTTPClient.b
    public void d(m0 m0Var, p0 p0Var, c cVar, c cVar2) {
        String b10 = m0Var.b("Authentication-Info");
        String b11 = m0Var.b("Proxy-Authentication-Info");
        try {
            p(b10, "Authentication-Info", cVar, m0Var, p0Var, false);
            p(b11, "Proxy-Authentication-Info", cVar2, m0Var, p0Var, false);
        } catch (i0 e10) {
            throw new IOException(e10.toString());
        }
    }
}
