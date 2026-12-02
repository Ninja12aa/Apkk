package com.huawei.hms.opendevice;

import android.content.Context;
import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.secure.android.common.ssl.SecureSSLSocketFactory;
import com.huawei.secure.android.common.util.IOUtil;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* compiled from: HttpClient.java */
/* loaded from: classes5.dex */
public abstract class d {

    /* compiled from: HttpClient.java */
    /* loaded from: classes5.dex */
    private enum a {
        GET("GET"),
        POST("POST");

        public String d;

        a(String str) {
            this.d = str;
        }

        public String a() {
            return this.d;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23, types: [java.io.OutputStream, java.io.FilterOutputStream, java.io.BufferedOutputStream] */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v26, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static String a(Context context, String str, String str2, Map<String, String> map) {
        Throwable th;
        OutputStream outputStream;
        InputStream inputStream;
        ?? r12;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        BufferedInputStream bufferedInputStream;
        InputStream inputStream2;
        OutputStream outputStream2;
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        if (str2 == 0 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        int i = -1;
        try {
            try {
                context = a((Context) context, (String) str, map, a.POST.a());
                if (context == 0) {
                    IOUtil.closeSecure((OutputStream) null);
                    IOUtil.closeSecure((InputStream) null);
                    IOUtil.closeSecure((InputStream) null);
                    s.a((HttpURLConnection) context);
                    HMSLog.i("PushHttpClient", "close connection");
                    return null;
                }
                try {
                    str = new BufferedOutputStream(context.getOutputStream());
                } catch (IOException unused) {
                    obj6 = null;
                    obj5 = context;
                    str2 = obj6;
                    context = obj5;
                    str = obj6;
                    bufferedInputStream = str2;
                    HMSLog.w("PushHttpClient", "http execute encounter IOException - http code:" + i);
                    httpURLConnection = context;
                    outputStream2 = str;
                    inputStream2 = str2;
                    IOUtil.closeSecure(outputStream2);
                    IOUtil.closeSecure(inputStream2);
                    IOUtil.closeSecure((InputStream) bufferedInputStream);
                    s.a(httpURLConnection);
                    HMSLog.i("PushHttpClient", "close connection");
                    return null;
                } catch (RuntimeException unused2) {
                    obj4 = null;
                    obj3 = context;
                    str2 = obj4;
                    context = obj3;
                    str = obj4;
                    bufferedInputStream = str2;
                    HMSLog.w("PushHttpClient", "http execute encounter RuntimeException - http code:" + i);
                    httpURLConnection = context;
                    outputStream2 = str;
                    inputStream2 = str2;
                    IOUtil.closeSecure(outputStream2);
                    IOUtil.closeSecure(inputStream2);
                    IOUtil.closeSecure((InputStream) bufferedInputStream);
                    s.a(httpURLConnection);
                    HMSLog.i("PushHttpClient", "close connection");
                    return null;
                } catch (Exception unused3) {
                    obj2 = null;
                    obj = context;
                    str2 = obj2;
                    context = obj;
                    str = obj2;
                    bufferedInputStream = str2;
                    HMSLog.w("PushHttpClient", "http execute encounter unknown exception - http code:" + i);
                    httpURLConnection = context;
                    outputStream2 = str;
                    inputStream2 = str2;
                    IOUtil.closeSecure(outputStream2);
                    IOUtil.closeSecure(inputStream2);
                    IOUtil.closeSecure((InputStream) bufferedInputStream);
                    s.a(httpURLConnection);
                    HMSLog.i("PushHttpClient", "close connection");
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    str = 0;
                    str2 = 0;
                }
                try {
                    str.write(str2.getBytes("UTF-8"));
                    str.flush();
                    i = context.getResponseCode();
                    HMSLog.d("PushHttpClient", "http post response code: " + i);
                    if (i >= 400) {
                        str2 = context.getErrorStream();
                    } else {
                        str2 = context.getInputStream();
                    }
                    try {
                        bufferedInputStream = new BufferedInputStream(str2);
                        try {
                            String a2 = s.a((InputStream) bufferedInputStream);
                            IOUtil.closeSecure((OutputStream) str);
                            IOUtil.closeSecure((InputStream) str2);
                            IOUtil.closeSecure((InputStream) bufferedInputStream);
                            s.a((HttpURLConnection) context);
                            HMSLog.i("PushHttpClient", "close connection");
                            return a2;
                        } catch (IOException unused4) {
                            HMSLog.w("PushHttpClient", "http execute encounter IOException - http code:" + i);
                            httpURLConnection = context;
                            outputStream2 = str;
                            inputStream2 = str2;
                            IOUtil.closeSecure(outputStream2);
                            IOUtil.closeSecure(inputStream2);
                            IOUtil.closeSecure((InputStream) bufferedInputStream);
                            s.a(httpURLConnection);
                            HMSLog.i("PushHttpClient", "close connection");
                            return null;
                        } catch (RuntimeException unused5) {
                            HMSLog.w("PushHttpClient", "http execute encounter RuntimeException - http code:" + i);
                            httpURLConnection = context;
                            outputStream2 = str;
                            inputStream2 = str2;
                            IOUtil.closeSecure(outputStream2);
                            IOUtil.closeSecure(inputStream2);
                            IOUtil.closeSecure((InputStream) bufferedInputStream);
                            s.a(httpURLConnection);
                            HMSLog.i("PushHttpClient", "close connection");
                            return null;
                        } catch (Exception unused6) {
                            HMSLog.w("PushHttpClient", "http execute encounter unknown exception - http code:" + i);
                            httpURLConnection = context;
                            outputStream2 = str;
                            inputStream2 = str2;
                            IOUtil.closeSecure(outputStream2);
                            IOUtil.closeSecure(inputStream2);
                            IOUtil.closeSecure((InputStream) bufferedInputStream);
                            s.a(httpURLConnection);
                            HMSLog.i("PushHttpClient", "close connection");
                            return null;
                        }
                    } catch (IOException unused7) {
                        bufferedInputStream = null;
                    } catch (RuntimeException unused8) {
                        bufferedInputStream = null;
                    } catch (Exception unused9) {
                        bufferedInputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        map = null;
                        httpURLConnection2 = context;
                        outputStream = str;
                        inputStream = str2;
                        r12 = map;
                        IOUtil.closeSecure(outputStream);
                        IOUtil.closeSecure(inputStream);
                        IOUtil.closeSecure((InputStream) r12);
                        s.a(httpURLConnection2);
                        HMSLog.i("PushHttpClient", "close connection");
                        throw th;
                    }
                } catch (IOException unused10) {
                    str2 = 0;
                    context = context;
                    str = str;
                    bufferedInputStream = str2;
                    HMSLog.w("PushHttpClient", "http execute encounter IOException - http code:" + i);
                    httpURLConnection = context;
                    outputStream2 = str;
                    inputStream2 = str2;
                    IOUtil.closeSecure(outputStream2);
                    IOUtil.closeSecure(inputStream2);
                    IOUtil.closeSecure((InputStream) bufferedInputStream);
                    s.a(httpURLConnection);
                    HMSLog.i("PushHttpClient", "close connection");
                    return null;
                } catch (RuntimeException unused11) {
                    str2 = 0;
                    context = context;
                    str = str;
                    bufferedInputStream = str2;
                    HMSLog.w("PushHttpClient", "http execute encounter RuntimeException - http code:" + i);
                    httpURLConnection = context;
                    outputStream2 = str;
                    inputStream2 = str2;
                    IOUtil.closeSecure(outputStream2);
                    IOUtil.closeSecure(inputStream2);
                    IOUtil.closeSecure((InputStream) bufferedInputStream);
                    s.a(httpURLConnection);
                    HMSLog.i("PushHttpClient", "close connection");
                    return null;
                } catch (Exception unused12) {
                    str2 = 0;
                    context = context;
                    str = str;
                    bufferedInputStream = str2;
                    HMSLog.w("PushHttpClient", "http execute encounter unknown exception - http code:" + i);
                    httpURLConnection = context;
                    outputStream2 = str;
                    inputStream2 = str2;
                    IOUtil.closeSecure(outputStream2);
                    IOUtil.closeSecure(inputStream2);
                    IOUtil.closeSecure((InputStream) bufferedInputStream);
                    s.a(httpURLConnection);
                    HMSLog.i("PushHttpClient", "close connection");
                    return null;
                } catch (Throwable th4) {
                    th = th4;
                    str2 = 0;
                    str = str;
                    map = str2;
                    httpURLConnection2 = context;
                    outputStream = str;
                    inputStream = str2;
                    r12 = map;
                    IOUtil.closeSecure(outputStream);
                    IOUtil.closeSecure(inputStream);
                    IOUtil.closeSecure((InputStream) r12);
                    s.a(httpURLConnection2);
                    HMSLog.i("PushHttpClient", "close connection");
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (IOException unused13) {
            obj5 = null;
            obj6 = null;
        } catch (RuntimeException unused14) {
            obj3 = null;
            obj4 = null;
        } catch (Exception unused15) {
            obj = null;
            obj2 = null;
        } catch (Throwable th6) {
            th = th6;
            outputStream = null;
            inputStream = null;
            r12 = 0;
            IOUtil.closeSecure(outputStream);
            IOUtil.closeSecure(inputStream);
            IOUtil.closeSecure((InputStream) r12);
            s.a(httpURLConnection2);
            HMSLog.i("PushHttpClient", "close connection");
            throw th;
        }
    }

    public static HttpURLConnection a(Context context, String str, Map<String, String> map, String str2) throws Exception {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        a(context, httpURLConnection);
        httpURLConnection.setRequestMethod(str2);
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(15000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setRequestProperty("Content-type", "application/json; charset=UTF-8");
        httpURLConnection.setRequestProperty(HttpHeaders.CONNECTION, "close");
        if (map != null && map.size() >= 1) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key != null && !TextUtils.isEmpty(key)) {
                    httpURLConnection.setRequestProperty(key, URLEncoder.encode(entry.getValue() == null ? "" : entry.getValue(), "UTF-8"));
                }
            }
        }
        return httpURLConnection;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(Context context, HttpURLConnection httpURLConnection) throws Exception {
        SecureSSLSocketFactory secureSSLSocketFactory;
        if (httpURLConnection instanceof HttpsURLConnection) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            try {
                secureSSLSocketFactory = SecureSSLSocketFactory.getInstance(context);
            } catch (IOException unused) {
                HMSLog.w("PushHttpClient", "Get SocketFactory IO Exception.");
                secureSSLSocketFactory = null;
                if (secureSSLSocketFactory != null) {
                }
            } catch (IllegalAccessException unused2) {
                HMSLog.w("PushHttpClient", "Get SocketFactory Illegal Access Exception.");
                secureSSLSocketFactory = null;
                if (secureSSLSocketFactory != null) {
                }
            } catch (IllegalArgumentException unused3) {
                HMSLog.w("PushHttpClient", "Get SocketFactory Illegal Argument Exception.");
                secureSSLSocketFactory = null;
                if (secureSSLSocketFactory != null) {
                }
            } catch (KeyStoreException unused4) {
                HMSLog.w("PushHttpClient", "Get SocketFactory Key Store exception.");
                secureSSLSocketFactory = null;
                if (secureSSLSocketFactory != null) {
                }
            } catch (NoSuchAlgorithmException unused5) {
                HMSLog.w("PushHttpClient", "Get SocketFactory Algorithm Exception.");
                secureSSLSocketFactory = null;
                if (secureSSLSocketFactory != null) {
                }
            } catch (GeneralSecurityException unused6) {
                HMSLog.w("PushHttpClient", "Get SocketFactory General Security Exception.");
                secureSSLSocketFactory = null;
                if (secureSSLSocketFactory != null) {
                }
            }
            if (secureSSLSocketFactory != null) {
                httpsURLConnection.setSSLSocketFactory(secureSSLSocketFactory);
                httpsURLConnection.setHostnameVerifier(SecureSSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
                return;
            }
            throw new Exception("No ssl socket factory set.");
        }
    }
}
