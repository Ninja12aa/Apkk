package io.flutter.plugins.firebase.crashlytics;

import B.C0007b0;
import B.C0028p;
import B.G;
import E2.p;
import I.i;
import R4.l;
import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.util.Log;
import android.util.Rational;
import android.view.Surface;
import android.webkit.ClientCertRequest;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import androidx.concurrent.futures.k;
import androidx.concurrent.futures.n;
import com.google.firebase.FirebaseApp;
import io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingPlugin;
import io.flutter.plugins.firebase.performance.FlutterFirebasePerformancePlugin;
import io.flutter.plugins.firebase.performance.HttpMetricOptions;
import io.flutter.plugins.webviewflutter.WebViewClientProxyApi;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import k3.C1498k;
import l4.C1560b;
import l4.C1561c;
import m4.e;
import m4.h;
import m4.u;
import o4.d;
import org.json.JSONException;
import org.json.JSONObject;
import u.B0;
import u.C0;
import u.C1770j;
import u.C1772l;
import u.InterfaceC1771k;
import u.Q;
import u.h0;
import u.i0;
import u.l0;
import v.C1796e;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10097S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f10098T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f10099U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Object f10100V;

    public /* synthetic */ c(FlutterFirebaseMessagingPlugin flutterFirebaseMessagingPlugin, Map map, C1498k c1498k) {
        this.f10097S = 1;
        this.f10099U = flutterFirebaseMessagingPlugin;
        this.f10100V = map;
        this.f10098T = c1498k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v23, types: [u.h0, u.k] */
    @Override // java.lang.Runnable
    public final void run() {
        int size;
        Rational rational;
        final long B6;
        I.b e6;
        int i5 = 1;
        int i6 = 0;
        switch (this.f10097S) {
            case 0:
                ((FlutterFirebaseCrashlyticsPlugin) this.f10099U).lambda$getPluginConstantsForFirebaseApp$12((C1498k) this.f10098T, (FirebaseApp) this.f10100V);
                return;
            case 1:
                ((FlutterFirebaseMessagingPlugin) this.f10099U).lambda$setAutoInitEnabled$7((Map) this.f10100V, (C1498k) this.f10098T);
                return;
            case 2:
                FlutterFirebasePerformancePlugin.startTrace$lambda$2((String) this.f10099U, (l) this.f10098T, (FlutterFirebasePerformancePlugin) this.f10100V);
                return;
            case 3:
                FlutterFirebasePerformancePlugin.startHttpMetric$lambda$6((HttpMetricOptions) this.f10099U, (l) this.f10098T, (FlutterFirebasePerformancePlugin) this.f10100V);
                return;
            case 4:
                ((WebViewClientProxyApi.WebViewClientImpl) this.f10099U).lambda$shouldOverrideUrlLoading$9((WebView) this.f10098T, (WebResourceRequest) this.f10100V);
                return;
            case 5:
                ((WebViewClientProxyApi.WebViewClientImpl) this.f10099U).lambda$onReceivedClientCertRequest$21((WebView) this.f10098T, (ClientCertRequest) this.f10100V);
                return;
            case 6:
                e eVar = (e) this.f10099U;
                String str = (String) this.f10098T;
                JSONObject jSONObject = (JSONObject) this.f10100V;
                m4.b bVar = m4.b.f10949S;
                eVar.getClass();
                try {
                    eVar.f10967c.a("track " + str + " : " + jSONObject.toString(4), new Object[0]);
                } catch (JSONException unused) {
                }
                String jSONObject2 = jSONObject.toString();
                C1560b c1560b = C1561c.f10733m;
                String[] strArr = c1560b == null ? new String[0] : c1560b.f10715d;
                Date date = new Date();
                m4.c cVar = new m4.c();
                cVar.f10952S = new ArrayList();
                cVar.f10953T = bVar;
                cVar.f10954U = str;
                cVar.f10955V = date;
                cVar.f10956W = jSONObject2;
                cVar.f10957X = Long.valueOf(m4.c.f10951Z.getAndIncrement());
                cVar.f10958Y = u.f10998T.clone();
                if (strArr != null && strArr.length > 0) {
                    while (i6 < strArr.length) {
                        cVar.f10952S.add(strArr[i6]);
                        i6++;
                    }
                }
                ArrayList arrayList = h.f10975a;
                synchronized (h.class) {
                    d.a("m4.h");
                    h.f10975a.add(cVar);
                    C1561c c1561c = C1561c.f10722a;
                }
                synchronized (h.class) {
                    size = h.f10975a.size();
                }
                if (size > 100) {
                    eVar.e(1);
                    return;
                }
                return;
            case 7:
                Q q2 = (Q) this.f10099U;
                q2.getClass();
                B5.a.b("Camera2CapturePipeline", "ScreenFlashTask#preCapture: invoking applyScreenFlashUi");
                q2.f11907d.a(TimeUnit.SECONDS.toMillis(3L) + System.currentTimeMillis(), (i) ((AtomicReference) this.f10098T).get());
                ((k) this.f10100V).b(null);
                return;
            case 8:
                final l0 l0Var = (l0) this.f10099U;
                k kVar = (k) this.f10098T;
                G g2 = (G) this.f10100V;
                if (!l0Var.f12029d) {
                    kVar.d(new C0028p("Camera is not active.", 0));
                    return;
                }
                Rect d4 = ((B0) l0Var.f12026a.f12009i.f1384f).d();
                if (l0Var.f12030e != null) {
                    rational = l0Var.f12030e;
                } else {
                    Rect d6 = ((B0) l0Var.f12026a.f12009i.f1384f).d();
                    rational = new Rational(d6.width(), d6.height());
                }
                List list = (List) g2.f95b;
                Integer num = (Integer) l0Var.f12026a.f12005e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
                List d7 = l0Var.d(list, num == null ? 0 : num.intValue(), rational, d4, 1);
                List list2 = (List) g2.f96c;
                Integer num2 = (Integer) l0Var.f12026a.f12005e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AE);
                List d8 = l0Var.d(list2, num2 == null ? 0 : num2.intValue(), rational, d4, 2);
                List list3 = (List) g2.f97d;
                Integer num3 = (Integer) l0Var.f12026a.f12005e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AWB);
                List d9 = l0Var.d(list3, num3 == null ? 0 : num3.intValue(), rational, d4, 4);
                if (d7.isEmpty() && d8.isEmpty() && d9.isEmpty()) {
                    kVar.d(new IllegalArgumentException("None of the specified AF/AE/AWB MeteringPoints is supported on this camera."));
                    return;
                }
                l0Var.f12026a.y(l0Var.f12038n);
                k kVar2 = l0Var.f12042r;
                if (kVar2 != null) {
                    kVar2.d(new C0028p("Cancelled by another startFocusAndMetering()", 0));
                    l0Var.f12042r = null;
                }
                l0Var.f12026a.y(null);
                ScheduledFuture scheduledFuture = l0Var.f12034i;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                    l0Var.f12034i = null;
                }
                l0Var.f12042r = kVar;
                MeteringRectangle[] meteringRectangleArr = l0.f12025u;
                MeteringRectangle[] meteringRectangleArr2 = (MeteringRectangle[]) d7.toArray(meteringRectangleArr);
                MeteringRectangle[] meteringRectangleArr3 = (MeteringRectangle[]) d8.toArray(meteringRectangleArr);
                MeteringRectangle[] meteringRectangleArr4 = (MeteringRectangle[]) d9.toArray(meteringRectangleArr);
                h0 h0Var = l0Var.f12038n;
                C1772l c1772l = l0Var.f12026a;
                c1772l.y(h0Var);
                ScheduledFuture scheduledFuture2 = l0Var.f12034i;
                if (scheduledFuture2 != null) {
                    scheduledFuture2.cancel(true);
                    l0Var.f12034i = null;
                }
                ScheduledFuture scheduledFuture3 = l0Var.j;
                if (scheduledFuture3 != null) {
                    scheduledFuture3.cancel(true);
                    l0Var.j = null;
                }
                l0Var.f12039o = meteringRectangleArr2;
                l0Var.f12040p = meteringRectangleArr3;
                l0Var.f12041q = meteringRectangleArr4;
                if (meteringRectangleArr2.length > 0) {
                    l0Var.f12032g = true;
                    l0Var.f12036l = false;
                    B6 = c1772l.B();
                    l0Var.f(true);
                } else {
                    l0Var.f12032g = false;
                    l0Var.f12036l = true;
                    B6 = c1772l.B();
                }
                l0Var.f12033h = 0;
                final boolean z2 = c1772l.u(1) == 1;
                ?? r32 = new InterfaceC1771k() { // from class: u.h0
                    @Override // u.InterfaceC1771k
                    public final boolean a(TotalCaptureResult totalCaptureResult) {
                        l0 l0Var2 = l0.this;
                        l0Var2.getClass();
                        Integer num4 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
                        if (l0Var2.f12039o.length > 0) {
                            if (!z2 || num4 == null) {
                                l0Var2.f12036l = true;
                            } else if (l0Var2.f12033h.intValue() == 3) {
                                if (num4.intValue() == 4) {
                                    l0Var2.f12036l = true;
                                } else if (num4.intValue() == 5) {
                                    l0Var2.f12036l = true;
                                }
                            }
                        }
                        if (!l0Var2.f12036l || !C1772l.x(totalCaptureResult, B6)) {
                            if (!l0Var2.f12033h.equals(num4) && num4 != null) {
                                l0Var2.f12033h = num4;
                            }
                            return false;
                        }
                        ScheduledFuture scheduledFuture4 = l0Var2.j;
                        if (scheduledFuture4 != null) {
                            scheduledFuture4.cancel(true);
                            l0Var2.j = null;
                        }
                        androidx.concurrent.futures.k kVar3 = l0Var2.f12042r;
                        if (kVar3 != null) {
                            kVar3.b(new B.l0());
                            l0Var2.f12042r = null;
                        }
                        return true;
                    }
                };
                l0Var.f12038n = r32;
                c1772l.p(r32);
                long j = l0Var.f12035k + 1;
                l0Var.f12035k = j;
                i0 i0Var = new i0(l0Var, j, i6);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                G.e eVar2 = l0Var.f12028c;
                l0Var.j = eVar2.schedule(i0Var, 5000L, timeUnit);
                long j6 = g2.f94a;
                if (j6 > 0) {
                    l0Var.f12034i = eVar2.schedule(new i0(l0Var, j, i5), j6, timeUnit);
                    return;
                }
                return;
            case 9:
                p pVar = (p) this.f10099U;
                k kVar3 = (k) this.f10098T;
                I.b bVar2 = (I.b) this.f10100V;
                if (pVar.f1379a) {
                    ((B0) pVar.f1384f).b(bVar2.f2060a, kVar3);
                    ((C1772l) pVar.f1380b).B();
                    return;
                }
                synchronized (((C0) pVar.f1382d)) {
                    ((C0) pVar.f1382d).f();
                    e6 = I.b.e((C0) pVar.f1382d);
                }
                pVar.d(e6);
                kVar3.d(new C0028p("Camera is not active.", 0));
                return;
            case 10:
                ((C1796e) this.f10099U).f12215a.onSurfacePrepared((CameraCaptureSession) this.f10098T, (Surface) this.f10100V);
                return;
            default:
                C0007b0 c0007b0 = (C0007b0) this.f10099U;
                c0007b0.getClass();
                Log.d("RequestMonitor", "RequestListener " + ((C1770j) this.f10098T) + " done " + c0007b0);
                ((List) c0007b0.f187c).remove((n) this.f10100V);
                return;
        }
    }

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, int i5) {
        this.f10097S = i5;
        this.f10099U = obj;
        this.f10098T = obj2;
        this.f10100V = obj3;
    }
}
