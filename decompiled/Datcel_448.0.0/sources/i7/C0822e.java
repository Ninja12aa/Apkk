package i7;

import I.AbstractC0053b;
import I.T;
import J5.A;
import J5.C0129g;
import J5.C0137o;
import J5.RunnableC0139q;
import Z6.p;
import Z6.q;
import Z6.r;
import Z6.u;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import androidx.lifecycle.C;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import e7.RunnableC0691c;
import h2.C0779a;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService;
import io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingReceiver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import l0.AbstractActivityC0918A;
import q.f1;
import r2.AbstractC1192f;

/* renamed from: i7.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0822e implements FlutterFirebasePlugin, p, u, V6.b, W6.a {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f12610a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public r f12611b;

    /* renamed from: c, reason: collision with root package name */
    public AbstractActivityC0918A f12612c;

    /* renamed from: d, reason: collision with root package name */
    public final C0825h f12613d;

    /* renamed from: e, reason: collision with root package name */
    public C0821d f12614e;

    /* renamed from: f, reason: collision with root package name */
    public final C0825h f12615f;

    /* renamed from: t, reason: collision with root package name */
    public C0821d f12616t;

    /* renamed from: u, reason: collision with root package name */
    public A f12617u;

    /* renamed from: v, reason: collision with root package name */
    public Map f12618v;

    /* renamed from: w, reason: collision with root package name */
    public C0824g f12619w;

    public C0822e() {
        if (C0825h.l == null) {
            C0825h.l = new C0825h();
        }
        this.f12613d = C0825h.l;
        if (C0825h.m == null) {
            C0825h.m = new C0825h();
        }
        this.f12615f = C0825h.m;
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final Task didReinitializeFirebaseCore() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new f7.e(3, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final Task getPluginConstantsForFirebaseApp(Q4.i iVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0691c(iVar, taskCompletionSource, 2));
        return taskCompletionSource.getTask();
    }

    @Override // W6.a
    public final void onAttachedToActivity(W6.b bVar) {
        f1 f1Var = (f1) bVar;
        ((HashSet) f1Var.f15292e).add(this);
        f1Var.b(this.f12619w);
        AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) f1Var.f15288a;
        this.f12612c = abstractActivityC0918A;
        if (abstractActivityC0918A.getIntent() == null || this.f12612c.getIntent().getExtras() == null || (this.f12612c.getIntent().getFlags() & 1048576) == 1048576) {
            return;
        }
        onNewIntent(this.f12612c.getIntent());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [i7.d] */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.lifecycle.C, i7.d] */
    @Override // V6.b
    public final void onAttachedToEngine(V6.a aVar) {
        Context context = aVar.f7106a;
        Log.d("FLTFireContextHolder", "received application context.");
        E2.e.f2049a = context;
        r rVar = new r(aVar.f7108c, "plugins.flutter.io/firebase_messaging");
        this.f12611b = rVar;
        rVar.b(this);
        C0824g c0824g = new C0824g();
        c0824g.f12623b = false;
        this.f12619w = c0824g;
        final int i9 = 0;
        ?? r42 = new C(this) { // from class: i7.d

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C0822e f12609b;

            {
                this.f12609b = this;
            }

            @Override // androidx.lifecycle.C
            public final void n(Object obj) {
                switch (i9) {
                    case 0:
                        C0822e c0822e = this.f12609b;
                        c0822e.getClass();
                        c0822e.f12611b.a("Messaging#onMessage", P7.i.t((A) obj), null);
                        break;
                    default:
                        this.f12609b.f12611b.a("Messaging#onTokenRefresh", (String) obj, null);
                        break;
                }
            }
        };
        this.f12614e = r42;
        final int i10 = 1;
        this.f12616t = new C(this) { // from class: i7.d

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C0822e f12609b;

            {
                this.f12609b = this;
            }

            @Override // androidx.lifecycle.C
            public final void n(Object obj) {
                switch (i10) {
                    case 0:
                        C0822e c0822e = this.f12609b;
                        c0822e.getClass();
                        c0822e.f12611b.a("Messaging#onMessage", P7.i.t((A) obj), null);
                        break;
                    default:
                        this.f12609b.f12611b.a("Messaging#onTokenRefresh", (String) obj, null);
                        break;
                }
            }
        };
        this.f12613d.e(r42);
        this.f12615f.e(this.f12616t);
        FlutterFirebasePluginRegistry.registerPlugin("plugins.flutter.io/firebase_messaging", this);
    }

    @Override // W6.a
    public final void onDetachedFromActivity() {
        this.f12612c = null;
    }

    @Override // W6.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.f12612c = null;
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a aVar) {
        this.f12615f.i(this.f12616t);
        this.f12613d.i(this.f12614e);
    }

    @Override // Z6.p
    public final void onMethodCall(Z6.o oVar, q qVar) {
        final int i9;
        final int i10;
        final int i11;
        final int i12;
        Object obj;
        Task task;
        long intValue;
        long intValue2;
        i9 = 2;
        i10 = 1;
        i11 = 3;
        i12 = 0;
        String str = oVar.f8214a;
        str.getClass();
        obj = oVar.f8215b;
        switch (str) {
            case "Messaging#getInitialMessage":
                final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: i7.b

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ C0822e f12603b;

                    {
                        this.f12603b = this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v17, types: [int] */
                    /* JADX WARN: Type inference failed for: r1v21 */
                    /* JADX WARN: Type inference failed for: r1v22 */
                    /* JADX WARN: Type inference failed for: r1v23 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        Map map;
                        switch (i12) {
                            case 0:
                                TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                                C0822e c0822e = this.f12603b;
                                c0822e.getClass();
                                try {
                                    A a2 = c0822e.f12617u;
                                    if (a2 != null) {
                                        HashMap t5 = P7.i.t(a2);
                                        Map map2 = c0822e.f12618v;
                                        if (map2 != null) {
                                            t5.put("notification", map2);
                                        }
                                        taskCompletionSource2.setResult(t5);
                                        c0822e.f12617u = null;
                                        c0822e.f12618v = null;
                                        break;
                                    } else {
                                        AbstractActivityC0918A abstractActivityC0918A = c0822e.f12612c;
                                        if (abstractActivityC0918A == null) {
                                            taskCompletionSource2.setResult(null);
                                            break;
                                        } else {
                                            Intent intent = abstractActivityC0918A.getIntent();
                                            if (intent != null && intent.getExtras() != null) {
                                                String string = intent.getExtras().getString("google.message_id");
                                                if (string == null) {
                                                    string = intent.getExtras().getString("message_id");
                                                }
                                                if (string != null) {
                                                    HashMap hashMap = c0822e.f12610a;
                                                    if (hashMap.get(string) == null) {
                                                        A a4 = (A) FlutterFirebaseMessagingReceiver.f12867a.get(string);
                                                        if (a4 == null) {
                                                            HashMap a6 = C0823f.b().a(string);
                                                            if (a6 != null) {
                                                                a4 = P7.i.l(a6);
                                                                if (a6.get("notification") != null) {
                                                                    map = (Map) a6.get("notification");
                                                                    C0823f.b().f(string);
                                                                }
                                                            }
                                                            map = null;
                                                            C0823f.b().f(string);
                                                        } else {
                                                            map = null;
                                                        }
                                                        if (a4 != null) {
                                                            hashMap.put(string, Boolean.TRUE);
                                                            HashMap t6 = P7.i.t(a4);
                                                            if (a4.j() == null && map != null) {
                                                                t6.put("notification", map);
                                                            }
                                                            taskCompletionSource2.setResult(t6);
                                                            break;
                                                        } else {
                                                            taskCompletionSource2.setResult(null);
                                                            break;
                                                        }
                                                    }
                                                }
                                                taskCompletionSource2.setResult(null);
                                                break;
                                            }
                                            taskCompletionSource2.setResult(null);
                                        }
                                    }
                                } catch (Exception e9) {
                                    taskCompletionSource2.setException(e9);
                                    return;
                                }
                                break;
                            case 1:
                                TaskCompletionSource taskCompletionSource3 = taskCompletionSource;
                                C0822e c0822e2 = this.f12603b;
                                c0822e2.getClass();
                                HashMap hashMap2 = new HashMap();
                                try {
                                    if (E2.e.f2049a.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
                                        hashMap2.put("authorizationStatus", 1);
                                        taskCompletionSource3.setResult(hashMap2);
                                    } else {
                                        C0824g c0824g = c0822e2.f12619w;
                                        AbstractActivityC0918A abstractActivityC0918A2 = c0822e2.f12612c;
                                        D0.b bVar = new D0.b(13, hashMap2, taskCompletionSource3);
                                        if (c0824g.f12623b) {
                                            taskCompletionSource3.setException(new Exception("A request for permissions is already running, please wait for it to finish before doing another request."));
                                        } else if (abstractActivityC0918A2 == null) {
                                            taskCompletionSource3.setException(new Exception("Unable to detect current Android Activity."));
                                        } else {
                                            c0824g.f12622a = bVar;
                                            ArrayList arrayList = new ArrayList();
                                            arrayList.add("android.permission.POST_NOTIFICATIONS");
                                            String[] strArr = (String[]) arrayList.toArray(new String[0]);
                                            if (!c0824g.f12623b) {
                                                AbstractC0053b.e(abstractActivityC0918A2, strArr, 240);
                                                c0824g.f12623b = true;
                                            }
                                        }
                                    }
                                    break;
                                } catch (Exception e10) {
                                    taskCompletionSource3.setException(e10);
                                    return;
                                }
                            case 2:
                                TaskCompletionSource taskCompletionSource4 = taskCompletionSource;
                                this.f12603b.getClass();
                                try {
                                    FirebaseMessaging c3 = FirebaseMessaging.c();
                                    c3.getClass();
                                    TaskCompletionSource taskCompletionSource5 = new TaskCompletionSource();
                                    c3.f10965f.execute(new RunnableC0139q(c3, taskCompletionSource5, 0));
                                    String str2 = (String) Tasks.await(taskCompletionSource5.getTask());
                                    C0779a c0779a = new C0779a();
                                    c0779a.put("token", str2);
                                    taskCompletionSource4.setResult(c0779a);
                                    break;
                                } catch (Exception e11) {
                                    taskCompletionSource4.setException(e11);
                                    return;
                                }
                            default:
                                TaskCompletionSource taskCompletionSource6 = taskCompletionSource;
                                C0822e c0822e3 = this.f12603b;
                                c0822e3.getClass();
                                try {
                                    HashMap hashMap3 = new HashMap();
                                    hashMap3.put("authorizationStatus", Integer.valueOf((int) (Build.VERSION.SDK_INT >= 33 ? E2.e.f2049a.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0 ? 1 : 0 : new T(c0822e3.f12612c).f2916b.areNotificationsEnabled())));
                                    taskCompletionSource6.setResult(hashMap3);
                                    break;
                                } catch (Exception e12) {
                                    taskCompletionSource6.setException(e12);
                                }
                        }
                    }
                });
                task = taskCompletionSource.getTask();
                break;
            case "Messaging#setAutoInitEnabled":
                TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new B2.j(this, (Map) obj, taskCompletionSource2, 11));
                task = taskCompletionSource2.getTask();
                break;
            case "Messaging#deleteToken":
                TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new f7.e(4, taskCompletionSource3));
                task = taskCompletionSource3.getTask();
                break;
            case "Messaging#unsubscribeFromTopic":
                final Map map = (Map) obj;
                final TaskCompletionSource taskCompletionSource4 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: i7.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i12) {
                            case 0:
                                Map map2 = map;
                                TaskCompletionSource taskCompletionSource5 = taskCompletionSource4;
                                try {
                                    FirebaseMessaging c3 = FirebaseMessaging.c();
                                    Object obj2 = map2.get("topic");
                                    Objects.requireNonNull(obj2);
                                    c3.getClass();
                                    Tasks.await(c3.f10967h.onSuccessTask(new C0137o((String) obj2, 1)));
                                    taskCompletionSource5.setResult(null);
                                    break;
                                } catch (Exception e9) {
                                    taskCompletionSource5.setException(e9);
                                    return;
                                }
                            case 1:
                                Map map3 = map;
                                TaskCompletionSource taskCompletionSource6 = taskCompletionSource4;
                                try {
                                    FirebaseMessaging c9 = FirebaseMessaging.c();
                                    Object obj3 = map3.get("enabled");
                                    Objects.requireNonNull(obj3);
                                    boolean booleanValue = ((Boolean) obj3).booleanValue();
                                    c9.getClass();
                                    Q4.i f9 = Q4.i.f();
                                    f9.b();
                                    f9.f5448a.getSharedPreferences("com.google.firebase.messaging", 0).edit().putBoolean("export_to_big_query", booleanValue).apply();
                                    AbstractC1192f.q(c9.f10961b, c9.f10962c, c9.j());
                                    taskCompletionSource6.setResult(null);
                                    break;
                                } catch (Exception e10) {
                                    taskCompletionSource6.setException(e10);
                                    return;
                                }
                            case 2:
                                Map map4 = map;
                                TaskCompletionSource taskCompletionSource7 = taskCompletionSource4;
                                try {
                                    FirebaseMessaging c10 = FirebaseMessaging.c();
                                    Object obj4 = map4.get("topic");
                                    Objects.requireNonNull(obj4);
                                    c10.getClass();
                                    Tasks.await(c10.f10967h.onSuccessTask(new C0137o((String) obj4, 0)));
                                    taskCompletionSource7.setResult(null);
                                    break;
                                } catch (Exception e11) {
                                    taskCompletionSource7.setException(e11);
                                    return;
                                }
                            default:
                                Map map5 = map;
                                TaskCompletionSource taskCompletionSource8 = taskCompletionSource4;
                                try {
                                    FirebaseMessaging.c().h(P7.i.l(map5));
                                    taskCompletionSource8.setResult(null);
                                    break;
                                } catch (Exception e12) {
                                    taskCompletionSource8.setException(e12);
                                }
                        }
                    }
                });
                task = taskCompletionSource4.getTask();
                break;
            case "Messaging#subscribeToTopic":
                final Map map2 = (Map) obj;
                final TaskCompletionSource taskCompletionSource5 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: i7.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i9) {
                            case 0:
                                Map map22 = map2;
                                TaskCompletionSource taskCompletionSource52 = taskCompletionSource5;
                                try {
                                    FirebaseMessaging c3 = FirebaseMessaging.c();
                                    Object obj2 = map22.get("topic");
                                    Objects.requireNonNull(obj2);
                                    c3.getClass();
                                    Tasks.await(c3.f10967h.onSuccessTask(new C0137o((String) obj2, 1)));
                                    taskCompletionSource52.setResult(null);
                                    break;
                                } catch (Exception e9) {
                                    taskCompletionSource52.setException(e9);
                                    return;
                                }
                            case 1:
                                Map map3 = map2;
                                TaskCompletionSource taskCompletionSource6 = taskCompletionSource5;
                                try {
                                    FirebaseMessaging c9 = FirebaseMessaging.c();
                                    Object obj3 = map3.get("enabled");
                                    Objects.requireNonNull(obj3);
                                    boolean booleanValue = ((Boolean) obj3).booleanValue();
                                    c9.getClass();
                                    Q4.i f9 = Q4.i.f();
                                    f9.b();
                                    f9.f5448a.getSharedPreferences("com.google.firebase.messaging", 0).edit().putBoolean("export_to_big_query", booleanValue).apply();
                                    AbstractC1192f.q(c9.f10961b, c9.f10962c, c9.j());
                                    taskCompletionSource6.setResult(null);
                                    break;
                                } catch (Exception e10) {
                                    taskCompletionSource6.setException(e10);
                                    return;
                                }
                            case 2:
                                Map map4 = map2;
                                TaskCompletionSource taskCompletionSource7 = taskCompletionSource5;
                                try {
                                    FirebaseMessaging c10 = FirebaseMessaging.c();
                                    Object obj4 = map4.get("topic");
                                    Objects.requireNonNull(obj4);
                                    c10.getClass();
                                    Tasks.await(c10.f10967h.onSuccessTask(new C0137o((String) obj4, 0)));
                                    taskCompletionSource7.setResult(null);
                                    break;
                                } catch (Exception e11) {
                                    taskCompletionSource7.setException(e11);
                                    return;
                                }
                            default:
                                Map map5 = map2;
                                TaskCompletionSource taskCompletionSource8 = taskCompletionSource5;
                                try {
                                    FirebaseMessaging.c().h(P7.i.l(map5));
                                    taskCompletionSource8.setResult(null);
                                    break;
                                } catch (Exception e12) {
                                    taskCompletionSource8.setException(e12);
                                }
                        }
                    }
                });
                task = taskCompletionSource5.getTask();
                break;
            case "Messaging#setDeliveryMetricsExportToBigQuery":
                final Map map3 = (Map) obj;
                final TaskCompletionSource taskCompletionSource6 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: i7.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i10) {
                            case 0:
                                Map map22 = map3;
                                TaskCompletionSource taskCompletionSource52 = taskCompletionSource6;
                                try {
                                    FirebaseMessaging c3 = FirebaseMessaging.c();
                                    Object obj2 = map22.get("topic");
                                    Objects.requireNonNull(obj2);
                                    c3.getClass();
                                    Tasks.await(c3.f10967h.onSuccessTask(new C0137o((String) obj2, 1)));
                                    taskCompletionSource52.setResult(null);
                                    break;
                                } catch (Exception e9) {
                                    taskCompletionSource52.setException(e9);
                                    return;
                                }
                            case 1:
                                Map map32 = map3;
                                TaskCompletionSource taskCompletionSource62 = taskCompletionSource6;
                                try {
                                    FirebaseMessaging c9 = FirebaseMessaging.c();
                                    Object obj3 = map32.get("enabled");
                                    Objects.requireNonNull(obj3);
                                    boolean booleanValue = ((Boolean) obj3).booleanValue();
                                    c9.getClass();
                                    Q4.i f9 = Q4.i.f();
                                    f9.b();
                                    f9.f5448a.getSharedPreferences("com.google.firebase.messaging", 0).edit().putBoolean("export_to_big_query", booleanValue).apply();
                                    AbstractC1192f.q(c9.f10961b, c9.f10962c, c9.j());
                                    taskCompletionSource62.setResult(null);
                                    break;
                                } catch (Exception e10) {
                                    taskCompletionSource62.setException(e10);
                                    return;
                                }
                            case 2:
                                Map map4 = map3;
                                TaskCompletionSource taskCompletionSource7 = taskCompletionSource6;
                                try {
                                    FirebaseMessaging c10 = FirebaseMessaging.c();
                                    Object obj4 = map4.get("topic");
                                    Objects.requireNonNull(obj4);
                                    c10.getClass();
                                    Tasks.await(c10.f10967h.onSuccessTask(new C0137o((String) obj4, 0)));
                                    taskCompletionSource7.setResult(null);
                                    break;
                                } catch (Exception e11) {
                                    taskCompletionSource7.setException(e11);
                                    return;
                                }
                            default:
                                Map map5 = map3;
                                TaskCompletionSource taskCompletionSource8 = taskCompletionSource6;
                                try {
                                    FirebaseMessaging.c().h(P7.i.l(map5));
                                    taskCompletionSource8.setResult(null);
                                    break;
                                } catch (Exception e12) {
                                    taskCompletionSource8.setException(e12);
                                }
                        }
                    }
                });
                task = taskCompletionSource6.getTask();
                break;
            case "Messaging#startBackgroundIsolate":
                Map map4 = (Map) obj;
                Object obj2 = map4.get("pluginCallbackHandle");
                Object obj3 = map4.get("userCallbackHandle");
                if (obj2 instanceof Long) {
                    intValue = ((Long) obj2).longValue();
                } else {
                    if (!(obj2 instanceof Integer)) {
                        throw new IllegalArgumentException("Expected 'Long' or 'Integer' type for 'pluginCallbackHandle'.");
                    }
                    intValue = ((Integer) obj2).intValue();
                }
                if (obj3 instanceof Long) {
                    intValue2 = ((Long) obj3).longValue();
                } else {
                    if (!(obj3 instanceof Integer)) {
                        throw new IllegalArgumentException("Expected 'Long' or 'Integer' type for 'userCallbackHandle'.");
                    }
                    intValue2 = ((Integer) obj3).intValue();
                }
                AbstractActivityC0918A abstractActivityC0918A = this.f12612c;
                D0.n t5 = abstractActivityC0918A != null ? D0.n.t(abstractActivityC0918A.getIntent()) : null;
                List list = FlutterFirebaseMessagingBackgroundService.f12865u;
                Context context = E2.e.f2049a;
                if (context == null) {
                    Log.e("FLTFireBGExecutor", "Context is null, cannot continue.");
                } else {
                    context.getSharedPreferences("io.flutter.firebase.messaging.callback", 0).edit().putLong("callback_handle", intValue).apply();
                }
                E2.e.f2049a.getSharedPreferences("io.flutter.firebase.messaging.callback", 0).edit().putLong("user_callback_handle", intValue2).apply();
                if (FlutterFirebaseMessagingBackgroundService.f12866v != null) {
                    Log.w("FLTFireMsgService", "Attempted to start a duplicate background isolate. Returning...");
                } else {
                    p2.b bVar = new p2.b(26);
                    FlutterFirebaseMessagingBackgroundService.f12866v = bVar;
                    bVar.E(intValue, t5);
                }
                task = Tasks.forResult(null);
                break;
            case "Messaging#sendMessage":
                final Map map5 = (Map) obj;
                final TaskCompletionSource taskCompletionSource7 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: i7.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i11) {
                            case 0:
                                Map map22 = map5;
                                TaskCompletionSource taskCompletionSource52 = taskCompletionSource7;
                                try {
                                    FirebaseMessaging c3 = FirebaseMessaging.c();
                                    Object obj22 = map22.get("topic");
                                    Objects.requireNonNull(obj22);
                                    c3.getClass();
                                    Tasks.await(c3.f10967h.onSuccessTask(new C0137o((String) obj22, 1)));
                                    taskCompletionSource52.setResult(null);
                                    break;
                                } catch (Exception e9) {
                                    taskCompletionSource52.setException(e9);
                                    return;
                                }
                            case 1:
                                Map map32 = map5;
                                TaskCompletionSource taskCompletionSource62 = taskCompletionSource7;
                                try {
                                    FirebaseMessaging c9 = FirebaseMessaging.c();
                                    Object obj32 = map32.get("enabled");
                                    Objects.requireNonNull(obj32);
                                    boolean booleanValue = ((Boolean) obj32).booleanValue();
                                    c9.getClass();
                                    Q4.i f9 = Q4.i.f();
                                    f9.b();
                                    f9.f5448a.getSharedPreferences("com.google.firebase.messaging", 0).edit().putBoolean("export_to_big_query", booleanValue).apply();
                                    AbstractC1192f.q(c9.f10961b, c9.f10962c, c9.j());
                                    taskCompletionSource62.setResult(null);
                                    break;
                                } catch (Exception e10) {
                                    taskCompletionSource62.setException(e10);
                                    return;
                                }
                            case 2:
                                Map map42 = map5;
                                TaskCompletionSource taskCompletionSource72 = taskCompletionSource7;
                                try {
                                    FirebaseMessaging c10 = FirebaseMessaging.c();
                                    Object obj4 = map42.get("topic");
                                    Objects.requireNonNull(obj4);
                                    c10.getClass();
                                    Tasks.await(c10.f10967h.onSuccessTask(new C0137o((String) obj4, 0)));
                                    taskCompletionSource72.setResult(null);
                                    break;
                                } catch (Exception e11) {
                                    taskCompletionSource72.setException(e11);
                                    return;
                                }
                            default:
                                Map map52 = map5;
                                TaskCompletionSource taskCompletionSource8 = taskCompletionSource7;
                                try {
                                    FirebaseMessaging.c().h(P7.i.l(map52));
                                    taskCompletionSource8.setResult(null);
                                    break;
                                } catch (Exception e12) {
                                    taskCompletionSource8.setException(e12);
                                }
                        }
                    }
                });
                task = taskCompletionSource7.getTask();
                break;
            case "Messaging#requestPermission":
                if (Build.VERSION.SDK_INT < 33) {
                    final TaskCompletionSource taskCompletionSource8 = new TaskCompletionSource();
                    FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: i7.b

                        /* renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ C0822e f12603b;

                        {
                            this.f12603b = this;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r1v17, types: [int] */
                        /* JADX WARN: Type inference failed for: r1v21 */
                        /* JADX WARN: Type inference failed for: r1v22 */
                        /* JADX WARN: Type inference failed for: r1v23 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            Map map6;
                            switch (i11) {
                                case 0:
                                    TaskCompletionSource taskCompletionSource22 = taskCompletionSource8;
                                    C0822e c0822e = this.f12603b;
                                    c0822e.getClass();
                                    try {
                                        A a2 = c0822e.f12617u;
                                        if (a2 != null) {
                                            HashMap t52 = P7.i.t(a2);
                                            Map map22 = c0822e.f12618v;
                                            if (map22 != null) {
                                                t52.put("notification", map22);
                                            }
                                            taskCompletionSource22.setResult(t52);
                                            c0822e.f12617u = null;
                                            c0822e.f12618v = null;
                                            break;
                                        } else {
                                            AbstractActivityC0918A abstractActivityC0918A2 = c0822e.f12612c;
                                            if (abstractActivityC0918A2 == null) {
                                                taskCompletionSource22.setResult(null);
                                                break;
                                            } else {
                                                Intent intent = abstractActivityC0918A2.getIntent();
                                                if (intent != null && intent.getExtras() != null) {
                                                    String string = intent.getExtras().getString("google.message_id");
                                                    if (string == null) {
                                                        string = intent.getExtras().getString("message_id");
                                                    }
                                                    if (string != null) {
                                                        HashMap hashMap = c0822e.f12610a;
                                                        if (hashMap.get(string) == null) {
                                                            A a4 = (A) FlutterFirebaseMessagingReceiver.f12867a.get(string);
                                                            if (a4 == null) {
                                                                HashMap a6 = C0823f.b().a(string);
                                                                if (a6 != null) {
                                                                    a4 = P7.i.l(a6);
                                                                    if (a6.get("notification") != null) {
                                                                        map6 = (Map) a6.get("notification");
                                                                        C0823f.b().f(string);
                                                                    }
                                                                }
                                                                map6 = null;
                                                                C0823f.b().f(string);
                                                            } else {
                                                                map6 = null;
                                                            }
                                                            if (a4 != null) {
                                                                hashMap.put(string, Boolean.TRUE);
                                                                HashMap t6 = P7.i.t(a4);
                                                                if (a4.j() == null && map6 != null) {
                                                                    t6.put("notification", map6);
                                                                }
                                                                taskCompletionSource22.setResult(t6);
                                                                break;
                                                            } else {
                                                                taskCompletionSource22.setResult(null);
                                                                break;
                                                            }
                                                        }
                                                    }
                                                    taskCompletionSource22.setResult(null);
                                                    break;
                                                }
                                                taskCompletionSource22.setResult(null);
                                            }
                                        }
                                    } catch (Exception e9) {
                                        taskCompletionSource22.setException(e9);
                                        return;
                                    }
                                    break;
                                case 1:
                                    TaskCompletionSource taskCompletionSource32 = taskCompletionSource8;
                                    C0822e c0822e2 = this.f12603b;
                                    c0822e2.getClass();
                                    HashMap hashMap2 = new HashMap();
                                    try {
                                        if (E2.e.f2049a.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
                                            hashMap2.put("authorizationStatus", 1);
                                            taskCompletionSource32.setResult(hashMap2);
                                        } else {
                                            C0824g c0824g = c0822e2.f12619w;
                                            AbstractActivityC0918A abstractActivityC0918A22 = c0822e2.f12612c;
                                            D0.b bVar2 = new D0.b(13, hashMap2, taskCompletionSource32);
                                            if (c0824g.f12623b) {
                                                taskCompletionSource32.setException(new Exception("A request for permissions is already running, please wait for it to finish before doing another request."));
                                            } else if (abstractActivityC0918A22 == null) {
                                                taskCompletionSource32.setException(new Exception("Unable to detect current Android Activity."));
                                            } else {
                                                c0824g.f12622a = bVar2;
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add("android.permission.POST_NOTIFICATIONS");
                                                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                                                if (!c0824g.f12623b) {
                                                    AbstractC0053b.e(abstractActivityC0918A22, strArr, 240);
                                                    c0824g.f12623b = true;
                                                }
                                            }
                                        }
                                        break;
                                    } catch (Exception e10) {
                                        taskCompletionSource32.setException(e10);
                                        return;
                                    }
                                case 2:
                                    TaskCompletionSource taskCompletionSource42 = taskCompletionSource8;
                                    this.f12603b.getClass();
                                    try {
                                        FirebaseMessaging c3 = FirebaseMessaging.c();
                                        c3.getClass();
                                        TaskCompletionSource taskCompletionSource52 = new TaskCompletionSource();
                                        c3.f10965f.execute(new RunnableC0139q(c3, taskCompletionSource52, 0));
                                        String str2 = (String) Tasks.await(taskCompletionSource52.getTask());
                                        C0779a c0779a = new C0779a();
                                        c0779a.put("token", str2);
                                        taskCompletionSource42.setResult(c0779a);
                                        break;
                                    } catch (Exception e11) {
                                        taskCompletionSource42.setException(e11);
                                        return;
                                    }
                                default:
                                    TaskCompletionSource taskCompletionSource62 = taskCompletionSource8;
                                    C0822e c0822e3 = this.f12603b;
                                    c0822e3.getClass();
                                    try {
                                        HashMap hashMap3 = new HashMap();
                                        hashMap3.put("authorizationStatus", Integer.valueOf((int) (Build.VERSION.SDK_INT >= 33 ? E2.e.f2049a.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0 ? 1 : 0 : new T(c0822e3.f12612c).f2916b.areNotificationsEnabled())));
                                        taskCompletionSource62.setResult(hashMap3);
                                        break;
                                    } catch (Exception e12) {
                                        taskCompletionSource62.setException(e12);
                                    }
                            }
                        }
                    });
                    task = taskCompletionSource8.getTask();
                    break;
                } else {
                    final TaskCompletionSource taskCompletionSource9 = new TaskCompletionSource();
                    FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: i7.b

                        /* renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ C0822e f12603b;

                        {
                            this.f12603b = this;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r1v17, types: [int] */
                        /* JADX WARN: Type inference failed for: r1v21 */
                        /* JADX WARN: Type inference failed for: r1v22 */
                        /* JADX WARN: Type inference failed for: r1v23 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            Map map6;
                            switch (i10) {
                                case 0:
                                    TaskCompletionSource taskCompletionSource22 = taskCompletionSource9;
                                    C0822e c0822e = this.f12603b;
                                    c0822e.getClass();
                                    try {
                                        A a2 = c0822e.f12617u;
                                        if (a2 != null) {
                                            HashMap t52 = P7.i.t(a2);
                                            Map map22 = c0822e.f12618v;
                                            if (map22 != null) {
                                                t52.put("notification", map22);
                                            }
                                            taskCompletionSource22.setResult(t52);
                                            c0822e.f12617u = null;
                                            c0822e.f12618v = null;
                                            break;
                                        } else {
                                            AbstractActivityC0918A abstractActivityC0918A2 = c0822e.f12612c;
                                            if (abstractActivityC0918A2 == null) {
                                                taskCompletionSource22.setResult(null);
                                                break;
                                            } else {
                                                Intent intent = abstractActivityC0918A2.getIntent();
                                                if (intent != null && intent.getExtras() != null) {
                                                    String string = intent.getExtras().getString("google.message_id");
                                                    if (string == null) {
                                                        string = intent.getExtras().getString("message_id");
                                                    }
                                                    if (string != null) {
                                                        HashMap hashMap = c0822e.f12610a;
                                                        if (hashMap.get(string) == null) {
                                                            A a4 = (A) FlutterFirebaseMessagingReceiver.f12867a.get(string);
                                                            if (a4 == null) {
                                                                HashMap a6 = C0823f.b().a(string);
                                                                if (a6 != null) {
                                                                    a4 = P7.i.l(a6);
                                                                    if (a6.get("notification") != null) {
                                                                        map6 = (Map) a6.get("notification");
                                                                        C0823f.b().f(string);
                                                                    }
                                                                }
                                                                map6 = null;
                                                                C0823f.b().f(string);
                                                            } else {
                                                                map6 = null;
                                                            }
                                                            if (a4 != null) {
                                                                hashMap.put(string, Boolean.TRUE);
                                                                HashMap t6 = P7.i.t(a4);
                                                                if (a4.j() == null && map6 != null) {
                                                                    t6.put("notification", map6);
                                                                }
                                                                taskCompletionSource22.setResult(t6);
                                                                break;
                                                            } else {
                                                                taskCompletionSource22.setResult(null);
                                                                break;
                                                            }
                                                        }
                                                    }
                                                    taskCompletionSource22.setResult(null);
                                                    break;
                                                }
                                                taskCompletionSource22.setResult(null);
                                            }
                                        }
                                    } catch (Exception e9) {
                                        taskCompletionSource22.setException(e9);
                                        return;
                                    }
                                    break;
                                case 1:
                                    TaskCompletionSource taskCompletionSource32 = taskCompletionSource9;
                                    C0822e c0822e2 = this.f12603b;
                                    c0822e2.getClass();
                                    HashMap hashMap2 = new HashMap();
                                    try {
                                        if (E2.e.f2049a.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
                                            hashMap2.put("authorizationStatus", 1);
                                            taskCompletionSource32.setResult(hashMap2);
                                        } else {
                                            C0824g c0824g = c0822e2.f12619w;
                                            AbstractActivityC0918A abstractActivityC0918A22 = c0822e2.f12612c;
                                            D0.b bVar2 = new D0.b(13, hashMap2, taskCompletionSource32);
                                            if (c0824g.f12623b) {
                                                taskCompletionSource32.setException(new Exception("A request for permissions is already running, please wait for it to finish before doing another request."));
                                            } else if (abstractActivityC0918A22 == null) {
                                                taskCompletionSource32.setException(new Exception("Unable to detect current Android Activity."));
                                            } else {
                                                c0824g.f12622a = bVar2;
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add("android.permission.POST_NOTIFICATIONS");
                                                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                                                if (!c0824g.f12623b) {
                                                    AbstractC0053b.e(abstractActivityC0918A22, strArr, 240);
                                                    c0824g.f12623b = true;
                                                }
                                            }
                                        }
                                        break;
                                    } catch (Exception e10) {
                                        taskCompletionSource32.setException(e10);
                                        return;
                                    }
                                case 2:
                                    TaskCompletionSource taskCompletionSource42 = taskCompletionSource9;
                                    this.f12603b.getClass();
                                    try {
                                        FirebaseMessaging c3 = FirebaseMessaging.c();
                                        c3.getClass();
                                        TaskCompletionSource taskCompletionSource52 = new TaskCompletionSource();
                                        c3.f10965f.execute(new RunnableC0139q(c3, taskCompletionSource52, 0));
                                        String str2 = (String) Tasks.await(taskCompletionSource52.getTask());
                                        C0779a c0779a = new C0779a();
                                        c0779a.put("token", str2);
                                        taskCompletionSource42.setResult(c0779a);
                                        break;
                                    } catch (Exception e11) {
                                        taskCompletionSource42.setException(e11);
                                        return;
                                    }
                                default:
                                    TaskCompletionSource taskCompletionSource62 = taskCompletionSource9;
                                    C0822e c0822e3 = this.f12603b;
                                    c0822e3.getClass();
                                    try {
                                        HashMap hashMap3 = new HashMap();
                                        hashMap3.put("authorizationStatus", Integer.valueOf((int) (Build.VERSION.SDK_INT >= 33 ? E2.e.f2049a.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0 ? 1 : 0 : new T(c0822e3.f12612c).f2916b.areNotificationsEnabled())));
                                        taskCompletionSource62.setResult(hashMap3);
                                        break;
                                    } catch (Exception e12) {
                                        taskCompletionSource62.setException(e12);
                                    }
                            }
                        }
                    });
                    task = taskCompletionSource9.getTask();
                    break;
                }
            case "Messaging#getNotificationSettings":
                final TaskCompletionSource taskCompletionSource10 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: i7.b

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ C0822e f12603b;

                    {
                        this.f12603b = this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v17, types: [int] */
                    /* JADX WARN: Type inference failed for: r1v21 */
                    /* JADX WARN: Type inference failed for: r1v22 */
                    /* JADX WARN: Type inference failed for: r1v23 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        Map map6;
                        switch (i11) {
                            case 0:
                                TaskCompletionSource taskCompletionSource22 = taskCompletionSource10;
                                C0822e c0822e = this.f12603b;
                                c0822e.getClass();
                                try {
                                    A a2 = c0822e.f12617u;
                                    if (a2 != null) {
                                        HashMap t52 = P7.i.t(a2);
                                        Map map22 = c0822e.f12618v;
                                        if (map22 != null) {
                                            t52.put("notification", map22);
                                        }
                                        taskCompletionSource22.setResult(t52);
                                        c0822e.f12617u = null;
                                        c0822e.f12618v = null;
                                        break;
                                    } else {
                                        AbstractActivityC0918A abstractActivityC0918A2 = c0822e.f12612c;
                                        if (abstractActivityC0918A2 == null) {
                                            taskCompletionSource22.setResult(null);
                                            break;
                                        } else {
                                            Intent intent = abstractActivityC0918A2.getIntent();
                                            if (intent != null && intent.getExtras() != null) {
                                                String string = intent.getExtras().getString("google.message_id");
                                                if (string == null) {
                                                    string = intent.getExtras().getString("message_id");
                                                }
                                                if (string != null) {
                                                    HashMap hashMap = c0822e.f12610a;
                                                    if (hashMap.get(string) == null) {
                                                        A a4 = (A) FlutterFirebaseMessagingReceiver.f12867a.get(string);
                                                        if (a4 == null) {
                                                            HashMap a6 = C0823f.b().a(string);
                                                            if (a6 != null) {
                                                                a4 = P7.i.l(a6);
                                                                if (a6.get("notification") != null) {
                                                                    map6 = (Map) a6.get("notification");
                                                                    C0823f.b().f(string);
                                                                }
                                                            }
                                                            map6 = null;
                                                            C0823f.b().f(string);
                                                        } else {
                                                            map6 = null;
                                                        }
                                                        if (a4 != null) {
                                                            hashMap.put(string, Boolean.TRUE);
                                                            HashMap t6 = P7.i.t(a4);
                                                            if (a4.j() == null && map6 != null) {
                                                                t6.put("notification", map6);
                                                            }
                                                            taskCompletionSource22.setResult(t6);
                                                            break;
                                                        } else {
                                                            taskCompletionSource22.setResult(null);
                                                            break;
                                                        }
                                                    }
                                                }
                                                taskCompletionSource22.setResult(null);
                                                break;
                                            }
                                            taskCompletionSource22.setResult(null);
                                        }
                                    }
                                } catch (Exception e9) {
                                    taskCompletionSource22.setException(e9);
                                    return;
                                }
                                break;
                            case 1:
                                TaskCompletionSource taskCompletionSource32 = taskCompletionSource10;
                                C0822e c0822e2 = this.f12603b;
                                c0822e2.getClass();
                                HashMap hashMap2 = new HashMap();
                                try {
                                    if (E2.e.f2049a.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
                                        hashMap2.put("authorizationStatus", 1);
                                        taskCompletionSource32.setResult(hashMap2);
                                    } else {
                                        C0824g c0824g = c0822e2.f12619w;
                                        AbstractActivityC0918A abstractActivityC0918A22 = c0822e2.f12612c;
                                        D0.b bVar2 = new D0.b(13, hashMap2, taskCompletionSource32);
                                        if (c0824g.f12623b) {
                                            taskCompletionSource32.setException(new Exception("A request for permissions is already running, please wait for it to finish before doing another request."));
                                        } else if (abstractActivityC0918A22 == null) {
                                            taskCompletionSource32.setException(new Exception("Unable to detect current Android Activity."));
                                        } else {
                                            c0824g.f12622a = bVar2;
                                            ArrayList arrayList = new ArrayList();
                                            arrayList.add("android.permission.POST_NOTIFICATIONS");
                                            String[] strArr = (String[]) arrayList.toArray(new String[0]);
                                            if (!c0824g.f12623b) {
                                                AbstractC0053b.e(abstractActivityC0918A22, strArr, 240);
                                                c0824g.f12623b = true;
                                            }
                                        }
                                    }
                                    break;
                                } catch (Exception e10) {
                                    taskCompletionSource32.setException(e10);
                                    return;
                                }
                            case 2:
                                TaskCompletionSource taskCompletionSource42 = taskCompletionSource10;
                                this.f12603b.getClass();
                                try {
                                    FirebaseMessaging c3 = FirebaseMessaging.c();
                                    c3.getClass();
                                    TaskCompletionSource taskCompletionSource52 = new TaskCompletionSource();
                                    c3.f10965f.execute(new RunnableC0139q(c3, taskCompletionSource52, 0));
                                    String str2 = (String) Tasks.await(taskCompletionSource52.getTask());
                                    C0779a c0779a = new C0779a();
                                    c0779a.put("token", str2);
                                    taskCompletionSource42.setResult(c0779a);
                                    break;
                                } catch (Exception e11) {
                                    taskCompletionSource42.setException(e11);
                                    return;
                                }
                            default:
                                TaskCompletionSource taskCompletionSource62 = taskCompletionSource10;
                                C0822e c0822e3 = this.f12603b;
                                c0822e3.getClass();
                                try {
                                    HashMap hashMap3 = new HashMap();
                                    hashMap3.put("authorizationStatus", Integer.valueOf((int) (Build.VERSION.SDK_INT >= 33 ? E2.e.f2049a.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0 ? 1 : 0 : new T(c0822e3.f12612c).f2916b.areNotificationsEnabled())));
                                    taskCompletionSource62.setResult(hashMap3);
                                    break;
                                } catch (Exception e12) {
                                    taskCompletionSource62.setException(e12);
                                }
                        }
                    }
                });
                task = taskCompletionSource10.getTask();
                break;
            case "Messaging#getToken":
                final TaskCompletionSource taskCompletionSource11 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: i7.b

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ C0822e f12603b;

                    {
                        this.f12603b = this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v17, types: [int] */
                    /* JADX WARN: Type inference failed for: r1v21 */
                    /* JADX WARN: Type inference failed for: r1v22 */
                    /* JADX WARN: Type inference failed for: r1v23 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        Map map6;
                        switch (i9) {
                            case 0:
                                TaskCompletionSource taskCompletionSource22 = taskCompletionSource11;
                                C0822e c0822e = this.f12603b;
                                c0822e.getClass();
                                try {
                                    A a2 = c0822e.f12617u;
                                    if (a2 != null) {
                                        HashMap t52 = P7.i.t(a2);
                                        Map map22 = c0822e.f12618v;
                                        if (map22 != null) {
                                            t52.put("notification", map22);
                                        }
                                        taskCompletionSource22.setResult(t52);
                                        c0822e.f12617u = null;
                                        c0822e.f12618v = null;
                                        break;
                                    } else {
                                        AbstractActivityC0918A abstractActivityC0918A2 = c0822e.f12612c;
                                        if (abstractActivityC0918A2 == null) {
                                            taskCompletionSource22.setResult(null);
                                            break;
                                        } else {
                                            Intent intent = abstractActivityC0918A2.getIntent();
                                            if (intent != null && intent.getExtras() != null) {
                                                String string = intent.getExtras().getString("google.message_id");
                                                if (string == null) {
                                                    string = intent.getExtras().getString("message_id");
                                                }
                                                if (string != null) {
                                                    HashMap hashMap = c0822e.f12610a;
                                                    if (hashMap.get(string) == null) {
                                                        A a4 = (A) FlutterFirebaseMessagingReceiver.f12867a.get(string);
                                                        if (a4 == null) {
                                                            HashMap a6 = C0823f.b().a(string);
                                                            if (a6 != null) {
                                                                a4 = P7.i.l(a6);
                                                                if (a6.get("notification") != null) {
                                                                    map6 = (Map) a6.get("notification");
                                                                    C0823f.b().f(string);
                                                                }
                                                            }
                                                            map6 = null;
                                                            C0823f.b().f(string);
                                                        } else {
                                                            map6 = null;
                                                        }
                                                        if (a4 != null) {
                                                            hashMap.put(string, Boolean.TRUE);
                                                            HashMap t6 = P7.i.t(a4);
                                                            if (a4.j() == null && map6 != null) {
                                                                t6.put("notification", map6);
                                                            }
                                                            taskCompletionSource22.setResult(t6);
                                                            break;
                                                        } else {
                                                            taskCompletionSource22.setResult(null);
                                                            break;
                                                        }
                                                    }
                                                }
                                                taskCompletionSource22.setResult(null);
                                                break;
                                            }
                                            taskCompletionSource22.setResult(null);
                                        }
                                    }
                                } catch (Exception e9) {
                                    taskCompletionSource22.setException(e9);
                                    return;
                                }
                                break;
                            case 1:
                                TaskCompletionSource taskCompletionSource32 = taskCompletionSource11;
                                C0822e c0822e2 = this.f12603b;
                                c0822e2.getClass();
                                HashMap hashMap2 = new HashMap();
                                try {
                                    if (E2.e.f2049a.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
                                        hashMap2.put("authorizationStatus", 1);
                                        taskCompletionSource32.setResult(hashMap2);
                                    } else {
                                        C0824g c0824g = c0822e2.f12619w;
                                        AbstractActivityC0918A abstractActivityC0918A22 = c0822e2.f12612c;
                                        D0.b bVar2 = new D0.b(13, hashMap2, taskCompletionSource32);
                                        if (c0824g.f12623b) {
                                            taskCompletionSource32.setException(new Exception("A request for permissions is already running, please wait for it to finish before doing another request."));
                                        } else if (abstractActivityC0918A22 == null) {
                                            taskCompletionSource32.setException(new Exception("Unable to detect current Android Activity."));
                                        } else {
                                            c0824g.f12622a = bVar2;
                                            ArrayList arrayList = new ArrayList();
                                            arrayList.add("android.permission.POST_NOTIFICATIONS");
                                            String[] strArr = (String[]) arrayList.toArray(new String[0]);
                                            if (!c0824g.f12623b) {
                                                AbstractC0053b.e(abstractActivityC0918A22, strArr, 240);
                                                c0824g.f12623b = true;
                                            }
                                        }
                                    }
                                    break;
                                } catch (Exception e10) {
                                    taskCompletionSource32.setException(e10);
                                    return;
                                }
                            case 2:
                                TaskCompletionSource taskCompletionSource42 = taskCompletionSource11;
                                this.f12603b.getClass();
                                try {
                                    FirebaseMessaging c3 = FirebaseMessaging.c();
                                    c3.getClass();
                                    TaskCompletionSource taskCompletionSource52 = new TaskCompletionSource();
                                    c3.f10965f.execute(new RunnableC0139q(c3, taskCompletionSource52, 0));
                                    String str2 = (String) Tasks.await(taskCompletionSource52.getTask());
                                    C0779a c0779a = new C0779a();
                                    c0779a.put("token", str2);
                                    taskCompletionSource42.setResult(c0779a);
                                    break;
                                } catch (Exception e11) {
                                    taskCompletionSource42.setException(e11);
                                    return;
                                }
                            default:
                                TaskCompletionSource taskCompletionSource62 = taskCompletionSource11;
                                C0822e c0822e3 = this.f12603b;
                                c0822e3.getClass();
                                try {
                                    HashMap hashMap3 = new HashMap();
                                    hashMap3.put("authorizationStatus", Integer.valueOf((int) (Build.VERSION.SDK_INT >= 33 ? E2.e.f2049a.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0 ? 1 : 0 : new T(c0822e3.f12612c).f2916b.areNotificationsEnabled())));
                                    taskCompletionSource62.setResult(hashMap3);
                                    break;
                                } catch (Exception e12) {
                                    taskCompletionSource62.setException(e12);
                                }
                        }
                    }
                });
                task = taskCompletionSource11.getTask();
                break;
            default:
                ((Y6.i) qVar).b();
                return;
        }
        task.addOnCompleteListener(new C0129g(4, this, (Y6.i) qVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0057 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0059  */
    @Override // Z6.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onNewIntent(Intent intent) {
        Map map;
        Map map2;
        HashMap a2;
        if (intent.getExtras() == null) {
            return false;
        }
        String string = intent.getExtras().getString("google.message_id");
        if (string == null) {
            string = intent.getExtras().getString("message_id");
        }
        if (string == null) {
            return false;
        }
        HashMap hashMap = FlutterFirebaseMessagingReceiver.f12867a;
        A a4 = (A) hashMap.get(string);
        if (a4 == null && (a2 = C0823f.b().a(string)) != null) {
            a4 = P7.i.l(a2);
            Object obj = a2.get("message");
            Objects.requireNonNull(obj);
            Map map3 = (Map) obj;
            if (map3.get("notification") != null) {
                map = (Map) map3.get("notification");
                if (a4 != null) {
                    return false;
                }
                this.f12617u = a4;
                this.f12618v = map;
                hashMap.remove(string);
                HashMap t5 = P7.i.t(a4);
                if (a4.j() == null && (map2 = this.f12618v) != null) {
                    t5.put("notification", map2);
                }
                this.f12611b.a("Messaging#onMessageOpenedApp", t5, null);
                this.f12612c.setIntent(intent);
                return true;
            }
        }
        map = null;
        if (a4 != null) {
        }
    }

    @Override // W6.a
    public final void onReattachedToActivityForConfigChanges(W6.b bVar) {
        f1 f1Var = (f1) bVar;
        ((HashSet) f1Var.f15292e).add(this);
        this.f12612c = (AbstractActivityC0918A) f1Var.f15288a;
    }
}
