package C6;

import N.I;
import N.J;
import N.S;
import N.r;
import W.s;
import W.t;
import W5.InterfaceC1242g;
import W5.K;
import W5.m;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.widget.Toast;
import androidx.camera.camera2.pipe.compat.C1389o0;
import androidx.camera.camera2.pipe.internal.a.C0172a;
import androidx.camera.core.InterfaceC1414b0;
import androidx.camera.core.Q;
import androidx.camera.core.h0;
import androidx.camera.core.y0;
import androidx.fragment.app.ComponentCallbacksC1470g;
import androidx.lifecycle.C;
import androidx.lifecycle.C1495s;
import androidx.lifecycle.Lifecycle;
import com.appsflyer.AFLogger;
import com.emarsys.core.activity.ActivityLifecycleWatchdog;
import com.emarsys.mobileengage.iam.jsbridge.JSCommandFactory;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.v;
import com.google.firebase.messaging.x;
import com.huawei.hms.api.ConnectionResult;
import io.flutter.plugin.common.MethodChannel;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import p079f.j;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p192m2.k;
import p192m2.l;
import p211n5.C3117e;
import p211n5.G;
import p316te.C3279g;
import p316te.H;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f994b;

    public /* synthetic */ h(S s10, Bitmap bitmap) {
        this.f993a = 5;
        this.f994b = s10;
    }

    public /* synthetic */ h(Object obj, int i10) {
        this.f993a = i10;
        this.f994b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        K kD;
        int i10;
        int i11 = 2;
        int i12 = 0;
        String str = null;
        Object[] objArr = 0;
        switch (this.f993a) {
            case 0:
                SideSheetBehavior.d dVar = (SideSheetBehavior.d) this.f994b;
                dVar.f20249b = false;
                SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
                N0.c cVar = sideSheetBehavior.f20230i;
                if (cVar != null && cVar.f()) {
                    dVar.a(dVar.f20248a);
                    return;
                } else {
                    if (sideSheetBehavior.f20229h == 2) {
                        sideSheetBehavior.x(dVar.f20248a);
                        return;
                    }
                    return;
                }
            case 1:
                Toast toast = ((Ec.b) this.f994b).f1740b;
                if (toast != null) {
                    toast.show();
                    return;
                }
                return;
            case 2:
                HandlerThread handlerThread = (HandlerThread) this.f994b;
                handlerThread.quit();
                handlerThread.join(1000L);
                return;
            case 3:
                ((F6.f) this.f994b).t(true);
                return;
            case 4:
                I i13 = ((r) this.f994b).f4812a.f4813a;
                if (i13 != null) {
                    h0.a("ProcessingRequest", "onCaptureStarted: request ID = " + i13.f4732a);
                    ((J) i13.f4740i).b();
                    return;
                }
                return;
            case 5:
                S s10 = (S) this.f994b;
                s10.f();
                if (s10.d() != null) {
                    s10.d().getClass();
                    return;
                }
                return;
            case 6:
                Object obj = com.google.firebase.installations.a.f22153m;
                ((com.google.firebase.installations.a) this.f994b).d();
                return;
            case 7:
                ((y0) this.f994b).b();
                return;
            case 8:
                s.a aVar = (s.a) this.f994b;
                t tVar = aVar.f8698r;
                if (tVar != null) {
                    tVar.b();
                }
                if (aVar.f8697q == null) {
                    aVar.f8696p.b();
                }
                aVar.f8697q = null;
                return;
            case 9:
                ((MethodChannel.Result) this.f994b).notImplemented();
                return;
            case 10:
                int i14 = Z3.a.f10177s;
                Runnable runnable = (Runnable) this.f994b;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 11:
                H.b(((androidx.camera.camera2.pipe.compat.I) this.f994b).f12570a);
                return;
            case 12:
                H.b(((C1389o0) this.f994b).f13018e);
                return;
            case 13:
                C3279g.f(((androidx.camera.camera2.pipe.internal.a) this.f994b).new C0172a(null));
                return;
            case 14:
                Q q10 = (Q) this.f994b;
                synchronized (q10.f13538w) {
                    try {
                        q10.f13540y = null;
                        InterfaceC1414b0 interfaceC1414b0 = q10.f13539x;
                        if (interfaceC1414b0 != null) {
                            q10.f13539x = null;
                            q10.f(interfaceC1414b0);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            case 15:
                ((ComponentCallbacksC1470g) this.f994b).lambda$performCreateView$0();
                return;
            case 16:
                C c10 = (C) this.f994b;
                int i15 = c10.f15231b;
                C1495s c1495s = c10.f15235f;
                if (i15 == 0) {
                    c10.f15232c = true;
                    c1495s.f(Lifecycle.Event.ON_PAUSE);
                }
                if (c10.f15230a == 0 && c10.f15232c) {
                    c1495s.f(Lifecycle.Event.ON_STOP);
                    c10.f15233d = true;
                    return;
                }
                return;
            case 17:
                AFLogger.getMediationNetwork((Function1) this.f994b);
                return;
            case 18:
                ((com.google.android.material.timepicker.b) this.f994b).e();
                return;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f994b;
                final Context context = firebaseMessaging.f22237c;
                v.a(context);
                final boolean zH = firebaseMessaging.h();
                if (Build.VERSION.SDK_INT >= 29) {
                    SharedPreferences sharedPreferencesA = x.a(context);
                    if (!sharedPreferencesA.contains("proxy_retention") || sharedPreferencesA.getBoolean("proxy_retention", false) != zH) {
                        C3117e c3117e = firebaseMessaging.f22238d.f22357c;
                        if (c3117e.f33632c.b() >= 241100000) {
                            Bundle bundle = new Bundle();
                            bundle.putBoolean("proxy_retention", zH);
                            G gA = G.a(c3117e.f33631b);
                            synchronized (gA) {
                                i10 = gA.f33609d;
                                gA.f33609d = 1 + i10;
                            }
                            kD = gA.b(new p211n5.C(i10, 4, bundle));
                        } else {
                            kD = m.d(new IOException("SERVICE_NOT_AVAILABLE"));
                        }
                        kD.f(new androidx.profileinstaller.e(), new InterfaceC1242g() { // from class: com.google.firebase.messaging.w
                            @Override // W5.InterfaceC1242g
                            public final void onSuccess(Object obj2) {
                                SharedPreferences.Editor editorEdit = x.a(context).edit();
                                editorEdit.putBoolean("proxy_retention", zH);
                                editorEdit.apply();
                            }
                        });
                    }
                }
                if (firebaseMessaging.h()) {
                    firebaseMessaging.f();
                    return;
                }
                return;
            case 20:
                Function0<Unit> function0 = ((JSCommandFactory) this.f994b).f17012e;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 21:
                break;
            case io.flutter.Build.API_LEVELS.API_22 /* 22 */:
                j.f fVar = (j.f) this.f994b;
                Runnable runnable2 = fVar.f27135b;
                if (runnable2 != null) {
                    runnable2.run();
                    fVar.f27135b = null;
                    return;
                }
                return;
            case io.flutter.Build.API_LEVELS.API_23 /* 23 */:
                p079f.m.a((p079f.m) this.f994b);
                return;
            case 24:
                int i16 = f8.g.HandlerC0325g.f27375d;
                ((f8.g.HandlerC0325g) this.f994b).sendEmptyMessage(1);
                return;
            case 25:
                Application application = ((k) this.f994b).f33201a;
                try {
                    p161k2.c.f31020a.getClass();
                    p320u2.a aVar2 = (p320u2.a) ((p193m3.j) p193m3.m.a()).f33318i1.getValue();
                    C.f15228i.getClass();
                    C c11 = C.f15229j;
                    c11.f15235f.a(aVar2);
                    c11.f15235f.a((l) ((p193m3.j) p193m3.m.a()).m1.getValue());
                    application.registerActivityLifecycleCallbacks((ActivityLifecycleWatchdog) ((p193m3.j) p193m3.m.a()).f33258H.getValue());
                    application.registerActivityLifecycleCallbacks(((p193m3.j) p193m3.m.a()).N());
                    return;
                } catch (Throwable th2) {
                    f3.d.a aVar3 = p083f3.d.f27256h;
                    p098g3.b bVar = new p098g3.b(th2, str, i11, objArr == true ? 1 : 0);
                    aVar3.getClass();
                    f3.d.a.b(bVar);
                    return;
                }
            case 26:
                p207n1.l lVar = (p207n1.l) this.f994b;
                synchronized (lVar.f33492m) {
                    lVar.f33487h = false;
                    n1.l.b bVar2 = lVar.f33489j;
                    synchronized (bVar2) {
                        Arrays.fill(bVar2.f33495b, false);
                        bVar2.f33497d = true;
                        Unit unit = Unit.f31176a;
                    }
                }
                return;
            case 27:
                o3.b.a aVar4 = p225o3.b.f33839a;
                SharedPreferences sharedPreferences = ((p400z3.b) p400z3.d.a()).c();
                A3.h hVar = (A3.h) this.f994b;
                hVar.getClass();
                Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
                ((p400z3.b) p400z3.d.a()).a().post(new A3.f(i12, hVar, sharedPreferences));
                return;
            case 28:
                int i17 = p234oc.h.f34009j;
                ((p234oc.h) this.f994b).a();
                return;
            default:
                ((p234oc.m) this.f994b).f34055n = false;
                return;
        }
        while (true) {
            p076ec.f fVar2 = (p076ec.f) this.f994b;
            ArrayList arrayList = fVar2.f26930f;
            if (arrayList.isEmpty() || fVar2.f26936l != null) {
                return;
            }
            ((p091fc.g) arrayList.get(0)).f27399a.run();
            arrayList.remove(0);
        }
    }
}
