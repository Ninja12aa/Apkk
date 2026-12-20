package a3;

import android.content.Context;
import android.os.Build;
import android.security.KeyPairGeneratorSpec;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.util.GregorianCalendar;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.x500.X500Principal;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
class g {

    /* renamed from: a, reason: collision with root package name */
    private final SecretKey f469a;

    /* renamed from: b, reason: collision with root package name */
    private final String f470b;

    public static class b extends Exception {
        public b(String str, Throwable th) {
            super(str, th);
        }
    }

    private interface c {
        byte[] a(SecretKey secretKey);

        SecretKey b(byte[] bArr);

        String getType();
    }

    private static class d extends f {
        public d(Context context) {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (!keyStore.containsAlias("GeneXusRSAKey")) {
                c(context, "GeneXusRSAKey");
            }
            KeyStore.PrivateKeyEntry privateKeyEntry = (KeyStore.PrivateKeyEntry) keyStore.getEntry("GeneXusRSAKey", null);
            this.f472b = new KeyPair(privateKeyEntry.getCertificate().getPublicKey(), privateKeyEntry.getPrivateKey());
        }

        private static void c(Context context, String str) {
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
            gregorianCalendar2.add(1, 100);
            KeyPairGeneratorSpec build = new KeyPairGeneratorSpec.Builder(context).setAlias(str).setSubject(new X500Principal("CN=" + context.getPackageName())).setSerialNumber(BigInteger.ONE).setStartDate(gregorianCalendar.getTime()).setEndDate(gregorianCalendar2.getTime()).build();
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
            keyPairGenerator.initialize(build);
            keyPairGenerator.generateKeyPair();
        }

        @Override // a3.g.c
        public String getType() {
            return "API18";
        }
    }

    private static class e extends f {
        public e() {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (!keyStore.containsAlias("GeneXusRSAKey")) {
                c("GeneXusRSAKey");
            }
            this.f472b = new KeyPair(keyStore.getCertificate("GeneXusRSAKey").getPublicKey(), (PrivateKey) keyStore.getKey("GeneXusRSAKey", null));
        }

        private void c(String str) {
            KeyGenParameterSpec.Builder encryptionPaddings;
            KeyGenParameterSpec build;
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
            encryptionPaddings = z1.f.a(str, 3).setEncryptionPaddings("PKCS1Padding");
            build = encryptionPaddings.build();
            keyPairGenerator.initialize(build);
            keyPairGenerator.generateKeyPair();
        }

        @Override // a3.g.c
        public String getType() {
            return "API23";
        }
    }

    private static abstract class f implements c {

        /* renamed from: a, reason: collision with root package name */
        protected final Cipher f471a = Cipher.getInstance("RSA/ECB/PKCS1Padding");

        /* renamed from: b, reason: collision with root package name */
        protected KeyPair f472b;

        @Override // a3.g.c
        public byte[] a(SecretKey secretKey) {
            this.f471a.init(3, this.f472b.getPublic());
            return this.f471a.wrap(secretKey);
        }

        @Override // a3.g.c
        public SecretKey b(byte[] bArr) {
            this.f471a.init(4, this.f472b.getPrivate());
            return (SecretKey) this.f471a.unwrap(bArr, "AES", 3);
        }
    }

    /* renamed from: a3.g$g, reason: collision with other inner class name */
    private static class C0004g implements c {

        /* renamed from: a, reason: collision with root package name */
        private static final byte[] f473a = new byte[32];

        static {
            int i10 = 0;
            while (true) {
                byte[] bArr = f473a;
                if (i10 >= bArr.length) {
                    return;
                }
                bArr[i10] = (byte) ((i10 * 853) + 42);
                i10++;
            }
        }

        private C0004g() {
        }

        private static byte[] c(byte[] bArr) {
            if (bArr.length != f473a.length) {
                throw new IllegalArgumentException(String.format("Invalid blob length (%s)", Integer.valueOf(bArr.length)));
            }
            byte[] bArr2 = new byte[bArr.length];
            for (int i10 = 0; i10 < bArr.length; i10++) {
                bArr2[i10] = (byte) (bArr[i10] ^ f473a[i10]);
            }
            return bArr2;
        }

        @Override // a3.g.c
        public byte[] a(SecretKey secretKey) {
            return c(secretKey.getEncoded());
        }

        @Override // a3.g.c
        public SecretKey b(byte[] bArr) {
            return new SecretKeySpec(c(bArr), 0, bArr.length, "AES");
        }

        @Override // a3.g.c
        public String getType() {
            return "Legacy";
        }
    }

    public g(Context context, String str) {
        c dVar;
        c c0004g;
        try {
            if (v.d(str)) {
                int indexOf = str.indexOf(59);
                String substring = str.substring(0, indexOf);
                String substring2 = str.substring(indexOf + 1);
                if ("API23".equals(substring)) {
                    g0.f34465j.g("Using SecretKey Wrapper Api23 ");
                    c0004g = new e();
                } else if ("API18".equals(substring)) {
                    g0.f34465j.g("Using SecretKey Wrapper Api18 ");
                    c0004g = new d(context);
                } else {
                    if (!"Legacy".equals(substring)) {
                        throw new IllegalArgumentException("Unknown encryptionType: " + substring);
                    }
                    g0.f34465j.g("Using SecretKey Wrapper Legacy ");
                    c0004g = new C0004g();
                }
                this.f469a = c0004g.b(Base64.decode(substring2, 0));
                this.f470b = str;
                return;
            }
            if (Build.VERSION.SDK_INT < 23 || (g0.f34456a.get() != null && g0.f34456a.get().V())) {
                if (g0.f34456a.get() != null && g0.f34456a.get().V()) {
                    g0.f34465j.g("Create SecretKey Wrapper Legacy ");
                    dVar = new C0004g();
                }
                g0.f34465j.g("Create SecretKey Wrapper Api18 ");
                dVar = new d(context);
            } else {
                g0.f34465j.g("Create SecretKey Wrapper Api23 ");
                dVar = new e();
            }
            SecureRandom secureRandom = new SecureRandom();
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            keyGenerator.init(256, secureRandom);
            SecretKey generateKey = keyGenerator.generateKey();
            this.f469a = generateKey;
            this.f470b = dVar.getType() + ';' + Base64.encodeToString(dVar.a(generateKey), 0);
        } catch (IOException e10) {
            e = e10;
            throw new b("Error initializing CryptoHelper", e);
        } catch (GeneralSecurityException e11) {
            e = e11;
            throw new b("Error initializing CryptoHelper", e);
        }
    }

    private byte[] c() {
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }

    public String a(String str) {
        try {
            String substring = str.substring(0, 32);
            String substring2 = str.substring(32);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, this.f469a, new IvParameterSpec(x3.d.a(substring)));
            return new String(cipher.doFinal(x3.d.a(substring2)), "UTF-8");
        } catch (UnsupportedEncodingException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e10) {
            throw new b("Unable to decrypt", e10);
        }
    }

    public String b(String str) {
        try {
            byte[] c10 = c();
            IvParameterSpec ivParameterSpec = new IvParameterSpec(c10);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, this.f469a, ivParameterSpec);
            byte[] doFinal = cipher.doFinal(str.getBytes("UTF-8"));
            return x3.d.b(c10) + x3.d.b(doFinal);
        } catch (UnsupportedEncodingException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e10) {
            throw new b("Unable to encrypt", e10);
        }
    }

    public String d() {
        return this.f470b;
    }
}
