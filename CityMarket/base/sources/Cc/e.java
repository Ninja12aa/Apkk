package Cc;

import E.L;
import O.AbstractC0961l;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import androidx.camera.camera2.impl.C1322k;
import androidx.camera.core.F;
import androidx.camera.core.impl.CameraCaptureFailure;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.crashlytics.FlutterFirebaseCrashlyticsPlugin;
import io.flutter.plugins.webviewflutter.WebViewClientProxyApi;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import p174kotlin.jvm.functions.Function1;
import p357w7.o;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1063e;

    public /* synthetic */ e(MethodChannel.Result result, String str, String str2, Object obj, int i10) {
        this.f1059a = i10;
        this.f1062d = result;
        this.f1060b = str;
        this.f1061c = str2;
        this.f1063e = obj;
    }

    public /* synthetic */ e(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f1059a = i10;
        this.f1060b = obj;
        this.f1061c = obj2;
        this.f1062d = obj3;
        this.f1063e = obj4;
    }

    public /* synthetic */ e(o oVar, String str, Map map, List list) {
        this.f1059a = 8;
        this.f1061c = oVar;
        this.f1060b = str;
        this.f1062d = map;
        this.f1063e = list;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x017d  */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        HttpsURLConnection httpsURLConnection;
        Exception exc;
        HttpsURLConnection httpsURLConnectionA;
        Z2.c cVar;
        Z2.c cVarB;
        BufferedWriter bufferedWriter = null;
        Object obj = this.f1063e;
        Object obj2 = this.f1062d;
        Object obj3 = this.f1060b;
        Object obj4 = this.f1061c;
        switch (this.f1059a) {
            case 0:
                FlutterFirebaseCrashlyticsPlugin.setCustomKey$lambda$0((String) obj3, (String) obj4, (Function1) obj2, (FlutterFirebaseCrashlyticsPlugin) obj);
                return;
            case 1:
                U2.c cVar2 = (U2.c) obj3;
                W2.b bVar = cVar2.f8290a;
                cVar2.f8292c.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    cVar2.f8291b.getClass();
                    httpsURLConnectionA = p352w2.a.a(bVar);
                    try {
                        try {
                            U2.c.a(httpsURLConnectionA, bVar);
                            httpsURLConnectionA.setConnectTimeout(20000);
                            httpsURLConnectionA.connect();
                            U2.c.c(httpsURLConnectionA, bVar);
                            cVarB = cVar2.b(httpsURLConnectionA);
                            try {
                                f3.d.a aVar = p083f3.d.f27256h;
                                p098g3.j jVar = new p098g3.j(cVarB, jCurrentTimeMillis, bVar);
                                aVar.getClass();
                                f3.d.a.a(jVar, false);
                                f3.d.a.c(aVar, new p098g3.j(cVarB, jCurrentTimeMillis, null, 4, null));
                                httpsURLConnectionA.disconnect();
                                exc = null;
                            } catch (Exception e10) {
                                exc = e10;
                                cVar = cVarB;
                                if (httpsURLConnectionA != null) {
                                    httpsURLConnectionA.disconnect();
                                }
                                cVarB = cVar;
                            }
                        } catch (Exception e11) {
                            exc = e11;
                            cVar = null;
                            if (httpsURLConnectionA != null) {
                                httpsURLConnectionA.disconnect();
                            }
                            cVarB = cVar;
                            U2.e eVar = (U2.e) obj4;
                            eVar.f8302e.a(new U2.d(eVar, (W2.b) obj2, new p304t2.c(cVarB, exc), (p224o2.a) obj, 0));
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        httpsURLConnection = httpsURLConnectionA;
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        throw th;
                    }
                } catch (Exception e12) {
                    exc = e12;
                    httpsURLConnectionA = null;
                } catch (Throwable th2) {
                    th = th2;
                    httpsURLConnection = null;
                }
                U2.e eVar2 = (U2.e) obj4;
                eVar2.f8302e.a(new U2.d(eVar2, (W2.b) obj2, new p304t2.c(cVarB, exc), (p224o2.a) obj, 0));
                return;
            case 2:
                F f10 = (F) obj4;
                Map map = (Map) obj2;
                h0.b.a aVar2 = (h0.b.a) obj;
                W.h hVar = (W.h) obj3;
                hVar.getClass();
                try {
                    hVar.f8639a.e(f10, map);
                    aVar2.a(null);
                    return;
                } catch (RuntimeException e13) {
                    aVar2.c(e13);
                    return;
                }
            case 3:
                ((X8.b.a) obj2).f9612a.error((String) obj3, (String) obj4, obj);
                return;
            case 4:
                ((p009a9.h) obj2).f10646a.error((String) obj3, (String) obj4, obj);
                return;
            case 5:
                C1322k.a aVar3 = C1322k.f12233d;
                ((C1322k) obj4).getClass();
                ((AbstractC0961l) obj3).c(C1322k.d((L) obj2), (CameraCaptureFailure) obj);
                return;
            case 6:
                HashMap map2 = new HashMap();
                map2.put("campaignId", (String) obj3);
                String str = (String) obj4;
                if (str != null) {
                    map2.put("sid", str);
                }
                String str2 = (String) obj2;
                if (str2 != null) {
                    map2.put("url", str2);
                }
                ((p052d4.c) obj).f26453b.g("inapp:viewed", map2, null);
                return;
            case 7:
                ((WebViewClientProxyApi.WebViewClientImpl) obj3).lambda$onReceivedSslError$25((WebView) obj4, (SslErrorHandler) obj2, (SslError) obj);
                return;
            default:
                o oVar = (o) obj4;
                String reference = oVar.f36864g.getReference();
                String str3 = (String) obj3;
                p357w7.h hVar2 = oVar.f36858a;
                if (reference != null) {
                    hVar2.i(str3, oVar.f36864g.getReference());
                }
                Map<String, String> map3 = (Map) obj2;
                if (!map3.isEmpty()) {
                    hVar2.h(str3, map3, false);
                }
                List list = (List) obj;
                if (list.isEmpty()) {
                    return;
                }
                File fileC = hVar2.f36829a.c(str3, "rollouts-state");
                try {
                    if (list.isEmpty()) {
                        p357w7.h.g(fileC, "Rollout state is empty for session: " + str3);
                        return;
                    }
                    try {
                        String strE = p357w7.h.e(list);
                        BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileC), p357w7.h.f36828b));
                        try {
                            bufferedWriter2.write(strE);
                            bufferedWriter2.flush();
                            CommonUtils.b(bufferedWriter2, "Failed to close rollouts state file.");
                        } catch (Exception e14) {
                            e = e14;
                            bufferedWriter = bufferedWriter2;
                            p293s7.f.f35828b.g("Error serializing rollouts state.", e);
                            p357w7.h.f(fileC);
                            CommonUtils.b(bufferedWriter, "Failed to close rollouts state file.");
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedWriter = bufferedWriter2;
                        }
                    } catch (Exception e15) {
                        e = e15;
                    }
                    return;
                } catch (Throwable th4) {
                    th = th4;
                }
                CommonUtils.b(bufferedWriter, "Failed to close rollouts state file.");
                throw th;
        }
    }
}
