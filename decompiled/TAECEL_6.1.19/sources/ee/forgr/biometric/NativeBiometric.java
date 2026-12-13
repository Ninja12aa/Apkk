package ee.forgr.biometric;

import android.app.KeyguardManager;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.security.KeyPairGeneratorSpec;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.StrongBoxUnavailableException;
import android.util.Base64;
import android.util.Log;
import androidx.activity.result.ActivityResult;
import androidx.biometric.BiometricManager;
import com.android.plugins.Permissions$$ExternalSyntheticApiModelOutline0;
import com.facebook.share.internal.ShareConstants;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.ActivityCallback;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.google.android.gms.stats.CodePackage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.ProviderException;
import java.security.SecureRandom;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

@CapacitorPlugin(name = "NativeBiometric")
/* loaded from: classes2.dex */
public class NativeBiometric extends Plugin {
    private static final String AES_MODE = "AES/CBC/PKCS5Padding";
    private static final String ANDROID_KEY_STORE = "AndroidKeyStore";
    private static final String ENCRYPTED_KEY = "NativeBiometricKey";
    private static final int FACE_AUTHENTICATION = 4;
    private static final int FINGERPRINT = 3;
    private static final byte[] FIXED_IV = new byte[12];
    private static final int IRIS_AUTHENTICATION = 5;
    private static final int MULTIPLE = 6;
    private static final String NATIVE_BIOMETRIC_SHARED_PREFERENCES = "NativeBiometricSharedPreferences";
    private static final int NONE = 0;
    private static final String RSA_MODE = "RSA/ECB/PKCS1Padding";
    private static final String TRANSFORMATION = "AES/GCM/NoPadding";
    private SharedPreferences encryptedSharedPreferences;
    private KeyStore keyStore;

    private int getAvailableFeature() {
        int i = getContext().getPackageManager().hasSystemFeature("android.hardware.fingerprint") ? 3 : 0;
        if (getContext().getPackageManager().hasSystemFeature("android.hardware.biometrics.face")) {
            if (i != 0) {
                return 6;
            }
            i = 4;
        }
        return getContext().getPackageManager().hasSystemFeature("android.hardware.biometrics.iris") ? i != 0 ? 6 : 5 : i;
    }

    @PluginMethod
    public void isAvailable(PluginCall pluginCall) {
        boolean z;
        int i;
        JSObject jSObject = new JSObject();
        boolean equals = Boolean.TRUE.equals(pluginCall.getBoolean("useFallback", false));
        BiometricManager from = Build.VERSION.SDK_INT >= 29 ? BiometricManager.from(getContext()) : null;
        if (from != null) {
            if (Build.VERSION.SDK_INT >= 30) {
                i = from.canAuthenticate(32783);
            } else {
                i = from.canAuthenticate();
                if (equals && deviceHasCredentials()) {
                    z = true;
                }
            }
            z = false;
        } else {
            z = equals && deviceHasCredentials();
            i = z ? 0 : 12;
        }
        if (equals && !z) {
            i = 1;
        }
        boolean z2 = i == 0 || z;
        jSObject.put("isAvailable", z2);
        if (!z2) {
            jSObject.put("errorCode", AuthActivity.convertToPluginErrorCode(i));
        }
        jSObject.put("biometryType", getAvailableFeature());
        pluginCall.resolve(jSObject);
    }

    @PluginMethod
    public void verifyIdentity(PluginCall pluginCall) {
        Intent intent = new Intent(getContext(), (Class<?>) AuthActivity.class);
        intent.putExtra(ShareConstants.WEB_DIALOG_PARAM_TITLE, pluginCall.getString(ShareConstants.WEB_DIALOG_PARAM_TITLE, "Authenticate"));
        if (pluginCall.hasOption("subtitle")) {
            intent.putExtra("subtitle", pluginCall.getString("subtitle"));
        }
        if (pluginCall.hasOption("description")) {
            intent.putExtra("description", pluginCall.getString("description"));
        }
        if (pluginCall.hasOption("negativeButtonText")) {
            intent.putExtra("negativeButtonText", pluginCall.getString("negativeButtonText"));
        }
        if (pluginCall.hasOption("maxAttempts")) {
            intent.putExtra("maxAttempts", pluginCall.getInt("maxAttempts"));
        }
        boolean equals = Boolean.TRUE.equals(pluginCall.getBoolean("useFallback", false));
        if (equals) {
            equals = deviceHasCredentials();
        }
        intent.putExtra("useFallback", equals);
        startActivityForResult(pluginCall, intent, "verifyResult");
    }

    @PluginMethod
    public void setCredentials(PluginCall pluginCall) {
        String string = pluginCall.getString("username", null);
        String string2 = pluginCall.getString("password", null);
        String string3 = pluginCall.getString("server", null);
        if (string != null && string2 != null && string3 != null) {
            try {
                SharedPreferences.Editor edit = getContext().getSharedPreferences(NATIVE_BIOMETRIC_SHARED_PREFERENCES, 0).edit();
                edit.putString(string3 + "-username", encryptString(string, string3));
                edit.putString(string3 + "-password", encryptString(string2, string3));
                edit.apply();
                pluginCall.resolve();
                return;
            } catch (IOException | GeneralSecurityException e) {
                Log.e("setCredentials", "Failed to save credentials", e);
                pluginCall.reject("Failed to save credentials", e);
                return;
            }
        }
        pluginCall.reject("Missing properties");
    }

    @PluginMethod
    public void getCredentials(PluginCall pluginCall) {
        String string = pluginCall.getString("server", null);
        SharedPreferences sharedPreferences = getContext().getSharedPreferences(NATIVE_BIOMETRIC_SHARED_PREFERENCES, 0);
        String string2 = sharedPreferences.getString(string + "-username", null);
        String string3 = sharedPreferences.getString(string + "-password", null);
        if (string == null) {
            pluginCall.reject("No server name was provided");
            return;
        }
        if (string2 != null && string3 != null) {
            try {
                JSObject jSObject = new JSObject();
                jSObject.put("username", decryptString(string2, string));
                jSObject.put("password", decryptString(string3, string));
                pluginCall.resolve(jSObject);
                return;
            } catch (IOException | GeneralSecurityException unused) {
                pluginCall.reject("Failed to get credentials");
                return;
            }
        }
        pluginCall.reject("No credentials found");
    }

    @ActivityCallback
    private void verifyResult(PluginCall pluginCall, ActivityResult activityResult) {
        if (activityResult.getResultCode() == -1) {
            Intent data = activityResult.getData();
            if (data != null && data.hasExtra("result")) {
                String stringExtra = data.getStringExtra("result");
                stringExtra.hashCode();
                switch (stringExtra) {
                    case "success":
                        pluginCall.resolve();
                        break;
                    case "failed":
                    case "error":
                        pluginCall.reject(data.getStringExtra("errorDetails"), data.getStringExtra("errorCode"));
                        break;
                    default:
                        pluginCall.reject("Something went wrong.");
                        break;
                }
            }
            pluginCall.reject("Something went wrong.");
            return;
        }
        pluginCall.reject("Something went wrong.");
    }

    @PluginMethod
    public void deleteCredentials(PluginCall pluginCall) {
        String string = pluginCall.getString("server", null);
        if (string != null) {
            try {
                getKeyStore().deleteEntry(string);
                SharedPreferences.Editor edit = getContext().getSharedPreferences(NATIVE_BIOMETRIC_SHARED_PREFERENCES, 0).edit();
                edit.clear();
                edit.apply();
                pluginCall.resolve();
                return;
            } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e) {
                pluginCall.reject("Failed to delete", e);
                return;
            }
        }
        pluginCall.reject("No server name was provided");
    }

    private String encryptString(String str, String str2) throws GeneralSecurityException, IOException {
        Cipher cipher;
        if (Build.VERSION.SDK_INT >= 23) {
            cipher = Cipher.getInstance(TRANSFORMATION);
            cipher.init(1, getKey(str2), new GCMParameterSpec(128, FIXED_IV));
        } else {
            cipher = Cipher.getInstance(AES_MODE);
            cipher.init(1, getKey(str2));
        }
        return Base64.encodeToString(cipher.doFinal(str.getBytes(StandardCharsets.UTF_8)), 0);
    }

    private String decryptString(String str, String str2) throws GeneralSecurityException, IOException {
        Cipher cipher;
        byte[] decode = Base64.decode(str, 0);
        if (Build.VERSION.SDK_INT >= 23) {
            cipher = Cipher.getInstance(TRANSFORMATION);
            cipher.init(2, getKey(str2), new GCMParameterSpec(128, FIXED_IV));
        } else {
            cipher = Cipher.getInstance(AES_MODE);
            cipher.init(2, getKey(str2));
        }
        return new String(cipher.doFinal(decode), StandardCharsets.UTF_8);
    }

    private Key generateKey(String str) throws GeneralSecurityException, IOException {
        try {
            return generateKey(str, true);
        } catch (StrongBoxUnavailableException unused) {
            return generateKey(str, false);
        } catch (ProviderException e) {
            handleProviderException(e);
            return generateKey(str, false);
        }
    }

    private Key generateKey(String str, boolean z) throws GeneralSecurityException, IOException {
        String message;
        KeyGenParameterSpec build;
        if (Build.VERSION.SDK_INT >= 23) {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", ANDROID_KEY_STORE);
            try {
                build = getParamBuilder(str, z).build();
                keyGenerator.init(build);
                return keyGenerator.generateKey();
            } catch (StrongBoxUnavailableException e) {
                if (z) {
                    StringBuilder sb = new StringBuilder("StrongBoxUnavailableException, retrying without StrongBox: ");
                    message = e.getMessage();
                    sb.append(message);
                    Log.e("generateKey", sb.toString(), e);
                    return generateKey(str, false);
                }
                throw new GeneralSecurityException("Failed to generate key without StrongBox", e);
            } catch (ProviderException e2) {
                Log.e("generateKey", "ProviderException encountered: " + e2.getMessage(), e2);
                throw new GeneralSecurityException("Failed to generate key, ProviderException", e2);
            } catch (Exception e3) {
                Log.e("generateKey", "Unexpected exception encountered: " + e3.getMessage(), e3);
                throw new GeneralSecurityException("Failed to generate key, unexpected exception", e3);
            }
        }
        return getAESKey(str);
    }

    private static KeyGenParameterSpec.Builder getParamBuilder(String str, boolean z) {
        KeyGenParameterSpec.Builder builder;
        KeyGenParameterSpec.Builder blockModes;
        KeyGenParameterSpec.Builder encryptionPaddings;
        if (Build.VERSION.SDK_INT >= 23) {
            blockModes = Permissions$$ExternalSyntheticApiModelOutline0.m(str, 3).setBlockModes(CodePackage.GCM);
            encryptionPaddings = blockModes.setEncryptionPaddings("NoPadding");
            builder = encryptionPaddings.setRandomizedEncryptionRequired(false);
        } else {
            builder = null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            if (Build.VERSION.SDK_INT < 31 || Build.VERSION.SDK_INT > 34) {
                builder.setUnlockedDeviceRequired(true);
            }
            builder.setIsStrongBoxBacked(z);
        }
        return builder;
    }

    private void handleProviderException(ProviderException providerException) throws GeneralSecurityException {
        if (((String) Objects.requireNonNull(providerException.getMessage())).contains("Failed to handle super encryption")) {
            throw new GeneralSecurityException("Super encryption failure", providerException);
        }
        throw providerException;
    }

    private Key getKey(String str) throws GeneralSecurityException, IOException {
        KeyStore.SecretKeyEntry secretKeyEntry = (KeyStore.SecretKeyEntry) getKeyStore().getEntry(str, null);
        if (secretKeyEntry != null) {
            return secretKeyEntry.getSecretKey();
        }
        return generateKey(str);
    }

    private KeyStore getKeyStore() throws KeyStoreException, CertificateException, NoSuchAlgorithmException, IOException {
        if (this.keyStore == null) {
            KeyStore keyStore = KeyStore.getInstance(ANDROID_KEY_STORE);
            this.keyStore = keyStore;
            keyStore.load(null);
        }
        return this.keyStore;
    }

    private Key getAESKey(String str) throws CertificateException, NoSuchPaddingException, InvalidKeyException, NoSuchAlgorithmException, KeyStoreException, NoSuchProviderException, UnrecoverableEntryException, IOException, InvalidAlgorithmParameterException {
        SharedPreferences sharedPreferences = getContext().getSharedPreferences("", 0);
        String string = sharedPreferences.getString(ENCRYPTED_KEY, null);
        if (string == null) {
            byte[] bArr = new byte[16];
            new SecureRandom().nextBytes(bArr);
            String encodeToString = Base64.encodeToString(rsaEncrypt(bArr, str), 0);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putString(ENCRYPTED_KEY, encodeToString);
            edit.apply();
            return new SecretKeySpec(bArr, "AES");
        }
        return new SecretKeySpec(rsaDecrypt(Base64.decode(string, 0), str), "AES");
    }

    private KeyStore.PrivateKeyEntry getPrivateKeyEntry(String str) throws NoSuchProviderException, NoSuchAlgorithmException, InvalidAlgorithmParameterException, CertificateException, KeyStoreException, IOException, UnrecoverableEntryException {
        KeyStore.PrivateKeyEntry privateKeyEntry = (KeyStore.PrivateKeyEntry) getKeyStore().getEntry(str, null);
        if (Build.VERSION.SDK_INT >= 23 && privateKeyEntry == null) {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", ANDROID_KEY_STORE);
            keyPairGenerator.initialize(new KeyPairGeneratorSpec.Builder(getContext()).setAlias(str).build());
            keyPairGenerator.generateKeyPair();
        }
        return privateKeyEntry;
    }

    private byte[] rsaEncrypt(byte[] bArr, String str) throws CertificateException, NoSuchAlgorithmException, KeyStoreException, IOException, UnrecoverableEntryException, NoSuchProviderException, NoSuchPaddingException, InvalidKeyException, InvalidAlgorithmParameterException {
        KeyStore.PrivateKeyEntry privateKeyEntry = getPrivateKeyEntry(str);
        Cipher cipher = Cipher.getInstance(RSA_MODE, "AndroidOpenSSL");
        cipher.init(1, privateKeyEntry.getCertificate().getPublicKey());
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        CipherOutputStream cipherOutputStream = new CipherOutputStream(byteArrayOutputStream, cipher);
        cipherOutputStream.write(bArr);
        cipherOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    private byte[] rsaDecrypt(byte[] bArr, String str) throws UnrecoverableEntryException, NoSuchAlgorithmException, KeyStoreException, NoSuchProviderException, NoSuchPaddingException, InvalidKeyException, IOException, CertificateException, InvalidAlgorithmParameterException {
        KeyStore.PrivateKeyEntry privateKeyEntry = getPrivateKeyEntry(str);
        Cipher cipher = Cipher.getInstance(RSA_MODE, "AndroidOpenSSL");
        cipher.init(2, privateKeyEntry.getPrivateKey());
        CipherInputStream cipherInputStream = new CipherInputStream(new ByteArrayInputStream(bArr), cipher);
        ArrayList arrayList = new ArrayList();
        while (true) {
            int read = cipherInputStream.read();
            if (read == -1) {
                break;
            }
            arrayList.add(Byte.valueOf((byte) read));
        }
        int size = arrayList.size();
        byte[] bArr2 = new byte[size];
        for (int i = 0; i < size; i++) {
            bArr2[i] = ((Byte) arrayList.get(i)).byteValue();
        }
        return bArr2;
    }

    private boolean deviceHasCredentials() {
        boolean isDeviceSecure;
        KeyguardManager keyguardManager = (KeyguardManager) getActivity().getSystemService("keyguard");
        if (Build.VERSION.SDK_INT >= 23) {
            isDeviceSecure = keyguardManager.isDeviceSecure();
            return isDeviceSecure;
        }
        return keyguardManager.isKeyguardSecure();
    }
}
