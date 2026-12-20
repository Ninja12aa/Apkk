package com.it_nomads.fluttersecurestorage.ciphers;

import B.l;
import android.content.Context;
import android.content.res.Configuration;
import android.security.keystore.KeyGenParameterSpec;
import java.io.IOException;
import java.math.BigInteger;
import java.security.Key;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Calendar;
import java.util.Locale;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: compiled from: RSACipher18Implementation.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f23078b;

    public c(Context context) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        this.f23078b = context;
        String strC = c();
        this.f23077a = strC;
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        if (keyStore.getKey(strC, null) == null) {
            Locale locale = Locale.getDefault();
            try {
                g(Locale.ENGLISH);
                Calendar calendar = Calendar.getInstance();
                Calendar calendar2 = Calendar.getInstance();
                calendar2.add(1, 25);
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                keyPairGenerator.initialize(f(calendar, calendar2));
                keyPairGenerator.generateKeyPair();
            } finally {
                g(locale);
            }
        }
    }

    @Override // com.it_nomads.fluttersecurestorage.ciphers.a
    public final Key a(byte[] bArr) throws Exception {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        String str = this.f23077a;
        Key key = keyStore.getKey(str, null);
        if (key == null) {
            throw new Exception(l.k("No key found under alias: ", str));
        }
        if (!(key instanceof PrivateKey)) {
            throw new Exception("Not an instance of a PrivateKey");
        }
        Cipher cipherE = e();
        cipherE.init(4, (PrivateKey) key, d());
        return cipherE.unwrap(bArr, "AES", 3);
    }

    @Override // com.it_nomads.fluttersecurestorage.ciphers.a
    public final byte[] b(SecretKeySpec secretKeySpec) throws Exception {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        String str = this.f23077a;
        Certificate certificate = keyStore.getCertificate(str);
        if (certificate == null) {
            throw new Exception(l.k("No certificate found under alias: ", str));
        }
        PublicKey publicKey = certificate.getPublicKey();
        if (publicKey == null) {
            throw new Exception(l.k("No key found under alias: ", str));
        }
        Cipher cipherE = e();
        cipherE.init(3, publicKey, d());
        return cipherE.wrap(secretKeySpec);
    }

    public String c() {
        return this.f23078b.getPackageName() + ".FlutterSecureStoragePluginKey";
    }

    public AlgorithmParameterSpec d() {
        return null;
    }

    public Cipher e() {
        return Cipher.getInstance("RSA/ECB/PKCS1Padding", "AndroidKeyStoreBCWorkaround");
    }

    public KeyGenParameterSpec f(Calendar calendar, Calendar calendar2) {
        String str = this.f23077a;
        return new KeyGenParameterSpec.Builder(str, 3).setCertificateSubject(new X500Principal(l.k("CN=", str))).setDigests("SHA-256").setBlockModes("ECB").setEncryptionPaddings("PKCS1Padding").setCertificateSerialNumber(BigInteger.valueOf(1L)).setCertificateNotBefore(calendar.getTime()).setCertificateNotAfter(calendar2.getTime()).build();
    }

    public final void g(Locale locale) {
        Locale.setDefault(locale);
        Context context = this.f23078b;
        Configuration configuration = context.getResources().getConfiguration();
        configuration.setLocale(locale);
        context.createConfigurationContext(configuration);
    }
}
