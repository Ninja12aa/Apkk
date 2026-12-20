package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.internal.components.network.http.exceptions.HttpException;
import com.google.common.net.HttpHeaders;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class AFc1pSDK {
    private final int values;

    public AFc1pSDK(int i10) {
        this.values = i10;
    }

    private static String valueOf(HttpURLConnection httpURLConnection, boolean z10) {
        BufferedReader bufferedReader;
        InputStreamReader inputStreamReader = null;
        try {
            InputStream inputStream = z10 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
            if (inputStream == null) {
                return "";
            }
            StringBuilder sb2 = new StringBuilder();
            InputStreamReader inputStreamReader2 = new InputStreamReader(inputStream);
            try {
                BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader2);
                boolean z11 = true;
                while (true) {
                    try {
                        String readLine = bufferedReader2.readLine();
                        if (readLine == null) {
                            String obj = sb2.toString();
                            inputStreamReader2.close();
                            bufferedReader2.close();
                            return obj;
                        }
                        if (!z11) {
                            sb2.append('\n');
                        }
                        sb2.append(readLine);
                        z11 = false;
                    } catch (Throwable th) {
                        inputStreamReader = inputStreamReader2;
                        bufferedReader = bufferedReader2;
                        th = th;
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
                inputStreamReader = inputStreamReader2;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0231  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AFc1iSDK<String> AFInAppEventParameterName(AFb1wSDK aFb1wSDK) {
        HttpURLConnection httpURLConnection;
        byte[] values;
        HttpURLConnection httpURLConnection2;
        BufferedOutputStream bufferedOutputStream;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            values = aFb1wSDK.values();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(aFb1wSDK.valueOf);
            sb2.append(":");
            sb2.append(aFb1wSDK.AFInAppEventParameterName);
            StringBuilder sb3 = new StringBuilder(sb2.toString());
            byte[] values2 = aFb1wSDK.values();
            if (values2 != null) {
                try {
                    String str = aFb1wSDK.AFKeystoreWrapper() ? "<encrypted>" : new String(values2);
                    sb3.append("\n payload: ");
                    sb3.append(str);
                } catch (Exception e10) {
                    e = e10;
                    httpURLConnection = null;
                    try {
                        AFc1rSDK aFc1rSDK = new AFc1rSDK(System.currentTimeMillis() - currentTimeMillis);
                        StringBuilder sb4 = new StringBuilder("error: ");
                        sb4.append(e);
                        sb4.append("\n took ");
                        sb4.append(aFc1rSDK.AFInAppEventParameterName);
                        sb4.append("ms");
                        String obj = sb4.toString();
                        StringBuilder sb5 = new StringBuilder("HTTP: [");
                        sb5.append(aFb1wSDK.hashCode());
                        sb5.append("] ");
                        sb5.append(obj);
                        AFLogger.afErrorLog(sb5.toString(), e, false, false);
                        throw new HttpException(e, aFc1rSDK);
                    } catch (Throwable th) {
                        th = th;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnection = null;
                    if (httpURLConnection != null) {
                    }
                    throw th;
                }
            }
            for (Map.Entry<String, String> entry : aFb1wSDK.AFInAppEventType.entrySet()) {
                sb3.append("\n ");
                sb3.append(entry.getKey());
                sb3.append(": ");
                sb3.append(entry.getValue());
            }
            StringBuilder sb6 = new StringBuilder("HTTP: [");
            sb6.append(aFb1wSDK.hashCode());
            sb6.append("] ");
            sb6.append((Object) sb3);
            AFLogger.afDebugLog(sb6.toString());
            httpURLConnection2 = (HttpURLConnection) new URL(aFb1wSDK.AFInAppEventParameterName).openConnection();
            try {
                httpURLConnection2.setRequestMethod(aFb1wSDK.valueOf);
                if (aFb1wSDK.AFInAppEventType()) {
                    httpURLConnection2.setUseCaches(false);
                }
                if (!aFb1wSDK.afInfoLog()) {
                    httpURLConnection2.setInstanceFollowRedirects(false);
                }
            } catch (Exception e11) {
                e = e11;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e12) {
            e = e12;
            httpURLConnection = null;
        } catch (Throwable th4) {
            th = th4;
            httpURLConnection = null;
        }
        try {
            int i10 = this.values;
            int i11 = aFb1wSDK.AFLogger;
            if (i11 != -1) {
                i10 = i11;
            }
            httpURLConnection2.setConnectTimeout(i10);
            httpURLConnection2.setReadTimeout(i10);
            httpURLConnection2.addRequestProperty(HttpHeaders.CONTENT_TYPE, aFb1wSDK.AFKeystoreWrapper() ? "application/octet-stream" : "application/json");
            for (Map.Entry<String, String> entry2 : aFb1wSDK.AFInAppEventType.entrySet()) {
                httpURLConnection2.setRequestProperty(entry2.getKey(), entry2.getValue());
            }
            boolean z10 = true;
            if (values != null) {
                httpURLConnection2.setDoOutput(true);
                StringBuilder sb7 = new StringBuilder();
                sb7.append(values.length);
                httpURLConnection2.setRequestProperty(HttpHeaders.CONTENT_LENGTH, sb7.toString());
                try {
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(httpURLConnection2.getOutputStream());
                    try {
                        bufferedOutputStream2.write(values);
                        bufferedOutputStream2.close();
                    } catch (Throwable th5) {
                        th = th5;
                        bufferedOutputStream = bufferedOutputStream2;
                        if (bufferedOutputStream != null) {
                            bufferedOutputStream.close();
                        }
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    bufferedOutputStream = null;
                }
            }
            if (httpURLConnection2.getResponseCode() / 100 != 2) {
                z10 = false;
            }
            String valueOf = aFb1wSDK.AFInAppEventParameterName() ? valueOf(httpURLConnection2, z10) : "";
            AFc1rSDK aFc1rSDK2 = new AFc1rSDK(System.currentTimeMillis() - currentTimeMillis);
            StringBuilder sb8 = new StringBuilder("response code:");
            sb8.append(httpURLConnection2.getResponseCode());
            sb8.append(" ");
            sb8.append(httpURLConnection2.getResponseMessage());
            sb8.append("\n body:");
            sb8.append(valueOf);
            sb8.append("\n took ");
            sb8.append(aFc1rSDK2.AFInAppEventParameterName);
            sb8.append("ms");
            String obj2 = sb8.toString();
            StringBuilder sb9 = new StringBuilder("HTTP: [");
            sb9.append(aFb1wSDK.hashCode());
            sb9.append("] ");
            sb9.append(obj2);
            AFLogger.afDebugLog(sb9.toString());
            HashMap hashMap = new HashMap(httpURLConnection2.getHeaderFields());
            hashMap.remove(null);
            AFc1iSDK<String> aFc1iSDK = new AFc1iSDK<>(valueOf, httpURLConnection2.getResponseCode(), z10, hashMap, aFc1rSDK2);
            httpURLConnection2.disconnect();
            return aFc1iSDK;
        } catch (Exception e13) {
            e = e13;
            httpURLConnection = httpURLConnection2;
            AFc1rSDK aFc1rSDK3 = new AFc1rSDK(System.currentTimeMillis() - currentTimeMillis);
            StringBuilder sb42 = new StringBuilder("error: ");
            sb42.append(e);
            sb42.append("\n took ");
            sb42.append(aFc1rSDK3.AFInAppEventParameterName);
            sb42.append("ms");
            String obj3 = sb42.toString();
            StringBuilder sb52 = new StringBuilder("HTTP: [");
            sb52.append(aFb1wSDK.hashCode());
            sb52.append("] ");
            sb52.append(obj3);
            AFLogger.afErrorLog(sb52.toString(), e, false, false);
            throw new HttpException(e, aFc1rSDK3);
        } catch (Throwable th7) {
            th = th7;
            httpURLConnection = httpURLConnection2;
            if (httpURLConnection != null) {
            }
            throw th;
        }
    }
}
