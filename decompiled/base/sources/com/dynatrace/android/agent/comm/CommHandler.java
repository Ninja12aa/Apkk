package com.dynatrace.android.agent.comm;

import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.TimeLineProvider;
import com.dynatrace.android.agent.comm.ssl.LocalX509TrustManager;
import com.dynatrace.android.agent.conf.Configuration;
import com.dynatrace.android.agent.events.eventsapi.EventPayloadUtility;
import com.dynatrace.android.agent.util.Utility;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.SecureRandom;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;

/* loaded from: classes.dex */
public class CommHandler {
    private Configuration configuration;
    private static final String TAG = Global.LOG_PREFIX + "CommHandler";
    private static int CONN_TIMEOUT = 10000;
    private static int READ_TIMEOUT = 30000;

    public CommHandler(Configuration configuration) {
        this.configuration = configuration;
    }

    private static boolean isGZIPStream(byte[] bArr) {
        return bArr.length >= 2 && bArr[0] == 31 && bArr[1] == -117;
    }

    private static byte[] decompress(byte[] bArr) {
        return Utility.readStream(new GZIPInputStream(new ByteArrayInputStream(bArr)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f0 A[Catch: all -> 0x00d0, TRY_ENTER, TryCatch #0 {all -> 0x00d0, blocks: (B:27:0x00cb, B:29:0x00f0, B:31:0x00f6, B:32:0x00fa, B:33:0x00ff, B:35:0x0103, B:36:0x0116, B:51:0x00d4, B:53:0x00d8, B:55:0x00de), top: B:21:0x00ba }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0103 A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:27:0x00cb, B:29:0x00f0, B:31:0x00f6, B:32:0x00fa, B:33:0x00ff, B:35:0x0103, B:36:0x0116, B:51:0x00d4, B:53:0x00d8, B:55:0x00de), top: B:21:0x00ba }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0124 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x013c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v22, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HttpResponse executeRequest(String str, String str2, boolean z) {
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2;
        BufferedInputStream bufferedInputStream3;
        byte[] bArr;
        InputStream errorStream;
        HttpURLConnection httpURLConnection = null;
        String str3 = null;
        try {
            HttpURLConnection openConnection = openConnection(new URL(str));
            try {
                openConnection.setConnectTimeout(CONN_TIMEOUT);
                openConnection.setReadTimeout(READ_TIMEOUT);
                if (!z) {
                    openConnection.setRequestProperty("Connection", "close");
                }
                Map map = AdkSettings.customBeaconHeaders;
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        openConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                ?? r8 = "Accept-Encoding";
                openConnection.addRequestProperty("Accept-Encoding", "identity, gzip");
                if (str2 != null) {
                    openConnection.setRequestProperty("Content-Type", "text/plain; charset=utf-8");
                    openConnection.setRequestProperty("Content-Encoding", "gzip");
                    openConnection.setDoOutput(true);
                    if (Global.DEBUG) {
                        Utility.zlogD(TAG, String.format("aPOST url[%s] data[%s]", str, str2));
                    }
                    String replaceMacroWithTime = EventPayloadUtility.replaceMacroWithTime(str2.replace("__tsNow__", String.valueOf(TimeLineProvider.getSystemTime())), TimeLineProvider.getSystemTimeNanos());
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(openConnection.getOutputStream());
                    gZIPOutputStream.write(replaceMacroWithTime.getBytes("utf-8"));
                    gZIPOutputStream.close();
                    bufferedInputStream2 = "utf-8";
                } else {
                    bufferedInputStream2 = r8;
                    if (Global.DEBUG) {
                        Utility.zlogD(TAG, String.format("Send status request ... %s", str));
                        bufferedInputStream2 = "Send status request ... %s";
                    }
                }
                try {
                    int responseCode = openConnection.getResponseCode();
                    String responseMessage = openConnection.getResponseMessage();
                    try {
                        bufferedInputStream3 = new BufferedInputStream(openConnection.getInputStream());
                    } catch (IOException unused) {
                        bufferedInputStream3 = null;
                    }
                    try {
                        bArr = Utility.readStream(bufferedInputStream3);
                        bufferedInputStream2 = bufferedInputStream3;
                    } catch (IOException unused2) {
                        if (!Global.DEBUG || (errorStream = openConnection.getErrorStream()) == null) {
                            bArr = null;
                            bufferedInputStream2 = bufferedInputStream3;
                        } else {
                            BufferedInputStream bufferedInputStream4 = new BufferedInputStream(errorStream);
                            try {
                                bArr = Utility.readStream(bufferedInputStream4);
                                bufferedInputStream2 = bufferedInputStream4;
                            } catch (Throwable th) {
                                th = th;
                                httpURLConnection = openConnection;
                                bufferedInputStream = bufferedInputStream4;
                                if (httpURLConnection != null) {
                                }
                                if (bufferedInputStream != null) {
                                }
                                throw th;
                            }
                        }
                        if (bArr != null) {
                        }
                        if (Global.DEBUG) {
                        }
                        HttpResponse httpResponse = new HttpResponse(responseCode, responseMessage, str3, openConnection.getHeaderFields());
                        openConnection.disconnect();
                        if (bufferedInputStream2 != null) {
                        }
                        return httpResponse;
                    }
                    if (bArr != null) {
                        if (isGZIPStream(bArr)) {
                            bArr = decompress(bArr);
                        }
                        str3 = new String(bArr);
                    }
                    if (Global.DEBUG) {
                        Utility.zlogD(TAG, String.format("Response code: %s, msg: %s, body: %s", Integer.valueOf(responseCode), responseMessage, str3));
                    }
                    HttpResponse httpResponse2 = new HttpResponse(responseCode, responseMessage, str3, openConnection.getHeaderFields());
                    openConnection.disconnect();
                    if (bufferedInputStream2 != null) {
                        try {
                            bufferedInputStream2.close();
                        } catch (IOException e) {
                            if (Global.DEBUG) {
                                Utility.zlogE(TAG, "execution of Http-Request fails", e);
                            }
                        }
                    }
                    return httpResponse2;
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnection = openConnection;
                    bufferedInputStream = bufferedInputStream2;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e2) {
                            if (Global.DEBUG) {
                                Utility.zlogE(TAG, "execution of Http-Request fails", e2);
                            }
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream2 = null;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedInputStream = null;
        }
    }

    private HttpURLConnection openConnection(URL url) {
        if (!this.configuration.getServerUrl().startsWith("https")) {
            return (HttpURLConnection) url.openConnection();
        }
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
        Configuration configuration = this.configuration;
        if (configuration.keyStore == null && configuration.certificateValidation) {
            return httpsURLConnection;
        }
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        Configuration configuration2 = this.configuration;
        sSLContext.init(configuration2.keyManagers, new TrustManager[]{new LocalX509TrustManager(configuration2.keyStore, !configuration2.certificateValidation)}, new SecureRandom());
        httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
        return httpsURLConnection;
    }
}
