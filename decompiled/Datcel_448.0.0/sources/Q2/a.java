package Q2;

import B.j;
import D2.e;
import J5.B;
import P7.i;
import Z6.f;
import android.content.Intent;
import android.util.Log;
import android.webkit.HttpAuthHandler;
import android.webkit.WebView;
import com.google.android.gms.auth.UserRecoverableAuthException;
import e7.w;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import l0.AbstractActivityC0918A;
import l7.b;
import l7.d;
import org.apache.tika.utils.StringUtils;
import org.json.JSONObject;
import u7.C1313c;
import u7.C1323m;
import u7.C1336z;
import u7.V;
import y7.h;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5422a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f5423b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5424c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5425d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5426e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f5427f;

    public /* synthetic */ a(Object obj, Object obj2, String str, Serializable serializable, Object obj3, int i9) {
        this.f5422a = i9;
        this.f5424c = obj;
        this.f5425d = obj2;
        this.f5423b = str;
        this.f5426e = serializable;
        this.f5427f = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Intent intent;
        switch (this.f5422a) {
            case 0:
                Condition condition = (Condition) this.f5427f;
                URL openIdKeyUrl = (URL) this.f5424c;
                k.f(openIdKeyUrl, "$openIdKeyUrl");
                r result = (r) this.f5425d;
                k.f(result, "$result");
                String kid = this.f5423b;
                k.f(kid, "$kid");
                ReentrantLock lock = (ReentrantLock) this.f5426e;
                k.f(lock, "$lock");
                URLConnection openConnection = openIdKeyUrl.openConnection();
                k.d(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
                try {
                    try {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        k.e(inputStream, "connection.inputStream");
                        String w9 = e.w(new BufferedReader(new InputStreamReader(inputStream, P7.a.f5348a), 8192));
                        httpURLConnection.getInputStream().close();
                        result.f13730a = new JSONObject(w9).optString(kid);
                        httpURLConnection.disconnect();
                        lock.lock();
                        try {
                            condition.signal();
                        } finally {
                        }
                    } catch (Exception e9) {
                        String name = i.class.getName();
                        String message = e9.getMessage();
                        if (message == null) {
                            message = "Error getting public key";
                        }
                        Log.d(name, message);
                        httpURLConnection.disconnect();
                        lock.lock();
                        try {
                            condition.signal();
                        } finally {
                        }
                    }
                    return;
                } catch (Throwable th) {
                    httpURLConnection.disconnect();
                    lock.lock();
                    try {
                        condition.signal();
                        throw th;
                    } finally {
                    }
                }
            case 1:
                b bVar = (b) this.f5424c;
                bVar.getClass();
                boolean booleanValue = ((Boolean) this.f5425d).booleanValue();
                UserRecoverableAuthException userRecoverableAuthException = (UserRecoverableAuthException) this.f5427f;
                w wVar = (w) this.f5426e;
                if (!booleanValue || bVar.f14208e != null) {
                    wVar.c(new d("user_recoverable_auth", userRecoverableAuthException.getLocalizedMessage()));
                    return;
                }
                AbstractActivityC0918A abstractActivityC0918A = bVar.f14205b;
                if (abstractActivityC0918A == null) {
                    wVar.c(new d("user_recoverable_auth", "Cannot recover auth because app is not in foreground. " + userRecoverableAuthException.getLocalizedMessage()));
                    return;
                }
                bVar.a("getTokens", null, null, null, wVar, this.f5423b);
                Intent intent2 = userRecoverableAuthException.f9915a;
                if (intent2 == null) {
                    int d4 = j.d(userRecoverableAuthException.f9916b);
                    if (d4 == 0) {
                        Log.w("Auth", "Make sure that an intent was provided to class instantiation.");
                    } else if (d4 == 1) {
                        Log.e("Auth", "This shouldn't happen. Gms API throwing this exception should support the recovery Intent.");
                    } else if (d4 == 2) {
                        Log.e("Auth", "this instantiation of UserRecoverableAuthException doesn't support an Intent.");
                    }
                    intent = null;
                } else {
                    intent = new Intent(intent2);
                }
                abstractActivityC0918A.startActivityForResult(intent, 53294);
                return;
            case 2:
                O7.k kVar = new O7.k(3);
                V v9 = (V) this.f5424c;
                C1323m c1323m = v9.f16633a;
                c1323m.getClass();
                WebView viewArg = (WebView) this.f5425d;
                k.f(viewArg, "viewArg");
                String realmArg = this.f5423b;
                k.f(realmArg, "realmArg");
                String argsArg = (String) this.f5427f;
                k.f(argsArg, "argsArg");
                C4.k kVar2 = c1323m.f16684a;
                kVar2.getClass();
                if (!((C1313c) kVar2.f1097b).d(v9)) {
                    h.e.n("missing-instance-error", "Callback to `WebViewClient.onReceivedLoginRequest` failed because native instance was not in the instance manager.", StringUtils.EMPTY);
                    return;
                }
                new B((Object) ((f) kVar2.f1096a), "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedLoginRequest", (Object) kVar2.n(), (Object) null, 16).E(h.K(v9, viewArg, realmArg, (String) this.f5426e, argsArg), new C1336z(kVar, 20));
                return;
            default:
                O7.k kVar3 = new O7.k(3);
                V v10 = (V) this.f5424c;
                C1323m c1323m2 = v10.f16633a;
                c1323m2.getClass();
                WebView webViewArg = (WebView) this.f5425d;
                k.f(webViewArg, "webViewArg");
                HttpAuthHandler handlerArg = (HttpAuthHandler) this.f5426e;
                k.f(handlerArg, "handlerArg");
                String hostArg = this.f5423b;
                k.f(hostArg, "hostArg");
                String realmArg2 = (String) this.f5427f;
                k.f(realmArg2, "realmArg");
                C4.k kVar4 = c1323m2.f16684a;
                kVar4.getClass();
                if (!((C1313c) kVar4.f1097b).d(v10)) {
                    h.e.n("missing-instance-error", "Callback to `WebViewClient.onReceivedHttpAuthRequest` failed because native instance was not in the instance manager.", StringUtils.EMPTY);
                    return;
                }
                new B((Object) ((f) kVar4.f1096a), "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpAuthRequest", (Object) kVar4.n(), (Object) null, 16).E(h.K(v10, webViewArg, handlerArg, hostArg, realmArg2), new C1336z(kVar3, 27));
                return;
        }
    }

    public /* synthetic */ a(b bVar, Boolean bool, w wVar, UserRecoverableAuthException userRecoverableAuthException, String str) {
        this.f5422a = 1;
        this.f5424c = bVar;
        this.f5425d = bool;
        this.f5426e = wVar;
        this.f5427f = userRecoverableAuthException;
        this.f5423b = str;
    }

    public /* synthetic */ a(V v9, WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        this.f5422a = 3;
        this.f5424c = v9;
        this.f5425d = webView;
        this.f5426e = httpAuthHandler;
        this.f5423b = str;
        this.f5427f = str2;
    }
}
