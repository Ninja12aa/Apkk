package com.huawei.hms.framework.network.grs.g;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.Callable;
import javax.net.ssl.HttpsURLConnection;

/* loaded from: classes3.dex */
public class f extends a implements Callable<d> {
    private static final String i = "f";

    public f(String str, int i2, c cVar, Context context, String str2, GrsBaseInfo grsBaseInfo, com.huawei.hms.framework.network.grs.e.c cVar2) {
        super(str, i2, cVar, context, str2, grsBaseInfo, cVar2);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0149: MOVE (r7 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:80:0x0149 */
    /* JADX WARN: Removed duplicated region for block: B:38:0x013c  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d call() {
        HttpsURLConnection httpsURLConnection;
        HttpsURLConnection httpsURLConnection2;
        long j;
        long currentTimeMillis;
        long elapsedRealtime;
        String str = i;
        Logger.i(str, "Post call execute");
        long j2 = 0;
        HttpsURLConnection httpsURLConnection3 = null;
        InputStream inputStream = null;
        byte[] bArr = null;
        try {
            try {
                try {
                    elapsedRealtime = SystemClock.elapsedRealtime();
                    try {
                        j2 = System.currentTimeMillis();
                        httpsURLConnection2 = com.huawei.hms.framework.network.grs.h.f.a.a(c(), a(), e());
                    } catch (IOException e) {
                        e = e;
                        httpsURLConnection2 = null;
                    }
                } catch (Throwable th) {
                    th = th;
                    if (httpsURLConnection3 != null) {
                        try {
                            httpsURLConnection3.disconnect();
                        } catch (RuntimeException unused) {
                            Logger.w(i, "RequestCallableV2 disconnect HttpsURLConnection catch RuntimeException");
                        } catch (Throwable unused2) {
                            Logger.w(i, "RequestCallableV2 disconnect HttpsURLConnection catch Throwable");
                        }
                    }
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
                httpsURLConnection2 = null;
                j = 0;
            }
            try {
            } catch (IOException e3) {
                e = e3;
                long j3 = j2;
                j2 = elapsedRealtime;
                j = j3;
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                currentTimeMillis = System.currentTimeMillis();
                Logger.w(i, "RequestCallableV2 run task catch IOException", e);
                this.a = new d(e, elapsedRealtime2 - j2);
                if (httpsURLConnection2 != null) {
                    try {
                        httpsURLConnection2.disconnect();
                    } catch (RuntimeException unused3) {
                        j2 = j;
                        Logger.w(i, "RequestCallableV2 disconnect HttpsURLConnection catch RuntimeException");
                        this.a.b(c());
                        this.a.a(d());
                        this.a.b(j2);
                        this.a.a(currentTimeMillis);
                        if (b() != null) {
                        }
                        return this.a;
                    } catch (Throwable unused4) {
                        j2 = j;
                        Logger.w(i, "RequestCallableV2 disconnect HttpsURLConnection catch Throwable");
                        this.a.b(c());
                        this.a.a(d());
                        this.a.b(j2);
                        this.a.a(currentTimeMillis);
                        if (b() != null) {
                        }
                        return this.a;
                    }
                }
                j2 = j;
                this.a.b(c());
                this.a.a(d());
                this.a.b(j2);
                this.a.a(currentTimeMillis);
                if (b() != null) {
                }
                return this.a;
            }
            if (httpsURLConnection2 == null) {
                Logger.w(str, "create HttpsURLConnection instance by url return null.");
                if (httpsURLConnection2 != null) {
                    try {
                        httpsURLConnection2.disconnect();
                    } catch (RuntimeException unused5) {
                        Logger.w(i, "RequestCallableV2 disconnect HttpsURLConnection catch RuntimeException");
                    } catch (Throwable unused6) {
                        Logger.w(i, "RequestCallableV2 disconnect HttpsURLConnection catch Throwable");
                    }
                }
                return null;
            }
            httpsURLConnection2.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            httpsURLConnection2.setRequestProperty(HttpHeaders.CONNECTION, "close");
            httpsURLConnection2.setRequestMethod("POST");
            httpsURLConnection2.setDoOutput(true);
            httpsURLConnection2.setDoInput(true);
            String a = b() != null ? b().a() : "";
            if (TextUtils.isEmpty(a)) {
                a = ContainerUtils.FIELD_DELIMITER;
            }
            httpsURLConnection2.setRequestProperty(HttpHeaders.IF_NONE_MATCH, a);
            httpsURLConnection2.connect();
            com.huawei.hms.framework.network.grs.h.f.a.a(httpsURLConnection2, f().a("services", ""));
            int responseCode = httpsURLConnection2.getResponseCode();
            Logger.i(str, "httpsURLConnection result code:" + responseCode);
            if (responseCode == 200) {
                try {
                    inputStream = httpsURLConnection2.getInputStream();
                    byte[] byteArray = IoUtils.toByteArray(inputStream);
                    IoUtils.closeSecure(inputStream);
                    bArr = byteArray;
                } catch (Throwable th2) {
                    IoUtils.closeSecure(inputStream);
                    throw th2;
                }
            }
            Map headerFields = httpsURLConnection2.getHeaderFields();
            httpsURLConnection2.disconnect();
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            currentTimeMillis = System.currentTimeMillis();
            this.a = new d(responseCode, headerFields, bArr == null ? new byte[0] : bArr, elapsedRealtime3 - elapsedRealtime);
            if (httpsURLConnection2 != null) {
                try {
                    httpsURLConnection2.disconnect();
                } catch (RuntimeException unused7) {
                    Logger.w(i, "RequestCallableV2 disconnect HttpsURLConnection catch RuntimeException");
                    this.a.b(c());
                    this.a.a(d());
                    this.a.b(j2);
                    this.a.a(currentTimeMillis);
                    if (b() != null) {
                    }
                    return this.a;
                } catch (Throwable unused8) {
                    Logger.w(i, "RequestCallableV2 disconnect HttpsURLConnection catch Throwable");
                    this.a.b(c());
                    this.a.a(d());
                    this.a.b(j2);
                    this.a.a(currentTimeMillis);
                    if (b() != null) {
                    }
                    return this.a;
                }
            }
            this.a.b(c());
            this.a.a(d());
            this.a.b(j2);
            this.a.a(currentTimeMillis);
            if (b() != null) {
                b().a(this.a);
            }
            return this.a;
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection3 = httpsURLConnection;
        }
    }
}
