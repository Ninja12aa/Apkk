package x6;

import D4.AbstractC0033a;
import H4.e;
import P1.c;
import P1.d;
import android.content.Context;
import android.content.SharedPreferences;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import android.util.Log;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.KeyStore;
import java.security.ProviderException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import l0.C0938V;
import o4.C1035e;
import org.apache.tika.utils.StringUtils;
import q.f1;
import s3.k;
import y6.EnumC1541a;
import y6.EnumC1543c;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public final Context f17643b;

    /* renamed from: d, reason: collision with root package name */
    public Map f17645d;

    /* renamed from: f, reason: collision with root package name */
    public SharedPreferences f17647f;

    /* renamed from: g, reason: collision with root package name */
    public C1035e f17648g;

    /* renamed from: h, reason: collision with root package name */
    public C0938V f17649h;

    /* renamed from: c, reason: collision with root package name */
    public String f17644c = "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIHNlY3VyZSBzdG9yYWdlCg";

    /* renamed from: e, reason: collision with root package name */
    public String f17646e = "FlutterSecureStorage";

    /* renamed from: i, reason: collision with root package name */
    public Boolean f17650i = Boolean.FALSE;

    /* renamed from: a, reason: collision with root package name */
    public final Charset f17642a = StandardCharsets.UTF_8;

    public a(Context context, HashMap hashMap) {
        this.f17645d = hashMap;
        this.f17643b = context.getApplicationContext();
    }

    public final void a(SharedPreferences sharedPreferences, P1.b bVar) {
        try {
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                Object value = entry.getValue();
                String key = entry.getKey();
                if ((value instanceof String) && key.contains(this.f17644c)) {
                    String b9 = b((String) value);
                    P1.a aVar = (P1.a) bVar.edit();
                    aVar.putString(key, b9);
                    aVar.apply();
                    sharedPreferences.edit().remove(key).apply();
                }
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            this.f17649h.getClass();
            edit.remove("FlutterSecureSAlgorithmKey");
            edit.remove("FlutterSecureSAlgorithmStorage");
            edit.apply();
        } catch (Exception e9) {
            Log.e("SecureStorageAndroid", "Data migration failed", e9);
        }
    }

    public final String b(String str) {
        if (str == null) {
            return null;
        }
        byte[] decode = Base64.decode(str, 0);
        C1035e c1035e = this.f17648g;
        int x8 = c1035e.x();
        byte[] bArr = new byte[x8];
        System.arraycopy(decode, 0, bArr, 0, x8);
        AlgorithmParameterSpec y8 = c1035e.y(bArr);
        int length = decode.length - c1035e.x();
        byte[] bArr2 = new byte[length];
        System.arraycopy(decode, x8, bArr2, 0, length);
        Key key = (Key) c1035e.f14639c;
        Cipher cipher = (Cipher) c1035e.f14637a;
        cipher.init(2, key, y8);
        return new String(cipher.doFinal(bArr2), this.f17642a);
    }

    public final void c() {
        d();
        String str = this.f17646e;
        Context context = this.f17643b;
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        if (this.f17648g == null) {
            try {
                f(sharedPreferences);
            } catch (Exception e9) {
                Log.e("SecureStorageAndroid", "StorageCipher initialization failed", e9);
            }
        }
        if (!e()) {
            this.f17647f = sharedPreferences;
            return;
        }
        try {
            P1.b g2 = g(context);
            this.f17647f = g2;
            a(sharedPreferences, g2);
        } catch (Exception e10) {
            Log.e("SecureStorageAndroid", "EncryptedSharedPreferences initialization failed", e10);
            this.f17647f = sharedPreferences;
            this.f17650i = Boolean.TRUE;
        }
    }

    public final void d() {
        if (this.f17645d.containsKey("sharedPreferencesName") && !((String) this.f17645d.get("sharedPreferencesName")).isEmpty()) {
            this.f17646e = (String) this.f17645d.get("sharedPreferencesName");
        }
        if (!this.f17645d.containsKey("preferencesKeyPrefix") || ((String) this.f17645d.get("preferencesKeyPrefix")).isEmpty()) {
            return;
        }
        this.f17644c = (String) this.f17645d.get("preferencesKeyPrefix");
    }

    public final boolean e() {
        return !this.f17650i.booleanValue() && this.f17645d.containsKey("encryptedSharedPreferences") && this.f17645d.get("encryptedSharedPreferences").equals("true");
    }

    public final void f(SharedPreferences sharedPreferences) {
        this.f17649h = new C0938V(sharedPreferences, this.f17645d);
        boolean e9 = e();
        Context context = this.f17643b;
        if (e9) {
            C0938V c0938v = this.f17649h;
            this.f17648g = ((EnumC1543c) c0938v.f13833b).f17846a.c(context, ((EnumC1541a) c0938v.f13832a).f17842a.b(context));
            return;
        }
        C0938V c0938v2 = this.f17649h;
        EnumC1541a enumC1541a = (EnumC1541a) c0938v2.f13832a;
        EnumC1543c enumC1543c = (EnumC1543c) c0938v2.f13833b;
        EnumC1541a enumC1541a2 = (EnumC1541a) c0938v2.f13834c;
        EnumC1543c enumC1543c2 = (EnumC1543c) c0938v2.f13835d;
        if (enumC1541a == enumC1541a2 && enumC1543c == enumC1543c2) {
            this.f17648g = enumC1543c2.f17846a.c(context, enumC1541a2.f17842a.b(context));
            return;
        }
        try {
            this.f17648g = enumC1543c.f17846a.c(context, enumC1541a.f17842a.b(context));
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                Object value = entry.getValue();
                String key = entry.getKey();
                if ((value instanceof String) && key.contains(this.f17644c)) {
                    hashMap.put(key, b((String) value));
                }
            }
            this.f17648g = enumC1543c2.f17846a.c(context, enumC1541a2.f17842a.b(context));
            SharedPreferences.Editor edit = sharedPreferences.edit();
            for (Map.Entry entry2 : hashMap.entrySet()) {
                edit.putString((String) entry2.getKey(), Base64.encodeToString(this.f17648g.q(((String) entry2.getValue()).getBytes(this.f17642a)), 0));
            }
            edit.putString("FlutterSecureSAlgorithmKey", enumC1541a2.name());
            edit.putString("FlutterSecureSAlgorithmStorage", enumC1543c2.name());
            edit.apply();
        } catch (Exception e10) {
            Log.e("SecureStorageAndroid", "re-encryption failed", e10);
            this.f17648g = enumC1543c.f17846a.c(context, ((EnumC1541a) c0938v2.f13832a).f17842a.b(context));
        }
    }

    public final P1.b g(Context context) {
        k c3;
        k c9;
        context.getApplicationContext();
        KeyGenParameterSpec build = new KeyGenParameterSpec.Builder("_androidx_security_master_key_", 3).setEncryptionPaddings("NoPadding").setBlockModes("GCM").setKeySize(256).build();
        if (!"_androidx_security_master_key_".equals(c.a(build))) {
            throw new IllegalArgumentException("KeyGenParamSpec's key alias does not match provided alias (_androidx_security_master_key_ vs " + c.a(build));
        }
        if (build == null) {
            throw new IllegalArgumentException("build() called before setKeyGenParameterSpec or setKeyScheme.");
        }
        Object obj = d.f5301a;
        if (build.getKeySize() != 256) {
            throw new IllegalArgumentException("invalid key size, want 256 bits got " + build.getKeySize() + " bits");
        }
        if (!Arrays.equals(build.getBlockModes(), new String[]{"GCM"})) {
            throw new IllegalArgumentException("invalid block mode, want GCM got " + Arrays.toString(build.getBlockModes()));
        }
        if (build.getPurposes() != 3) {
            throw new IllegalArgumentException("invalid purposes mode, want PURPOSE_ENCRYPT | PURPOSE_DECRYPT got " + build.getPurposes());
        }
        if (!Arrays.equals(build.getEncryptionPaddings(), new String[]{"NoPadding"})) {
            throw new IllegalArgumentException("invalid padding mode, want NoPadding got " + Arrays.toString(build.getEncryptionPaddings()));
        }
        if (build.isUserAuthenticationRequired() && build.getUserAuthenticationValidityDurationSeconds() < 1) {
            throw new IllegalArgumentException("per-operation authentication is not supported (UserAuthenticationValidityDurationSeconds must be >0)");
        }
        synchronized (d.f5301a) {
            String keystoreAlias = build.getKeystoreAlias();
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (!keyStore.containsAlias(keystoreAlias)) {
                try {
                    KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                    keyGenerator.init(build);
                    keyGenerator.generateKey();
                } catch (ProviderException e9) {
                    throw new GeneralSecurityException(e9.getMessage(), e9);
                }
            }
        }
        String keystoreAlias2 = build.getKeystoreAlias();
        String str = this.f17646e;
        e.a();
        AbstractC0033a.a();
        Context applicationContext = context.getApplicationContext();
        f1 f1Var = new f1();
        f1Var.f15293f = C4.b.a("AES256_SIV");
        if (applicationContext == null) {
            throw new IllegalArgumentException("need an Android context");
        }
        f1Var.f15288a = applicationContext;
        f1Var.f15289b = "__androidx_security_crypto_encrypted_prefs_key_keyset__";
        f1Var.f15290c = str;
        String h9 = U4.e.h("android-keystore://", keystoreAlias2);
        if (!h9.startsWith("android-keystore://")) {
            throw new IllegalArgumentException("key URI must start with android-keystore://");
        }
        f1Var.f15291d = h9;
        I4.a c10 = f1Var.c();
        synchronized (c10) {
            c3 = c10.f3250a.c();
        }
        f1 f1Var2 = new f1();
        f1Var2.f15293f = C4.b.a("AES256_GCM");
        f1Var2.f15288a = applicationContext;
        f1Var2.f15289b = "__androidx_security_crypto_encrypted_prefs_value_keyset__";
        f1Var2.f15290c = str;
        String h10 = U4.e.h("android-keystore://", keystoreAlias2);
        if (!h10.startsWith("android-keystore://")) {
            throw new IllegalArgumentException("key URI must start with android-keystore://");
        }
        f1Var2.f15291d = h10;
        I4.a c11 = f1Var2.c();
        synchronized (c11) {
            c9 = c11.f3250a.c();
        }
        return new P1.b(str, applicationContext.getSharedPreferences(str, 0), (C4.a) c9.F(C4.a.class), (C4.c) c3.F(C4.c.class));
    }

    public final HashMap h() {
        c();
        Map<String, ?> all = this.f17647f.getAll();
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (entry.getKey().contains(this.f17644c)) {
                String replaceFirst = entry.getKey().replaceFirst(this.f17644c + '_', StringUtils.EMPTY);
                if (e()) {
                    hashMap.put(replaceFirst, (String) entry.getValue());
                } else {
                    hashMap.put(replaceFirst, b((String) entry.getValue()));
                }
            }
        }
        return hashMap;
    }

    public final void i(String str, String str2) {
        c();
        SharedPreferences.Editor edit = this.f17647f.edit();
        if (e()) {
            edit.putString(str, str2);
        } else {
            edit.putString(str, Base64.encodeToString(this.f17648g.q(str2.getBytes(this.f17642a)), 0));
        }
        edit.apply();
    }
}
