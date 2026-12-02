package io.sentry.transport;

import O2.AbstractC0172b7;
import io.sentry.DataCategory;
import io.sentry.SentryEnvelope;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.Authenticator;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: e, reason: collision with root package name */
    public static final Charset f10360e = Charset.forName("UTF-8");

    /* renamed from: a, reason: collision with root package name */
    public final Proxy f10361a;

    /* renamed from: b, reason: collision with root package name */
    public final V0.a f10362b;

    /* renamed from: c, reason: collision with root package name */
    public final SentryOptions f10363c;

    /* renamed from: d, reason: collision with root package name */
    public final RateLimiter f10364d;

    public e(SentryOptions sentryOptions, V0.a aVar, RateLimiter rateLimiter) {
        Proxy proxy;
        Proxy.Type type;
        this.f10362b = aVar;
        this.f10363c = sentryOptions;
        this.f10364d = rateLimiter;
        SentryOptions.Proxy proxy2 = sentryOptions.getProxy();
        if (proxy2 != null) {
            String port = proxy2.getPort();
            String host = proxy2.getHost();
            if (port != null && host != null) {
                try {
                    if (proxy2.getType() != null) {
                        type = proxy2.getType();
                    } else {
                        type = Proxy.Type.HTTP;
                    }
                    proxy = new Proxy(type, new InetSocketAddress(host, Integer.parseInt(port)));
                } catch (NumberFormatException e5) {
                    this.f10363c.getLogger().C(SentryLevel.ERROR, e5, "Failed to parse Sentry Proxy port: " + proxy2.getPort() + ". Proxy is ignored", new Object[0]);
                }
                this.f10361a = proxy;
                if (proxy == null && sentryOptions.getProxy() != null) {
                    String user = sentryOptions.getProxy().getUser();
                    String pass = sentryOptions.getProxy().getPass();
                    String host2 = sentryOptions.getProxy().getHost();
                    if (user != null && pass != null && host2 != null) {
                        Authenticator.setDefault(new j(user, pass, host2));
                        return;
                    }
                    return;
                }
            }
        }
        proxy = null;
        this.f10361a = proxy;
        if (proxy == null) {
        }
    }

    public static void a(HttpURLConnection httpURLConnection) {
        try {
            httpURLConnection.getInputStream().close();
        } catch (IOException unused) {
        } finally {
            httpURLConnection.disconnect();
        }
    }

    public static String b(HttpURLConnection httpURLConnection) {
        try {
            InputStream errorStream = httpURLConnection.getErrorStream();
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, f10360e));
                try {
                    StringBuilder sb = new StringBuilder();
                    boolean z3 = true;
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        if (!z3) {
                            sb.append("\n");
                        }
                        sb.append(readLine);
                        z3 = false;
                    }
                    String sb2 = sb.toString();
                    bufferedReader.close();
                    if (errorStream != null) {
                        errorStream.close();
                    }
                    return sb2;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return "Failed to obtain error message while analyzing send failure.";
        }
    }

    public final AbstractC0172b7 c(HttpURLConnection httpURLConnection) {
        SentryOptions sentryOptions = this.f10363c;
        try {
            try {
                int responseCode = httpURLConnection.getResponseCode();
                e(httpURLConnection, responseCode);
                if (responseCode == 200) {
                    sentryOptions.getLogger().r(SentryLevel.DEBUG, "Envelope sent successfully.", new Object[0]);
                    return p.f10378a;
                }
                if (responseCode == 413) {
                    sentryOptions.getLogger().r(SentryLevel.ERROR, "Envelope was discarded by the server because it was too large. Consider reducing the size of events, breadcrumbs, or attachments. You can use the `SentryOptions.onOversizedEvent` callback to customize how oversized events are handled.", new Object[0]);
                } else {
                    sentryOptions.getLogger().r(SentryLevel.ERROR, "Request failed, API returned %s", Integer.valueOf(responseCode));
                }
                if (sentryOptions.isDebug()) {
                    sentryOptions.getLogger().r(SentryLevel.ERROR, "%s", b(httpURLConnection));
                }
                return new o(responseCode);
            } catch (IOException e5) {
                sentryOptions.getLogger().C(SentryLevel.ERROR, e5, "Error reading and logging the response stream", new Object[0]);
                a(httpURLConnection);
                return new o(-1);
            }
        } finally {
            a(httpURLConnection);
        }
    }

    public final AbstractC0172b7 d(SentryEnvelope sentryEnvelope) {
        URLConnection openConnection;
        SentryOptions sentryOptions = this.f10363c;
        sentryOptions.getSocketTagger().e();
        V0.a aVar = this.f10362b;
        URL url = (URL) aVar.f4558L;
        Proxy proxy = this.f10361a;
        if (proxy == null) {
            openConnection = url.openConnection();
        } else {
            openConnection = url.openConnection(proxy);
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
        for (Map.Entry entry : ((HashMap) aVar.f4559M).entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/x-sentry-envelope");
        httpURLConnection.setRequestProperty("Accept", "application/json");
        httpURLConnection.setRequestProperty("Connection", "close");
        httpURLConnection.setConnectTimeout(sentryOptions.getConnectionTimeoutMillis());
        httpURLConnection.setReadTimeout(sentryOptions.getReadTimeoutMillis());
        SSLSocketFactory sslSocketFactory = sentryOptions.getSslSocketFactory();
        if ((httpURLConnection instanceof HttpsURLConnection) && sslSocketFactory != null) {
            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sslSocketFactory);
        }
        httpURLConnection.connect();
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    sentryOptions.getSerializer().c(sentryEnvelope, gZIPOutputStream);
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                sentryOptions.getLogger().C(SentryLevel.ERROR, th, "An exception occurred while submitting the envelope to the Sentry server.", new Object[0]);
            } finally {
                c(httpURLConnection);
                sentryOptions.getSocketTagger().b();
            }
        }
        return c(httpURLConnection);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(HttpURLConnection httpURLConnection, int i6) {
        long parseDouble;
        String[] strArr;
        double d6;
        long parseDouble2;
        String[] strArr2;
        DataCategory dataCategory;
        String str;
        String headerField = httpURLConnection.getHeaderField("Retry-After");
        String headerField2 = httpURLConnection.getHeaderField("X-Sentry-Rate-Limits");
        RateLimiter rateLimiter = this.f10364d;
        SentryOptions sentryOptions = rateLimiter.f10340L;
        d dVar = rateLimiter.f10339H;
        double d7 = 1000.0d;
        if (headerField2 != null) {
            int i7 = -1;
            String[] split = headerField2.split(",", -1);
            int length = split.length;
            int i8 = 0;
            int i9 = 0;
            while (i9 < length) {
                String[] split2 = split[i9].replace(" ", "").split(":", i7);
                if (split2.length > 0) {
                    String str2 = split2[i8];
                    if (str2 != null) {
                        try {
                            parseDouble2 = (long) (Double.parseDouble(str2) * d7);
                            d6 = d7;
                        } catch (NumberFormatException unused) {
                        }
                        if (split2.length > 1) {
                            String str3 = split2[1];
                            dVar.getClass();
                            Date date = new Date(System.currentTimeMillis() + parseDouble2);
                            if (str3 != null && !str3.isEmpty()) {
                                String[] split3 = str3.split(";", i7);
                                int length2 = split3.length;
                                int i10 = i8;
                                while (i10 < length2) {
                                    String str4 = split3[i10];
                                    DataCategory dataCategory2 = DataCategory.Unknown;
                                    try {
                                        Charset charset = io.sentry.util.p.f10414a;
                                        if (str4 == null || str4.isEmpty()) {
                                            strArr2 = split;
                                            str = str4;
                                        } else {
                                            String[] split4 = io.sentry.util.p.f10415b.split(str4, i7);
                                            StringBuilder sb = new StringBuilder();
                                            strArr2 = split;
                                            try {
                                                for (String str5 : split4) {
                                                    sb.append(io.sentry.util.p.a(str5));
                                                }
                                                str = sb.toString();
                                            } catch (IllegalArgumentException e5) {
                                                e = e5;
                                                sentryOptions.getLogger().C(SentryLevel.INFO, e, "Unknown category: %s", str4);
                                                dataCategory = dataCategory2;
                                                if (DataCategory.Unknown.equals(dataCategory)) {
                                                }
                                                i10++;
                                                split = strArr2;
                                                i7 = -1;
                                            }
                                        }
                                        if (str != null) {
                                            dataCategory2 = DataCategory.valueOf(str);
                                        } else {
                                            sentryOptions.getLogger().r(SentryLevel.ERROR, "Couldn't capitalize: %s", str4);
                                        }
                                    } catch (IllegalArgumentException e6) {
                                        e = e6;
                                        strArr2 = split;
                                    }
                                    dataCategory = dataCategory2;
                                    if (DataCategory.Unknown.equals(dataCategory)) {
                                        rateLimiter.a(dataCategory, date, parseDouble2);
                                    }
                                    i10++;
                                    split = strArr2;
                                    i7 = -1;
                                }
                            } else {
                                strArr = split;
                                rateLimiter.a(DataCategory.All, date, parseDouble2);
                            }
                        }
                        strArr = split;
                    }
                    d6 = d7;
                    parseDouble2 = 60000;
                    if (split2.length > 1) {
                    }
                    strArr = split;
                } else {
                    strArr = split;
                    d6 = d7;
                }
                i9++;
                d7 = d6;
                split = strArr;
                i7 = -1;
                i8 = 0;
            }
            return;
        }
        if (i6 == 429) {
            if (headerField != null) {
                try {
                    parseDouble = (long) (Double.parseDouble(headerField) * 1000.0d);
                } catch (NumberFormatException unused2) {
                }
                dVar.getClass();
                rateLimiter.a(DataCategory.All, new Date(System.currentTimeMillis() + parseDouble), parseDouble);
            }
            parseDouble = 60000;
            dVar.getClass();
            rateLimiter.a(DataCategory.All, new Date(System.currentTimeMillis() + parseDouble), parseDouble);
        }
    }
}
