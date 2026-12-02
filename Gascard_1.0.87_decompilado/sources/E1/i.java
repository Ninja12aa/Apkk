package E1;

import M1.T;
import O2.AbstractC0291n6;
import android.app.Activity;
import android.graphics.Canvas;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.sentry.C1190y0;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.ProfileChunk;
import io.sentry.SentryOptions;
import io.sentry.android.core.EnvelopeFileObserverIntegration;
import io.sentry.android.core.Q;
import io.sentry.android.core.ScreenshotEventProcessor;
import io.sentry.android.core.o0;
import io.sentry.util.AutoClosableReentrantLock;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import l5.C1386d;
import l5.C1388f;
import l5.C1389g;
import l5.RunnableC1385c;
import org.json.JSONObject;
import u.C1750j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f804H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f805L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f806M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ Object f807Q;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ Object f808X;

    public /* synthetic */ i(Window window, Window.Callback callback, Runnable runnable, Q q6) {
        this.f804H = 7;
        this.f808X = window;
        this.f806M = callback;
        this.f805L = runnable;
        this.f807Q = q6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String[] f2;
        CountDownLatch countDownLatch;
        int i6 = this.f804H;
        Object obj = null;
        int i7 = 0;
        Object obj2 = this.f807Q;
        Object obj3 = this.f806M;
        Object obj4 = this.f805L;
        Object obj5 = this.f808X;
        switch (i6) {
            case 0:
                n nVar = (n) obj5;
                Runnable runnable = (Runnable) obj4;
                w wVar = (w) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                if (!R1.a.b(n.class)) {
                    try {
                        Class cls = nVar.f827e;
                        G5.i.f("$skuType", wVar);
                        Object newProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new m(nVar, runnable, i7));
                        Object a6 = nVar.f832k.a(wVar, arrayList);
                        Class cls2 = nVar.f824b;
                        Method method = nVar.f831i;
                        if (!R1.a.b(nVar)) {
                            try {
                                obj = nVar.f823a;
                            } catch (Throwable th) {
                                R1.a.a(th, nVar);
                            }
                        }
                        x.i(cls2, method, obj, a6, newProxyInstance);
                        return;
                    } catch (Throwable th2) {
                        R1.a.a(th2, n.class);
                        return;
                    }
                }
                return;
            case 1:
                o oVar = (o) obj5;
                Runnable runnable2 = (Runnable) obj4;
                w wVar2 = (w) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                if (!R1.a.b(o.class)) {
                    try {
                        Class cls3 = oVar.f857n;
                        Object newProxyInstance2 = Proxy.newProxyInstance(cls3.getClassLoader(), new Class[]{cls3}, new m(oVar, new Object[]{runnable2}, 1));
                        Object e5 = oVar.e(wVar2, arrayList2);
                        if (e5 != null) {
                            Class cls4 = oVar.f846b;
                            Method method2 = oVar.f865v;
                            if (!R1.a.b(oVar)) {
                                try {
                                    obj = oVar.f845a;
                                } catch (Throwable th3) {
                                    R1.a.a(th3, oVar);
                                }
                            }
                            x.i(cls4, method2, obj, e5, newProxyInstance2);
                            return;
                        }
                        return;
                    } catch (Throwable th4) {
                        R1.a.a(th4, o.class);
                        return;
                    }
                }
                return;
            case 2:
                JSONObject jSONObject = (JSONObject) obj5;
                String str = (String) obj4;
                K1.f fVar = (K1.f) obj3;
                String str2 = (String) obj2;
                if (!R1.a.b(K1.f.class)) {
                    try {
                        G5.i.f("$buttonText", str);
                        try {
                            String lowerCase = T.m(t1.s.a()).toLowerCase();
                            G5.i.e("this as java.lang.String).toLowerCase()", lowerCase);
                            float[] c6 = K1.a.c(lowerCase, jSONObject);
                            String e6 = K1.a.e(str, fVar.f1650Q, lowerCase);
                            if (c6 != null && (f2 = H1.g.f(H1.d.MTML_APP_EVENT_PREDICTION, new float[][]{c6}, new String[]{e6})) != null) {
                                String str3 = f2[0];
                                K1.b.a(str2, str3);
                                if (!G5.i.a(str3, "other")) {
                                    HashSet hashSet = K1.f.f1646X;
                                    K1.a.j(str3, str, c6);
                                    return;
                                }
                                return;
                            }
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    } catch (Throwable th5) {
                        R1.a.a(th5, K1.f.class);
                        return;
                    }
                }
                return;
            case 3:
                ((L4.b) obj5).f1926a.c((String) obj4, (String) obj3, obj2);
                return;
            case 4:
                EnvelopeFileObserverIntegration envelopeFileObserverIntegration = (EnvelopeFileObserverIntegration) obj5;
                IScopes iScopes = (IScopes) obj4;
                SentryOptions sentryOptions = (SentryOptions) obj3;
                String str4 = (String) obj2;
                AutoClosableReentrantLock autoClosableReentrantLock = envelopeFileObserverIntegration.f8894Q;
                autoClosableReentrantLock.a();
                try {
                    if (!envelopeFileObserverIntegration.f8893M) {
                        envelopeFileObserverIntegration.a(iScopes, sentryOptions, str4);
                    }
                    autoClosableReentrantLock.close();
                    return;
                } finally {
                }
            case 5:
                IScopes iScopes2 = (IScopes) obj4;
                C1190y0 c1190y0 = (C1190y0) obj3;
                SentryOptions sentryOptions2 = (SentryOptions) obj2;
                if (!((o0) obj5).f9345e0.get()) {
                    ProfileChunk profileChunk = new ProfileChunk(c1190y0.f10482a, c1190y0.f10483b, c1190y0.f10485d, c1190y0.f10484c, Double.valueOf(c1190y0.f10486e), c1190y0.f10487f, sentryOptions2);
                    profileChunk.f8614d0 = c1190y0.f10488g;
                    iScopes2.captureProfileChunk(profileChunk);
                    return;
                }
                return;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                ScreenshotEventProcessor screenshotEventProcessor = (ScreenshotEventProcessor) obj5;
                AtomicReference atomicReference = (AtomicReference) obj4;
                Activity activity = (Activity) obj3;
                countDownLatch = (CountDownLatch) obj2;
                screenshotEventProcessor.getClass();
                try {
                    atomicReference.set(screenshotEventProcessor.d(activity));
                    return;
                } finally {
                }
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                Window window = (Window) obj5;
                Window.Callback callback = (Window.Callback) obj3;
                Runnable runnable3 = (Runnable) obj4;
                Q q6 = (Q) obj2;
                View peekDecorView = window.peekDecorView();
                if (peekDecorView != null) {
                    window.setCallback(callback);
                    io.sentry.android.core.internal.util.i.b(peekDecorView, runnable3, q6);
                    return;
                }
                return;
            case 8:
                ILogger iLogger = (ILogger) obj3;
                countDownLatch = (CountDownLatch) obj2;
                try {
                    ((View) obj5).draw((Canvas) obj4);
                } finally {
                    try {
                        return;
                    } finally {
                    }
                }
                return;
            case 9:
                C1386d c1386d = (C1386d) obj5;
                C1388f c1388f = (C1388f) obj4;
                String str5 = (String) obj3;
                b3.j jVar = (b3.j) obj2;
                HashMap hashMap = C1386d.f11550M;
                c1386d.getClass();
                try {
                    String str6 = c1388f.f11555a;
                    v2.v.e(str6, "ApiKey must be set.");
                    String str7 = c1388f.f11556b;
                    v2.v.e(str7, "ApplicationId must be set.");
                    t3.h hVar = new t3.h(str7, str6, c1388f.f11560f, c1388f.f11563i, c1388f.f11557c, c1388f.f11561g, c1388f.f11558d);
                    try {
                        Looper.prepare();
                    } catch (Exception unused2) {
                    }
                    String str8 = c1388f.f11559e;
                    if (str8 != null) {
                        C1386d.f11550M.put(str5, str8);
                    }
                    t3.f i8 = t3.f.i(c1386d.f11551H, str5, hVar);
                    b3.j jVar2 = new b3.j();
                    FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC1385c(c1386d, i8, jVar2));
                    jVar.b((C1389g) AbstractC0291n6.a(jVar2.f6233a));
                    return;
                } catch (Exception e7) {
                    jVar.a(e7);
                    return;
                }
            case 10:
                ((CameraCaptureSession.CaptureCallback) ((C1750j) obj5).f13258b).onCaptureCompleted((CameraCaptureSession) obj4, (CaptureRequest) obj3, (TotalCaptureResult) obj2);
                return;
            case 11:
                ((CameraCaptureSession.CaptureCallback) ((C1750j) obj5).f13258b).onCaptureProgressed((CameraCaptureSession) obj4, (CaptureRequest) obj3, (CaptureResult) obj2);
                return;
            default:
                ((CameraCaptureSession.CaptureCallback) ((C1750j) obj5).f13258b).onCaptureFailed((CameraCaptureSession) obj4, (CaptureRequest) obj3, (CaptureFailure) obj2);
                return;
        }
    }

    public /* synthetic */ i(Object obj, Object obj2, Object obj3, Object obj4, int i6) {
        this.f804H = i6;
        this.f808X = obj;
        this.f805L = obj2;
        this.f806M = obj3;
        this.f807Q = obj4;
    }
}
