package p107gc;

import android.support.v4.media.session.c;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import net.jcip.annotations.ThreadSafe;
import p139ic.b;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public class U1 extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f28000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final N2 f28001g;

    public U1(SecretKey secretKey, boolean z10) {
        super(secretKey);
        this.f28001g = new N2();
        this.f28000f = z10;
    }

    public U1(byte[] bArr) {
        this(new SecretKeySpec(bArr, "AES"), false);
    }

    public final byte[] b(J2 j10, b5 b5Var, b5 b5Var2, b5 b5Var3, b5 b5Var4) throws C2827v1 {
        int i10;
        byte[] bArrDoFinal;
        if (!this.f28000f) {
            C2757j2 c2757j2 = (C2757j2) j10.f27771a;
            if (!c2757j2.equals(C2757j2.f28284i)) {
                throw new C2827v1(C2852z2.e(c2757j2, b.f28876e));
            }
            if (b5Var != null) {
                throw new C2827v1("Unexpected present JWE encrypted key");
            }
        }
        if (b5Var2 == null) {
            throw new C2827v1("Unexpected present JWE initialization vector (IV)");
        }
        if (b5Var4 == null) {
            throw new C2827v1("Missing JWE authentication tag");
        }
        if (!this.f28001g.a(j10)) {
            throw new C2827v1("Unsupported critical header parameter(s)");
        }
        Set<C2841x3> set = H2.f27732a;
        C2841x3 c2841x3 = j10.f27780o;
        SecretKey secretKey = this.f28877d;
        H2.c(secretKey, c2841x3);
        b5 b5Var5 = j10.f27776f;
        byte[] bytes = (b5Var5 == null ? b5.c(j10.toString().getBytes(C2760k.f28305a)) : b5Var5).f27951a.getBytes(Charset.forName("ASCII"));
        boolean zEquals = c2841x3.equals(C2841x3.f28504d);
        P2 p10 = this.f28875c;
        if (zEquals || c2841x3.equals(C2841x3.f28505e) || c2841x3.equals(C2841x3.f28506f)) {
            byte[] bArrA = b5Var2.a();
            byte[] bArrA2 = b5Var3.a();
            byte[] bArrA3 = b5Var4.a();
            Provider providerB = p10.b();
            Provider provider = p10.f27915e;
            if (provider == null) {
                provider = p10.f28372a;
            }
            M1 m1 = new M1(secretKey);
            if (bytes == null) {
                i10 = 0;
            } else {
                long length = ((long) bytes.length) * 8;
                i10 = (int) length;
                if (i10 != length) {
                    throw new R0();
                }
            }
            byte[] bArrArray = ByteBuffer.allocate(8).putLong(i10).array();
            byte[] bArrCopyOf = Arrays.copyOf(C2807s.f(m1.f27870a, ByteBuffer.allocate(bytes.length + bArrA.length + bArrA2.length + bArrArray.length).put(bytes).put(bArrA).put(bArrA2).put(bArrArray).array(), provider), m1.f27872c);
            if (bArrCopyOf.length == bArrA3.length) {
                int i11 = 0;
                for (int i12 = 0; i12 < bArrCopyOf.length; i12++) {
                    i11 |= bArrCopyOf[i12] ^ bArrA3[i12];
                }
                if (i11 == 0) {
                    try {
                        bArrDoFinal = C2852z2.k(m1.f27871b, false, bArrA, providerB).doFinal(bArrA2);
                    } catch (Exception e10) {
                        throw new C2827v1(e10.getMessage(), e10);
                    }
                }
            }
            throw new C2827v1("MAC check failed");
        }
        if (!c2841x3.equals(C2841x3.f28509i) && !c2841x3.equals(C2841x3.f28510j) && !c2841x3.equals(C2841x3.f28511k)) {
            if (!c2841x3.equals(C2841x3.f28507g) && !c2841x3.equals(C2841x3.f28508h)) {
                throw new C2827v1(C2852z2.g(c2841x3, H2.f27732a));
            }
            p10.getClass();
            Map<String, Object> map = j10.f27775e;
            C2852z2.r(secretKey, c2841x3, map.get("epu") instanceof String ? new b5((String) map.get("epu")).a() : null, map.get("epv") instanceof String ? new b5((String) map.get("epv")).a() : null);
            if (b5Var5 != null) {
                throw null;
            }
            b5.c(j10.toString().getBytes(C2760k.f28305a));
            throw null;
        }
        byte[] bArrA4 = b5Var2.a();
        byte[] bArrA5 = b5Var3.a();
        byte[] bArrA6 = b5Var4.a();
        Provider providerB2 = p10.b();
        SecretKeySpec secretKeySpec = new SecretKeySpec(secretKey.getEncoded(), "AES");
        try {
            Cipher cipher = providerB2 != null ? Cipher.getInstance("AES/GCM/NoPadding", providerB2) : Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, secretKeySpec, new GCMParameterSpec(128, bArrA4));
            cipher.updateAAD(bytes);
            try {
                bArrDoFinal = cipher.doFinal(C2807s.h(bArrA5, bArrA6));
            } catch (BadPaddingException | IllegalBlockSizeException e11) {
                throw new C2827v1("AES/GCM/NoPadding decryption failed: " + e11.getMessage(), e11);
            }
        } catch (NoClassDefFoundError unused) {
            U3 u3F = C2813t.f(secretKeySpec, false, bArrA4, bytes);
            int length2 = bArrA5.length + bArrA6.length;
            byte[] bArr = new byte[length2];
            System.arraycopy(bArrA5, 0, bArr, 0, bArrA5.length);
            System.arraycopy(bArrA6, 0, bArr, bArrA5.length, bArrA6.length);
            byte[] bArr2 = new byte[u3F.e(length2)];
            try {
                u3F.a(u3F.f(bArr, 0, length2, bArr2, 0), bArr2);
                bArrDoFinal = bArr2;
            } catch (C2750i1 e12) {
                throw new C2827v1("Couldn't validate GCM authentication tag: " + e12.getMessage(), e12);
            }
        } catch (InvalidAlgorithmParameterException e13) {
            e = e13;
            throw new C2827v1("Couldn't create AES/GCM/NoPadding cipher: " + e.getMessage(), e);
        } catch (InvalidKeyException e14) {
            e = e14;
            throw new C2827v1("Couldn't create AES/GCM/NoPadding cipher: " + e.getMessage(), e);
        } catch (NoSuchAlgorithmException e15) {
            e = e15;
            throw new C2827v1("Couldn't create AES/GCM/NoPadding cipher: " + e.getMessage(), e);
        } catch (NoSuchPaddingException e16) {
            e = e16;
            throw new C2827v1("Couldn't create AES/GCM/NoPadding cipher: " + e.getMessage(), e);
        }
        T1 t10 = j10.f27782q;
        if (t10 == null) {
            return bArrDoFinal;
        }
        if (t10.equals(T1.f27982b)) {
            try {
                return C2813t.n(bArrDoFinal);
            } catch (Exception e17) {
                throw new C2827v1(c.i(e17, new StringBuilder("Couldn't decompress plain text: ")), e17);
            }
        }
        throw new C2827v1("Unsupported compression algorithm: " + t10);
    }
}
