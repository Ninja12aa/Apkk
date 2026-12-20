package p107gc;

import android.support.v4.media.session.c;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.Array;
import java.net.URI;
import java.net.URISyntaxException;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import java.text.ParseException;
import java.util.Arrays;
import java.util.List;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import net.jcip.annotations.ThreadSafe;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: gc.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public final class C2813t {
    public static int a(int i10) {
        int i11 = -1;
        while (i10 != 0) {
            i11++;
            i10 >>>= 1;
        }
        return i11;
    }

    public static int b(int i10, int i11, int i12) {
        int iM = m(i10, i12);
        int iM2 = m(i11, i12);
        int i13 = 0;
        if (iM2 != 0) {
            int iA = 1 << a(i12);
            while (iM != 0) {
                if (((byte) (iM & 1)) == 1) {
                    i13 ^= iM2;
                }
                iM >>>= 1;
                iM2 <<= 1;
                if (iM2 >= iA) {
                    iM2 ^= i12;
                }
            }
        }
        return i13;
    }

    public static int c(int i10, byte[] bArr) {
        int i11 = ((bArr[i10 + 1] & 255) << 8) | (bArr[i10] & 255);
        return ((bArr[i10 + 3] & 255) << 24) | i11 | ((bArr[i10 + 2] & 255) << 16);
    }

    public static InterfaceC2815t1 d(byte[] bArr, int i10, int i11, AlgorithmParameterSpec algorithmParameterSpec, String str) throws InvalidAlgorithmParameterException {
        if (algorithmParameterSpec == null || !(algorithmParameterSpec instanceof PBEParameterSpec)) {
            throw new InvalidAlgorithmParameterException("Need a PBEParameter spec with a PBE key.");
        }
        PBEParameterSpec pBEParameterSpec = (PBEParameterSpec) algorithmParameterSpec;
        AbstractC2717c4 abstractC2717c4G = g(i10);
        byte[] salt = pBEParameterSpec.getSalt();
        int iterationCount = pBEParameterSpec.getIterationCount();
        abstractC2717c4G.f28166a = bArr;
        abstractC2717c4G.f28167b = salt;
        abstractC2717c4G.f28168c = iterationCount;
        InterfaceC2815t1 interfaceC2815t1A = i11 != 0 ? abstractC2717c4G.a(i11) : abstractC2717c4G.b();
        if (str.startsWith("DES")) {
            if (interfaceC2815t1A instanceof C2819u) {
                C2743h0.a(((C2801q4) ((C2819u) interfaceC2815t1A).f28431b).f28402a);
            } else {
                C2743h0.a(((C2801q4) interfaceC2815t1A).f28402a);
            }
        }
        return interfaceC2815t1A;
    }

    public static N1 e(String str) throws ParseException {
        Cloneable cloneableA;
        try {
            new C2709b2(640);
            try {
                try {
                    cloneableA = C2709b2.b(new JSONObject(str));
                } catch (JSONException unused) {
                    cloneableA = C2709b2.a(new JSONArray(str));
                }
                if (cloneableA instanceof N1) {
                    return (N1) cloneableA;
                }
                throw new ParseException("JSON entity is not an object", 0);
            } catch (JSONException e10) {
                throw new S(e10);
            }
        } catch (S e11) {
            throw new ParseException("Invalid JSON: " + e11.getMessage(), 0);
        }
    }

    public static U3 f(SecretKeySpec secretKeySpec, boolean z10, byte[] bArr, byte[] bArr2) {
        F2 f10 = new F2();
        f10.c(z10, new C2801q4(secretKeySpec.getEncoded()));
        U3 u10 = new U3(f10);
        u10.c(z10, new C2810s2(new C2801q4(secretKeySpec.getEncoded()), 128, bArr, bArr2));
        return u10;
    }

    public static AbstractC2717c4 g(int i10) {
        if (i10 == 0 || i10 == 4) {
            return new N4(new C2713c0());
        }
        if (i10 == 1 || i10 == 5) {
            return new T4(new C2713c0());
        }
        return i10 == 2 ? new H4(new C2713c0()) : new G3();
    }

    public static F4 h(L4 l9, C2719d0 c2719d0) {
        int i10;
        int i11 = l9.f27864a;
        int i12 = 1 << i11;
        int[] iArr = c2719d0.f28183c;
        int length = iArr.length - 1;
        if (iArr[length] == 0) {
            length = -1;
        }
        int i13 = 0;
        Class cls = Integer.TYPE;
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) cls, length, i12);
        int[][] iArr3 = (int[][]) Array.newInstance((Class<?>) cls, length, i12);
        for (int i14 = 0; i14 < i12; i14++) {
            int[] iArr4 = iArr3[0];
            int[] iArr5 = c2719d0.f28183c;
            int i15 = c2719d0.f28182b;
            int iB = iArr5[i15];
            for (int i16 = i15 - 1; i16 >= 0; i16--) {
                iB = b(iB, i14, c2719d0.f28181a.f27865b) ^ c2719d0.f28183c[i16];
            }
            iArr4[i14] = l9.a(iB);
        }
        int i17 = 1;
        while (true) {
            i10 = l9.f27865b;
            if (i17 >= length) {
                break;
            }
            for (int i18 = 0; i18 < i12; i18++) {
                iArr3[i17][i18] = b(iArr3[i17 - 1][i18], i18, i10);
            }
            i17++;
        }
        int i19 = 0;
        while (i19 < length) {
            int i20 = i13;
            while (i20 < i12) {
                for (int i21 = i13; i21 <= i19; i21++) {
                    int[] iArr6 = iArr2[i19];
                    iArr6[i20] = b(iArr3[i21][i20], c2719d0.e((length + i21) - i19), i10) ^ iArr6[i20];
                }
                i20++;
                i13 = 0;
            }
            i19++;
            i13 = 0;
        }
        int[][] iArr7 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, length * i11, (i12 + 31) >>> 5);
        for (int i22 = 0; i22 < i12; i22++) {
            int i23 = i22 >>> 5;
            int i24 = 1 << (i22 & 31);
            for (int i25 = 0; i25 < length; i25++) {
                int i26 = iArr2[i25][i22];
                for (int i27 = 0; i27 < i11; i27++) {
                    if (((i26 >>> i27) & 1) != 0) {
                        int[] iArr8 = iArr7[(((i25 + 1) * i11) - i27) - 1];
                        iArr8[i23] = iArr8[i23] ^ i24;
                    }
                }
            }
        }
        return new F4(i12, iArr7);
    }

    public static Object i(N1 n10, String str, Class cls) throws ParseException {
        if (n10.get(str) == null) {
            return null;
        }
        Object obj = n10.get(str);
        if (cls.isAssignableFrom(obj.getClass())) {
            return obj;
        }
        throw new ParseException(c.k("Unexpected type of JSON object member with key \"", str, "\""), 0);
    }

    public static void j(int i10, int i11, byte[] bArr) {
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
        bArr[i11 + 3] = (byte) (i10 >>> 24);
    }

    public static boolean k(int[] iArr, int[] iArr2) {
        if (iArr.length != iArr2.length) {
            return false;
        }
        boolean z10 = true;
        for (int length = iArr.length - 1; length >= 0; length--) {
            z10 &= iArr[length] == iArr2[length];
        }
        return z10;
    }

    public static byte[] l(byte[] bArr) throws C2827v1 {
        byte[] bArr2;
        int length = bArr.length / 2;
        int i10 = length;
        while (i10 > 0 && bArr[length - i10] == 0) {
            i10--;
        }
        int i11 = length - i10;
        int i12 = bArr[i11] < 0 ? i10 + 1 : i10;
        int i13 = length;
        while (i13 > 0 && bArr[(length * 2) - i13] == 0) {
            i13--;
        }
        int i14 = (length * 2) - i13;
        int i15 = bArr[i14] < 0 ? i13 + 1 : i13;
        int i16 = i12 + 4 + i15;
        if (i16 > 255) {
            throw new C2827v1("Invalid ECDSA signature format");
        }
        int i17 = 1;
        if (i16 < 128) {
            bArr2 = new byte[i12 + 6 + i15];
        } else {
            bArr2 = new byte[i12 + 7 + i15];
            bArr2[1] = -127;
            i17 = 2;
        }
        bArr2[0] = 48;
        bArr2[i17] = (byte) i16;
        bArr2[i17 + 1] = 2;
        bArr2[i17 + 2] = (byte) i12;
        int i18 = i17 + 3 + i12;
        System.arraycopy(bArr, i11, bArr2, i18 - i10, i10);
        bArr2[i18] = 2;
        bArr2[i18 + 1] = (byte) i15;
        System.arraycopy(bArr, i14, bArr2, ((i18 + 2) + i15) - i13, i13);
        return bArr2;
    }

    public static int m(int i10, int i11) {
        if (i11 == 0) {
            System.err.println("Error: to be divided by 0");
            return 0;
        }
        while (a(i10) >= a(i11)) {
            i10 ^= i11 << (a(i10) - a(i11));
        }
        return i10;
    }

    public static byte[] n(byte[] bArr) throws Throwable {
        Inflater inflater;
        InflaterInputStream inflaterInputStream = null;
        try {
            inflater = new Inflater(true);
            try {
                InflaterInputStream inflaterInputStream2 = new InflaterInputStream(new ByteArrayInputStream(bArr), inflater);
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr2 = new byte[1024];
                    while (true) {
                        int i10 = inflaterInputStream2.read(bArr2);
                        if (i10 <= 0) {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            inflaterInputStream2.close();
                            inflater.end();
                            return byteArray;
                        }
                        byteArrayOutputStream.write(bArr2, 0, i10);
                    }
                } catch (Throwable th) {
                    th = th;
                    inflaterInputStream = inflaterInputStream2;
                    if (inflaterInputStream != null) {
                        inflaterInputStream.close();
                    }
                    if (inflater != null) {
                        inflater.end();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            inflater = null;
        }
    }

    public static String o(N1 n10, String str) {
        return (String) i(n10, str, String.class);
    }

    public static List p(N1 n10, String str) throws ParseException {
        String[] strArr;
        H1 h10 = (H1) i(n10, str, H1.class);
        if (h10 == null) {
            strArr = null;
        } else {
            try {
                strArr = (String[]) h10.toArray(new String[0]);
            } catch (ArrayStoreException unused) {
                throw new ParseException(c.k("JSON object member with key \"", str, "\" is not an array of strings"), 0);
            }
        }
        if (strArr == null) {
            return null;
        }
        return Arrays.asList(strArr);
    }

    public static URI q(N1 n10, String str) throws ParseException {
        String strO = o(n10, str);
        if (strO == null) {
            return null;
        }
        try {
            return new URI(strO);
        } catch (URISyntaxException e10) {
            throw new ParseException(e10.getMessage(), 0);
        }
    }
}
