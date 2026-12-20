package V9;

import androidx.annotation.NonNull;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import org.json.JSONException;
import p174kotlin.coroutines.CoroutineContext;
import p316te.X;
import p395ye.s;

/* JADX INFO: compiled from: OneSignalNotifications.java */
/* JADX INFO: loaded from: classes3.dex */
public class g extends V9.a implements MethodChannel.MethodCallHandler, Ha.d, Ha.e, Ha.j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static g f8580h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f8581e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f8582f = new ConcurrentHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f8583g = false;

    /* JADX INFO: compiled from: OneSignalNotifications.java */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCall f8584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MethodChannel.Result f8585b;

        public a(MethodCall methodCall, MethodChannel.Result result) {
            this.f8584a = methodCall;
            this.f8585b = result;
        }

        @Override // java.lang.Runnable
        public final void run() {
            g gVar = g.this;
            MethodCall methodCall = this.f8584a;
            MethodChannel.Result result = this.f8585b;
            g gVar2 = g.f8580h;
            gVar.getClass();
            if (methodCall.method.contentEquals("OneSignal#permission")) {
                gVar.p(Boolean.valueOf(p025b9.f.b().getF4340g()), result);
                return;
            }
            if (methodCall.method.contentEquals("OneSignal#canRequest")) {
                gVar.p(Boolean.valueOf(p025b9.f.b().c()), result);
                return;
            }
            if (methodCall.method.contentEquals("OneSignal#requestPermission")) {
                boolean zBooleanValue = ((Boolean) methodCall.argument("fallbackToSettings")).booleanValue();
                if (p025b9.f.b().getF4340g()) {
                    gVar.p(Boolean.TRUE, result);
                    return;
                } else {
                    p025b9.f.b().k(zBooleanValue, gVar.new b(result));
                    return;
                }
            }
            if (methodCall.method.contentEquals("OneSignal#removeNotification")) {
                p025b9.f.b().m(((Integer) methodCall.argument("notificationId")).intValue());
                gVar.p(null, result);
                return;
            }
            if (methodCall.method.contentEquals("OneSignal#removeGroupedNotifications")) {
                p025b9.f.b().l((String) methodCall.argument("notificationGroup"));
                gVar.p(null, result);
                return;
            }
            if (methodCall.method.contentEquals("OneSignal#clearAll")) {
                p025b9.f.b().h();
                gVar.p(null, result);
                return;
            }
            if (!methodCall.method.contentEquals("OneSignal#lifecycleInit")) {
                if (!methodCall.method.contentEquals("OneSignal#addNativeClickListener")) {
                    gVar.o(result);
                    return;
                }
                gVar.f8583g = true;
                p025b9.f.b().e(gVar);
                p025b9.f.b().f(gVar);
                return;
            }
            p025b9.f.b().g(gVar);
            p025b9.f.b().d(gVar);
            p025b9.f.b().n(gVar);
            p025b9.f.b().i(gVar);
            gVar.f8581e.clear();
            gVar.f8582f.clear();
            gVar.p(null, result);
        }
    }

    /* JADX INFO: compiled from: OneSignalNotifications.java */
    public class b implements p045cd.b<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MethodChannel.Result f8587a;

        public b(MethodChannel.Result result) {
            this.f8587a = result;
        }

        @Override // p045cd.b
        @NonNull
        /* JADX INFO: renamed from: getContext */
        public final CoroutineContext getF37585b() {
            Ae.b bVar = X.f36277a;
            return s.f38119a;
        }

        @Override // p045cd.b
        public final void resumeWith(@NonNull Object obj) {
            boolean z10 = obj instanceof Result.b;
            MethodChannel.Result result = this.f8587a;
            g gVar = g.this;
            if (!z10) {
                gVar.p(obj, result);
                return;
            }
            Throwable th = ((Result.b) obj).f10352a;
            gVar.n(result, "requestPermission failed with error: " + th.getMessage() + "\n" + th.getStackTrace());
        }
    }

    private g() {
    }

    public static g s() {
        if (f8580h == null) {
            f8580h = new g();
        }
        return f8580h;
    }

    @Override // Ha.e
    public final void c(Ha.h hVar) {
        this.f8581e.put(hVar.getF4332a().f4302d, hVar);
        hVar.a();
        try {
            HashMap map = new HashMap();
            map.put("notification", j.f(hVar.getF4332a()));
            l("OneSignal#onWillDisplayNotification", map);
        } catch (JSONException e10) {
            e10.getStackTrace();
            S9.a.c("Encountered an error attempting to convert INotificationWillDisplayEvent object to hash map:" + e10.toString(), null);
        }
    }

    @Override // Ha.j
    public final void i(boolean z10) {
        HashMap map = new HashMap();
        map.put("permission", Boolean.valueOf(z10));
        l("OneSignal#onNotificationPermissionDidChange", map);
    }

    @Override // Ha.d
    public final void j(Ka.d dVar) {
        try {
            l("OneSignal#onClickNotification", j.e(dVar));
        } catch (JSONException e10) {
            e10.getStackTrace();
            S9.a.c("Encountered an error attempting to convert INotificationClickEvent object to hash map:" + e10.toString(), null);
        }
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        boolean zContentEquals = methodCall.method.contentEquals("OneSignal#displayNotification");
        ConcurrentHashMap concurrentHashMap = this.f8581e;
        if (zContentEquals) {
            String str = (String) methodCall.argument("notificationId");
            Ha.h hVar = (Ha.h) concurrentHashMap.get(str);
            if (hVar != null) {
                hVar.getF4332a().t();
                p(null, result);
                return;
            } else {
                S9.a.c("Could not find onWillDisplayNotification event for notification with id: " + str, null);
                return;
            }
        }
        boolean zContentEquals2 = methodCall.method.contentEquals("OneSignal#preventDefault");
        ConcurrentHashMap concurrentHashMap2 = this.f8582f;
        if (zContentEquals2) {
            String str2 = (String) methodCall.argument("notificationId");
            Ha.h hVar2 = (Ha.h) concurrentHashMap.get(str2);
            if (hVar2 == null) {
                S9.a.c("Could not find onWillDisplayNotification event for notification with id: " + str2, null);
                return;
            } else {
                hVar2.a();
                concurrentHashMap2.put(str2, hVar2);
                p(null, result);
                return;
            }
        }
        if (!methodCall.method.contentEquals("OneSignal#proceedWithWillDisplay")) {
            q(result, new a(methodCall, result));
            return;
        }
        String str3 = (String) methodCall.argument("notificationId");
        Ha.h hVar3 = (Ha.h) concurrentHashMap.get(str3);
        if (hVar3 == null) {
            S9.a.c("Could not find onWillDisplayNotification event for notification with id: " + str3, null);
        } else if (concurrentHashMap2.containsKey(str3)) {
            p(null, result);
        } else {
            hVar3.getF4332a().t();
            p(null, result);
        }
    }
}
