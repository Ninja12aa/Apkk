package B8;

import K6.C;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes3.dex */
public class f extends a implements Callable<d> {
    public f(String str, int i10, c cVar, Context context, String str2, GrsBaseInfo grsBaseInfo, p405z8.c cVar2) {
        super(str, i10, cVar, context, str2, grsBaseInfo, cVar2);
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01e6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0041: MOVE (r6 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:14:0x0041 */
    @Override // java.util.concurrent.Callable
    public final d call() throws Throwable {
        HttpsURLConnection httpsURLConnectionA;
        long j10;
        String str;
        String str2;
        HttpURLConnection httpURLConnection;
        long jCurrentTimeMillis;
        String str3;
        String str4;
        String str5;
        String str6;
        Logger.i("f", "Post call execute");
        long jCurrentTimeMillis2 = 0;
        HttpURLConnection httpURLConnection2 = null;
        InputStream inputStream = null;
        byte[] bArr = null;
        try {
            try {
                try {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    try {
                        jCurrentTimeMillis2 = System.currentTimeMillis();
                        httpsURLConnectionA = C.a(this.f511e, this.f508b, this.f512f);
                        try {
                            if (httpsURLConnectionA == null) {
                                Logger.w("f", "create HttpsURLConnection instance by url return null.");
                                if (httpsURLConnectionA == null) {
                                    return null;
                                }
                                try {
                                    httpsURLConnectionA.disconnect();
                                    return null;
                                } catch (RuntimeException unused) {
                                    str5 = "f";
                                    str6 = "RequestCallableV2 disconnect HttpsURLConnection catch RuntimeException";
                                    Logger.w(str5, str6);
                                    return null;
                                } catch (Throwable unused2) {
                                    str5 = "f";
                                    str6 = "RequestCallableV2 disconnect HttpsURLConnection catch Throwable";
                                    Logger.w(str5, str6);
                                    return null;
                                }
                            }
                            httpsURLConnectionA.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                            httpsURLConnectionA.setRequestProperty("Connection", "close");
                            httpsURLConnectionA.setRequestMethod("POST");
                            httpsURLConnectionA.setDoOutput(true);
                            httpsURLConnectionA.setDoInput(true);
                            c cVar = this.f509c;
                            String str7 = cVar != null ? cVar.f527j : "";
                            if (TextUtils.isEmpty(str7)) {
                                str7 = ContainerUtils.FIELD_DELIMITER;
                            }
                            httpsURLConnectionA.setRequestProperty("If-None-Match", str7);
                            httpsURLConnectionA.connect();
                            C.b(httpsURLConnectionA, this.f514h.a("services", ""));
                            int responseCode = httpsURLConnectionA.getResponseCode();
                            Logger.i("f", "httpsURLConnection result code:" + responseCode);
                            if (responseCode == 200) {
                                try {
                                    inputStream = httpsURLConnectionA.getInputStream();
                                    byte[] byteArray = IoUtils.toByteArray(inputStream);
                                    IoUtils.closeSecure(inputStream);
                                    bArr = byteArray;
                                } catch (Throwable th) {
                                    IoUtils.closeSecure(inputStream);
                                    throw th;
                                }
                            }
                            Map<String, List<String>> headerFields = httpsURLConnectionA.getHeaderFields();
                            httpsURLConnectionA.disconnect();
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                            jCurrentTimeMillis = System.currentTimeMillis();
                            this.f507a = new d(responseCode, headerFields, bArr == null ? new byte[0] : bArr, jElapsedRealtime2 - jElapsedRealtime);
                            try {
                                httpsURLConnectionA.disconnect();
                            } catch (RuntimeException unused3) {
                                str3 = "f";
                                str4 = "RequestCallableV2 disconnect HttpsURLConnection catch RuntimeException";
                                Logger.w(str3, str4);
                            } catch (Throwable unused4) {
                                str3 = "f";
                                str4 = "RequestCallableV2 disconnect HttpsURLConnection catch Throwable";
                                Logger.w(str3, str4);
                            }
                            long j11 = jCurrentTimeMillis;
                            d dVar = this.f507a;
                            dVar.f542n = this.f508b;
                            dVar.f533e = jCurrentTimeMillis2;
                            dVar.f534f = j11;
                            c cVar2 = this.f509c;
                            if (cVar2 != null) {
                                synchronized (cVar2) {
                                    try {
                                        cVar2.f523f.add(dVar);
                                        d dVar2 = cVar2.f521d;
                                        if (dVar2 != null && (dVar2.c() || cVar2.f521d.b())) {
                                            Logger.v("c", "grsResponseResult is ok");
                                        } else if (dVar.f531c == 503) {
                                            Logger.i("c", "GRS server open 503 limiting strategy.");
                                            E8.b.b(cVar2.f518a.getGrsParasKey(true, true, cVar2.f519b), new E8.b.a(dVar.f539k, SystemClock.elapsedRealtime()));
                                        } else {
                                            if (dVar.b()) {
                                                Logger.i("c", "GRS server open 304 Not Modified.");
                                            }
                                            if (dVar.c() || dVar.b()) {
                                                cVar2.f521d = dVar;
                                                cVar2.f520c.a(cVar2.f518a, dVar, cVar2.f519b, cVar2.f526i);
                                                for (Map.Entry entry : cVar2.f522e.entrySet()) {
                                                    if (!((String) entry.getKey()).equals(dVar.f542n) && !((Future) entry.getValue()).isCancelled()) {
                                                        Logger.i("c", "future cancel");
                                                        ((Future) entry.getValue()).cancel(true);
                                                    }
                                                }
                                            } else {
                                                Logger.v("c", "grsResponseResult has exception so need return");
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            }
                            return this.f507a;
                        } catch (IOException e10) {
                            e = e10;
                            long j12 = jCurrentTimeMillis2;
                            jCurrentTimeMillis2 = jElapsedRealtime;
                            j10 = j12;
                            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                            jCurrentTimeMillis = System.currentTimeMillis();
                            Logger.w("f", "RequestCallableV2 run task catch IOException", e);
                            this.f507a = new d(e, jElapsedRealtime3 - jCurrentTimeMillis2);
                            if (httpsURLConnectionA != null) {
                                try {
                                    httpsURLConnectionA.disconnect();
                                } catch (RuntimeException unused5) {
                                    jCurrentTimeMillis2 = j10;
                                    str3 = "f";
                                    str4 = "RequestCallableV2 disconnect HttpsURLConnection catch RuntimeException";
                                    Logger.w(str3, str4);
                                } catch (Throwable unused6) {
                                    jCurrentTimeMillis2 = j10;
                                    str3 = "f";
                                    str4 = "RequestCallableV2 disconnect HttpsURLConnection catch Throwable";
                                    Logger.w(str3, str4);
                                }
                            }
                            jCurrentTimeMillis2 = j10;
                        }
                    } catch (IOException e11) {
                        e = e11;
                        httpsURLConnectionA = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    httpURLConnection2 = httpURLConnection;
                    if (httpURLConnection2 != null) {
                        try {
                            httpURLConnection2.disconnect();
                        } catch (RuntimeException unused7) {
                            str = "f";
                            str2 = "RequestCallableV2 disconnect HttpsURLConnection catch RuntimeException";
                            Logger.w(str, str2);
                            throw th;
                        } catch (Throwable unused8) {
                            str = "f";
                            str2 = "RequestCallableV2 disconnect HttpsURLConnection catch Throwable";
                            Logger.w(str, str2);
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (IOException e12) {
                e = e12;
                httpsURLConnectionA = null;
                j10 = 0;
            }
        } catch (Throwable th4) {
            th = th4;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            throw th;
        }
    }
}
