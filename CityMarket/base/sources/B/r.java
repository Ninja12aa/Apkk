package B;

import E0.L;
import E0.V;
import N.J;
import O.D;
import O.K;
import W5.InterfaceC1238c;
import W5.InterfaceC1241f;
import W5.InterfaceC1242g;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.util.Range;
import android.view.View;
import android.widget.AutoCompleteTextView;
import androidx.camera.core.C0;
import androidx.camera.core.CameraX;
import androidx.camera.core.U;
import androidx.camera.core.h0;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.p0;
import com.appsflyer.internal.AFa1uSDK;
import com.appsflyer.internal.AFf1mSDK;
import com.appsflyer.internal.AFf1tSDK;
import com.baseflow.geolocator.GeolocatorLocationService;
import com.baseflow.geolocator.errors.ErrorCodes;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.crashlytics.internal.common.b0;
import com.google.firebase.messaging.E;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import com.google.firebase.messaging.N;
import com.google.firebase.messaging.O;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;
import com.huawei.hms.api.ConnectionResult;
import com.mastercard.gateway.android.sdk.AuthenticationHandler;
import com.mastercard.gateway.android.sdk.GatewayAPI;
import com.mastercard.gateway.android.sdk.GatewayMap;
import com.mastercard.gateway.android.sdk.Session;
import com.vinneren.lacomer.MainActivity;
import io.flutter.Build;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.core.FirebaseAppHostApi;
import io.flutter.plugins.firebase.core.FirebaseCoreHostApi;
import io.flutter.plugins.firebase.core.FlutterFirebaseCorePlugin;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.internal.Util;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p211n5.C3113a;
import p316te.C3279g;
import p316te.C3304t;
import p316te.H;
import p316te.X;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements Yc.a, F0.b, h0.b.c, p301t.a, BasicMessageChannel.MessageHandler, EventListener.Factory, U.k, a0.d.a, p034c2.a, R.a, AFf1tSDK, InterfaceC1238c, InterfaceC1242g, p261q7.d, OnCompleteListener, ObjectConstructor, f5.b.a, e5.n.b, MethodChannel.MethodCallHandler, InterfaceC1241f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f286b;

    public /* synthetic */ r(Object obj, int i10) {
        this.f285a = i10;
        this.f286b = obj;
    }

    @Override // androidx.camera.core.U.k
    public void a() {
        switch (this.f285a) {
            case 7:
                S.h hVar = (S.h) this.f286b;
                synchronized (hVar.f6696b) {
                    try {
                        if (hVar.f6698d == null) {
                            h0.f("ScreenFlashWrapper", "apply: pendingListener is null!");
                        }
                        hVar.c();
                        Unit unit = Unit.f31176a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                ((C3304t) this.f286b).W(Unit.f31176a);
                return;
        }
    }

    @Override // p301t.a
    public ListenableFuture apply(Object obj) {
        return (ListenableFuture) ((A3.g) this.f286b).invoke(obj);
    }

    @Override // p301t.a
    public Object apply(Object obj) {
        Object obj2 = this.f286b;
        switch (this.f285a) {
            case 3:
                C0 c10 = (C0) obj;
                float fC = c10.getF37142a();
                Range range = (Range) obj2;
                float fFloatValue = ((Float) range.getUpper()).floatValue();
                float fFloatValue2 = ((Float) range.getLower()).floatValue();
                float fC2 = c10.getF37142a();
                float fFloatValue3 = ((Float) range.getLower()).floatValue();
                float fFloatValue4 = ((Float) range.getUpper()).floatValue();
                float f10 = 0.0f;
                if (fFloatValue4 != fFloatValue3) {
                    if (fC2 == fFloatValue4) {
                        f10 = 1.0f;
                    } else if (fC2 != fFloatValue3) {
                        float f11 = 1.0f / fFloatValue3;
                        f10 = ((1.0f / fC2) - f11) / ((1.0f / fFloatValue4) - f11);
                    }
                }
                return new S.a(fC, fFloatValue, fFloatValue2, f10);
            default:
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                U4.c cVar = p069e5.n.f26713f;
                p069e5.n nVar = (p069e5.n) obj2;
                nVar.getClass();
                sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
                sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + nVar.f26715b.a()).execute();
                return null;
        }
    }

    @Override // p034c2.a
    public void b(ErrorCodes errorCodes) {
        int i10 = GeolocatorLocationService.f16908k;
        ((EventChannel.EventSink) this.f286b).error(errorCodes.toString(), errorCodes.toDescription(), null);
    }

    @Override // com.google.gson.internal.ObjectConstructor
    public Object construct() {
        switch (this.f285a) {
            case 20:
                return ConstructorConstructor.lambda$newSpecialCollectionConstructor$6((Type) this.f286b);
            default:
                return ConstructorConstructor.lambda$newDefaultConstructor$9((Constructor) this.f286b);
        }
    }

    @Override // p261q7.d
    public Object create(p261q7.b bVar) {
        return FirebaseMessagingRegistrar.lambda$getComponents$0((p261q7.s) this.f286b, (p261q7.t) bVar);
    }

    @Override // okhttp3.EventListener.Factory
    public EventListener create(Call call) {
        return Util.m151asFactory$lambda8((EventListener) this.f286b, call);
    }

    @Override // f5.b.a
    public Object execute() {
        switch (this.f285a) {
            case Build.API_LEVELS.API_22 /* 22 */:
                return Integer.valueOf(((p069e5.d) this.f286b).h());
            default:
                ((p053d5.d) this.f286b).f26468i.a();
                return null;
        }
    }

    @Override // h0.b.c
    public Object f(h0.b.a aVar) {
        ListenableFuture listenableFuture;
        switch (this.f285a) {
            case 2:
                ((J) this.f286b).f4750f = aVar;
                return "RequestCompleteFuture";
            case 4:
                K k10 = (K) this.f286b;
                synchronized (k10.f5294a) {
                    k10.f5299f = aVar;
                    break;
                }
                return "DeferrableSurface-close(" + k10 + ")";
            case 8:
                W.s.a aVar2 = (W.s.a) this.f286b;
                aVar2.f8696p = aVar;
                return "SettableFuture hashCode: " + aVar2.hashCode();
            default:
                CameraX cameraX = (CameraX) this.f286b;
                cameraX.f13450n.f();
                if (cameraX.f13451o.a()) {
                    p0 p0Var = (p0) cameraX.f13451o.getValue();
                    synchronized (p0Var.f13908a) {
                        p0Var.f13909b.disable();
                        p0Var.f13910c.clear();
                        p0Var.f13911d = -1;
                        Unit unit = Unit.f31176a;
                    }
                }
                D d10 = cameraX.f13437a;
                synchronized (d10.f5272a) {
                    try {
                        if (d10.f5273b.isEmpty()) {
                            listenableFuture = d10.f5275d;
                            if (listenableFuture == null) {
                                R.g.a aVar3 = R.g.f6424a;
                                listenableFuture = R.j.c.f6431b;
                            }
                        } else {
                            ListenableFuture listenableFutureA = d10.f5275d;
                            if (listenableFutureA == null) {
                                listenableFutureA = p111h0.b.a(new q(d10, 9));
                                d10.f5275d = listenableFutureA;
                            }
                            d10.f5274c.addAll(d10.f5273b.values());
                            for (CameraInternal cameraInternal : d10.f5273b.values()) {
                                cameraInternal.release().c(new A3.f(10, d10, cameraInternal), androidx.camera.core.impl.utils.executor.a.a());
                            }
                            d10.f5273b.clear();
                            listenableFuture = listenableFutureA;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                listenableFuture.c(new A3.c(20, cameraX, aVar), cameraX.f13440d);
                return "CameraX shutdownInternal";
        }
    }

    @Override // Yc.a
    public Object get() {
        return ((t) this.f286b).f297e.getValue().f12265b;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        Object obj = this.f286b;
        switch (this.f285a) {
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                int i10 = N.f22290f;
                ((O.a) obj).f22299b.d(null);
                break;
            default:
                FlutterFirebaseCorePlugin.listenToResponse$lambda$0((Function1) obj, task);
                break;
        }
    }

    @Override // W5.InterfaceC1241f
    public void onFailure(Exception e10) {
        oc.m.c cVar = p234oc.m.f34041z;
        Intrinsics.checkNotNullParameter(e10, "e");
        String localizedMessage = e10.getLocalizedMessage();
        if (localizedMessage == null) {
            localizedMessage = e10.toString();
        }
        ((p234oc.q) this.f286b).invoke(localizedMessage);
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
    public void onMessage(Object obj, BasicMessageChannel.Reply reply) {
        List listA;
        Object obj2 = this.f286b;
        switch (this.f285a) {
            case 5:
                O4.c cVar = (O4.c) obj2;
                O4.c.a aVar = O4.c.a.f5465a;
                Intrinsics.checkNotNullParameter(reply, "reply");
                Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                try {
                    listA = C2979o.c(cVar.b((Map) ((List) obj).get(0)));
                } catch (Throwable th) {
                    O4.h.f5477a.getClass();
                    listA = O4.h.a(th);
                }
                reply.reply(listA);
                break;
            case 25:
                FirebaseAppHostApi.Companion.setUp$lambda$1$0((FirebaseAppHostApi) obj2, obj, reply);
                break;
            default:
                FirebaseCoreHostApi.Companion.setUp$lambda$1$0((FirebaseCoreHostApi) obj2, obj, reply);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall call, MethodChannel.Result result) {
        int i10 = MainActivity.f26368x;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        MainActivity mainActivity = (MainActivity) this.f286b;
        Log.d(mainActivity.f26370v, "Method called: " + call.method);
        String str = call.method;
        String str2 = mainActivity.f26370v;
        if (str != null) {
            switch (str.hashCode()) {
                case -1889592960:
                    if (str.equals("authenticatePayer")) {
                        String str3 = (String) call.argument("sessionId");
                        String str4 = str3 == null ? "" : str3;
                        String str5 = (String) call.argument("orderId");
                        String str6 = str5 == null ? "" : str5;
                        String str7 = (String) call.argument("transactionId");
                        String str8 = str7 == null ? "" : str7;
                        String str9 = (String) call.argument("amount");
                        String str10 = str9 == null ? "" : str9;
                        AuthenticationHandler.authenticate$default(AuthenticationHandler.INSTANCE, mainActivity, new Session(str4, str10, "MXN", "64", str6), str8, (GatewayMap) null, new S.k(2, mainActivity, result), 8, (Object) null);
                        return;
                    }
                    break;
                case -1287514105:
                    if (str.equals("updateSessionPaymentInfo")) {
                        Log.d(str2, "Creating session");
                        String str11 = (String) call.argument("sessionId");
                        String str12 = str11 == null ? "" : str11;
                        String str13 = (String) call.argument("amount");
                        String str14 = str13 == null ? "" : str13;
                        String str15 = (String) call.argument("currency");
                        String str16 = str15 == null ? "" : str15;
                        String str17 = (String) call.argument("orderId");
                        result.success(new Session(str12, str14, str16, "64", str17 == null ? "" : str17).toString());
                        Log.d(str2, "Session created successfully");
                        return;
                    }
                    break;
                case 79818891:
                    if (str.equals("updateSessionCardInfo")) {
                        Log.d(str2, "Updating session");
                        String str18 = (String) call.argument("nameOnCard");
                        if (str18 == null) {
                            str18 = "";
                        }
                        String str19 = (String) call.argument("cardNumber");
                        if (str19 == null) {
                            str19 = "";
                        }
                        String str20 = (String) call.argument("cardCvv");
                        if (str20 == null) {
                            str20 = "";
                        }
                        String str21 = (String) call.argument("cardExpiryMM");
                        if (str21 == null) {
                            str21 = "";
                        }
                        String str22 = (String) call.argument("cardExpiryYY");
                        if (str22 == null) {
                            str22 = "";
                        }
                        result.success(new GatewayMap().set("sourceOfFunds.provided.card.nameOnCard", str18).set("sourceOfFunds.provided.card.number", str19).set("sourceOfFunds.provided.card.securityCode", str20).set("sourceOfFunds.provided.card.expiry.month", str21).set("sourceOfFunds.provided.card.expiry.year", str22).toString());
                        Log.d(str2, "Session updated successfully");
                        return;
                    }
                    break;
                case 489037197:
                    if (str.equals("updateSession")) {
                        Log.d(str2, "Updating session");
                        String str23 = (String) call.argument("sessionId");
                        String str24 = str23 == null ? "" : str23;
                        String str25 = (String) call.argument("amount");
                        String str26 = str25 == null ? "" : str25;
                        String str27 = (String) call.argument("currency");
                        String str28 = str27 == null ? "" : str27;
                        String str29 = (String) call.argument("orderId");
                        Session session = new Session(str24, str26, str28, "64", str29 == null ? "" : str29);
                        String str30 = (String) call.argument("nameOnCard");
                        if (str30 == null) {
                            str30 = "";
                        }
                        String str31 = (String) call.argument("cardNumber");
                        if (str31 == null) {
                            str31 = "";
                        }
                        String str32 = (String) call.argument("cardCvv");
                        if (str32 == null) {
                            str32 = "";
                        }
                        String str33 = (String) call.argument("cardExpiryMM");
                        if (str33 == null) {
                            str33 = "";
                        }
                        String str34 = (String) call.argument("cardExpiryYY");
                        if (str34 == null) {
                            str34 = "";
                        }
                        GatewayMap gatewayMap = new GatewayMap().set("sourceOfFunds.provided.card.nameOnCard", str30).set("sourceOfFunds.provided.card.number", str31).set("sourceOfFunds.provided.card.securityCode", str32).set("sourceOfFunds.provided.card.expiry.month", str33).set("sourceOfFunds.provided.card.expiry.year", str34);
                        Intrinsics.c(gatewayMap);
                        GatewayAPI.updateSession(session, gatewayMap, new p155jc.i(0, mainActivity, result), new Ce.c(4, mainActivity, result));
                        return;
                    }
                    break;
                case 871091088:
                    if (str.equals("initialize")) {
                        Ae.b bVar = X.f36277a;
                        C3279g.e(H.a(p395ye.s.f38119a), null, null, new p155jc.j(mainActivity, call, result, null), 3);
                        return;
                    }
                    break;
            }
        }
        Log.d(str2, "Method not implemented: " + call.method);
        result.notImplemented();
    }

    @Override // com.appsflyer.internal.AFf1tSDK
    public void onRemoteConfigUpdateFinished(AFf1mSDK aFf1mSDK) {
        ((AFa1uSDK) this.f286b).AFAdRevenueData(aFf1mSDK);
    }

    @Override // W5.InterfaceC1242g
    public void onSuccess(Object obj) {
        C3113a c3113a = (C3113a) obj;
        E e10 = FirebaseMessaging.f22232n;
        FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f286b;
        firebaseMessaging.getClass();
        if (c3113a != null) {
            com.google.firebase.messaging.r.b(c3113a.f33616a);
            firebaseMessaging.f();
        }
    }

    @Override // F0.b
    public void onTouchExplorationStateChanged(boolean z10) {
        F6.o oVar = (F6.o) this.f286b;
        AutoCompleteTextView autoCompleteTextView = oVar.f2035h;
        if (autoCompleteTextView == null || F6.p.a(autoCompleteTextView)) {
            return;
        }
        int i10 = z10 ? 2 : 1;
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        oVar.f2049d.setImportantForAccessibility(i10);
    }

    @Override // W5.InterfaceC1238c
    public Object then(Task task) throws IOException {
        Object obj = this.f286b;
        switch (this.f285a) {
            case 15:
                ExecutorService executorService = b0.f21568a;
                ((CountDownLatch) obj).countDown();
                return null;
            default:
                ((com.google.firebase.messaging.p) obj).getClass();
                Bundle bundle = (Bundle) task.i();
                if (bundle == null) {
                    throw new IOException("SERVICE_NOT_AVAILABLE");
                }
                String string = bundle.getString("registration_id");
                if (string != null || (string = bundle.getString("unregistered")) != null) {
                    return string;
                }
                String string2 = bundle.getString("error");
                if ("RST".equals(string2)) {
                    throw new IOException("INSTANCE_ID_RESET");
                }
                if (string2 != null) {
                    throw new IOException(string2);
                }
                Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
                throw new IOException("SERVICE_NOT_AVAILABLE");
        }
    }
}
