package Cc;

import W5.C1246k;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.C1467d;
import androidx.fragment.app.I;
import com.appsflyer.internal.AFi1aSDK;
import com.appsflyer.internal.AFj1rSDK;
import com.emarsys.core.activity.ActivityLifecycleAction;
import com.emarsys.core.activity.ActivityLifecycleActionRegistry;
import com.google.firebase.crashlytics.internal.common.B;
import com.google.firebase.crashlytics.internal.common.C2449q;
import com.google.firebase.crashlytics.internal.common.F;
import com.google.firebase.crashlytics.internal.common.Z;
import com.google.firebase.messaging.AbstractServiceC2467f;
import io.flutter.plugins.firebase.analytics.FlutterFirebaseAnalyticsPlugin;
import io.flutter.plugins.firebase.crashlytics.FlutterFirebaseCrashlyticsPlugin;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1069d;

    public /* synthetic */ g(int i10, Object obj, Object obj2, Object obj3) {
        this.f1066a = i10;
        this.f1067b = obj;
        this.f1068c = obj2;
        this.f1069d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1066a) {
            case 0:
                FlutterFirebaseCrashlyticsPlugin.getPluginConstantsForFirebaseApp$lambda$0((p183l7.f) this.f1067b, (FlutterFirebaseCrashlyticsPlugin) this.f1068c, (C1246k) this.f1069d);
                break;
            case 1:
                ViewGroup container = (ViewGroup) this.f1067b;
                Intrinsics.checkNotNullParameter(container, "$container");
                C1467d.a this$0 = (C1467d.a) this.f1069d;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                container.endViewTransition((View) this.f1068c);
                this$0.f15004c.f15021a.c(this$0);
                break;
            case 2:
                I impl = (I) this.f1067b;
                Intrinsics.checkNotNullParameter(impl, "$impl");
                Rect lastInEpicenterRect = (Rect) this.f1069d;
                Intrinsics.checkNotNullParameter(lastInEpicenterRect, "$lastInEpicenterRect");
                View view = (View) this.f1068c;
                impl.getClass();
                I.g(view, lastInEpicenterRect);
                break;
            case 3:
                ((AFj1rSDK) this.f1067b).getCurrencyIso4217Code((AFi1aSDK) this.f1068c, (Runnable) this.f1069d);
                break;
            case 4:
                com.google.firebase.concurrent.i iVar = (com.google.firebase.concurrent.i) this.f1067b;
                iVar.getClass();
                iVar.f21461a.execute(new com.google.firebase.concurrent.c((Runnable) this.f1068c, (com.google.firebase.concurrent.j.a) this.f1069d, 1));
                break;
            case 5:
                C2449q c2449q = ((B) this.f1067b).f21483h;
                Thread threadCurrentThread = Thread.currentThread();
                c2449q.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                F f10 = c2449q.f21611n;
                if (f10 == null || !f10.f21508e.get()) {
                    long j10 = jCurrentTimeMillis / 1000;
                    String strI = c2449q.i();
                    if (strI == null) {
                        p293s7.f.f35828b.g("Tried to write a non-fatal exception while no session was open.", null);
                    } else {
                        p357w7.c cVar = new p357w7.c(strI, j10, (Map) this.f1069d);
                        Z z10 = c2449q.f21610m;
                        z10.getClass();
                        p293s7.f.f35828b.f("Persisting non-fatal event for session " + cVar.f36819a);
                        z10.g((Throwable) this.f1068c, threadCurrentThread, "error", cVar, false);
                    }
                }
                break;
            case 6:
                ((AbstractServiceC2467f) this.f1067b).lambda$processIntent$0((Intent) this.f1068c, (C1246k) this.f1069d);
                break;
            case 7:
                FlutterFirebaseAnalyticsPlugin.handleSetDefaultEventParameters$lambda$0((FlutterFirebaseAnalyticsPlugin) this.f1067b, (Map) this.f1068c, (C1246k) this.f1069d);
                break;
            case 8:
                p224o2.a aVar = ((p162k3.a) this.f1067b).f31032d;
                if (aVar != null) {
                    String str = (String) this.f1068c;
                    Intrinsics.c(str);
                    aVar.b(str, (Z2.c) this.f1069d);
                }
                break;
            case 9:
                ((p162k3.c) this.f1067b).f31041b.a((String) this.f1068c, (Exception) this.f1069d);
                break;
            default:
                ActivityLifecycleActionRegistry activityLifecycleActionRegistry = (ActivityLifecycleActionRegistry) this.f1067b;
                List<ActivityLifecycleAction> list = activityLifecycleActionRegistry.f16963c;
                ArrayList arrayList = activityLifecycleActionRegistry.f16964d;
                ArrayList arrayListV = CollectionsKt.V(arrayList, list);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayListV) {
                    if (((List) this.f1068c).contains(((ActivityLifecycleAction) obj).getF16262i())) {
                        arrayList2.add(obj);
                    }
                }
                for (ActivityLifecycleAction activityLifecycleAction : CollectionsKt.e0(arrayList2, new ActivityLifecycleActionRegistry.a())) {
                    activityLifecycleAction.b((Activity) this.f1069d);
                    if (!activityLifecycleAction.getF16261h()) {
                        activityLifecycleActionRegistry.f16963c.remove(activityLifecycleAction);
                        arrayList.remove(activityLifecycleAction);
                    }
                }
                break;
        }
    }
}
