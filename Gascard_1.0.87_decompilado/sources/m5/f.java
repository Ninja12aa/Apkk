package m5;

import O2.AbstractC0242i7;
import O2.AbstractC0252j7;
import O2.AbstractC0291n6;
import O3.w;
import R4.t;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import androidx.lifecycle.B;
import b3.o;
import c0.AbstractC0753b;
import c0.N;
import c5.InterfaceC0783a;
import g5.InterfaceC1021o;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService;
import io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingReceiver;
import io.flutter.plugins.googlemaps.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import l5.RunnableC1385c;
import l5.RunnableC1387e;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class f implements FlutterFirebasePlugin, io.flutter.plugin.common.d, InterfaceC1021o, InterfaceC0783a, d5.a {

    /* renamed from: H, reason: collision with root package name */
    public final HashMap f11768H = new HashMap();

    /* renamed from: L, reason: collision with root package name */
    public MethodChannel f11769L;

    /* renamed from: M, reason: collision with root package name */
    public Activity f11770M;

    /* renamed from: Q, reason: collision with root package name */
    public final g f11771Q;

    /* renamed from: X, reason: collision with root package name */
    public e f11772X;

    /* renamed from: Y, reason: collision with root package name */
    public final g f11773Y;

    /* renamed from: Z, reason: collision with root package name */
    public e f11774Z;

    /* renamed from: a0, reason: collision with root package name */
    public w f11775a0;

    /* renamed from: b0, reason: collision with root package name */
    public Map f11776b0;

    /* renamed from: c0, reason: collision with root package name */
    public t f11777c0;

    /* JADX WARN: Type inference failed for: r0v5, types: [m5.g, androidx.lifecycle.B] */
    /* JADX WARN: Type inference failed for: r0v6, types: [m5.g, androidx.lifecycle.B] */
    public f() {
        if (g.f11778l == null) {
            g.f11778l = new B();
        }
        this.f11771Q = g.f11778l;
        if (g.f11779m == null) {
            g.f11779m = new B();
        }
        this.f11773Y = g.f11779m;
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final b3.i didReinitializeFirebaseCore() {
        b3.j jVar = new b3.j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC1387e(1, jVar));
        return jVar.f6233a;
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final b3.i getPluginConstantsForFirebaseApp(t3.f fVar) {
        b3.j jVar = new b3.j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC1385c(fVar, jVar, 2));
        return jVar.f6233a;
    }

    @Override // d5.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        activityPluginBinding.c(this);
        activityPluginBinding.g(this.f11777c0);
        Activity f2 = activityPluginBinding.f();
        this.f11770M = f2;
        if (f2.getIntent() != null && this.f11770M.getIntent().getExtras() != null && (this.f11770M.getIntent().getFlags() & 1048576) != 1048576) {
            onNewIntent(this.f11770M.getIntent());
        }
    }

    @Override // c5.InterfaceC0783a
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        Context context = flutterPlugin$FlutterPluginBinding.f7745a;
        Log.d("FLTFireContextHolder", "received application context.");
        AbstractC0242i7.f2952a = context;
        MethodChannel methodChannel = new MethodChannel(flutterPlugin$FlutterPluginBinding.f7746b, "plugins.flutter.io/firebase_messaging");
        this.f11769L = methodChannel;
        methodChannel.b(this);
        t tVar = new t();
        tVar.f3992L = false;
        this.f11777c0 = tVar;
        e eVar = new e(0, this);
        this.f11772X = eVar;
        this.f11774Z = new e(1, this);
        this.f11771Q.f(eVar);
        this.f11773Y.f(this.f11774Z);
        FlutterFirebasePluginRegistry.registerPlugin("plugins.flutter.io/firebase_messaging", this);
    }

    @Override // d5.a
    public final void onDetachedFromActivity() {
        this.f11770M = null;
    }

    @Override // d5.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.f11770M = null;
    }

    @Override // c5.InterfaceC0783a
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        this.f11773Y.j(this.f11774Z);
        this.f11771Q.j(this.f11772X);
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        o oVar;
        long intValue;
        long intValue2;
        A.j jVar;
        String str = methodCall.f7810a;
        Object obj = methodCall.f7811b;
        int i6 = 4;
        int i7 = 3;
        final int i8 = 2;
        final int i9 = 1;
        final int i10 = 0;
        char c6 = 65535;
        switch (str.hashCode()) {
            case -1704007366:
                if (str.equals("Messaging#getInitialMessage")) {
                    c6 = 0;
                    break;
                }
                break;
            case -1661255137:
                if (str.equals("Messaging#setAutoInitEnabled")) {
                    c6 = 1;
                    break;
                }
                break;
            case -657665041:
                if (str.equals("Messaging#deleteToken")) {
                    c6 = 2;
                    break;
                }
                break;
            case 421314579:
                if (str.equals("Messaging#unsubscribeFromTopic")) {
                    c6 = 3;
                    break;
                }
                break;
            case 506322569:
                if (str.equals("Messaging#subscribeToTopic")) {
                    c6 = 4;
                    break;
                }
                break;
            case 607887267:
                if (str.equals("Messaging#setDeliveryMetricsExportToBigQuery")) {
                    c6 = 5;
                    break;
                }
                break;
            case 928431066:
                if (str.equals("Messaging#startBackgroundIsolate")) {
                    c6 = 6;
                    break;
                }
                break;
            case 1165917248:
                if (str.equals("Messaging#sendMessage")) {
                    c6 = 7;
                    break;
                }
                break;
            case 1231338975:
                if (str.equals("Messaging#requestPermission")) {
                    c6 = '\b';
                    break;
                }
                break;
            case 1243856389:
                if (str.equals("Messaging#getNotificationSettings")) {
                    c6 = '\t';
                    break;
                }
                break;
            case 1459336962:
                if (str.equals("Messaging#getToken")) {
                    c6 = '\n';
                    break;
                }
                break;
        }
        switch (c6) {
            case 0:
                final b3.j jVar2 = new b3.j();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: m5.c

                    /* renamed from: L, reason: collision with root package name */
                    public final /* synthetic */ f f11761L;

                    {
                        this.f11761L = this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
                    /* JADX WARN: Type inference failed for: r0v19 */
                    /* JADX WARN: Type inference failed for: r0v20 */
                    /* JADX WARN: Type inference failed for: r0v21 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        Map map;
                        boolean z3;
                        ?? r02;
                        switch (i10) {
                            case 0:
                                b3.j jVar3 = jVar2;
                                f fVar = this.f11761L;
                                HashMap hashMap = fVar.f11768H;
                                try {
                                    w wVar = fVar.f11775a0;
                                    if (wVar != null) {
                                        HashMap b6 = AbstractC0252j7.b(wVar);
                                        Map map2 = fVar.f11776b0;
                                        if (map2 != null) {
                                            b6.put("notification", map2);
                                        }
                                        jVar3.b(b6);
                                        fVar.f11775a0 = null;
                                        fVar.f11776b0 = null;
                                        return;
                                    }
                                    Activity activity = fVar.f11770M;
                                    if (activity == null) {
                                        jVar3.b(null);
                                        return;
                                    }
                                    Intent intent = activity.getIntent();
                                    if (intent != null && intent.getExtras() != null) {
                                        String string = intent.getExtras().getString("google.message_id");
                                        if (string == null) {
                                            string = intent.getExtras().getString("message_id");
                                        }
                                        if (string != null && hashMap.get(string) == null) {
                                            w wVar2 = (w) FlutterFirebaseMessagingReceiver.f7998a.get(string);
                                            if (wVar2 == null) {
                                                HashMap v6 = r.y().v(string);
                                                if (v6 != null) {
                                                    wVar2 = AbstractC0252j7.a(v6);
                                                    if (v6.get("notification") != null) {
                                                        map = (Map) v6.get("notification");
                                                        r.y().O(string);
                                                    }
                                                }
                                                map = null;
                                                r.y().O(string);
                                            } else {
                                                map = null;
                                            }
                                            if (wVar2 == null) {
                                                jVar3.b(null);
                                                return;
                                            }
                                            hashMap.put(string, Boolean.TRUE);
                                            HashMap b7 = AbstractC0252j7.b(wVar2);
                                            if (wVar2.d() == null && map != null) {
                                                b7.put("notification", map);
                                            }
                                            jVar3.b(b7);
                                            return;
                                        }
                                        jVar3.b(null);
                                        return;
                                    }
                                    jVar3.b(null);
                                    return;
                                } catch (Exception e5) {
                                    jVar3.a(e5);
                                    return;
                                }
                            case 1:
                                f fVar2 = this.f11761L;
                                b3.j jVar4 = jVar2;
                                HashMap hashMap2 = new HashMap();
                                try {
                                    if (AbstractC0242i7.f2952a.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (!z3) {
                                        t tVar = fVar2.f11777c0;
                                        Activity activity2 = fVar2.f11770M;
                                        A.h hVar = new A.h(hashMap2, 27, jVar4);
                                        tVar.getClass();
                                        if (tVar.f3992L) {
                                            jVar4.a(new Exception("A request for permissions is already running, please wait for it to finish before doing another request."));
                                        } else if (activity2 == null) {
                                            jVar4.a(new Exception("Unable to detect current Android Activity."));
                                        } else {
                                            tVar.f3993M = hVar;
                                            ArrayList arrayList = new ArrayList();
                                            arrayList.add("android.permission.POST_NOTIFICATIONS");
                                            String[] strArr = (String[]) arrayList.toArray(new String[0]);
                                            if (!tVar.f3992L) {
                                                AbstractC0753b.d(activity2, strArr, 240);
                                                tVar.f3992L = true;
                                            }
                                        }
                                    } else {
                                        hashMap2.put("authorizationStatus", 1);
                                        jVar4.b(hashMap2);
                                    }
                                    return;
                                } catch (Exception e6) {
                                    jVar4.a(e6);
                                    return;
                                }
                            default:
                                f fVar3 = this.f11761L;
                                b3.j jVar5 = jVar2;
                                try {
                                    HashMap hashMap3 = new HashMap();
                                    if (Build.VERSION.SDK_INT >= 33) {
                                        if (AbstractC0242i7.f2952a.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
                                            r02 = 1;
                                        } else {
                                            r02 = 0;
                                        }
                                    } else {
                                        r02 = new N(fVar3.f11770M).f6318b.areNotificationsEnabled();
                                    }
                                    hashMap3.put("authorizationStatus", Integer.valueOf((int) r02));
                                    jVar5.b(hashMap3);
                                    return;
                                } catch (Exception e7) {
                                    jVar5.a(e7);
                                    return;
                                }
                        }
                    }
                });
                oVar = jVar2.f6233a;
                break;
            case 1:
                b3.j jVar3 = new b3.j();
                FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC1406d(this, (Map) obj, jVar3));
                oVar = jVar3.f6233a;
                break;
            case 2:
                b3.j jVar4 = new b3.j();
                FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC1387e(i7, jVar4));
                oVar = jVar4.f6233a;
                break;
            case 3:
                b3.j jVar5 = new b3.j();
                FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC1406d((Map) obj, jVar5, i10));
                oVar = jVar5.f6233a;
                break;
            case 4:
                b3.j jVar6 = new b3.j();
                FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC1406d((Map) obj, jVar6, i7));
                oVar = jVar6.f6233a;
                break;
            case 5:
                b3.j jVar7 = new b3.j();
                FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC1406d((Map) obj, jVar7, i9));
                oVar = jVar7.f6233a;
                break;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                Map map = (Map) obj;
                Object obj2 = map.get("pluginCallbackHandle");
                Object obj3 = map.get("userCallbackHandle");
                if (obj2 instanceof Long) {
                    intValue = ((Long) obj2).longValue();
                } else if (obj2 instanceof Integer) {
                    intValue = ((Integer) obj2).intValue();
                } else {
                    throw new IllegalArgumentException("Expected 'Long' or 'Integer' type for 'pluginCallbackHandle'.");
                }
                if (obj3 instanceof Long) {
                    intValue2 = ((Long) obj3).longValue();
                } else if (obj3 instanceof Integer) {
                    intValue2 = ((Integer) obj3).intValue();
                } else {
                    throw new IllegalArgumentException("Expected 'Long' or 'Integer' type for 'userCallbackHandle'.");
                }
                Activity activity = this.f11770M;
                if (activity != null) {
                    jVar = A.j.S(activity.getIntent());
                } else {
                    jVar = null;
                }
                List list = FlutterFirebaseMessagingBackgroundService.f7996a0;
                Context context = AbstractC0242i7.f2952a;
                if (context == null) {
                    Log.e("FLTFireBGExecutor", "Context is null, cannot continue.");
                } else {
                    context.getSharedPreferences("io.flutter.firebase.messaging.callback", 0).edit().putLong("callback_handle", intValue).apply();
                }
                AbstractC0242i7.f2952a.getSharedPreferences("io.flutter.firebase.messaging.callback", 0).edit().putLong("user_callback_handle", intValue2).apply();
                if (FlutterFirebaseMessagingBackgroundService.f7997b0 != null) {
                    Log.w("FLTFireMsgService", "Attempted to start a duplicate background isolate. Returning...");
                } else {
                    C1404b c1404b = new C1404b();
                    FlutterFirebaseMessagingBackgroundService.f7997b0 = c1404b;
                    c1404b.b(intValue, jVar);
                }
                oVar = AbstractC0291n6.e(null);
                break;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                b3.j jVar8 = new b3.j();
                FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC1406d((Map) obj, jVar8, i6));
                oVar = jVar8.f6233a;
                break;
            case '\b':
                if (Build.VERSION.SDK_INT >= 33) {
                    final b3.j jVar9 = new b3.j();
                    FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: m5.c

                        /* renamed from: L, reason: collision with root package name */
                        public final /* synthetic */ f f11761L;

                        {
                            this.f11761L = this;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
                        /* JADX WARN: Type inference failed for: r0v19 */
                        /* JADX WARN: Type inference failed for: r0v20 */
                        /* JADX WARN: Type inference failed for: r0v21 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            Map map2;
                            boolean z3;
                            ?? r02;
                            switch (i9) {
                                case 0:
                                    b3.j jVar32 = jVar9;
                                    f fVar = this.f11761L;
                                    HashMap hashMap = fVar.f11768H;
                                    try {
                                        w wVar = fVar.f11775a0;
                                        if (wVar != null) {
                                            HashMap b6 = AbstractC0252j7.b(wVar);
                                            Map map22 = fVar.f11776b0;
                                            if (map22 != null) {
                                                b6.put("notification", map22);
                                            }
                                            jVar32.b(b6);
                                            fVar.f11775a0 = null;
                                            fVar.f11776b0 = null;
                                            return;
                                        }
                                        Activity activity2 = fVar.f11770M;
                                        if (activity2 == null) {
                                            jVar32.b(null);
                                            return;
                                        }
                                        Intent intent = activity2.getIntent();
                                        if (intent != null && intent.getExtras() != null) {
                                            String string = intent.getExtras().getString("google.message_id");
                                            if (string == null) {
                                                string = intent.getExtras().getString("message_id");
                                            }
                                            if (string != null && hashMap.get(string) == null) {
                                                w wVar2 = (w) FlutterFirebaseMessagingReceiver.f7998a.get(string);
                                                if (wVar2 == null) {
                                                    HashMap v6 = r.y().v(string);
                                                    if (v6 != null) {
                                                        wVar2 = AbstractC0252j7.a(v6);
                                                        if (v6.get("notification") != null) {
                                                            map2 = (Map) v6.get("notification");
                                                            r.y().O(string);
                                                        }
                                                    }
                                                    map2 = null;
                                                    r.y().O(string);
                                                } else {
                                                    map2 = null;
                                                }
                                                if (wVar2 == null) {
                                                    jVar32.b(null);
                                                    return;
                                                }
                                                hashMap.put(string, Boolean.TRUE);
                                                HashMap b7 = AbstractC0252j7.b(wVar2);
                                                if (wVar2.d() == null && map2 != null) {
                                                    b7.put("notification", map2);
                                                }
                                                jVar32.b(b7);
                                                return;
                                            }
                                            jVar32.b(null);
                                            return;
                                        }
                                        jVar32.b(null);
                                        return;
                                    } catch (Exception e5) {
                                        jVar32.a(e5);
                                        return;
                                    }
                                case 1:
                                    f fVar2 = this.f11761L;
                                    b3.j jVar42 = jVar9;
                                    HashMap hashMap2 = new HashMap();
                                    try {
                                        if (AbstractC0242i7.f2952a.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (!z3) {
                                            t tVar = fVar2.f11777c0;
                                            Activity activity22 = fVar2.f11770M;
                                            A.h hVar = new A.h(hashMap2, 27, jVar42);
                                            tVar.getClass();
                                            if (tVar.f3992L) {
                                                jVar42.a(new Exception("A request for permissions is already running, please wait for it to finish before doing another request."));
                                            } else if (activity22 == null) {
                                                jVar42.a(new Exception("Unable to detect current Android Activity."));
                                            } else {
                                                tVar.f3993M = hVar;
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add("android.permission.POST_NOTIFICATIONS");
                                                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                                                if (!tVar.f3992L) {
                                                    AbstractC0753b.d(activity22, strArr, 240);
                                                    tVar.f3992L = true;
                                                }
                                            }
                                        } else {
                                            hashMap2.put("authorizationStatus", 1);
                                            jVar42.b(hashMap2);
                                        }
                                        return;
                                    } catch (Exception e6) {
                                        jVar42.a(e6);
                                        return;
                                    }
                                default:
                                    f fVar3 = this.f11761L;
                                    b3.j jVar52 = jVar9;
                                    try {
                                        HashMap hashMap3 = new HashMap();
                                        if (Build.VERSION.SDK_INT >= 33) {
                                            if (AbstractC0242i7.f2952a.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
                                                r02 = 1;
                                            } else {
                                                r02 = 0;
                                            }
                                        } else {
                                            r02 = new N(fVar3.f11770M).f6318b.areNotificationsEnabled();
                                        }
                                        hashMap3.put("authorizationStatus", Integer.valueOf((int) r02));
                                        jVar52.b(hashMap3);
                                        return;
                                    } catch (Exception e7) {
                                        jVar52.a(e7);
                                        return;
                                    }
                            }
                        }
                    });
                    oVar = jVar9.f6233a;
                    break;
                } else {
                    final b3.j jVar10 = new b3.j();
                    FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: m5.c

                        /* renamed from: L, reason: collision with root package name */
                        public final /* synthetic */ f f11761L;

                        {
                            this.f11761L = this;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
                        /* JADX WARN: Type inference failed for: r0v19 */
                        /* JADX WARN: Type inference failed for: r0v20 */
                        /* JADX WARN: Type inference failed for: r0v21 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            Map map2;
                            boolean z3;
                            ?? r02;
                            switch (i8) {
                                case 0:
                                    b3.j jVar32 = jVar10;
                                    f fVar = this.f11761L;
                                    HashMap hashMap = fVar.f11768H;
                                    try {
                                        w wVar = fVar.f11775a0;
                                        if (wVar != null) {
                                            HashMap b6 = AbstractC0252j7.b(wVar);
                                            Map map22 = fVar.f11776b0;
                                            if (map22 != null) {
                                                b6.put("notification", map22);
                                            }
                                            jVar32.b(b6);
                                            fVar.f11775a0 = null;
                                            fVar.f11776b0 = null;
                                            return;
                                        }
                                        Activity activity2 = fVar.f11770M;
                                        if (activity2 == null) {
                                            jVar32.b(null);
                                            return;
                                        }
                                        Intent intent = activity2.getIntent();
                                        if (intent != null && intent.getExtras() != null) {
                                            String string = intent.getExtras().getString("google.message_id");
                                            if (string == null) {
                                                string = intent.getExtras().getString("message_id");
                                            }
                                            if (string != null && hashMap.get(string) == null) {
                                                w wVar2 = (w) FlutterFirebaseMessagingReceiver.f7998a.get(string);
                                                if (wVar2 == null) {
                                                    HashMap v6 = r.y().v(string);
                                                    if (v6 != null) {
                                                        wVar2 = AbstractC0252j7.a(v6);
                                                        if (v6.get("notification") != null) {
                                                            map2 = (Map) v6.get("notification");
                                                            r.y().O(string);
                                                        }
                                                    }
                                                    map2 = null;
                                                    r.y().O(string);
                                                } else {
                                                    map2 = null;
                                                }
                                                if (wVar2 == null) {
                                                    jVar32.b(null);
                                                    return;
                                                }
                                                hashMap.put(string, Boolean.TRUE);
                                                HashMap b7 = AbstractC0252j7.b(wVar2);
                                                if (wVar2.d() == null && map2 != null) {
                                                    b7.put("notification", map2);
                                                }
                                                jVar32.b(b7);
                                                return;
                                            }
                                            jVar32.b(null);
                                            return;
                                        }
                                        jVar32.b(null);
                                        return;
                                    } catch (Exception e5) {
                                        jVar32.a(e5);
                                        return;
                                    }
                                case 1:
                                    f fVar2 = this.f11761L;
                                    b3.j jVar42 = jVar10;
                                    HashMap hashMap2 = new HashMap();
                                    try {
                                        if (AbstractC0242i7.f2952a.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (!z3) {
                                            t tVar = fVar2.f11777c0;
                                            Activity activity22 = fVar2.f11770M;
                                            A.h hVar = new A.h(hashMap2, 27, jVar42);
                                            tVar.getClass();
                                            if (tVar.f3992L) {
                                                jVar42.a(new Exception("A request for permissions is already running, please wait for it to finish before doing another request."));
                                            } else if (activity22 == null) {
                                                jVar42.a(new Exception("Unable to detect current Android Activity."));
                                            } else {
                                                tVar.f3993M = hVar;
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add("android.permission.POST_NOTIFICATIONS");
                                                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                                                if (!tVar.f3992L) {
                                                    AbstractC0753b.d(activity22, strArr, 240);
                                                    tVar.f3992L = true;
                                                }
                                            }
                                        } else {
                                            hashMap2.put("authorizationStatus", 1);
                                            jVar42.b(hashMap2);
                                        }
                                        return;
                                    } catch (Exception e6) {
                                        jVar42.a(e6);
                                        return;
                                    }
                                default:
                                    f fVar3 = this.f11761L;
                                    b3.j jVar52 = jVar10;
                                    try {
                                        HashMap hashMap3 = new HashMap();
                                        if (Build.VERSION.SDK_INT >= 33) {
                                            if (AbstractC0242i7.f2952a.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
                                                r02 = 1;
                                            } else {
                                                r02 = 0;
                                            }
                                        } else {
                                            r02 = new N(fVar3.f11770M).f6318b.areNotificationsEnabled();
                                        }
                                        hashMap3.put("authorizationStatus", Integer.valueOf((int) r02));
                                        jVar52.b(hashMap3);
                                        return;
                                    } catch (Exception e7) {
                                        jVar52.a(e7);
                                        return;
                                    }
                            }
                        }
                    });
                    oVar = jVar10.f6233a;
                    break;
                }
            case '\t':
                final b3.j jVar11 = new b3.j();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: m5.c

                    /* renamed from: L, reason: collision with root package name */
                    public final /* synthetic */ f f11761L;

                    {
                        this.f11761L = this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
                    /* JADX WARN: Type inference failed for: r0v19 */
                    /* JADX WARN: Type inference failed for: r0v20 */
                    /* JADX WARN: Type inference failed for: r0v21 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        Map map2;
                        boolean z3;
                        ?? r02;
                        switch (i8) {
                            case 0:
                                b3.j jVar32 = jVar11;
                                f fVar = this.f11761L;
                                HashMap hashMap = fVar.f11768H;
                                try {
                                    w wVar = fVar.f11775a0;
                                    if (wVar != null) {
                                        HashMap b6 = AbstractC0252j7.b(wVar);
                                        Map map22 = fVar.f11776b0;
                                        if (map22 != null) {
                                            b6.put("notification", map22);
                                        }
                                        jVar32.b(b6);
                                        fVar.f11775a0 = null;
                                        fVar.f11776b0 = null;
                                        return;
                                    }
                                    Activity activity2 = fVar.f11770M;
                                    if (activity2 == null) {
                                        jVar32.b(null);
                                        return;
                                    }
                                    Intent intent = activity2.getIntent();
                                    if (intent != null && intent.getExtras() != null) {
                                        String string = intent.getExtras().getString("google.message_id");
                                        if (string == null) {
                                            string = intent.getExtras().getString("message_id");
                                        }
                                        if (string != null && hashMap.get(string) == null) {
                                            w wVar2 = (w) FlutterFirebaseMessagingReceiver.f7998a.get(string);
                                            if (wVar2 == null) {
                                                HashMap v6 = r.y().v(string);
                                                if (v6 != null) {
                                                    wVar2 = AbstractC0252j7.a(v6);
                                                    if (v6.get("notification") != null) {
                                                        map2 = (Map) v6.get("notification");
                                                        r.y().O(string);
                                                    }
                                                }
                                                map2 = null;
                                                r.y().O(string);
                                            } else {
                                                map2 = null;
                                            }
                                            if (wVar2 == null) {
                                                jVar32.b(null);
                                                return;
                                            }
                                            hashMap.put(string, Boolean.TRUE);
                                            HashMap b7 = AbstractC0252j7.b(wVar2);
                                            if (wVar2.d() == null && map2 != null) {
                                                b7.put("notification", map2);
                                            }
                                            jVar32.b(b7);
                                            return;
                                        }
                                        jVar32.b(null);
                                        return;
                                    }
                                    jVar32.b(null);
                                    return;
                                } catch (Exception e5) {
                                    jVar32.a(e5);
                                    return;
                                }
                            case 1:
                                f fVar2 = this.f11761L;
                                b3.j jVar42 = jVar11;
                                HashMap hashMap2 = new HashMap();
                                try {
                                    if (AbstractC0242i7.f2952a.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (!z3) {
                                        t tVar = fVar2.f11777c0;
                                        Activity activity22 = fVar2.f11770M;
                                        A.h hVar = new A.h(hashMap2, 27, jVar42);
                                        tVar.getClass();
                                        if (tVar.f3992L) {
                                            jVar42.a(new Exception("A request for permissions is already running, please wait for it to finish before doing another request."));
                                        } else if (activity22 == null) {
                                            jVar42.a(new Exception("Unable to detect current Android Activity."));
                                        } else {
                                            tVar.f3993M = hVar;
                                            ArrayList arrayList = new ArrayList();
                                            arrayList.add("android.permission.POST_NOTIFICATIONS");
                                            String[] strArr = (String[]) arrayList.toArray(new String[0]);
                                            if (!tVar.f3992L) {
                                                AbstractC0753b.d(activity22, strArr, 240);
                                                tVar.f3992L = true;
                                            }
                                        }
                                    } else {
                                        hashMap2.put("authorizationStatus", 1);
                                        jVar42.b(hashMap2);
                                    }
                                    return;
                                } catch (Exception e6) {
                                    jVar42.a(e6);
                                    return;
                                }
                            default:
                                f fVar3 = this.f11761L;
                                b3.j jVar52 = jVar11;
                                try {
                                    HashMap hashMap3 = new HashMap();
                                    if (Build.VERSION.SDK_INT >= 33) {
                                        if (AbstractC0242i7.f2952a.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
                                            r02 = 1;
                                        } else {
                                            r02 = 0;
                                        }
                                    } else {
                                        r02 = new N(fVar3.f11770M).f6318b.areNotificationsEnabled();
                                    }
                                    hashMap3.put("authorizationStatus", Integer.valueOf((int) r02));
                                    jVar52.b(hashMap3);
                                    return;
                                } catch (Exception e7) {
                                    jVar52.a(e7);
                                    return;
                                }
                        }
                    }
                });
                oVar = jVar11.f6233a;
                break;
            case '\n':
                b3.j jVar12 = new b3.j();
                FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC1387e(this, jVar12));
                oVar = jVar12.f6233a;
                break;
            default:
                ((io.flutter.plugin.common.a) result).b();
                return;
        }
        oVar.h(new f5.w(this, (io.flutter.plugin.common.a) result));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0057 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0059  */
    @Override // g5.InterfaceC1021o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onNewIntent(Intent intent) {
        Map map;
        Map map2;
        HashMap v6;
        if (intent.getExtras() != null) {
            String string = intent.getExtras().getString("google.message_id");
            if (string == null) {
                string = intent.getExtras().getString("message_id");
            }
            if (string != null) {
                HashMap hashMap = FlutterFirebaseMessagingReceiver.f7998a;
                w wVar = (w) hashMap.get(string);
                if (wVar == null && (v6 = r.y().v(string)) != null) {
                    wVar = AbstractC0252j7.a(v6);
                    Object obj = v6.get("message");
                    Objects.requireNonNull(obj);
                    Map map3 = (Map) obj;
                    if (map3.get("notification") != null) {
                        map = (Map) map3.get("notification");
                        if (wVar != null) {
                            return false;
                        }
                        this.f11775a0 = wVar;
                        this.f11776b0 = map;
                        hashMap.remove(string);
                        HashMap b6 = AbstractC0252j7.b(wVar);
                        if (wVar.d() == null && (map2 = this.f11776b0) != null) {
                            b6.put("notification", map2);
                        }
                        this.f11769L.a("Messaging#onMessageOpenedApp", b6, null);
                        this.f11770M.setIntent(intent);
                        return true;
                    }
                }
                map = null;
                if (wVar != null) {
                }
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    @Override // d5.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        activityPluginBinding.c(this);
        this.f11770M = activityPluginBinding.f();
    }
}
