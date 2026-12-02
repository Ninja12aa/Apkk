package com.onesignal;

import android.net.TrafficStats;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.onesignal.OSThrowable;
import com.onesignal.OneSignal;
import java.io.InputStream;
import java.lang.Thread;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Scanner;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class OneSignalRestClient {
    private static final String BASE_URL = "https://api.onesignal.com/";
    static final String CACHE_KEY_GET_TAGS = "CACHE_KEY_GET_TAGS";
    static final String CACHE_KEY_REMOTE_PARAMS = "CACHE_KEY_REMOTE_PARAMS";
    private static final int GET_TIMEOUT = 60000;
    private static final String OS_ACCEPT_HEADER = "application/vnd.onesignal.v1+json";
    private static final String OS_API_VERSION = "1";
    private static final int THREAD_ID = 10000;
    private static final int TIMEOUT = 120000;

    OneSignalRestClient() {
    }

    private static Thread callResponseHandlerOnFailure(final ResponseHandler responseHandler, final int i6, final String str, final Throwable th) {
        if (responseHandler == null) {
            return null;
        }
        Thread thread = new Thread(new Runnable() { // from class: com.onesignal.OneSignalRestClient.6
            @Override // java.lang.Runnable
            public void run() {
                ResponseHandler.this.onFailure(i6, str, th);
            }
        }, "OS_REST_FAILURE_CALLBACK");
        thread.start();
        return thread;
    }

    private static Thread callResponseHandlerOnSuccess(final ResponseHandler responseHandler, final String str) {
        if (responseHandler == null) {
            return null;
        }
        Thread thread = new Thread(new Runnable() { // from class: com.onesignal.OneSignalRestClient.5
            @Override // java.lang.Runnable
            public void run() {
                ResponseHandler.this.onSuccess(str);
            }
        }, "OS_REST_SUCCESS_CALLBACK");
        thread.start();
        return thread;
    }

    public static void get(final String str, final ResponseHandler responseHandler, @NonNull final String str2) {
        new Thread(new Runnable() { // from class: com.onesignal.OneSignalRestClient.3
            @Override // java.lang.Runnable
            public void run() {
                OneSignalRestClient.makeRequest(str, null, null, responseHandler, OneSignalRestClient.GET_TIMEOUT, str2);
            }
        }, "OS_REST_ASYNC_GET").start();
    }

    public static void getSync(String str, ResponseHandler responseHandler, @NonNull String str2) {
        makeRequest(str, null, null, responseHandler, GET_TIMEOUT, str2);
    }

    private static int getThreadTimeout(int i6) {
        return i6 + 5000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void makeRequest(final String str, final String str2, final JSONObject jSONObject, final ResponseHandler responseHandler, final int i6, final String str3) {
        if (!OSUtils.isRunningOnMainThread()) {
            if (str2 == null || !OneSignal.shouldLogUserPrivacyConsentErrorMessageForMethodName(null)) {
                final Thread[] threadArr = new Thread[1];
                Thread thread = new Thread(new Runnable() { // from class: com.onesignal.OneSignalRestClient.4
                    @Override // java.lang.Runnable
                    public void run() {
                        threadArr[0] = OneSignalRestClient.startHTTPConnection(str, str2, jSONObject, responseHandler, i6, str3);
                    }
                }, "OS_HTTPConnection");
                thread.start();
                try {
                    thread.join(getThreadTimeout(i6));
                    if (thread.getState() != Thread.State.TERMINATED) {
                        thread.interrupt();
                    }
                    Thread thread2 = threadArr[0];
                    if (thread2 != null) {
                        thread2.join();
                        return;
                    }
                    return;
                } catch (InterruptedException e6) {
                    e6.printStackTrace();
                    return;
                }
            }
            return;
        }
        throw new OSThrowable.OSMainThreadException("Method: " + str2 + " was called from the Main Thread!");
    }

    private static HttpURLConnection newHttpURLConnection(String str) {
        return (HttpURLConnection) new URL(BASE_URL + str).openConnection();
    }

    public static void post(final String str, final JSONObject jSONObject, final ResponseHandler responseHandler) {
        new Thread(new Runnable() { // from class: com.onesignal.OneSignalRestClient.2
            @Override // java.lang.Runnable
            public void run() {
                OneSignalRestClient.makeRequest(str, "POST", jSONObject, responseHandler, OneSignalRestClient.TIMEOUT, null);
            }
        }, "OS_REST_ASYNC_POST").start();
    }

    public static void postSync(String str, JSONObject jSONObject, ResponseHandler responseHandler) {
        makeRequest(str, "POST", jSONObject, responseHandler, TIMEOUT, null);
    }

    public static void put(final String str, final JSONObject jSONObject, final ResponseHandler responseHandler) {
        new Thread(new Runnable() { // from class: com.onesignal.OneSignalRestClient.1
            @Override // java.lang.Runnable
            public void run() {
                OneSignalRestClient.makeRequest(str, "PUT", jSONObject, responseHandler, OneSignalRestClient.TIMEOUT, null);
            }
        }, "OS_REST_ASYNC_PUT").start();
    }

    public static void putSync(String str, JSONObject jSONObject, ResponseHandler responseHandler) {
        makeRequest(str, "PUT", jSONObject, responseHandler, TIMEOUT, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Thread startHTTPConnection(String str, String str2, JSONObject jSONObject, ResponseHandler responseHandler, int i6, @Nullable String str3) {
        HttpURLConnection httpURLConnection;
        Thread callResponseHandlerOnSuccess;
        String headerField;
        if (Build.VERSION.SDK_INT >= 26) {
            TrafficStats.setThreadStatsTag(THREAD_ID);
        }
        int i7 = -1;
        try {
            OneSignal.LOG_LEVEL log_level = OneSignal.LOG_LEVEL.DEBUG;
            OneSignal.Log(log_level, "OneSignalRestClient: Making request to: https://api.onesignal.com/" + str);
            httpURLConnection = newHttpURLConnection(str);
            try {
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setConnectTimeout(i6);
                httpURLConnection.setReadTimeout(i6);
                httpURLConnection.setRequestProperty("SDK-Version", "onesignal/android/" + OneSignal.getSdkVersionRaw());
                httpURLConnection.setRequestProperty("Accept", OS_ACCEPT_HEADER);
                if (jSONObject != null) {
                    httpURLConnection.setDoInput(true);
                }
                if (str2 != null) {
                    httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                    httpURLConnection.setRequestMethod(str2);
                    httpURLConnection.setDoOutput(true);
                }
                if (jSONObject != null) {
                    String unescapedEUIDString = JSONUtils.toUnescapedEUIDString(jSONObject);
                    OneSignal.Log(log_level, "OneSignalRestClient: " + str2 + " SEND JSON: " + unescapedEUIDString);
                    byte[] bytes = unescapedEUIDString.getBytes("UTF-8");
                    httpURLConnection.setFixedLengthStreamingMode(bytes.length);
                    httpURLConnection.getOutputStream().write(bytes);
                }
                if (str3 != null) {
                    String string = OneSignalPrefs.getString(OneSignalPrefs.PREFS_ONESIGNAL, OneSignalPrefs.PREFS_OS_ETAG_PREFIX + str3, null);
                    if (string != null) {
                        httpURLConnection.setRequestProperty("if-none-match", string);
                        OneSignal.Log(log_level, "OneSignalRestClient: Adding header if-none-match: " + string);
                    }
                }
                i7 = httpURLConnection.getResponseCode();
                try {
                    OneSignal.Log(OneSignal.LOG_LEVEL.VERBOSE, "OneSignalRestClient: After con.getResponseCode to: https://api.onesignal.com/" + str);
                    String str4 = "";
                    String str5 = "GET";
                    if (i7 != 200 && i7 != 202) {
                        if (i7 != 304) {
                            OneSignal.Log(log_level, "OneSignalRestClient: Failed request to: https://api.onesignal.com/" + str);
                            InputStream errorStream = httpURLConnection.getErrorStream();
                            if (errorStream == null) {
                                errorStream = httpURLConnection.getInputStream();
                            }
                            if (errorStream != null) {
                                Scanner scanner = new Scanner(errorStream, "UTF-8");
                                if (scanner.useDelimiter("\\A").hasNext()) {
                                    str4 = scanner.next();
                                }
                                scanner.close();
                                OneSignal.Log(OneSignal.LOG_LEVEL.WARN, "OneSignalRestClient: " + str2 + " RECEIVED JSON: " + str4);
                            } else {
                                OneSignal.Log(OneSignal.LOG_LEVEL.WARN, "OneSignalRestClient: " + str2 + " HTTP Code: " + i7 + " No response body!");
                                str4 = null;
                            }
                            callResponseHandlerOnSuccess = callResponseHandlerOnFailure(responseHandler, i7, str4, null);
                        } else {
                            String string2 = OneSignalPrefs.getString(OneSignalPrefs.PREFS_ONESIGNAL, OneSignalPrefs.PREFS_OS_HTTP_CACHE_PREFIX + str3, null);
                            StringBuilder sb = new StringBuilder();
                            sb.append("OneSignalRestClient: ");
                            if (str2 != null) {
                                str5 = str2;
                            }
                            sb.append(str5);
                            sb.append(" - Using Cached response due to 304: ");
                            sb.append(string2);
                            OneSignal.Log(log_level, sb.toString());
                            callResponseHandlerOnSuccess = callResponseHandlerOnSuccess(responseHandler, string2);
                        }
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        try {
                            sb2.append("OneSignalRestClient: Successfully finished request to: https://api.onesignal.com/");
                            sb2.append(str);
                            OneSignal.Log(log_level, sb2.toString());
                            Scanner scanner2 = new Scanner(httpURLConnection.getInputStream(), "UTF-8");
                            if (scanner2.useDelimiter("\\A").hasNext()) {
                                str4 = scanner2.next();
                            }
                            scanner2.close();
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("OneSignalRestClient: ");
                            if (str2 != null) {
                                str5 = str2;
                            }
                            sb3.append(str5);
                            sb3.append(" RECEIVED JSON: ");
                            sb3.append(str4);
                            OneSignal.Log(log_level, sb3.toString());
                            if (str3 != null && (headerField = httpURLConnection.getHeaderField("etag")) != null) {
                                OneSignal.Log(log_level, "OneSignalRestClient: Response has etag of " + headerField + " so caching the response.");
                                String str6 = OneSignalPrefs.PREFS_ONESIGNAL;
                                OneSignalPrefs.saveString(str6, OneSignalPrefs.PREFS_OS_ETAG_PREFIX + str3, headerField);
                                OneSignalPrefs.saveString(str6, OneSignalPrefs.PREFS_OS_HTTP_CACHE_PREFIX + str3, str4);
                            }
                            callResponseHandlerOnSuccess = callResponseHandlerOnSuccess(responseHandler, str4);
                        } catch (Throwable th) {
                            th = th;
                            i7 = i7;
                            try {
                                if (!(th instanceof ConnectException) && !(th instanceof UnknownHostException)) {
                                    OneSignal.Log(OneSignal.LOG_LEVEL.WARN, "OneSignalRestClient: " + str2 + " Error thrown from network stack. ", th);
                                    Thread callResponseHandlerOnFailure = callResponseHandlerOnFailure(responseHandler, i7, null, th);
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                    return callResponseHandlerOnFailure;
                                }
                                OneSignal.Log(OneSignal.LOG_LEVEL.INFO, "OneSignalRestClient: Could not send last request, device is offline. Throwable: " + th.getClass().getName());
                                Thread callResponseHandlerOnFailure2 = callResponseHandlerOnFailure(responseHandler, i7, null, th);
                                if (httpURLConnection != null) {
                                }
                                return callResponseHandlerOnFailure2;
                            } catch (Throwable th2) {
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                throw th2;
                            }
                        }
                    }
                    httpURLConnection.disconnect();
                    return callResponseHandlerOnSuccess;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            httpURLConnection = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class ResponseHandler {
        void onSuccess(String str) {
        }

        void onFailure(int i6, String str, Throwable th) {
        }
    }
}
