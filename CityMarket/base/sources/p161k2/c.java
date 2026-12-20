package p161k2;

import C6.h;
import Cc.d;
import I2.a;
import android.util.Log;
import androidx.datastore.preferences.protobuf.C1443e;
import com.emarsys.common.feature.InnerFeature;
import com.emarsys.core.storage.CoreStorageKey;
import com.emarsys.core.storage.i;
import com.emarsys.mobileengage.storage.MobileEngageStorageKey;
import com.emarsys.predict.storage.PredictStorageKey;
import com.huawei.hms.support.api.entity.core.CommonCode;
import io.flutter.plugins.firebase.analytics.Constants;
import java.lang.reflect.Proxy;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.p;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p192m2.b;
import p192m2.k;
import p193m3.j;
import p193m3.m;
import p193m3.n;
import p226o4.g;
import p369x4.e;

/* JADX INFO: compiled from: Emarsys.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0007J\b\u0010+\u001a\u00020(H\u0002J$\u0010,\u001a\u00020(2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\n\b\u0002\u00101\u001a\u0004\u0018\u000102H\u0007J$\u00103\u001a\u00020(2\u0006\u0010-\u001a\u00020.2\u0006\u00104\u001a\u0002002\n\b\u0002\u00101\u001a\u0004\u0018\u000102H\u0007J\"\u00105\u001a\u00020(2\u0006\u0010-\u001a\u00020.2\u0006\u00104\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102H\u0002J.\u00106\u001a\u00020(2\u0006\u0010-\u001a\u00020.2\b\u00104\u001a\u0004\u0018\u0001002\b\u0010/\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u000102H\u0002J\u0014\u00107\u001a\u00020(2\n\b\u0002\u00101\u001a\u0004\u0018\u000102H\u0007J\u0012\u00108\u001a\u00020(2\b\u00101\u001a\u0004\u0018\u000102H\u0002J\u0012\u00109\u001a\u00020(2\b\u00101\u001a\u0004\u0018\u000102H\u0002J$\u0010:\u001a\u00020(2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020(0<2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020(0<H\u0002J$\u0010>\u001a\u00020(2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\n\b\u0002\u00101\u001a\u0004\u0018\u000102H\u0007J2\u0010C\u001a\u00020(2\u0006\u0010D\u001a\u0002002\u0014\u0010E\u001a\u0010\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u000200\u0018\u00010F2\n\b\u0002\u00101\u001a\u0004\u0018\u000102H\u0007J\u0010\u0010G\u001a\u00020(2\u0006\u0010\t\u001a\u00020*H\u0002J\b\u0010H\u001a\u00020(H\u0002J\b\u0010I\u001a\u00020(H\u0002J\b\u0010J\u001a\u00020(H\u0002J\u0012\u0010K\u001a\u00020(2\b\u0010L\u001a\u0004\u0018\u000100H\u0002R\u001a\u0010\u0004\u001a\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\n8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\u0003\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000f8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u00148FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\u0003\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u00198FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001e8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001f\u0010\u0003\u001a\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020#8FX\u0087\u0004¢\u0006\f\u0012\u0004\b$\u0010\u0003\u001a\u0004\b%\u0010&¨\u0006M"}, d2 = {"Lcom/emarsys/Emarsys;", "", "<init>", "()V", "geofence", "Lcom/emarsys/geofence/GeofenceApi;", "getGeofence$annotations", "getGeofence", "()Lcom/emarsys/geofence/GeofenceApi;", "config", "Lcom/emarsys/config/ConfigApi;", "getConfig$annotations", "getConfig", "()Lcom/emarsys/config/ConfigApi;", "push", "Lcom/emarsys/push/PushApi;", "getPush$annotations", "getPush", "()Lcom/emarsys/push/PushApi;", "inApp", "Lcom/emarsys/inapp/InAppApi;", "getInApp$annotations", "getInApp", "()Lcom/emarsys/inapp/InAppApi;", "onEventAction", "Lcom/emarsys/oneventaction/OnEventActionApi;", "getOnEventAction$annotations", "getOnEventAction", "()Lcom/emarsys/oneventaction/OnEventActionApi;", "messageInbox", "Lcom/emarsys/inbox/MessageInboxApi;", "getMessageInbox$annotations", "getMessageInbox", "()Lcom/emarsys/inbox/MessageInboxApi;", "predict", "Lcom/emarsys/predict/PredictApi;", "getPredict$annotations", "getPredict", "()Lcom/emarsys/predict/PredictApi;", "setup", "", "emarsysConfig", "Lcom/emarsys/config/EmarsysConfig;", "registerLifecycleObservers", "setAuthenticatedContact", "contactFieldId", "", "openIdToken", "", "completionListener", "Lcom/emarsys/core/api/result/CompletionListener;", "setContact", "contactFieldValue", "setMobileEngageContact", "setPredictOnlyContact", "clearContact", "clearMobileEngageContact", "clearPredictOnlyContact", "executeMobileEngageOrPredictOnlyLogic", "mobileEngageLogic", "Lkotlin/Function0;", "predictOnlyLogic", "trackDeepLink", "activity", "Landroid/app/Activity;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "trackCustomEvent", Constants.EVENT_NAME, "eventAttributes", "", "registerWatchDogs", "registerDatabaseTriggers", "initializeMobileEngageContact", "trackLocalPushToken", "refreshRemoteConfig", "applicationCode", "emarsys-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f31020a = new c();

    private c() {
    }

    public static void a(Function0 function0, Function0 function1) {
        InnerFeature innerFeature = InnerFeature.MOBILE_ENGAGE;
        if (a.c(innerFeature) || !(a.c(innerFeature) || a.c(InnerFeature.PREDICT))) {
            function0.invoke();
        } else if (a.c(InnerFeature.PREDICT)) {
            function1.invoke();
        }
    }

    @NotNull
    public static final b b() {
        return ((j) m.a()).f33342r;
    }

    @NotNull
    public static final I3.b c() {
        n.f33370a.getClass();
        return (a.c(InnerFeature.MOBILE_ENGAGE) && ((j) m.a()).f33304e) ? ((j) m.a()).f33345s : ((j) m.a()).f33348t;
    }

    @NotNull
    public static final J3.b d() {
        n.f33370a.getClass();
        return a.c(InnerFeature.MOBILE_ENGAGE) ? ((j) m.a()).f33319j : ((j) m.a()).f33322k;
    }

    @NotNull
    public static final L3.c e() {
        n.f33370a.getClass();
        return a.c(InnerFeature.MOBILE_ENGAGE) ? ((j) m.a()).f33313h : ((j) m.a()).f33316i;
    }

    @NotNull
    public static final e f() {
        n.f33370a.getClass();
        return a.c(InnerFeature.PREDICT) ? ((j) m.a()).f33336p : ((j) m.a()).f33339q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void g(@NotNull k emarsysConfig) throws JSONException {
        Intrinsics.checkNotNullParameter(emarsysConfig, "emarsysConfig");
        List<p272r2.a> list = emarsysConfig.f33204d;
        Iterator<p272r2.a> it = list.iterator();
        while (it.hasNext()) {
            a.b(it.next());
        }
        String str = emarsysConfig.f33202b;
        if (str != null) {
            a.b(InnerFeature.MOBILE_ENGAGE);
            a.b(InnerFeature.EVENT_SERVICE_V4);
        }
        String str2 = emarsysConfig.f33203c;
        if (str2 != null) {
            a.b(InnerFeature.PREDICT);
        }
        String lowerCase = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (!m.b()) {
            new p193m3.k(emarsysConfig, objArr2 == true ? 1 : 0, 2, objArr == true ? 1 : 0);
        }
        ((j) m.a()).f33307f.b(new h(emarsysConfig, 25));
        ((j) m.a()).f33307f.f3391a.a(new d(2));
        f31020a.getClass();
        List listG = p.g("", "null", "nil", "0");
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (CollectionsKt.B(listG, lowerCase) || str == null) {
            Log.w("EmarsysSdk", "Invalid applicationCode: " + str);
            p098g3.k logEntry = new p098g3.k(c.class, "refreshRemoteConfig", C1443e.r("applicationCode", str), null, 8, null);
            f3.d.a aVar = p083f3.d.f27256h;
            aVar.getClass();
            Intrinsics.checkNotNullParameter(logEntry, "logEntry");
            f3.d.a.c(aVar, logEntry);
        } else {
            p192m2.c cVarD = ((j) m.a()).d();
            j jVar = (j) W3.b.a();
            Object objNewProxyInstance = Proxy.newProxyInstance(cVarD.getClass().getClassLoader(), cVarD.getClass().getInterfaces(), new p256q2.d(cVarD));
            if (objNewProxyInstance == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.emarsys.config.ConfigInternal");
            }
            p192m2.c cVar = (p192m2.c) objNewProxyInstance;
            Object objNewProxyInstance2 = Proxy.newProxyInstance(cVar.getClass().getClassLoader(), cVar.getClass().getInterfaces(), new p256q2.b(cVar, jVar.f33307f, 5L));
            if (objNewProxyInstance2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.emarsys.config.ConfigInternal");
            }
            ((p192m2.c) objNewProxyInstance2).i();
        }
        j jVar2 = (j) m.a();
        Intrinsics.checkNotNullParameter(emarsysConfig, "emarsysConfig");
        if (emarsysConfig.f33208h) {
            Log.d("EMARSYS_SDK", "------------CONFIG START------------");
            Log.d("EMARSYS_SDK", "ApplicationCode : " + str);
            Log.d("EMARSYS_SDK", "MerchantId : " + str2);
            Log.d("EMARSYS_SDK", "ExperimentalFeatures : " + list);
            Log.d("EMARSYS_SDK", "AutomaticPushSendingEnabled : " + emarsysConfig.f33205e);
            Log.d("EMARSYS_SDK", "ClientId : " + ((O2.a) jVar2.f33284U.getValue()).a());
            Log.d("EMARSYS_SDK", MobileEngageStorageKey.EVENT_SERVICE_URL + " : " + ((H2.b) jVar2.f33337p0.getValue()).a());
            Log.d("EMARSYS_SDK", MobileEngageStorageKey.CLIENT_SERVICE_URL + " : " + ((H2.b) jVar2.f33334o0.getValue()).a());
            Log.d("EMARSYS_SDK", MobileEngageStorageKey.MESSAGE_INBOX_SERVICE_URL + " : " + ((H2.b) jVar2.f33343r0.getValue()).a());
            Log.d("EMARSYS_SDK", MobileEngageStorageKey.DEEPLINK_SERVICE_URL + " : " + ((H2.b) jVar2.f33340q0.getValue()).a());
            Log.d("EMARSYS_SDK", PredictStorageKey.PREDICT_SERVICE_URL + " : " + ((H2.b) jVar2.f33353u1.getValue()).a());
            Log.d("EMARSYS_SDK", MobileEngageStorageKey.CONTACT_TOKEN + " : " + ((Object) jVar2.e().get()));
            Log.d("EMARSYS_SDK", MobileEngageStorageKey.CLIENT_STATE + " : " + ((Object) jVar2.c().get()));
            Log.d("EMARSYS_SDK", MobileEngageStorageKey.REFRESH_TOKEN + " : " + ((i) jVar2.f33290X.getValue()).get());
            MobileEngageStorageKey mobileEngageStorageKey = MobileEngageStorageKey.DEVICE_EVENT_STATE;
            String str3 = (String) ((i) jVar2.f33329m0.getValue()).get();
            if (str3 == null) {
                str3 = "{}";
            }
            Log.d("EMARSYS_SDK", mobileEngageStorageKey + " : " + new JSONObject(str3).toString(4));
            Log.d("EMARSYS_SDK", MobileEngageStorageKey.GEOFENCE_ENABLED + " : " + jVar2.m().isEnabled());
            Log.d("EMARSYS_SDK", MobileEngageStorageKey.GEOFENCE_INITIAL_ENTER_TRIGGER + " : " + ((i) jVar2.f33331n0.getValue()).get());
            Log.d("EMARSYS_SDK", MobileEngageStorageKey.PUSH_TOKEN + " : " + ((g) jVar2.f33291X0.getValue()).a());
            MobileEngageStorageKey mobileEngageStorageKey2 = MobileEngageStorageKey.DEVICE_INFO_HASH;
            String str4 = jVar2.j().get();
            if (str4 == null) {
                str4 = "-";
            }
            Log.d("EMARSYS_SDK", mobileEngageStorageKey2 + " : " + str4);
            Log.d("EMARSYS_SDK", CoreStorageKey.LOG_LEVEL + " : " + ((Object) jVar2.p().get()));
            Log.d("EMARSYS_SDK", "------------CONFIG END------------");
        }
    }

    public static final void h(@NotNull String eventName, @Nullable Map<String, String> map, @Nullable p304t2.a aVar) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        n.f33370a.getClass();
        H3.b bVar = a.c(InnerFeature.MOBILE_ENGAGE) ? ((j) m.a()).f33244A : ((j) m.a()).f33246B;
        j jVar = (j) W3.b.a();
        Object objNewProxyInstance = Proxy.newProxyInstance(bVar.getClass().getClassLoader(), bVar.getClass().getInterfaces(), new p256q2.d(bVar));
        if (objNewProxyInstance == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.eventservice.EventServiceApi");
        }
        H3.b bVar2 = (H3.b) objNewProxyInstance;
        Object objNewProxyInstance2 = Proxy.newProxyInstance(bVar2.getClass().getClassLoader(), bVar2.getClass().getInterfaces(), new p256q2.b(bVar2, jVar.f33307f, 5L));
        if (objNewProxyInstance2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.eventservice.EventServiceApi");
        }
        ((H3.b) objNewProxyInstance2).b(eventName, map, aVar);
    }
}
