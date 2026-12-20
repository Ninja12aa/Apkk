package I9;

import B.q;
import E0.a0;
import N.C0903i;
import N.C0912s;
import N.I;
import N5.l;
import N5.m;
import O.S;
import O5.C0977c;
import Q5.C1029q;
import W5.InterfaceC1238c;
import W5.InterfaceC1241f;
import W5.InterfaceC1242g;
import Y7.C1286h;
import Y7.F;
import Y7.G;
import android.app.Activity;
import android.content.ComponentName;
import android.database.Cursor;
import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.core.InterfaceC1414b0;
import androidx.camera.core.L;
import androidx.camera.core.V;
import androidx.camera.core.h0;
import androidx.camera.core.i0;
import androidx.camera.core.p0;
import androidx.camera.core.t0;
import com.appsflyer.internal.AFa1uSDK;
import com.appsflyer.internal.AFd1ySDK;
import com.baseflow.geolocator.errors.ErrorCodes;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.search.SearchView;
import com.google.firebase.messaging.C2476o;
import com.google.firebase.messaging.E;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.K;
import com.google.mlkit.vision.barcode.BarcodeScanner;
import com.onesignal.common.threading.N;
import com.vinneren.lacomer.EmarsysFirebaseMessagingService;
import com.vinneren.lacomer.MainActivity;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.core.FirebaseAppHostApi;
import io.flutter.plugins.firebase.core.FirebaseCoreHostApi;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p050d2.o;
import p069e5.n;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.Charsets;
import p308t6.v;
import p316te.C3279g;
import p364x.z;
import x.z.b;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements p110h.b, S.a, U4.h, InterfaceC1241f, InterfaceC1242g, L.a, p0.c, o, AFd1ySDK.AFa1vSDK, InterfaceC1238c, OnCompleteListener, f5.b.a, n.b, C0977c.l, BasicMessageChannel.MessageHandler, MethodChannel.MethodCallHandler, p309t7.a, h0.b.c, p214n8.c, v.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3101b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f3100a = i10;
        this.f3101b = obj;
    }

    @Override // p110h.b
    public void a(Object obj) {
        Boolean bool = (Boolean) obj;
        int i10 = b.f3102j;
        b this$0 = (b) this.f3101b;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.c(bool);
        boolean zBooleanValue = bool.booleanValue();
        p110h.h hVar = this$0.f3109g;
        if (hVar != null) {
            hVar.b();
        }
        this$0.f3109g = null;
        S9.a.b("Host prompt for " + this$0.f3103a + " returned granted=" + zBooleanValue + '.');
        Activity activityInvoke = this$0.f3104b.invoke();
        if (activityInvoke == null) {
            activityInvoke = this$0.f3107e;
        }
        this$0.f3106d.invoke(bool, this$0.b(activityInvoke));
    }

    @Override // U4.h
    public Object apply(Object obj) {
        Object obj2 = this.f3101b;
        switch (this.f3100a) {
            case 2:
                F f10 = (F) obj;
                int i10 = C1286h.f10052b;
                ((C1286h) obj2).getClass();
                G.f9924a.getClass();
                String strA = G.f9925b.a(f10);
                Intrinsics.checkNotNullExpressionValue(strA, "encode(...)");
                Log.d("FirebaseSessions", "Session Event Type: " + f10.f9921a.name());
                byte[] bytes = strA.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                return bytes;
            default:
                Cursor cursor = (Cursor) obj;
                U4.c cVar = n.f26713f;
                while (true) {
                    n.a aVar = null;
                    if (!cursor.moveToNext()) {
                        return null;
                    }
                    long j10 = cursor.getLong(0);
                    HashMap map = (HashMap) obj2;
                    Set hashSet = (Set) map.get(Long.valueOf(j10));
                    if (hashSet == null) {
                        hashSet = new HashSet();
                        map.put(Long.valueOf(j10), hashSet);
                    }
                    hashSet.add(new n.c(cursor.getString(1), cursor.getString(2)));
                }
                break;
        }
    }

    @Override // androidx.camera.core.L.a
    public void b(t0 t0Var) {
        L.d dVar = L.f13489A;
        ((p155jc.h) this.f3101b).b(t0Var);
    }

    @Override // p050d2.o
    public void c(Location location) {
        ((EventChannel.EventSink) this.f3101b).success(p050d2.j.a(location));
    }

    @Override // O.S.a
    public void d(S reader) {
        boolean z10 = true;
        switch (this.f3100a) {
            case 1:
                C0912s c0912s = (C0912s) this.f3101b;
                c0912s.getClass();
                try {
                    InterfaceC1414b0 interfaceC1414b0AcquireLatestImage = reader.acquireLatestImage();
                    StringBuilder sb2 = new StringBuilder("OnImageAvailableListener: mCurrentRequest ID = ");
                    I i10 = c0912s.f4813a;
                    sb2.append(i10 == null ? null : Integer.valueOf(i10.f4732a));
                    sb2.append(", image.isNull = ");
                    if (interfaceC1414b0AcquireLatestImage != null) {
                        z10 = false;
                    }
                    sb2.append(z10);
                    h0.a("CaptureNode", sb2.toString());
                    if (interfaceC1414b0AcquireLatestImage != null) {
                        c0912s.b(interfaceC1414b0AcquireLatestImage);
                        return;
                    }
                    I i11 = c0912s.f4813a;
                    if (i11 != null) {
                        c0912s.d(new C0903i(i11.f4732a, new V(2, "Failed to acquire latest image", null)));
                        return;
                    }
                    return;
                } catch (IllegalStateException e10) {
                    I i12 = c0912s.f4813a;
                    if (i12 != null) {
                        c0912s.d(new C0903i(i12.f4732a, new V(2, "Failed to acquire latest image", e10)));
                        return;
                    }
                    return;
                }
            case 6:
                i0 i0Var = (i0) this.f3101b;
                synchronized (i0Var.f13631a) {
                    i0Var.f13633c++;
                    break;
                }
                i0Var.i(reader);
                return;
            default:
                p364x.G g10 = (p364x.G) this.f3101b;
                int i13 = p364x.G.f37147j;
                Intrinsics.checkNotNullParameter(reader, "reader");
                try {
                    InterfaceC1414b0 interfaceC1414b0AcquireLatestImage2 = reader.acquireLatestImage();
                    if (interfaceC1414b0AcquireLatestImage2 != null) {
                        g10.f37151d.b(interfaceC1414b0AcquireLatestImage2);
                        return;
                    }
                    return;
                } catch (IllegalStateException unused) {
                    String str = C1306c.f12063a;
                    if (h0.e(6, "CXCP")) {
                        Log.e(C1306c.f12063a, "Failed to acquire latest image");
                        return;
                    }
                    return;
                }
        }
    }

    @Override // t6.v.b
    public a0 e(View view, a0 a0Var, v.c cVar) {
        MaterialToolbar materialToolbar = ((SearchView) this.f3101b).f20179g;
        boolean zC = v.c(materialToolbar);
        materialToolbar.setPadding(a0Var.b() + (zC ? cVar.f36180c : cVar.f36178a), cVar.f36179b, a0Var.c() + (zC ? cVar.f36178a : cVar.f36180c), cVar.f36181d);
        return a0Var;
    }

    @Override // f5.b.a
    public Object execute() {
        p053d5.f fVar = (p053d5.f) this.f3101b;
        Iterator<X4.n> it = fVar.f26479b.R().iterator();
        while (it.hasNext()) {
            fVar.f26480c.b(it.next(), 1);
        }
        return null;
    }

    @Override // h0.b.c
    public Object f(h0.b.a completer) {
        int i10 = z.f37296k;
        Intrinsics.checkNotNullParameter(completer, "completer");
        z zVar = (z) this.f3101b;
        C3279g.e(zVar.f37298g, null, null, zVar.new b(completer, null), 3);
        return "FetchData for PipeCameraPresence0";
    }

    @Override // p309t7.a
    public void g(Bundle bundle) {
        ((p277r7.b) this.f3101b).f35662a.g(bundle);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task it) {
        Object obj = this.f3101b;
        switch (this.f3100a) {
            case 12:
                p050d2.c cVar = (p050d2.c) obj;
                if (!it.isSuccessful()) {
                    ErrorCodes errorCodes = ErrorCodes.locationServicesDisabled;
                    cVar.f26385a.error(errorCodes.toString(), errorCodes.toDescription(), null);
                }
                N5.k kVar = (N5.k) it.getResult();
                if (kVar == null) {
                    ErrorCodes errorCodes2 = ErrorCodes.locationServicesDisabled;
                    cVar.f26385a.error(errorCodes2.toString(), errorCodes2.toDescription(), null);
                } else {
                    m mVar = ((l) kVar.f34450a).f5041b;
                    cVar.f26385a.success(Boolean.valueOf((mVar != null && mVar.f5042a) || (mVar != null && mVar.f5043b)));
                }
                break;
            default:
                oc.m.c cVar2 = p234oc.m.f34041z;
                Intrinsics.checkNotNullParameter(it, "it");
                ((BarcodeScanner) obj).close();
                break;
        }
    }

    @Override // com.appsflyer.internal.AFd1ySDK.AFa1vSDK
    public void onConfigurationChanged(boolean z10) {
        ((AFa1uSDK) this.f3101b).getRevenue(z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // W5.InterfaceC1241f
    public void onFailure(Exception it) {
        Object obj = this.f3101b;
        switch (this.f3100a) {
            case 3:
                int i10 = Z3.a.f10177s;
                Intrinsics.checkNotNullParameter(it, "it");
                p304t2.a aVar = (p304t2.a) obj;
                if (aVar != null) {
                    aVar.a(it);
                }
                break;
            default:
                S9.a.i("Huawei LocationServices getLastLocation failed!", it);
                ((N) ((p174kotlin.jvm.internal.I) obj).f31220a).b();
                break;
        }
    }

    @Override // O5.C0977c.l
    public boolean onMarkerClick(C1029q c1029q) {
        return ((f8.c) this.f3101b).lambda$onAdd$1(c1029q);
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
    public void onMessage(Object obj, BasicMessageChannel.Reply reply) {
        switch (this.f3100a) {
            case 17:
                FirebaseAppHostApi.Companion.setUp$lambda$2$0((FirebaseAppHostApi) this.f3101b, obj, reply);
                break;
            default:
                FirebaseCoreHostApi.Companion.setUp$lambda$2$0((FirebaseCoreHostApi) this.f3101b, obj, reply);
                break;
        }
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall call, MethodChannel.Result result) {
        FirebaseMessaging firebaseMessaging;
        int i10 = MainActivity.f26368x;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        String str = call.method;
        boolean zA = Intrinsics.a(str, "getFcmToken");
        MainActivity mainActivity = (MainActivity) this.f3101b;
        if (zA) {
            String str2 = mainActivity.f26371w;
            if (str2 != null) {
                result.success(str2);
                return;
            }
            E e10 = FirebaseMessaging.f22232n;
            synchronized (FirebaseMessaging.class) {
                firebaseMessaging = FirebaseMessaging.getInstance(p183l7.f.e());
            }
            firebaseMessaging.d().addOnCompleteListener(new W7.e(8, mainActivity, result));
            return;
        }
        if (!Intrinsics.a(str, "setEmarsysEnabled")) {
            result.notImplemented();
            return;
        }
        Boolean bool = (Boolean) call.argument("enabled");
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        mainActivity.getSharedPreferences("emarsys_remote_config", 0).edit().putBoolean("emarsys_enabled", zBooleanValue).apply();
        try {
            mainActivity.getPackageManager().setComponentEnabledSetting(new ComponentName(mainActivity, (Class<?>) EmarsysFirebaseMessagingService.class), zBooleanValue ? 1 : 2, 1);
        } catch (Exception e11) {
            Log.e("EmarsysPush", "Error updating EmarsysFirebaseMessagingService state", e11);
        }
        result.success(null);
    }

    @Override // W5.InterfaceC1242g
    public void onSuccess(Object obj) {
        boolean z10;
        switch (this.f3100a) {
            case 4:
                int i10 = Z3.a.f10177s;
                ((Ce.c) this.f3101b).invoke(obj);
                return;
            case 10:
                K k10 = (K) obj;
                if (!((FirebaseMessaging) this.f3101b).f22241g.a() || k10.f22276g.b() == null) {
                    return;
                }
                synchronized (k10) {
                    z10 = k10.f22275f;
                }
                if (z10) {
                    return;
                }
                k10.e(0L);
                return;
            case 13:
                ((q) this.f3101b).c((Location) obj);
                return;
            default:
                oc.m.c cVar = p234oc.m.f34041z;
                ((p234oc.j) this.f3101b).invoke(obj);
                return;
        }
    }

    @Override // W5.InterfaceC1238c
    public Object then(Task task) {
        Exception exception;
        switch (this.f3100a) {
            case 11:
                C2476o c2476o = (C2476o) this.f3101b;
                c2476o.getClass();
                if (task.isSuccessful() || (exception = task.getException()) == null || TextUtils.isEmpty(exception.getMessage()) || !exception.getMessage().contains("FID_ALREADY_USED:")) {
                    return task;
                }
                Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
                c2476o.f22352c.c();
                return c2476o.c();
            default:
                ((Runnable) this.f3101b).run();
                return W5.m.e(null);
        }
    }
}
