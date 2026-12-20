package v6;

import com.genexus.android.websockets.WebSocketClient;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.SecureRandom;
import org.apache.commons.codec.binary.Base64;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final p6.a f34708a = p6.b.a(f.class);

    /* renamed from: b, reason: collision with root package name */
    public static String f34709b = "GX_AJAX_KEY";

    /* renamed from: c, reason: collision with root package name */
    public static String f34710c = "GX_AJAX_IV";

    /* renamed from: d, reason: collision with root package name */
    public static String f34711d = "AJAX_SECURITY_TOKEN";

    /* renamed from: e, reason: collision with root package name */
    public static String f34712e = "595D54FF4A612E69FF4F3FFFFF0B01FF";

    /* renamed from: f, reason: collision with root package name */
    public static String f34713f = "8722E2EA52FD44F599D35D1534485D8E";

    /* renamed from: g, reason: collision with root package name */
    private static int[] f34714g = {32, 48, 64};

    /* renamed from: h, reason: collision with root package name */
    private static final char[] f34715h = {PolyshapeWriter.KEY_POINT, PolyshapeWriter.KEY_LINE, PolyshapeWriter.KEY_POLYGON, PolyshapeWriter.KEY_MULTIPOINT, PolyshapeWriter.KEY_CIRCLE, PolyshapeWriter.KEY_BOX, '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: i, reason: collision with root package name */
    static SecureRandom f34716i = new SecureRandom();

    public static class a extends RuntimeException {
        public a() {
            super("Invalid key");
        }

        public a(String str) {
            super("Invalid key " + str);
        }
    }

    public static String a(String str, int i10, int i11, int i12) {
        int i13 = 0;
        while (i10 < i11) {
            i13 += str.charAt(i10);
            i10++;
        }
        return h2.g.E1(h2.g.I2(Integer.toHexString(i13)), i12, WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED);
    }

    public static String b(String str, int i10) {
        return a(str, 0, str.length(), i10);
    }

    private static byte[] c(String str) {
        byte[] bArr = new byte[str.length() / 2];
        try {
            return yd.c.a(str);
        } catch (Exception e10) {
            throw new a(e10.getMessage());
        }
    }

    public static byte[] d(byte[] bArr, Object obj) {
        byte[] bArr2 = new byte[bArr.length];
        int length = bArr.length / 16;
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 16;
            System.arraycopy(l6.v.f30569q.a(bArr, i11, obj), 0, bArr2, i11, 16);
        }
        return bArr2;
    }

    public static String e(String str, String str2) {
        return f(str, str2, false);
    }

    public static String f(String str, String str2, boolean z10) {
        int lastIndexOf = str2.lastIndexOf(46);
        if (lastIndexOf > 0) {
            str2 = str2.substring(0, lastIndexOf);
        }
        if (!l(str2)) {
            throw new a();
        }
        String d22 = h2.g.d2(str);
        try {
            return h2.g.d2(new String(d(z10 ? Base64.decodeBase64(d22) : c.a(d22.getBytes()), l6.v.f30569q.c(c(str2))), "UTF8"));
        } catch (UnsupportedEncodingException e10) {
            f34708a.a("decrypt64 error", e10);
            throw new RuntimeException(e10.getMessage());
        } catch (ArrayIndexOutOfBoundsException unused) {
            return "";
        } catch (InvalidKeyException e11) {
            f34708a.a("decrypt64 error", e11);
            throw new a(e11.getMessage());
        }
    }

    public static byte[] g(byte[] bArr, Object obj) {
        int length = bArr.length % 16 != 0 ? 16 - (bArr.length % 16) : 0;
        int length2 = bArr.length + length;
        byte[] bArr2 = new byte[length2];
        byte[] bArr3 = new byte[length2];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        for (int i10 = 0; i10 < length; i10++) {
            bArr2[bArr.length + i10] = 32;
        }
        int i11 = length2 / 16;
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = i12 * 16;
            System.arraycopy(l6.v.f30569q.b(bArr2, i13, obj), 0, bArr3, i13, 16);
        }
        return bArr3;
    }

    public static String h(String str, String str2) {
        return i(str, str2, false);
    }

    public static String i(String str, String str2, boolean z10) {
        int lastIndexOf = str2.lastIndexOf(46);
        if (lastIndexOf > 0) {
            str2 = str2.substring(0, lastIndexOf);
        }
        if (!l(str2)) {
            throw new a();
        }
        try {
            byte[] g10 = g(str.getBytes("UTF8"), l6.v.f30569q.c(c(str2)));
            return z10 ? new String(Base64.encodeBase64URLSafe(g10)) : new String(c.b(g10));
        } catch (UnsupportedEncodingException e10) {
            System.err.println(e10);
            throw new RuntimeException(e10.getMessage());
        } catch (InvalidKeyException e11) {
            System.err.println(e11);
            throw new a(e11.getMessage());
        }
    }

    public static int j() {
        return 6;
    }

    protected static String k(String str) {
        if (!l(str)) {
            throw new a();
        }
        int length = str.length();
        int i10 = length / 2;
        return str.substring(i10, length) + str.substring(0, i10);
    }

    private static boolean l(String str) {
        int length = str.length();
        if (length > 0) {
            for (int i10 : f34714g) {
                if (i10 == length) {
                    return true;
                }
            }
        }
        return false;
    }
}
