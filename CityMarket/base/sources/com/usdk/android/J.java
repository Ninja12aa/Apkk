package com.usdk.android;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;

/* JADX INFO: loaded from: classes3.dex */
public final class J {

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f26065a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte[] f26066b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f26067c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f26068d;

        public a(J j10) {
        }
    }

    public static byte[] c(InputStream inputStream) {
        if (inputStream == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i10 = inputStream.read(bArr);
                if (i10 <= 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i10);
            }
            return byteArrayOutputStream.toByteArray();
        } finally {
            try {
                byteArrayOutputStream.close();
            } catch (Exception e10) {
                Log.e("X", "Failed to close ByteArrayOutputStream!", e10);
            }
        }
    }

    public final a a(String str) throws Throwable {
        a aVar = new a(this);
        HttpURLConnection httpURLConnection = null;
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection2.setConnectTimeout(10000);
                httpURLConnection2.setReadTimeout(10000);
                if (!(httpURLConnection2 instanceof HttpsURLConnection)) {
                    throw new IOException("Supported only TLS connections with ACS");
                }
                SSLContext sSLContext = SSLContext.getInstance("TLSv1.2");
                sSLContext.init(null, null, null);
                ((HttpsURLConnection) httpURLConnection2).setSSLSocketFactory(sSLContext.getSocketFactory());
                httpURLConnection2.setRequestMethod("GET");
                aVar.f26068d = httpURLConnection2.getResponseCode();
                aVar.f26067c = httpURLConnection2.getHeaderField("Content-Type");
                if (aVar.f26068d > 299) {
                    aVar.f26066b = c(httpURLConnection2.getErrorStream());
                } else {
                    aVar.f26065a = true;
                    aVar.f26066b = c(httpURLConnection2.getInputStream());
                }
                httpURLConnection2.disconnect();
                return aVar;
            } catch (Throwable th) {
                th = th;
                httpURLConnection = httpURLConnection2;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final a b(String str, String str2, HashMap map, boolean z10) throws Throwable {
        a aVar = new a(this);
        HttpURLConnection httpURLConnection = null;
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str2).openConnection();
            try {
                httpURLConnection2.setConnectTimeout(10000);
                httpURLConnection2.setReadTimeout(10000);
                if (httpURLConnection2 instanceof HttpsURLConnection) {
                    SSLContext sSLContext = SSLContext.getInstance("TLSv1.2");
                    sSLContext.init(null, null, null);
                    ((HttpsURLConnection) httpURLConnection2).setSSLSocketFactory(sSLContext.getSocketFactory());
                } else if (!z10) {
                    throw new IOException("Supported only TLS connections");
                }
                httpURLConnection2.setRequestMethod("POST");
                httpURLConnection2.setDoOutput(true);
                for (Map.Entry entry : map.entrySet()) {
                    httpURLConnection2.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                OutputStream outputStream = httpURLConnection2.getOutputStream();
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, UsdkThreeDS2ServiceImpl.f26111h);
                outputStreamWriter.write(str);
                outputStreamWriter.flush();
                outputStreamWriter.close();
                outputStream.close();
                aVar.f26068d = httpURLConnection2.getResponseCode();
                aVar.f26067c = httpURLConnection2.getHeaderField("Content-Type");
                if (aVar.f26068d > 299) {
                    aVar.f26066b = c(httpURLConnection2.getErrorStream());
                } else {
                    aVar.f26065a = true;
                    aVar.f26066b = c(httpURLConnection2.getInputStream());
                }
                httpURLConnection2.disconnect();
                return aVar;
            } catch (Throwable th) {
                th = th;
                httpURLConnection = httpURLConnection2;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
