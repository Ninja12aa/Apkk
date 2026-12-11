package e;

import D.O0;
import D.Q0;
import D.Y0;
import X2.K3;
import Y2.N;
import android.app.job.JobParameters;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import androidx.fragment.app.M;
import com.facebook.appevents.internal.Constants;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.FirebaseApp;
import io.flutter.plugins.firebase.core.FlutterFirebaseCorePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import io.flutter.plugins.firebase.crashlytics.FlutterFirebaseCrashlyticsPlugin;
import io.flutter.plugins.firebase.performance.FlutterFirebasePerformancePlugin;
import io.flutter.plugins.webviewflutter.JavaScriptChannel;
import j4.C1478e;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import k3.C1498k;
import n3.AbstractC1651b;
import org.json.JSONObject;
import r3.B;
import t2.C1745e;
import u.C1770j;
import u.C1772l;
import u.C1785z;
import u.InterfaceC1771k;
import u.O;
import u.l0;
import u.o0;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8465S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f8466T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f8467U;

    public /* synthetic */ c(int i5, Object obj, Object obj2) {
        this.f8465S = i5;
        this.f8466T = obj;
        this.f8467U = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i1.n nVar;
        int i5 = 0;
        switch (this.f8465S) {
            case 0:
                M m6 = (M) this.f8466T;
                m6.getLifecycle().a(new e(i5, (w) this.f8467U, m6));
                return;
            case 1:
                FlutterFirebaseCorePlugin.lambda$delete$8((String) this.f8466T, (C1498k) this.f8467U);
                return;
            case 2:
                FlutterFirebasePluginRegistry.lambda$getPluginConstantsForFirebaseApp$0((FirebaseApp) this.f8466T, (C1498k) this.f8467U);
                return;
            case 3:
                ((FlutterFirebaseCrashlyticsPlugin) this.f8466T).lambda$recordError$4((String) this.f8467U);
                return;
            case 4:
                FlutterFirebasePerformancePlugin.isPerformanceCollectionEnabled$lambda$1((R4.l) this.f8466T, (FlutterFirebasePerformancePlugin) this.f8467U);
                return;
            case 5:
                ((JavaScriptChannel) this.f8466T).lambda$postMessage$1((String) this.f8467U);
                return;
            case 6:
                j4.g gVar = (j4.g) this.f8466T;
                gVar.getClass();
                j4.f fVar = (j4.f) this.f8467U;
                fVar.f10305b.run();
                gVar.f10311f = fVar;
                gVar.f10310e.run();
                return;
            case 7:
                j4.i iVar = (j4.i) this.f8466T;
                j4.g gVar2 = (j4.g) this.f8467U;
                synchronized (iVar) {
                    try {
                        HashSet hashSet = new HashSet(iVar.f10316e);
                        iVar.f10317f.remove(gVar2);
                        iVar.f10316e.add(gVar2);
                        j4.f fVar2 = gVar2.f10311f;
                        if (fVar2 == null || (nVar = fVar2.f10304a) == null || !((C1478e) nVar.f9994T).k()) {
                            j4.f fVar3 = gVar2.f10311f;
                            if ((fVar3 != null ? fVar3.a() : null) != null) {
                                HashMap hashMap = iVar.f10318g;
                                j4.f fVar4 = gVar2.f10311f;
                                hashMap.remove(fVar4 != null ? fVar4.a() : null);
                            }
                        }
                        iVar.e(gVar2);
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            iVar.e((j4.g) it.next());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 8:
                String str = (String) this.f8466T;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject = N.e();
                } catch (Exception unused) {
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put(Constants.GP_IAP_TYPE, "metric");
                    jSONObject2.put(io.flutter.plugins.firebase.analytics.Constants.NAME, str);
                    JSONObject jSONObject3 = (JSONObject) this.f8467U;
                    if (jSONObject3 != null) {
                        jSONObject2.put("meta", jSONObject3);
                    }
                    jSONObject.put("monitor", jSONObject2);
                } catch (Exception unused2) {
                }
                m4.k kVar = m4.l.f10984b;
                String jSONObject4 = jSONObject.toString();
                System.currentTimeMillis();
                kVar.a(0, jSONObject4);
                if (m4.l.f10984b.f10982S.size() >= 5) {
                    m4.l.b();
                    return;
                }
                return;
            case 9:
                ((Z3.b) this.f8466T).c((Typeface) this.f8467U);
                return;
            case 10:
                ((B) this.f8466T).t((ListenableFuture) this.f8467U);
                return;
            case 11:
                ((B) this.f8466T).q((AbstractC1651b) this.f8467U);
                return;
            case 12:
                int i6 = JobInfoSchedulerService.f6701S;
                ((JobInfoSchedulerService) this.f8466T).jobFinished((JobParameters) this.f8467U, false);
                return;
            case 13:
                C1772l c1772l = (C1772l) this.f8466T;
                H.l.g(K3.a(new C1745e(c1772l, c1772l.B())), (androidx.concurrent.futures.k) this.f8467U);
                return;
            case 14:
                C1770j c1770j = (C1770j) this.f8466T;
                HashSet hashSet2 = new HashSet();
                HashSet hashSet3 = (HashSet) c1770j.f11994b;
                Iterator it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    InterfaceC1771k interfaceC1771k = (InterfaceC1771k) it2.next();
                    if (interfaceC1771k.a((TotalCaptureResult) this.f8467U)) {
                        hashSet2.add(interfaceC1771k);
                    }
                }
                if (hashSet2.isEmpty()) {
                    return;
                }
                hashSet3.removeAll(hashSet2);
                return;
            case 15:
                ((Surface) this.f8466T).release();
                ((SurfaceTexture) this.f8467U).release();
                return;
            case 16:
                C1785z c1785z = (C1785z) this.f8466T;
                o0 o0Var = c1785z.f12185o0;
                androidx.concurrent.futures.k kVar2 = (androidx.concurrent.futures.k) this.f8467U;
                if (o0Var == null) {
                    kVar2.b(Boolean.FALSE);
                    return;
                } else {
                    kVar2.b(Boolean.valueOf(c1785z.f12164S.u(C1785z.w(o0Var))));
                    return;
                }
            case 17:
                C1785z c1785z2 = (C1785z) this.f8466T;
                c1785z2.getClass();
                StringBuilder sb = new StringBuilder("Use case ");
                String str2 = (String) this.f8467U;
                sb.append(str2);
                sb.append(" INACTIVE");
                c1785z2.t(sb.toString(), null);
                LinkedHashMap linkedHashMap = (LinkedHashMap) c1785z2.f12164S.f193U;
                if (linkedHashMap.containsKey(str2)) {
                    Y0 y02 = (Y0) linkedHashMap.get(str2);
                    y02.f1035f = false;
                    if (!y02.f1034e) {
                        linkedHashMap.remove(str2);
                    }
                }
                c1785z2.K();
                return;
            case IWLAN_VALUE:
                ((O0) this.f8466T).a((Q0) this.f8467U);
                return;
            case LTE_CA_VALUE:
                ((C1772l) this.f8466T).y((O) this.f8467U);
                return;
            default:
                ((l0) this.f8466T).e((androidx.concurrent.futures.k) this.f8467U);
                return;
        }
    }

    public /* synthetic */ c(B b2, int i5, ListenableFuture listenableFuture) {
        this.f8465S = 10;
        this.f8466T = b2;
        this.f8467U = listenableFuture;
    }
}
