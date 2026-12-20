package p107gc;

import Dc.a;
import com.usdk_nimbusds.jose.jwk.KeyOperation;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.net.URI;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.EllipticCurve;
import java.text.ParseException;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import net.jcip.annotations.ThreadSafe;
import p183l7.i;

/* JADX INFO: renamed from: gc.z2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public final class C2852z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f28543a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f28544b = {0, 0, 0, 0};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f28545c = {69, 110, 99, 114, 121, 112, 116, 105, 111, 110};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f28546d = {73, 110, 116, 101, 103, 114, 105, 116, 121};

    public static long a(int i10, byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("in == null");
        }
        long j10 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j10 = (j10 << 8) | ((long) (bArr[i11] & 255));
        }
        return j10;
    }

    public static M b(N1 n10) {
        if (n10.containsKey("alg")) {
            return new M((String) C2813t.i(n10, "alg", String.class));
        }
        return null;
    }

    public static U c(String str) {
        if (str.equals("SHA-1")) {
            return new U(W2.f28064a, E4.f27693a);
        }
        if (str.equals("SHA-224")) {
            return new U(InterfaceC2834w2.f28465d, E4.f27693a);
        }
        if (str.equals("SHA-256")) {
            return new U(InterfaceC2834w2.f28462a, E4.f27693a);
        }
        if (str.equals("SHA-384")) {
            return new U(InterfaceC2834w2.f28463b, E4.f27693a);
        }
        if (str.equals("SHA-512")) {
            return new U(InterfaceC2834w2.f28464c, E4.f27693a);
        }
        throw new IllegalArgumentException("unrecognised digest algorithm: ".concat(str));
    }

    public static InterfaceC2821u1 d(U u10) {
        if (u10.f27997a.equals(W2.f28064a)) {
            return new P3();
        }
        C4 c10 = InterfaceC2834w2.f28465d;
        C4 c11 = u10.f27997a;
        if (c11.equals(c10)) {
            return new W3();
        }
        if (c11.equals(InterfaceC2834w2.f28462a)) {
            return new C2723d4();
        }
        if (c11.equals(InterfaceC2834w2.f28463b)) {
            return new C2765k4();
        }
        if (c11.equals(InterfaceC2834w2.f28464c)) {
            return new A4();
        }
        throw new IllegalArgumentException("unrecognised OID in digest algorithm identifier: " + c11);
    }

    public static String e(C2757j2 c2757j2, Set set) {
        return "Unsupported JWE algorithm " + c2757j2 + ", must be " + h(set);
    }

    public static String f(C2800q3 c2800q3, Collection collection) {
        return "Unsupported JWS algorithm " + c2800q3 + ", must be " + h(collection);
    }

    public static String g(C2841x3 c2841x3, Set set) {
        return "Unsupported JWE encryption method " + c2841x3 + ", must be " + h(set);
    }

    public static String h(Collection collection) {
        String str;
        StringBuilder sb2 = new StringBuilder();
        Object[] array = collection.toArray();
        for (int i10 = 0; i10 < array.length; i10++) {
            if (i10 != 0) {
                if (i10 < array.length - 1) {
                    str = ", ";
                } else if (i10 == array.length - 1) {
                    str = " or ";
                }
                sb2.append(str);
            }
            sb2.append(array[i10].toString());
        }
        return sb2.toString();
    }

    public static LinkedList i(H1 h10) throws ParseException {
        if (h10 == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (int i10 = 0; i10 < h10.size(); i10++) {
            Object obj = h10.get(i10);
            if (obj == null) {
                throw new ParseException(i.h("The X.509 certificate at position ", i10, " must not be null"), 0);
            }
            if (!(obj instanceof String)) {
                throw new ParseException(i.h("The X.509 certificate at position ", i10, " must be encoded as a Base64 string"), 0);
            }
            linkedList.add(new Q4((String) obj));
        }
        return linkedList;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    public static LinkedList j(List list) throws ParseException {
        X509Certificate x509Certificate;
        if (list == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (list.get(i10) != null) {
                byte[] bArrA = ((Q4) list.get(i10)).a();
                if (bArrA == null || bArrA.length == 0) {
                    x509Certificate = null;
                } else {
                    try {
                        Certificate certificateGenerateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArrA));
                        if (certificateGenerateCertificate instanceof X509Certificate) {
                            x509Certificate = (X509Certificate) certificateGenerateCertificate;
                        } else {
                            x509Certificate = null;
                        }
                    } catch (CertificateException unused) {
                    }
                }
                if (x509Certificate == null) {
                    throw new ParseException(a.k(i10, "Invalid X.509 certificate at position "), 0);
                }
                linkedList.add(x509Certificate);
            }
        }
        return linkedList;
    }

    public static Cipher k(SecretKeySpec secretKeySpec, boolean z10, byte[] bArr, Provider provider) throws C2827v1 {
        try {
            Cipher cipher = provider == null ? Cipher.getInstance("AES/CBC/PKCS5Padding") : Cipher.getInstance("AES/CBC/PKCS5Padding", provider);
            SecretKeySpec secretKeySpec2 = new SecretKeySpec(secretKeySpec.getEncoded(), "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
            if (z10) {
                cipher.init(1, secretKeySpec2, ivParameterSpec);
            } else {
                cipher.init(2, secretKeySpec2, ivParameterSpec);
            }
            return cipher;
        } catch (Exception e10) {
            throw new C2827v1(e10.getMessage(), e10);
        }
    }

    public static void l(byte[] bArr, int i10, byte[] bArr2) {
        if (bArr2 == null) {
            throw new NullPointerException("src == null");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("offset hast to be >= 0");
        }
        if (bArr2.length + i10 > bArr.length) {
            throw new IllegalArgumentException("src length + offset must not be greater than size of destination");
        }
        for (int i11 = 0; i11 < bArr2.length; i11++) {
            bArr[i10 + i11] = bArr2[i11];
        }
    }

    public static boolean m(int i10, long j10) {
        if (j10 >= 0) {
            return j10 < (1 << i10);
        }
        throw new IllegalStateException("index must not be negative");
    }

    public static boolean n(BigInteger bigInteger, BigInteger bigInteger2, ECParameterSpec eCParameterSpec) {
        EllipticCurve curve = eCParameterSpec.getCurve();
        BigInteger a10 = curve.getA();
        BigInteger b10 = curve.getB();
        BigInteger p10 = ((ECFieldFp) curve.getField()).getP();
        return bigInteger2.pow(2).mod(p10).equals(bigInteger.pow(3).add(a10.multiply(bigInteger)).add(b10).mod(p10));
    }

    public static byte[] o(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("in == null");
        }
        byte[] bArr2 = new byte[bArr.length];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr2[i10] = bArr[i10];
        }
        return bArr2;
    }

    public static byte[][] p(byte[][] bArr) {
        if (bArr != null) {
            for (byte[] bArr2 : bArr) {
                if (bArr2 != null) {
                }
            }
            byte[][] bArr3 = new byte[bArr.length][];
            for (int i10 = 0; i10 < bArr.length; i10++) {
                bArr3[i10] = new byte[bArr[i10].length];
                int i11 = 0;
                while (true) {
                    byte[] bArr4 = bArr[i10];
                    if (i11 < bArr4.length) {
                        bArr3[i10][i11] = bArr4[i11];
                        i11++;
                    }
                }
            }
            return bArr3;
        }
        throw new NullPointerException("in has null pointers");
    }

    public static String q(N1 n10) {
        if (n10.containsKey("kid")) {
            return (String) C2813t.i(n10, "kid", String.class);
        }
        return null;
    }

    public static SecretKeySpec r(SecretKey secretKey, C2841x3 c2841x3, byte[] bArr, byte[] bArr2) throws C2827v1 {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(f28543a);
            byte[] encoded = secretKey.getEncoded();
            byteArrayOutputStream.write(encoded);
            int length = encoded.length * 8;
            byteArrayOutputStream.write(C2807s.e(length));
            byteArrayOutputStream.write(c2841x3.f27867a.getBytes(C2760k.f28305a));
            byte[] bArr3 = f28544b;
            if (bArr != null) {
                byteArrayOutputStream.write(C2807s.e(bArr.length));
                byteArrayOutputStream.write(bArr);
            } else {
                byteArrayOutputStream.write(bArr3);
            }
            if (bArr2 != null) {
                byteArrayOutputStream.write(C2807s.e(bArr2.length));
                byteArrayOutputStream.write(bArr2);
            } else {
                byteArrayOutputStream.write(bArr3);
            }
            byteArrayOutputStream.write(f28546d);
            try {
                return new SecretKeySpec(MessageDigest.getInstance("SHA-" + length).digest(byteArrayOutputStream.toByteArray()), a.k(length, "HMACSHA"));
            } catch (NoSuchAlgorithmException e10) {
                throw new C2827v1(e10.getMessage(), e10);
            }
        } catch (IOException e11) {
            throw new C2827v1(e11.getMessage(), e11);
        }
    }

    public static byte[] s(int i10, int i11, byte[] bArr) {
        if (i10 < 0) {
            throw new IllegalArgumentException("offset hast to be >= 0");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("length hast to be >= 0");
        }
        if (i10 + i11 > bArr.length) {
            throw new IllegalArgumentException("offset + length must not be greater then size of source array");
        }
        byte[] bArr2 = new byte[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            bArr2[i12] = bArr[i10 + i12];
        }
        return bArr2;
    }

    public static Set t(N1 n10) {
        if (n10.containsKey("key_ops")) {
            return KeyOperation.parse(C2813t.p(n10, "key_ops"));
        }
        return null;
    }

    public static byte[] u(int i10, long j10) {
        byte[] bArr = new byte[i10];
        for (int i11 = i10 - 1; i11 >= 0; i11--) {
            bArr[i11] = (byte) j10;
            j10 >>>= 8;
        }
        return bArr;
    }

    public static G4 v(N1 n10) throws ParseException {
        if (!n10.containsKey("use")) {
            return null;
        }
        String str = (String) C2813t.i(n10, "use", String.class);
        if (str == null) {
            G4 g10 = G4.f27729b;
            return null;
        }
        G4 g11 = G4.f27729b;
        if (str.equals(g11.f27731a)) {
            return g11;
        }
        G4 g12 = G4.f27730c;
        if (str.equals(g12.f27731a)) {
            return g12;
        }
        if (str.trim().isEmpty()) {
            throw new ParseException("JWK use value must not be empty or blank", 0);
        }
        return new G4(str);
    }

    public static LinkedList w(N1 n10) throws ParseException {
        if (!n10.containsKey("x5c")) {
            return null;
        }
        LinkedList linkedListI = i((H1) C2813t.i(n10, "x5c", H1.class));
        if (linkedListI.isEmpty()) {
            throw new ParseException("The X.509 certificate chain \"x5c\" must not be empty", 0);
        }
        return linkedListI;
    }

    public static b5 x(N1 n10) {
        if (n10.containsKey("x5t#S256")) {
            return new b5((String) C2813t.i(n10, "x5t#S256", String.class));
        }
        return null;
    }

    public static b5 y(N1 n10) {
        if (n10.containsKey("x5t")) {
            return new b5((String) C2813t.i(n10, "x5t", String.class));
        }
        return null;
    }

    public static URI z(N1 n10) {
        if (n10.containsKey("x5u")) {
            return C2813t.q(n10, "x5u");
        }
        return null;
    }
}
