package X8;

import android.content.Context;
import android.content.SharedPreferences;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import android.util.Log;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;
import com.it_nomads.fluttersecurestorage.ciphers.KeyCipherAlgorithm;
import com.it_nomads.fluttersecurestorage.ciphers.StorageCipherAlgorithm;
import com.it_nomads.fluttersecurestorage.ciphers.f;
import com.it_nomads.fluttersecurestorage.ciphers.g;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: FlutterSecureStorage.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f9600b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<String, Object> f9602d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SharedPreferences f9604f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f f9605g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public g f9606h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f9601c = "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIHNlY3VyZSBzdG9yYWdlCg";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f9603e = "FlutterSecureStorage";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f9607i = Boolean.FALSE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Charset f9599a = StandardCharsets.UTF_8;

    public a(Context context, Map<String, Object> map) {
        this.f9602d = map;
        this.f9600b = context.getApplicationContext();
    }

    public final void a(SharedPreferences sharedPreferences, EncryptedSharedPreferences encryptedSharedPreferences) {
        try {
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                Object value = entry.getValue();
                String key = entry.getKey();
                if ((value instanceof String) && key.contains(this.f9601c)) {
                    String strB = b((String) value);
                    EncryptedSharedPreferences.a aVar = (EncryptedSharedPreferences.a) encryptedSharedPreferences.edit();
                    aVar.putString(key, strB);
                    aVar.apply();
                    sharedPreferences.edit().remove(key).apply();
                }
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            this.f9606h.getClass();
            editorEdit.remove("FlutterSecureSAlgorithmKey");
            editorEdit.remove("FlutterSecureSAlgorithmStorage");
            editorEdit.apply();
        } catch (Exception e10) {
            Log.e("SecureStorageAndroid", "Data migration failed", e10);
        }
    }

    public final String b(String str) {
        if (str == null) {
            return null;
        }
        return new String(this.f9605g.b(Base64.decode(str, 0)), this.f9599a);
    }

    public final void c() {
        d();
        String str = this.f9603e;
        Context context = this.f9600b;
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        if (this.f9605g == null) {
            try {
                f(sharedPreferences);
            } catch (Exception e10) {
                Log.e("SecureStorageAndroid", "StorageCipher initialization failed", e10);
            }
        }
        if (!e()) {
            this.f9604f = sharedPreferences;
            return;
        }
        try {
            EncryptedSharedPreferences encryptedSharedPreferencesG = g(context);
            this.f9604f = encryptedSharedPreferencesG;
            a(sharedPreferences, encryptedSharedPreferencesG);
        } catch (Exception e11) {
            Log.e("SecureStorageAndroid", "EncryptedSharedPreferences initialization failed", e11);
            this.f9604f = sharedPreferences;
            this.f9607i = Boolean.TRUE;
        }
    }

    public final void d() {
        if (this.f9602d.containsKey("sharedPreferencesName") && !((String) this.f9602d.get("sharedPreferencesName")).isEmpty()) {
            this.f9603e = (String) this.f9602d.get("sharedPreferencesName");
        }
        if (!this.f9602d.containsKey("preferencesKeyPrefix") || ((String) this.f9602d.get("preferencesKeyPrefix")).isEmpty()) {
            return;
        }
        this.f9601c = (String) this.f9602d.get("preferencesKeyPrefix");
    }

    public final boolean e() {
        return !this.f9607i.booleanValue() && this.f9602d.containsKey("encryptedSharedPreferences") && this.f9602d.get("encryptedSharedPreferences").equals("true");
    }

    public final void f(SharedPreferences sharedPreferences) {
        this.f9606h = new g(sharedPreferences, this.f9602d);
        boolean zE = e();
        Context context = this.f9600b;
        if (zE) {
            this.f9605g = this.f9606h.b(context);
            return;
        }
        g gVar = this.f9606h;
        KeyCipherAlgorithm keyCipherAlgorithm = gVar.f23084a;
        StorageCipherAlgorithm storageCipherAlgorithm = gVar.f23087d;
        KeyCipherAlgorithm keyCipherAlgorithm2 = gVar.f23086c;
        if (keyCipherAlgorithm == keyCipherAlgorithm2 && gVar.f23085b == storageCipherAlgorithm) {
            this.f9605g = gVar.a(context);
            return;
        }
        try {
            this.f9605g = gVar.b(context);
            HashMap map = new HashMap();
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                Object value = entry.getValue();
                String key = entry.getKey();
                if ((value instanceof String) && key.contains(this.f9601c)) {
                    map.put(key, b((String) value));
                }
            }
            this.f9605g = gVar.a(context);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            for (Map.Entry entry2 : map.entrySet()) {
                editorEdit.putString((String) entry2.getKey(), Base64.encodeToString(this.f9605g.a(((String) entry2.getValue()).getBytes(this.f9599a)), 0));
            }
            editorEdit.putString("FlutterSecureSAlgorithmKey", keyCipherAlgorithm2.name());
            editorEdit.putString("FlutterSecureSAlgorithmStorage", storageCipherAlgorithm.name());
            editorEdit.apply();
        } catch (Exception e10) {
            Log.e("SecureStorageAndroid", "re-encryption failed", e10);
            this.f9605g = gVar.b(context);
        }
    }

    public final EncryptedSharedPreferences g(Context context) {
        MasterKey.a aVar = new MasterKey.a(context);
        aVar.b(new KeyGenParameterSpec.Builder("_androidx_security_master_key_", 3).setEncryptionPaddings("NoPadding").setBlockModes("GCM").setKeySize(256).build());
        return EncryptedSharedPreferences.a(context, this.f9603e, aVar.a(), EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
    }

    public final HashMap h() {
        c();
        Map<String, ?> all = this.f9604f.getAll();
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (entry.getKey().contains(this.f9601c)) {
                String strReplaceFirst = entry.getKey().replaceFirst(this.f9601c + '_', "");
                if (e()) {
                    map.put(strReplaceFirst, (String) entry.getValue());
                } else {
                    map.put(strReplaceFirst, b((String) entry.getValue()));
                }
            }
        }
        return map;
    }

    public final void i(String str, String str2) {
        c();
        SharedPreferences.Editor editorEdit = this.f9604f.edit();
        if (e()) {
            editorEdit.putString(str, str2);
        } else {
            editorEdit.putString(str, Base64.encodeToString(this.f9605g.a(str2.getBytes(this.f9599a)), 0));
        }
        editorEdit.apply();
    }
}
