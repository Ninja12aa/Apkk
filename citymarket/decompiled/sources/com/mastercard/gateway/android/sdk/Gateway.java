package com.mastercard.gateway.android.sdk;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Base64;
import android.util.Log;
import com.google.common.net.HttpHeaders;
import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.URL;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes3.dex */
public class Gateway {

    /* renamed from: a, reason: collision with root package name */
    l f22737a = new a();

    /* renamed from: b, reason: collision with root package name */
    Gson f22738b = new Gson();

    /* renamed from: c, reason: collision with root package name */
    String f22739c;

    /* renamed from: d, reason: collision with root package name */
    Region f22740d;

    enum Method {
        PUT
    }

    public enum Region {
        ASIA_PACIFIC("ap."),
        EUROPE("eu."),
        NORTH_AMERICA("na."),
        INDIA("in."),
        CHINA("cn."),
        MTF("mtf.");

        String prefix;

        Region(String str) {
            this.prefix = str;
        }

        String getPrefix() {
            return this.prefix;
        }
    }

    public static boolean j(int i10, int i11, Intent intent, e eVar) {
        Bundle extras = intent.getExtras();
        if (extras != null) {
            for (String str : extras.keySet()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(" : ");
                sb2.append(extras.get(str) != null ? extras.get(str) : "NULL");
                Log.d("Gateway", sb2.toString());
            }
        } else {
            Log.d("Gateway", "bundle null");
        }
        if (eVar == null || i10 != 10000) {
            return false;
        }
        if (i11 != -1) {
            eVar.on3DSecureCancel();
            return true;
        }
        String stringExtra = intent.getStringExtra("com.mastercard.gateway.android.ACS_RESULT");
        Log.d("Gateway", "acsResultJson " + stringExtra);
        eVar.on3DSecureComplete(new h(stringExtra));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean m(f fVar, Message message) {
        return k(fVar, message.obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(Handler handler, i iVar) {
        Message obtainMessage = handler.obtainMessage();
        try {
            obtainMessage.obj = g(iVar);
        } catch (Exception e10) {
            obtainMessage.obj = e10;
        }
        handler.sendMessage(obtainMessage);
    }

    i c(String str, String str2, h hVar) {
        i iVar = new i();
        iVar.f22754a = i(str, str2);
        iVar.f22755b = Method.PUT;
        iVar.f22757d = hVar;
        hVar.put("device.browser", "Gateway-Android-SDK/1.1.4");
        if (Integer.parseInt(str2) < 50) {
            iVar.f22757d.put("apiOperation", "UPDATE_PAYER_DATA");
        } else {
            iVar.f22756c.put(HttpHeaders.AUTHORIZATION, d(str));
        }
        return iVar;
    }

    String d(String str) {
        return "Basic " + Base64.encodeToString(("merchant." + this.f22739c + ":" + str).getBytes(), 2);
    }

    HttpsURLConnection e(i iVar) {
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(iVar.f22754a).openConnection();
        httpsURLConnection.setSSLSocketFactory(f());
        httpsURLConnection.setConnectTimeout(15000);
        httpsURLConnection.setReadTimeout(60000);
        httpsURLConnection.setRequestMethod(iVar.f22755b.name());
        httpsURLConnection.setDoOutput(true);
        httpsURLConnection.setRequestProperty(HttpHeaders.USER_AGENT, "Gateway-Android-SDK/1.1.4");
        httpsURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, "application/json");
        Map map = iVar.f22756c;
        if (map != null) {
            for (String str : map.keySet()) {
                httpsURLConnection.setRequestProperty(str, (String) iVar.f22756c.get(str));
            }
        }
        return httpsURLConnection;
    }

    SSLSocketFactory f() {
        return new k(new j().b());
    }

    h g(i iVar) {
        String str;
        HttpsURLConnection e10 = e(iVar);
        String json = this.f22738b.toJson(iVar.f22757d);
        this.f22737a.a(e10, json);
        if (json != null) {
            OutputStream outputStream = e10.getOutputStream();
            outputStream.write(json.getBytes("UTF-8"));
            outputStream.close();
        }
        e10.connect();
        int responseCode = e10.getResponseCode();
        boolean z10 = responseCode >= 200 && responseCode < 300;
        if (e10.getDoInput()) {
            InputStream inputStream = z10 ? e10.getInputStream() : e10.getErrorStream();
            str = l(inputStream);
            inputStream.close();
        } else {
            str = null;
        }
        e10.disconnect();
        this.f22737a.b(e10, str);
        h hVar = new h(str);
        if (z10) {
            return hVar;
        }
        String str2 = (String) hVar.get("error.explanation");
        if (str2 == null) {
            str2 = "An error occurred";
        }
        g gVar = new g(str2);
        gVar.b(responseCode);
        gVar.a(hVar);
        throw gVar;
    }

    String h(String str) {
        if (Integer.valueOf(str).intValue() < 39) {
            throw new IllegalArgumentException("API version must be >= 39");
        }
        if (this.f22740d == null) {
            throw new IllegalStateException("You must initialize the the Gateway instance with a Region before use");
        }
        return "https://" + this.f22740d.getPrefix() + "gateway.mastercard.com/api/rest/version/" + str;
    }

    String i(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Session Id may not be null");
        }
        if (this.f22739c == null) {
            throw new IllegalStateException("You must initialize the the Gateway instance with a Merchant Id before use");
        }
        return h(str2) + "/merchant/" + this.f22739c + "/session/" + str;
    }

    boolean k(f fVar, Object obj) {
        if (fVar == null) {
            return true;
        }
        if (obj instanceof Throwable) {
            fVar.onError((Throwable) obj);
            return true;
        }
        fVar.onSuccess((h) obj);
        return true;
    }

    String l(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                return sb2.toString();
            }
            sb2.append(readLine);
        }
    }

    void o(final i iVar, final f fVar) {
        final Handler handler = new Handler(new Handler.Callback() { // from class: com.mastercard.gateway.android.sdk.b
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                boolean m10;
                m10 = Gateway.this.m(fVar, message);
                return m10;
            }
        });
        new Thread(new Runnable() { // from class: com.mastercard.gateway.android.sdk.c
            @Override // java.lang.Runnable
            public final void run() {
                Gateway.this.n(handler, iVar);
            }
        }).start();
    }

    public Gateway p(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Merchant ID may not be null");
        }
        this.f22739c = str;
        return this;
    }

    public Gateway q(Region region) {
        if (region == null) {
            throw new IllegalArgumentException("Region may not be null");
        }
        this.f22740d = region;
        return this;
    }

    public void r(String str, String str2, h hVar, f fVar) {
        o(c(str, str2, hVar), fVar);
    }
}
