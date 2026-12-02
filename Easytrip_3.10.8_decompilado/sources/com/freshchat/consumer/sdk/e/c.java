package com.freshchat.consumer.sdk.e;

import android.content.Context;
import android.os.Build;
import com.freshchat.consumer.sdk.j.ad;
import com.freshchat.consumer.sdk.j.as;
import com.freshchat.consumer.sdk.j.cw;
import com.freshchat.consumer.sdk.j.k;
import com.freshchat.consumer.sdk.j.q;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import lib.android.paypal.com.magnessdk.c;

/* loaded from: classes3.dex */
public class c {
    private int eA = 10000;
    private int eB = 45000;
    private final Context ez;
    private final String iq;

    public c(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.ez = applicationContext;
        this.iq = cw.bu(applicationContext);
    }

    public static InputStream a(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getInputStream();
        } catch (IOException unused) {
            return httpURLConnection.getErrorStream();
        }
    }

    public static String a(d dVar) {
        try {
            return ad.a(dVar.getInputStream(), com.freshchat.consumer.sdk.b.b.da);
        } catch (Exception e) {
            q.a(e);
            return "";
        }
    }

    public static Map<String, String> ah(String str) throws IOException {
        HashMap hashMap = new HashMap();
        if (as.a(str)) {
            hashMap.put("Content-Type", str);
        }
        return hashMap;
    }

    private d b(HttpURLConnection httpURLConnection) throws IOException {
        InputStream a = a(httpURLConnection);
        d dVar = new d();
        dVar.setInputStream(a);
        dVar.setStatusCode(httpURLConnection.getResponseCode());
        dVar.a(httpURLConnection.getHeaderFields());
        return dVar;
    }

    public d a(String str, Map<String, String> map) {
        try {
            HttpURLConnection a = a(str, "GET", map);
            a.setInstanceFollowRedirects(true);
            return b(a);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public HttpURLConnection a(String str, String str2, Map<String, String> map) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod(str2);
        httpURLConnection.setDoInput(true);
        if (!"GET".equals(str2)) {
            httpURLConnection.setDoOutput(true);
            if (!map.containsKey("Content-Type")) {
                httpURLConnection.setRequestProperty("Content-Type", "application/json");
            }
            httpURLConnection.setUseCaches(false);
        }
        httpURLConnection.setRequestProperty("Accept", "application/json");
        httpURLConnection.setRequestProperty("X-FC-Platform", c.b.c);
        httpURLConnection.setRequestProperty("X-SDK-Version-Code", String.valueOf(502));
        httpURLConnection.setRequestProperty("User-Agent", "FC-Android(" + Build.VERSION.RELEASE + ")(5.0.2)(" + Build.MODEL + ")(" + this.ez.getPackageName() + ")(" + this.iq + ")");
        httpURLConnection.setRequestProperty("X-App-Package-Name", this.ez.getPackageName());
        if (k.d(map)) {
            for (String str3 : map.keySet()) {
                String str4 = map.get(str3);
                if (as.a(str4)) {
                    httpURLConnection.setRequestProperty(str3, str4);
                }
            }
        }
        httpURLConnection.setConnectTimeout(da());
        httpURLConnection.setReadTimeout(getReadTimeout());
        httpURLConnection.connect();
        return httpURLConnection;
    }

    public d ae(String str) {
        return a(str, new HashMap());
    }

    public d af(String str) {
        try {
            return b(e(str, "PUT"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public d ag(String str) {
        return c(str, null);
    }

    public d c(String str, String str2) {
        try {
            HttpURLConnection e = e(str, "POST");
            OutputStream outputStream = e.getOutputStream();
            if (as.a(str2)) {
                outputStream.write(str2.getBytes(com.freshchat.consumer.sdk.b.b.da));
            }
            outputStream.flush();
            outputStream.close();
            return b(e);
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    public d d(String str, String str2) {
        try {
            HttpURLConnection e = e(str, "PUT");
            OutputStream outputStream = e.getOutputStream();
            outputStream.write(str2.getBytes(com.freshchat.consumer.sdk.b.b.da));
            outputStream.flush();
            outputStream.close();
            return b(e);
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    public int da() {
        return this.eA;
    }

    public HttpURLConnection e(String str, String str2) throws IOException {
        return a(str, str2, new HashMap());
    }

    public int getReadTimeout() {
        return this.eB;
    }
}
