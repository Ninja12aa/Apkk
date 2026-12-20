package com.appsflyer.internal;

import android.graphics.PointF;
import android.media.AudioTrack;
import android.net.TrafficStats;
import android.os.Process;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.appsflyer.AFLogger;
import com.google.api.client.http.HttpMethods;
import com.google.common.net.HttpHeaders;
import com.google.firebase.messaging.Constants;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

@Deprecated
/* loaded from: classes.dex */
public final class AFa1lSDK {
    private final AFe1sSDK valueOf;

    public interface AFa1wSDK {
        void AFInAppEventType(String str);

        void AFKeystoreWrapper(String str, String str2, String str3);
    }

    AFa1lSDK() {
    }

    public AFa1lSDK(AFe1sSDK aFe1sSDK) {
        this.valueOf = aFe1sSDK;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final HttpURLConnection AFInAppEventType(String str) {
        String str2;
        HttpURLConnection httpURLConnection;
        AFe1sSDK aFe1sSDK = this.valueOf;
        String str3 = aFe1sSDK.AFLogger;
        String jSONObject = AFa1mSDK.valueOf((Map<String, ?>) aFe1sSDK.valueOf()).toString();
        boolean afInfoLog = this.valueOf.afInfoLog();
        boolean afErrorLogForExcManagerOnly = this.valueOf.afErrorLogForExcManagerOnly();
        boolean level = this.valueOf.getLevel();
        boolean AFInAppEventType = this.valueOf.AFInAppEventType();
        str2 = "";
        byte[] bytes = jSONObject.getBytes();
        HttpURLConnection httpURLConnection2 = null;
        if (afInfoLog) {
            return null;
        }
        boolean z10 = true;
        try {
            URL url = new URL(str3);
            if (level) {
                try {
                    AFb1nSDK.AFInAppEventType().AFInAppEventType(url.toString(), jSONObject);
                    int length = jSONObject.getBytes("UTF-8").length;
                    StringBuilder sb2 = new StringBuilder("call = ");
                    sb2.append(url);
                    sb2.append("; size = ");
                    sb2.append(length);
                    sb2.append(" byte");
                    sb2.append(length > 1 ? "s" : "");
                    sb2.append("; body = ");
                    sb2.append(jSONObject);
                    AFb1rSDK.AFInAppEventType(sb2.toString());
                } catch (Throwable th) {
                    th = th;
                    AFLogger.afErrorLog("Error while calling ".concat(String.valueOf(str3)), th);
                    httpURLConnection = httpURLConnection2;
                    StringBuilder sb3 = new StringBuilder("Connection ");
                    sb3.append(z10 ? Constants.IPC_BUNDLE_KEY_SEND_ERROR : "call succeeded");
                    sb3.append(": ");
                    sb3.append(str2);
                    AFLogger.afInfoLog(sb3.toString());
                    return httpURLConnection;
                }
            }
            TrafficStats.setThreadStatsTag("AppsFlyer".hashCode());
            httpURLConnection = (HttpURLConnection) url.openConnection();
            try {
                httpURLConnection.setReadTimeout(30000);
                httpURLConnection.setConnectTimeout(30000);
                httpURLConnection.setRequestMethod(HttpMethods.POST);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, AFInAppEventType ? "application/octet-stream" : "application/json");
                OutputStream outputStream = httpURLConnection.getOutputStream();
                if (AFInAppEventType) {
                    try {
                        try {
                            bytes = (byte[]) ((Class) com.appsflyer.internal.AFa1wSDK.values(32 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 31 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16))).getDeclaredMethod("valueOf", byte[].class).invoke(((Class) com.appsflyer.internal.AFa1wSDK.values(Process.getGidForName("") + 32, TextUtils.indexOf("", "") + 31, (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1))).getMethod("values", String.class).invoke(null, str), bytes);
                        } catch (Throwable th2) {
                            Throwable cause = th2.getCause();
                            if (cause != null) {
                                throw cause;
                            }
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        Throwable cause2 = th3.getCause();
                        if (cause2 != null) {
                            throw cause2;
                        }
                        throw th3;
                    }
                }
                outputStream.write(bytes);
                outputStream.close();
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                str2 = afErrorLogForExcManagerOnly ? AFb1zSDK.AFKeystoreWrapper(httpURLConnection) : "";
                if (level) {
                    AFb1nSDK.AFInAppEventType().values(url.toString(), responseCode, str2);
                }
                if (responseCode == 200) {
                    AFLogger.afInfoLog("Status 200 ok");
                    z10 = false;
                }
            } catch (Throwable th4) {
                th = th4;
                httpURLConnection2 = httpURLConnection;
                AFLogger.afErrorLog("Error while calling ".concat(String.valueOf(str3)), th);
                httpURLConnection = httpURLConnection2;
                StringBuilder sb32 = new StringBuilder("Connection ");
                sb32.append(z10 ? Constants.IPC_BUNDLE_KEY_SEND_ERROR : "call succeeded");
                sb32.append(": ");
                sb32.append(str2);
                AFLogger.afInfoLog(sb32.toString());
                return httpURLConnection;
            }
        } catch (Throwable th5) {
            th = th5;
        }
        StringBuilder sb322 = new StringBuilder("Connection ");
        sb322.append(z10 ? Constants.IPC_BUNDLE_KEY_SEND_ERROR : "call succeeded");
        sb322.append(": ");
        sb322.append(str2);
        AFLogger.afInfoLog(sb322.toString());
        return httpURLConnection;
    }
}
