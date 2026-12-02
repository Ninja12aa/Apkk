package b5;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Parcel;
import android.os.Parcelable;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import android.util.Log;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private final SharedPreferences f5401a;

    public f(Context context) {
        this.f5401a = context.getSharedPreferences("efectivale.preferences", 0);
        i();
    }

    private void i() {
        if (this.f5401a.contains("KEY_REMEMBER_PASS")) {
            String string = this.f5401a.getString("KEY_REMEMBER_PASS", "");
            if (string.isEmpty()) {
                a("KEY_REMEMBER_PASS");
            } else {
                m(string);
            }
        }
    }

    private SecretKey j() {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        if (keyStore.containsAlias("efectivale_remember_pass")) {
            return ((KeyStore.SecretKeyEntry) keyStore.getEntry("efectivale_remember_pass", null)).getSecretKey();
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder("efectivale_remember_pass", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
        return keyGenerator.generateKey();
    }

    public boolean a(String str) {
        return this.f5401a.edit().remove(str).commit();
    }

    public void b() {
        this.f5401a.edit().remove("KEY_REMEMBER_PASS_SEC").remove("KEY_REMEMBER_PASS").commit();
    }

    public boolean c(String str) {
        return this.f5401a.contains(str);
    }

    public boolean d(String str) {
        return this.f5401a.getBoolean(str, false);
    }

    public Parcelable e(String str, Parcelable.Creator creator) {
        String string = this.f5401a.getString(str, null);
        if (string == null) {
            return null;
        }
        byte[] decode = Base64.decode(string, 0);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(decode, 0, decode.length);
        obtain.setDataPosition(0);
        Parcelable parcelable = (Parcelable) creator.createFromParcel(obtain);
        obtain.recycle();
        return parcelable;
    }

    public String f() {
        String string = this.f5401a.getString("KEY_REMEMBER_PASS_SEC", null);
        if (string == null) {
            return "";
        }
        try {
            byte[] decode = Base64.decode(string, 2);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, j(), new GCMParameterSpec(128, Arrays.copyOfRange(decode, 0, 12)));
            return new String(cipher.doFinal(decode, 12, decode.length - 12), StandardCharsets.UTF_8);
        } catch (Exception unused) {
            Log.e("PreferencesHelper", "No fue posible leer la contraseña cifrada");
            b();
            return "";
        }
    }

    public String g(String str) {
        return this.f5401a.getString(str, "");
    }

    public boolean h() {
        return this.f5401a.contains("KEY_REMEMBER_PASS_SEC");
    }

    public void k(String str, boolean z6) {
        this.f5401a.edit().putBoolean(str, z6).commit();
    }

    public void l(String str, Parcelable parcelable) {
        if (parcelable == null) {
            this.f5401a.edit().remove(str).apply();
            return;
        }
        Parcel obtain = Parcel.obtain();
        parcelable.writeToParcel(obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        this.f5401a.edit().putString(str, Base64.encodeToString(marshall, 0)).apply();
    }

    public void m(String str) {
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, j());
            byte[] iv = cipher.getIV();
            byte[] doFinal = cipher.doFinal(str.getBytes(StandardCharsets.UTF_8));
            byte[] bArr = new byte[iv.length + doFinal.length];
            System.arraycopy(iv, 0, bArr, 0, iv.length);
            System.arraycopy(doFinal, 0, bArr, iv.length, doFinal.length);
            this.f5401a.edit().putString("KEY_REMEMBER_PASS_SEC", Base64.encodeToString(bArr, 2)).remove("KEY_REMEMBER_PASS").commit();
        } catch (Exception unused) {
            Log.e("PreferencesHelper", "No fue posible guardar la contraseña cifrada");
            b();
        }
    }

    public void n(String str, String str2) {
        this.f5401a.edit().putString(str, str2).commit();
    }
}
