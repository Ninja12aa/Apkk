package T1;

import G5.i;
import J.g;
import android.app.Activity;
import android.content.Intent;
import android.util.Log;
import android.view.View;
import com.google.android.gms.auth.UserRecoverableAuthException;
import io.flutter.plugins.googlemaps.A;
import io.flutter.plugins.googlesignin.c;
import io.flutter.plugins.googlesignin.e;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.android.core.ViewHierarchyEventProcessor;
import io.sentry.protocol.y;
import io.sentry.protocol.z;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f4229H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f4230L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f4231M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ Object f4232Q;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ Object f4233X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ Object f4234Y;

    public /* synthetic */ a(c cVar, Boolean bool, A a6, UserRecoverableAuthException userRecoverableAuthException, String str) {
        this.f4229H = 1;
        this.f4231M = cVar;
        this.f4232Q = bool;
        this.f4233X = a6;
        this.f4234Y = userRecoverableAuthException;
        this.f4230L = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Intent intent;
        switch (this.f4229H) {
            case 0:
                URL url = (URL) this.f4231M;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.f4232Q;
                String str = (String) this.f4230L;
                ReentrantLock reentrantLock = (ReentrantLock) this.f4233X;
                Condition condition = (Condition) this.f4234Y;
                i.f("$kid", str);
                URLConnection openConnection = url.openConnection();
                i.d("null cannot be cast to non-null type java.net.HttpURLConnection", openConnection);
                HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
                try {
                    try {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        i.e("connection.inputStream", inputStream);
                        String a6 = g.a(new BufferedReader(new InputStreamReader(inputStream, O5.a.f3301a), 8192));
                        httpURLConnection.getInputStream().close();
                        ref$ObjectRef.f11428H = new JSONObject(a6).optString(str);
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
                } catch (Exception e5) {
                    String name = b.class.getName();
                    String message = e5.getMessage();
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
                c cVar = (c) this.f4231M;
                Boolean bool = (Boolean) this.f4232Q;
                A a7 = (A) this.f4233X;
                UserRecoverableAuthException userRecoverableAuthException = (UserRecoverableAuthException) this.f4234Y;
                String str2 = (String) this.f4230L;
                if (bool.booleanValue() && cVar.f8329X == null) {
                    Activity activity = cVar.f8326L;
                    if (activity == null) {
                        a7.c(new e("user_recoverable_auth", "Cannot recover auth because app is not in foreground. " + userRecoverableAuthException.getLocalizedMessage()));
                        return;
                    }
                    cVar.a("getTokens", null, null, null, a7, str2);
                    Intent intent2 = userRecoverableAuthException.f6486H;
                    if (intent2 == null) {
                        int ordinal = userRecoverableAuthException.f6487L.ordinal();
                        if (ordinal != 0) {
                            if (ordinal != 1) {
                                if (ordinal == 2) {
                                    Log.e("Auth", "this instantiation of UserRecoverableAuthException doesn't support an Intent.");
                                }
                            } else {
                                Log.e("Auth", "This shouldn't happen. Gms API throwing this exception should support the recovery Intent.");
                            }
                        } else {
                            Log.w("Auth", "Make sure that an intent was provided to class instantiation.");
                        }
                        intent = null;
                    } else {
                        intent = new Intent(intent2);
                    }
                    activity.startActivityForResult(intent, 53294);
                    return;
                }
                a7.c(new e("user_recoverable_auth", userRecoverableAuthException.getLocalizedMessage()));
                return;
            default:
                AtomicReference atomicReference = (AtomicReference) this.f4231M;
                View view = (View) this.f4232Q;
                List list = (List) this.f4230L;
                CountDownLatch countDownLatch = (CountDownLatch) this.f4233X;
                ILogger iLogger = (ILogger) this.f4234Y;
                try {
                    ArrayList arrayList = new ArrayList(1);
                    y yVar = new y("android_view_system", arrayList);
                    z e6 = ViewHierarchyEventProcessor.e(view);
                    arrayList.add(e6);
                    ViewHierarchyEventProcessor.d(view, e6, list);
                    atomicReference.set(yVar);
                    countDownLatch.countDown();
                    return;
                } catch (Throwable th2) {
                    iLogger.E(SentryLevel.ERROR, "Failed to process view hierarchy.", th2);
                    return;
                }
        }
    }

    public /* synthetic */ a(Serializable serializable, Object obj, Object obj2, Object obj3, Object obj4, int i6) {
        this.f4229H = i6;
        this.f4231M = serializable;
        this.f4232Q = obj;
        this.f4230L = obj2;
        this.f4233X = obj3;
        this.f4234Y = obj4;
    }
}
