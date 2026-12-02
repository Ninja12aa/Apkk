package e5;

import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import java.security.GeneralSecurityException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.spec.MGF1ParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a {
    public static String a(String str, String str2) {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        PrivateKey privateKey = (PrivateKey) keyStore.getKey("EfectivaleCvvKeyV2", null);
        if (privateKey != null) {
            Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-1AndMGF1Padding");
            cipher.init(2, privateKey, new OAEPParameterSpec("SHA-1", "MGF1", MGF1ParameterSpec.SHA1, PSource.PSpecified.DEFAULT));
            byte[] doFinal = cipher.doFinal(Base64.decode(str2, 2));
            if (doFinal.length == 48) {
                byte[] copyOfRange = Arrays.copyOfRange(doFinal, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(doFinal, 16, doFinal.length);
                Arrays.fill(doFinal, (byte) 0);
                try {
                    byte[] decode = Base64.decode(str, 2);
                    int length = decode.length;
                    int i6 = length - 48;
                    if (i6 >= 16) {
                        Mac mac = Mac.getInstance("HmacSHA256");
                        mac.init(new SecretKeySpec(copyOfRange2, "HmacSHA256"));
                        int i7 = length - 32;
                        mac.update(decode, 0, i7);
                        if (MessageDigest.isEqual(mac.doFinal(), Arrays.copyOfRange(decode, i7, decode.length))) {
                            Cipher cipher2 = Cipher.getInstance("AES/CBC/PKCS5Padding");
                            cipher2.init(2, new SecretKeySpec(copyOfRange, "AES"), new IvParameterSpec(decode, 0, 16));
                            return new String(cipher2.doFinal(decode, 16, i6), "UTF-8");
                        }
                        throw new GeneralSecurityException("El bloque de datos fue alterado.");
                    }
                    throw new GeneralSecurityException("Bloque de datos invalido.");
                } finally {
                    Arrays.fill(copyOfRange, (byte) 0);
                    Arrays.fill(copyOfRange2, (byte) 0);
                }
            }
            throw new GeneralSecurityException("Llave de sesion invalida.");
        }
        throw new GeneralSecurityException("No existe la llave del dispositivo.");
    }

    public static void b() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (!keyStore.containsAlias("EfectivaleCvvKeyV2")) {
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                keyPairGenerator.initialize(new KeyGenParameterSpec.Builder("EfectivaleCvvKeyV2", 2).setKeySize(2048).setDigests("SHA-1").setEncryptionPaddings("OAEPPadding").build());
                keyPairGenerator.generateKeyPair();
            }
        } catch (Exception e6) {
            e6.printStackTrace();
        }
    }

    public static String c() {
        try {
            b();
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            return Base64.encodeToString(keyStore.getCertificate("EfectivaleCvvKeyV2").getPublicKey().getEncoded(), 2);
        } catch (Exception e6) {
            e6.printStackTrace();
            return "";
        }
    }
}
