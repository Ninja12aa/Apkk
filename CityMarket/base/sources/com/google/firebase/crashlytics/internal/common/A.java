package com.google.firebase.crashlytics.internal.common;

import W5.C1246k;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.os.Build;
import com.emarsys.mobileengage.iam.jsbridge.IamJsBridge;
import com.emarsys.mobileengage.iam.jsbridge.JSCommandFactory;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.medallia.digital.mobilesdk.S0;
import io.flutter.embedding.engine.systemchannels.PlatformChannel;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.analytics.Constants;
import io.flutter.plugins.firebase.analytics.FlutterFirebaseAnalyticsPlugin;
import io.flutter.plugins.firebase.crashlytics.FlutterError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.SynchronizedLazyImpl;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f21475c;

    public /* synthetic */ A(int i10, Object obj, Object obj2) {
        this.f21473a = i10;
        this.f21474b = obj;
        this.f21475c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        p076ec.g gVar;
        String str;
        JSONObject jSONObject;
        SynchronizedLazyImpl synchronizedLazyImpl;
        Activity activityA;
        Runnable runnableA;
        switch (this.f21473a) {
            case 0:
                B b10 = (B) this.f21474b;
                C2449q c2449q = b10.f21483h;
                S s10 = b10.f21478c;
                c2449q.m("com.crashlytics.on-demand.recorded-exceptions", Integer.toString(s10.f21538a.get()));
                b10.f21483h.m("com.crashlytics.on-demand.dropped-exceptions", Integer.toString(s10.f21539b.get()));
                C2449q c2449q2 = b10.f21483h;
                Thread threadCurrentThread = Thread.currentThread();
                com.google.firebase.crashlytics.internal.settings.f fVar = c2449q2.f21612o;
                if (fVar == null) {
                    p293s7.f.f35828b.g("settingsProvider not set", null);
                    return;
                } else {
                    c2449q2.k(fVar, threadCurrentThread, (FlutterError) this.f21475c, true);
                    return;
                }
            case 1:
                C1246k c1246k = (C1246k) this.f21475c;
                com.google.firebase.messaging.E e10 = FirebaseMessaging.f22232n;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f21474b;
                firebaseMessaging.getClass();
                try {
                    c1246k.b(firebaseMessaging.a(false));
                    return;
                } catch (Exception e11) {
                    c1246k.a(e11);
                    return;
                }
            case 2:
                C1246k c1246k2 = (C1246k) this.f21475c;
                try {
                    c1246k2.b(((com.google.firebase.messaging.q) this.f21474b).a());
                    return;
                } catch (Exception e12) {
                    c1246k2.a(e12);
                    return;
                }
            case 3:
                p163k4.a aVar = ((IamJsBridge) this.f21474b).f17020c;
                if (aVar != null) {
                    aVar.b((JSONObject) this.f21475c);
                    return;
                }
                return;
            case 4:
                JSCommandFactory jSCommandFactory = (JSCommandFactory) this.f21474b;
                C2.c<p099g4.a, C2.d> cVar = jSCommandFactory.f17011d;
                p084f4.b bVar = jSCommandFactory.f17016i;
                Intrinsics.c(bVar);
                jSCommandFactory.f17014g.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str2 = bVar.f27266a;
                String str3 = (String) this.f21475c;
                cVar.add(new p099g4.a(str2, str3, jCurrentTimeMillis));
                p084f4.b bVar2 = jSCommandFactory.f17016i;
                Intrinsics.c(bVar2);
                LinkedHashMap linkedHashMapI = p174kotlin.collections.I.i(new Pair("campaignId", bVar2.f27266a), new Pair("buttonId", str3));
                p084f4.b bVar3 = jSCommandFactory.f17016i;
                Intrinsics.c(bVar3);
                if (bVar3.f27267b != null) {
                    p084f4.b bVar4 = jSCommandFactory.f17016i;
                    Intrinsics.c(bVar4);
                    String str4 = bVar4.f27267b;
                    Intrinsics.d(str4, "null cannot be cast to non-null type kotlin.String");
                    linkedHashMapI.put("sid", str4);
                }
                p084f4.b bVar5 = jSCommandFactory.f17016i;
                Intrinsics.c(bVar5);
                if (bVar5.f27268c != null) {
                    p084f4.b bVar6 = jSCommandFactory.f17016i;
                    Intrinsics.c(bVar6);
                    String str5 = bVar6.f27268c;
                    Intrinsics.d(str5, "null cannot be cast to non-null type kotlin.String");
                    linkedHashMapI.put("url", str5);
                }
                jSCommandFactory.f17010c.e("inapp:click", linkedHashMapI, null);
                return;
            case 5:
                ((p076ec.f) this.f21474b).f((p091fc.d) this.f21475c);
                return;
            case 6:
                p076ec.k kVar = (p076ec.k) this.f21474b;
                p076ec.i iVar = (p076ec.i) this.f21475c;
                synchronized (kVar) {
                    try {
                        HashSet hashSet = new HashSet(kVar.f26951e);
                        kVar.f26952f.remove(iVar);
                        kVar.f26951e.add(iVar);
                        p076ec.h hVar = iVar.f26945f;
                        if (hVar == null || (gVar = hVar.f26938a) == null || !((ec.j.a) gVar).f26946a.j()) {
                            p076ec.h hVar2 = iVar.f26945f;
                            if ((hVar2 != null ? hVar2.a() : null) != null) {
                                HashMap map = kVar.f26953g;
                                p076ec.h hVar3 = iVar.f26945f;
                                map.remove(hVar3 != null ? hVar3.a() : null);
                            }
                        }
                        kVar.e(iVar);
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            kVar.e((p076ec.i) it.next());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            case 7:
                MethodChannel methodChannel = ((p097g2.g) this.f21474b).f27462b;
                if (methodChannel != null) {
                    methodChannel.invokeMethod("notifyError", ((JSONObject) this.f21475c).toString());
                    return;
                }
                return;
            case 8:
                FlutterFirebaseAnalyticsPlugin.handleGetSessionId$lambda$0((C1246k) this.f21474b, (FlutterFirebaseAnalyticsPlugin) this.f21475c);
                return;
            case 9:
                p210n4.a aVar2 = (p210n4.a) this.f21475c;
                ((Y3.a) this.f21474b).a(aVar2.f33568a, aVar2.f33571d, aVar2.f33572e);
                return;
            case 10:
                EventChannel.EventSink eventSink = ((p234oc.f) this.f21474b).f34007a;
                if (eventSink != null) {
                    eventSink.error("MOBILE_SCANNER_BARCODE_ERROR", (String) this.f21475c, null);
                    return;
                }
                return;
            case 11:
                EventChannel.EventSink eventSink2 = ((p234oc.h) this.f21474b).f34011b;
                if (eventSink2 != null) {
                    eventSink2.success(p266qc.b.a((PlatformChannel.DeviceOrientation) this.f21475c));
                    return;
                }
                return;
            case 12:
                p234oc.t tVar = (p234oc.t) this.f21474b;
                MethodChannel.Result result = tVar.f34091h;
                if (result != null) {
                    result.success(p174kotlin.collections.I.h(new Pair(Constants.NAME, OptionalModuleUtils.BARCODE), new Pair("data", (List) this.f21475c)));
                }
                tVar.f34091h = null;
                return;
            case 13:
                ((K7.b) ((Map.Entry) this.f21474b).getKey()).a((K7.a) this.f21475c);
                return;
            case 14:
                p290s4.g gVar2 = p290s4.g.f35766a;
                p194m4.d dVar = (p194m4.d) this.f21474b;
                Intent intent = (Intent) this.f21475c;
                Intrinsics.checkNotNullParameter(intent, "intent");
                String actionId = intent.getAction();
                p051d3.a.f26437a.getClass();
                p290s4.h hVar4 = Build.VERSION.SDK_INT < 34 ? (p290s4.h) intent.getParcelableExtra("payload") : (p290s4.h) intent.getParcelableExtra("payload", p290s4.h.class);
                SynchronizedLazyImpl synchronizedLazyImpl2 = dVar.f33380d;
                if (hVar4 != null) {
                    try {
                        str = hVar4.f35779m;
                    } catch (JSONException unused) {
                    }
                } else {
                    str = null;
                }
                if (str == null || actionId == null) {
                    jSONObject = (hVar4 != null ? hVar4.f35780n : null) != null ? new JSONObject(hVar4.f35780n) : null;
                } else {
                    p194m4.a aVar3 = (p194m4.a) synchronizedLazyImpl2.getValue();
                    JSONArray actions = new JSONArray(hVar4.f35779m);
                    aVar3.getClass();
                    Intrinsics.checkNotNullParameter(actions, "actions");
                    Intrinsics.checkNotNullParameter(actionId, "actionId");
                    int length = actions.length();
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            throw new JSONException("Cannot find action with id: ".concat(actionId));
                        }
                        jSONObject = actions.optJSONObject(i10);
                        if (jSONObject == null || !actionId.equals(jSONObject.optString("id"))) {
                            i10++;
                        }
                    }
                }
                ArrayList arrayList = new ArrayList();
                Context context = dVar.f33377a;
                arrayList.add(new p210n4.d(context, hVar4));
                if (hVar4 != null) {
                    p194m4.a aVar4 = (p194m4.a) synchronizedLazyImpl2.getValue();
                    HashMap map2 = new HashMap();
                    map2.put(S0.f24292a, "MEAppEvent");
                    map2.put(Constants.NAME, "push:payload");
                    String str6 = hVar4.f35779m;
                    JSONArray jSONArray = str6 != null ? new JSONArray(str6) : null;
                    JSONObject jSONObject2 = new JSONObject();
                    for (Iterator it2 = hVar4.f35782p.entrySet().iterator(); it2.hasNext(); it2 = it2) {
                        Map.Entry entry = (Map.Entry) it2.next();
                        jSONObject2.put((String) entry.getKey(), entry.getValue());
                        synchronizedLazyImpl2 = synchronizedLazyImpl2;
                    }
                    synchronizedLazyImpl = synchronizedLazyImpl2;
                    jSONObject2.put("imageUrl", hVar4.f35767a);
                    jSONObject2.put("iconImageUrl", hVar4.f35768b);
                    jSONObject2.put("style", hVar4.f35769c);
                    jSONObject2.put("title", hVar4.f35770d);
                    jSONObject2.put("body", hVar4.f35771e);
                    jSONObject2.put("channelId", hVar4.f35772f);
                    jSONObject2.put("campaignId", hVar4.f35773g);
                    jSONObject2.put("sid", hVar4.f35774h);
                    jSONObject2.put("smallIconResourceId", hVar4.f35775i);
                    jSONObject2.put("colorResourceId", hVar4.f35776j);
                    jSONObject2.put("collapseId", hVar4.f35777k);
                    jSONObject2.put("operation", hVar4.f35778l);
                    jSONObject2.put("actions", jSONArray);
                    jSONObject2.put("defaultAction", hVar4.f35780n);
                    jSONObject2.put("inapp", hVar4.f35781o);
                    jSONObject2.put("u", hVar4.f35783q);
                    jSONObject2.put("message_id", hVar4.f35784r);
                    map2.put("payload", jSONObject2);
                    arrayList.add(aVar4.a(new JSONObject(map2), null));
                } else {
                    synchronizedLazyImpl = synchronizedLazyImpl2;
                }
                if ((jSONObject == null || !Intrinsics.a(jSONObject.optString(S0.f24292a), "Dismiss")) && ((activityA = ((p193m3.j) W3.b.a()).h().a()) == null || p174kotlin.text.n.q(activityA.toString(), "com.emarsys.NotificationOpenedActivity", false))) {
                    arrayList.add(new p210n4.e(intent, context, new p194m4.c()));
                }
                p210n4.h hVar5 = (hVar4 != null ? hVar4.f35781o : null) != null ? new p210n4.h(hVar4) : null;
                if (hVar5 != null) {
                    arrayList.add(hVar5);
                }
                String str7 = hVar4 != null ? hVar4.f35773g : null;
                arrayList.add((str7 == null || str7.length() == 0) ? null : new p210n4.f((p226o4.e) dVar.f33381e.getValue(), new S3.a(str7)));
                arrayList.add((jSONObject == null || actionId == null || hVar4 == null) ? new p210n4.k((p226o4.f) dVar.f33379c.getValue(), hVar4 != null ? hVar4.f35774h : null) : new p210n4.j((Y3.c) dVar.f33378b.getValue(), actionId, hVar4.f35774h));
                Runnable runnable = (jSONObject == null || (runnableA = ((p194m4.a) synchronizedLazyImpl.getValue()).a(jSONObject, null)) == null) ? null : runnableA;
                if (runnable != null) {
                    arrayList.add(runnable);
                }
                new p210n4.b(CollectionsKt.G(arrayList)).run();
                return;
            case 15:
                t2.c.a aVar5 = p304t2.c.f36034c;
                Z2.c cVar2 = (Z2.c) this.f21475c;
                p256q2.f fVar2 = new p256q2.f(cVar2.f10163a, cVar2.f10164b, cVar2.f10167e);
                aVar5.getClass();
                ((p304t2.b) this.f21474b).a(t2.c.a.a(fVar2));
                return;
            default:
                y0.c.d dVar2 = (y0.c.d) this.f21474b;
                List<Location> list = (List) this.f21475c;
                p381y0.c.C0499c c0499c = dVar2.f37641a;
                if (c0499c == null) {
                    return;
                }
                c0499c.f37640b.onLocationChanged(list);
                return;
        }
    }
}
