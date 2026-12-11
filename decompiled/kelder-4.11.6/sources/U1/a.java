package U1;

import D.F;
import D.W0;
import M.n;
import V.O;
import V.S;
import X2.Q2;
import a5.AbstractC0617a;
import android.util.Log;
import android.webkit.HttpAuthHandler;
import android.webkit.WebView;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import io.flutter.plugins.webviewflutter.WebViewClientProxyApi;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Objects;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.u;
import org.json.JSONObject;
import r3.D;
import r3.E;
import r3.Y;
import r3.a0;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f3133S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f3134T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f3135U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Object f3136V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Object f3137W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ Object f3138X;

    public /* synthetic */ a(WebViewClientProxyApi.WebViewClientImpl webViewClientImpl, WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        this.f3133S = 3;
        this.f3134T = webViewClientImpl;
        this.f3135U = webView;
        this.f3137W = httpAuthHandler;
        this.f3136V = str;
        this.f3138X = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f3138X;
        Object obj2 = this.f3137W;
        Object obj3 = this.f3136V;
        Object obj4 = this.f3135U;
        Object obj5 = this.f3134T;
        switch (this.f3133S) {
            case 0:
                Condition condition = (Condition) obj;
                u uVar = (u) obj4;
                String kid = (String) obj3;
                l.f(kid, "$kid");
                ReentrantLock reentrantLock = (ReentrantLock) obj2;
                URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(((URL) obj5).openConnection());
                l.d(uRLConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
                try {
                    try {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        l.e(inputStream, "connection.inputStream");
                        String a3 = Q2.a(new BufferedReader(new InputStreamReader(inputStream, AbstractC0617a.f5265a), UserMetadata.MAX_INTERNAL_KEY_SIZE));
                        httpURLConnection.getInputStream().close();
                        uVar.f10558S = new JSONObject(a3).optString(kid);
                        httpURLConnection.disconnect();
                        reentrantLock.lock();
                        try {
                            condition.signal();
                        } finally {
                        }
                    } catch (Throwable th) {
                        httpURLConnection.disconnect();
                        reentrantLock.lock();
                        try {
                            condition.signal();
                            throw th;
                        } finally {
                        }
                    }
                } catch (Exception e6) {
                    String name = b.class.getName();
                    String message = e6.getMessage();
                    if (message == null) {
                        message = "Error getting public key";
                    }
                    Log.d(name, message);
                    httpURLConnection.disconnect();
                    reentrantLock.lock();
                    try {
                        condition.signal();
                    } finally {
                    }
                }
                return;
            case 1:
                O o6 = (O) obj5;
                F f6 = (F) obj3;
                if (f6 == o6.d()) {
                    o6.f3305t = ((n) obj4).d(f6, true);
                    S s6 = (S) ((W.a) obj2).f(W.a.f3555T);
                    Objects.requireNonNull(s6);
                    s6.d(o6.f3305t, (W0) obj);
                    o6.O();
                    return;
                }
                return;
            case 2:
                ((WebViewClientProxyApi.WebViewClientImpl) obj5).lambda$onReceivedLoginRequest$23((WebView) obj4, (String) obj3, (String) obj2, (String) obj);
                return;
            case 3:
                ((WebViewClientProxyApi.WebViewClientImpl) obj5).lambda$onReceivedHttpAuthRequest$13((WebView) obj4, (HttpAuthHandler) obj2, (String) obj3, (String) obj);
                return;
            default:
                a0 a0Var = (a0) obj5;
                if (a0Var.isDone()) {
                    ((Y) obj4).o((ListenableFuture) obj3);
                    return;
                }
                if (((ListenableFuture) obj2).isCancelled()) {
                    int i5 = E.f11615W;
                    if (((E) obj).compareAndSet(D.f11611S, D.f11612T)) {
                        a0Var.cancel(false);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i5) {
        this.f3133S = i5;
        this.f3134T = obj;
        this.f3135U = obj2;
        this.f3136V = obj3;
        this.f3137W = obj4;
        this.f3138X = obj5;
    }
}
