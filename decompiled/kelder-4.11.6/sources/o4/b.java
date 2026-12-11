package o4;

import android.app.Application;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.webkit.WebSettings;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import l4.C1561c;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final PackageManager f11432a;

    /* renamed from: b, reason: collision with root package name */
    public static final PackageInfo f11433b;

    /* renamed from: c, reason: collision with root package name */
    public static final Application f11434c;

    /* renamed from: d, reason: collision with root package name */
    public static String f11435d;

    static {
        try {
            Application c6 = C1561c.c();
            f11434c = c6;
            PackageManager packageManager = c6.getPackageManager();
            f11432a = packageManager;
            f11433b = packageManager.getPackageInfo(C1561c.c().getPackageName(), 0);
        } catch (Exception unused) {
        }
        f11435d = null;
    }

    public static String a() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress nextElement = inetAddresses.nextElement();
                    if (!nextElement.isLoopbackAddress() && (nextElement instanceof Inet4Address)) {
                        return nextElement.getHostAddress();
                    }
                }
            }
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        } catch (Exception unused) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
    }

    public static void b() {
        Exception exc;
        if (f11435d != null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        try {
            m4.e a3 = C1561c.a();
            JSONObject c6 = d.c(Long.valueOf(currentTimeMillis));
            a3.getClass();
            m4.e.f(c6, "ua_init");
            SharedPreferences sharedPreferences = C1561c.c().getApplicationContext().getSharedPreferences("com.tiktok.sdk.keystore", 0);
            exc = null;
            String string = sharedPreferences.getString("com.tiktok.user.agent", null);
            f11435d = string;
            if (TextUtils.isEmpty(string)) {
                String defaultUserAgent = WebSettings.getDefaultUserAgent(C1561c.c());
                f11435d = defaultUserAgent;
                sharedPreferences.edit().putString("com.tiktok.user.agent", defaultUserAgent.toString()).apply();
            }
        } catch (Exception e6) {
            exc = e6;
            f11435d = System.getProperty("http.agent");
        }
        if (f11435d == null) {
            f11435d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
        long currentTimeMillis2 = System.currentTimeMillis();
        try {
            JSONObject put = d.b(exc, Long.valueOf(currentTimeMillis2), 2).put("latency", currentTimeMillis2 - currentTimeMillis);
            C1561c.a().getClass();
            m4.e.f(put, "ua_end");
        } catch (Exception unused) {
        }
    }
}
