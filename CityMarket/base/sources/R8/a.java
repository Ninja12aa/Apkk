package R8;

import S8.e;
import android.security.keystore.KeyGenParameterSpec;
import android.support.v4.media.session.c;
import android.text.TextUtils;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f6494a = new ConcurrentHashMap();

    public static SecretKey a(String str, Boolean bool) throws b {
        e.b("GCMKS", "load key");
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            Key key = keyStore.getKey(str, null);
            if (key instanceof SecretKey) {
                return (SecretKey) key;
            }
            if (!bool.booleanValue()) {
                return null;
            }
            e.b("GCMKS", "generate key");
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            keyGenerator.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
            return keyGenerator.generateKey();
        } catch (IOException e10) {
            e.a("GCMKS", "IOException : " + e10.getMessage());
            throw new b("IOException : " + e10.getMessage());
        } catch (InvalidAlgorithmParameterException e11) {
            e.a("GCMKS", "InvalidAlgorithmParameterException : " + e11.getMessage());
            throw new b("InvalidAlgorithmParameterException : " + e11.getMessage());
        } catch (KeyStoreException e12) {
            e.a("GCMKS", "KeyStoreException : " + e12.getMessage());
            throw new b("KeyStoreException : " + e12.getMessage());
        } catch (NoSuchAlgorithmException e13) {
            e.a("GCMKS", "NoSuchAlgorithmException : " + e13.getMessage());
            throw new b("NoSuchAlgorithmException : " + e13.getMessage());
        } catch (NoSuchProviderException e14) {
            e.a("GCMKS", "NoSuchProviderException : " + e14.getMessage());
            throw new b("NoSuchProviderException : " + e14.getMessage());
        } catch (UnrecoverableKeyException e15) {
            e.a("GCMKS", "UnrecoverableKeyException : " + e15.getMessage());
            throw new b("UnrecoverableKeyException : " + e15.getMessage());
        } catch (CertificateException e16) {
            e.a("GCMKS", "CertificateException : " + e16.getMessage());
            throw new b("CertificateException : " + e16.getMessage());
        } catch (Exception e17) {
            e.a("GCMKS", "Exception: " + e17.getMessage());
            throw new b(c.i(e17, new StringBuilder("Exception : ")));
        }
    }

    public static byte[] b(SecretKey secretKey, byte[] bArr) throws b {
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 12);
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, secretKey, new GCMParameterSpec(128, bArrCopyOf));
            return cipher.doFinal(bArr, 12, bArr.length - 12);
        } catch (InvalidAlgorithmParameterException e10) {
            e.a("GCMKS", "InvalidAlgorithmParameterException : " + e10.getMessage());
            throw new b("InvalidAlgorithmParameterException : " + e10.getMessage());
        } catch (InvalidKeyException e11) {
            e.a("GCMKS", "InvalidKeyException : " + e11.getMessage());
            throw new b("InvalidKeyException : " + e11.getMessage());
        } catch (NoSuchAlgorithmException e12) {
            e.a("GCMKS", "NoSuchAlgorithmException : " + e12.getMessage());
            throw new b("NoSuchAlgorithmException : " + e12.getMessage());
        } catch (BadPaddingException e13) {
            e.a("GCMKS", "BadPaddingException : " + e13.getMessage());
            throw new b("BadPaddingException : " + e13.getMessage());
        } catch (IllegalBlockSizeException e14) {
            e.a("GCMKS", "IllegalBlockSizeException : " + e14.getMessage());
            throw new b("IllegalBlockSizeException : " + e14.getMessage());
        } catch (NoSuchPaddingException e15) {
            e.a("GCMKS", "NoSuchPaddingException : " + e15.getMessage());
            throw new b("NoSuchPaddingException : " + e15.getMessage());
        } catch (Exception e16) {
            e.a("GCMKS", "Exception: " + e16.getMessage());
            throw new b(c.i(e16, new StringBuilder("Exception: ")));
        }
    }

    public static SecretKey c(String str, Boolean bool) throws b {
        if (TextUtils.isEmpty(str)) {
            throw new b("alias is null");
        }
        ConcurrentHashMap concurrentHashMap = f6494a;
        if (((SecretKey) concurrentHashMap.get(str)) == null) {
            synchronized (a.class) {
                try {
                    if (((SecretKey) concurrentHashMap.get(str)) == null) {
                        SecretKey secretKeyA = a(str, bool);
                        if (secretKeyA == null) {
                            throw new b("AES GCM is decrypt,but alias is null");
                        }
                        concurrentHashMap.put(str, secretKeyA);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (SecretKey) concurrentHashMap.get(str);
    }

    public static byte[] d(SecretKey secretKey, byte[] bArr) throws b {
        byte[] bArr2 = new byte[0];
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, secretKey);
            byte[] bArrDoFinal = cipher.doFinal(bArr);
            byte[] iv = cipher.getIV();
            if (iv != null && iv.length == 12) {
                byte[] bArrCopyOf = Arrays.copyOf(iv, iv.length + bArrDoFinal.length);
                System.arraycopy(bArrDoFinal, 0, bArrCopyOf, iv.length, bArrDoFinal.length);
                return bArrCopyOf;
            }
            e.a("GCMKS", "IV is invalid.");
            return bArr2;
        } catch (InvalidKeyException e10) {
            e.a("GCMKS", "InvalidKeyException : " + e10.getMessage());
            throw new b("InvalidKeyException : " + e10.getMessage());
        } catch (NoSuchAlgorithmException e11) {
            e.a("GCMKS", "NoSuchAlgorithmException : " + e11.getMessage());
            throw new b("NoSuchAlgorithmException : " + e11.getMessage());
        } catch (BadPaddingException e12) {
            e.a("GCMKS", "BadPaddingException : " + e12.getMessage());
            throw new b("BadPaddingException : " + e12.getMessage());
        } catch (IllegalBlockSizeException e13) {
            e.a("GCMKS", "IllegalBlockSizeException : " + e13.getMessage());
            throw new b("IllegalBlockSizeException : " + e13.getMessage());
        } catch (NoSuchPaddingException e14) {
            e.a("GCMKS", "NoSuchPaddingException : " + e14.getMessage());
            throw new b("NoSuchPaddingException : " + e14.getMessage());
        } catch (Exception e15) {
            e.a("GCMKS", "Exception: " + e15.getMessage());
            throw new b(c.i(e15, new StringBuilder("Exception : ")));
        }
    }

    public static String e(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            e.a("GCMKS", "alias or encrypt content is null");
            return "";
        }
        try {
            return new String(f(str, S8.c.b(str2)), "UTF-8");
        } catch (UnsupportedEncodingException e10) {
            e.a("GCMKS", "decrypt: UnsupportedEncodingException : " + e10.getMessage());
            return "";
        }
    }

    public static byte[] f(String str, byte[] bArr) {
        SecretKey secretKeyC;
        byte[] bArr2 = new byte[0];
        if (TextUtils.isEmpty(str)) {
            e.a("GCMKS", "alias or encrypt content is null");
            return bArr2;
        }
        if (bArr.length <= 12) {
            e.a("GCMKS", "Decrypt source data is invalid.");
            return bArr2;
        }
        try {
            secretKeyC = c(str, Boolean.FALSE);
        } catch (b e10) {
            e.a("GCMKS", "e : " + e10.getMessage());
            secretKeyC = null;
        }
        if (secretKeyC == null) {
            return bArr2;
        }
        byte[] bArr3 = new byte[0];
        if (bArr.length <= 12) {
            e.a("GCMKS", "Decrypt source data is invalid.");
            return bArr3;
        }
        try {
            return b(secretKeyC, bArr);
        } catch (b e11) {
            e.a("GCMKS", "e : " + e11.getMessage());
            return bArr3;
        }
    }

    public static String g(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            e.a("GCMKS", "alias or encrypt content is null");
            return "";
        }
        try {
            return S8.c.a(h(str, str2.getBytes("UTF-8")));
        } catch (UnsupportedEncodingException e10) {
            e.a("GCMKS", "encrypt: UnsupportedEncodingException : " + e10.getMessage());
            return "";
        }
    }

    public static byte[] h(String str, byte[] bArr) {
        SecretKey secretKeyC;
        byte[] bArr2 = new byte[0];
        if (TextUtils.isEmpty(str) || bArr == null) {
            e.a("GCMKS", "alias or encrypt content is null");
            return bArr2;
        }
        try {
            secretKeyC = c(str, Boolean.TRUE);
        } catch (b e10) {
            e.a("GCMKS", "e : " + e10.getMessage());
            secretKeyC = null;
        }
        if (secretKeyC == null) {
            return bArr2;
        }
        byte[] bArr3 = new byte[0];
        try {
            return d(secretKeyC, bArr);
        } catch (b e11) {
            e.a("GCMKS", "e : " + e11.getMessage());
            return bArr3;
        }
    }
}
