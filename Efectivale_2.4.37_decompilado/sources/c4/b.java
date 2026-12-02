package c4;

import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import com.google.firebase.FirebaseApp;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class b {

    /* renamed from: c, reason: collision with root package name */
    private static final String[] f5719c = {"*", "FCM", "GCM", ""};

    /* renamed from: a, reason: collision with root package name */
    private final SharedPreferences f5720a;

    /* renamed from: b, reason: collision with root package name */
    private final String f5721b;

    public b(FirebaseApp firebaseApp) {
        this.f5720a = firebaseApp.j().getSharedPreferences("com.google.android.gms.appid", 0);
        this.f5721b = b(firebaseApp);
    }

    private String a(String str, String str2) {
        return "|T|" + str + "|" + str2;
    }

    private static String b(FirebaseApp firebaseApp) {
        String d6 = firebaseApp.m().d();
        if (d6 != null) {
            return d6;
        }
        String c7 = firebaseApp.m().c();
        if (!c7.startsWith("1:") && !c7.startsWith("2:")) {
            return c7;
        }
        String[] split = c7.split(":");
        if (split.length != 4) {
            return null;
        }
        String str = split[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    private static String c(PublicKey publicKey) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA1").digest(publicKey.getEncoded());
            digest[0] = (byte) (((digest[0] & 15) + 112) & 255);
            return Base64.encodeToString(digest, 0, 8, 11);
        } catch (NoSuchAlgorithmException unused) {
            Log.w("ContentValues", "Unexpected error, device missing required algorithms");
            return null;
        }
    }

    private String d(String str) {
        try {
            return new JSONObject(str).getString("token");
        } catch (JSONException unused) {
            return null;
        }
    }

    private PublicKey e(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 8)));
        } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e6) {
            Log.w("ContentValues", "Invalid key stored " + e6);
            return null;
        }
    }

    private String g() {
        String string;
        synchronized (this.f5720a) {
            string = this.f5720a.getString("|S|id", null);
        }
        return string;
    }

    private String h() {
        synchronized (this.f5720a) {
            try {
                String string = this.f5720a.getString("|S||P|", null);
                if (string == null) {
                    return null;
                }
                PublicKey e6 = e(string);
                if (e6 == null) {
                    return null;
                }
                return c(e6);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String f() {
        synchronized (this.f5720a) {
            try {
                String g6 = g();
                if (g6 != null) {
                    return g6;
                }
                return h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String i() {
        synchronized (this.f5720a) {
            try {
                for (String str : f5719c) {
                    String string = this.f5720a.getString(a(this.f5721b, str), null);
                    if (string != null && !string.isEmpty()) {
                        if (string.startsWith("{")) {
                            string = d(string);
                        }
                        return string;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
