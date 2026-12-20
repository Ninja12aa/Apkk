package F6;

import N.Q;
import N.S;
import N1.C;
import N1.C0916d;
import O.A;
import O.K;
import W1.z;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.speech.SpeechRecognizer;
import android.util.Log;
import android.view.View;
import androidx.camera.core.r0;
import androidx.camera.core.y0;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFg1gSDK;
import com.appsflyer.internal.AFj1nSDK;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.textfield.TextInputLayout;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.messaging.O;
import com.huawei.hms.api.ConnectionResult;
import com.onesignal.common.AndroidUtils;
import com.onesignal.common.threading.C2639a;
import com.onesignal.common.threading.C2650l;
import io.flutter.Build;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2030b;

    public /* synthetic */ m(int i10, Object obj, Object obj2) {
        this.f2029a = i10;
        this.f2030b = obj;
    }

    public /* synthetic */ m(Object obj, int i10) {
        this.f2029a = i10;
        this.f2030b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Unit unit;
        int i10 = 1;
        switch (this.f2029a) {
            case 0:
                o oVar = (o) this.f2030b;
                boolean zIsPopupShowing = oVar.f2035h.isPopupShowing();
                oVar.t(zIsPopupShowing);
                oVar.f2040m = zIsPopupShowing;
                return;
            case 1:
                ((TextInputLayout) this.f2030b).f20343d.requestLayout();
                return;
            case 2:
                AndroidUtils.f25600a.getClass();
                Ia.b activity = (Ia.b) this.f2030b;
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (activity.isDestroyed() || activity.isFinishing()) {
                    return;
                }
                activity.finish();
                return;
            case 3:
                L9.a.C0058a c0058a = L9.a.f4570m;
                L9.a this$0 = (L9.a) this.f2030b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f4584l = true;
                try {
                    if (this$0.f4580h == null) {
                        Method methodA = L9.a.C0058a.a(L9.a.f4570m, L9.a.f4572o);
                        this$0.f4580h = methodA;
                        Intrinsics.c(methodA);
                        methodA.setAccessible(true);
                    }
                    Method method = this$0.f4580h;
                    Intrinsics.c(method);
                    Object objInvoke = method.invoke(this$0.f4579g, 3, this$0.f4573a.f().getPackageName(), "inapp", null);
                    Intrinsics.d(objInvoke, "null cannot be cast to non-null type android.os.Bundle");
                    Bundle bundle = (Bundle) objInvoke;
                    if (bundle.getInt("RESPONSE_CODE") == 0) {
                        ArrayList<String> arrayList = new ArrayList<>();
                        ArrayList<String> arrayList2 = new ArrayList<>();
                        ArrayList<String> stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        Intrinsics.c(stringArrayList2);
                        int size = stringArrayList2.size();
                        for (int i11 = 0; i11 < size; i11++) {
                            String str = stringArrayList2.get(i11);
                            Intrinsics.c(stringArrayList);
                            String str2 = stringArrayList.get(i11);
                            String string = new JSONObject(str).getString("purchaseToken");
                            if (!this$0.f4582j.contains(string) && !arrayList2.contains(string)) {
                                arrayList2.add(string);
                                arrayList.add(str2);
                            }
                        }
                        if (arrayList.size() > 0) {
                            this$0.a(arrayList, arrayList2);
                        } else if (stringArrayList2.size() == 0) {
                            this$0.f4583k = false;
                            this$0.f4574b.h("GTPlayerPurchases", "ExistingPurchases", Boolean.FALSE);
                        }
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                this$0.f4584l = false;
                return;
            case 4:
                ((r0) this.f2030b).a();
                return;
            case 5:
                Q q10 = (Q) this.f2030b;
                q10.f4769d = null;
                q10.c();
                return;
            case 6:
                S s10 = (S) this.f2030b;
                boolean z10 = s10.d() != null;
                s10.f();
                if (!z10) {
                    throw new IllegalStateException("One and only one callback is allowed.");
                }
                Objects.requireNonNull(s10.d());
                return;
            case 7:
                Set addedCameraIds = CollectionsKt.l0((Iterable) ((A) this.f2030b).f5258k);
                if (addedCameraIds.isEmpty()) {
                    return;
                }
                Intrinsics.checkNotNullParameter(addedCameraIds, "addedCameraIds");
                return;
            case 8:
                Object obj = com.google.firebase.installations.a.f22153m;
                ((com.google.firebase.installations.a) this.f2030b).d();
                return;
            case 9:
                P1.d dVar = (P1.d) this.f2030b;
                if (dVar.f5893g != 0) {
                    androidx.work.l.e().a(P1.d.f5886m, "Already started work for " + dVar.f5889c);
                    return;
                }
                dVar.f5893g = 1;
                androidx.work.l.e().a(P1.d.f5886m, "onAllConstraintsMet for " + dVar.f5889c);
                if (!dVar.f5890d.f5903d.h(dVar.f5898l, null)) {
                    dVar.c();
                    return;
                }
                z zVar = dVar.f5890d.f5902c;
                V1.k kVar = dVar.f5889c;
                synchronized (zVar.f8807d) {
                    androidx.work.l.e().a(z.f8803e, "Starting timer for " + kVar);
                    zVar.a(kVar);
                    z.b bVar = new z.b(zVar, kVar);
                    zVar.f8805b.put(kVar, bVar);
                    zVar.f8806c.put(kVar, dVar);
                    ((C0916d) zVar.f8804a).f4926a.postDelayed(bVar, 600000L);
                    break;
                }
                return;
            case 10:
                int i12 = T9.a.f7967k;
                T9.a this$1 = (T9.a) this.f2030b;
                Intrinsics.checkNotNullParameter(this$1, "this$0");
                while (this$1.f7973f.get()) {
                    try {
                        this$1.a();
                    } catch (InterruptedException unused) {
                        return;
                    } catch (Throwable unused2) {
                        this$1.f7969b.a("AndroidLogAnrDetector: error in watchdog");
                    }
                }
                return;
            case 11:
                ((h0.b.a) this.f2030b).c(new Exception("Failed to snapshot: OpenGLRenderer not ready."));
                return;
            case 12:
                ((y0.b) this.f2030b).a();
                return;
            case 13:
                ((K) this.f2030b).b();
                return;
            case 14:
                W.v.c cVar = ((W.v) this.f2030b).f8713c;
                if (cVar != null) {
                    Iterator<W.s> it = cVar.values().iterator();
                    while (it.hasNext()) {
                        it.next().c();
                    }
                    return;
                }
                return;
            case 15:
                X.h hVar = (X.h) this.f2030b;
                hVar.f9228f = true;
                hVar.d();
                return;
            case 16:
                ConstraintTrackingWorker this$2 = (ConstraintTrackingWorker) this.f2030b;
                Intrinsics.checkNotNullParameter(this$2, "this$0");
                if (this$2.f16157i.f16131a instanceof androidx.work.impl.utils.futures.a.c) {
                    return;
                }
                String strB = this$2.getInputData().b("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
                androidx.work.l lVarE = androidx.work.l.e();
                Intrinsics.checkNotNullExpressionValue(lVarE, "get()");
                if (strB == null || strB.length() == 0) {
                    lVarE.c(Y1.a.f9875a, "No worker to delegate to.");
                    androidx.work.impl.utils.futures.b<androidx.work.k.a> future = this$2.f16157i;
                    Intrinsics.checkNotNullExpressionValue(future, "future");
                    future.k(new androidx.work.k.a.C0206a());
                    return;
                }
                androidx.work.k kVarA = this$2.getWorkerFactory().a(this$2.getApplicationContext(), strB, this$2.f16154f);
                this$2.f16158j = kVarA;
                if (kVarA == null) {
                    lVarE.a(Y1.a.f9875a, "No worker to delegate to.");
                    androidx.work.impl.utils.futures.b<androidx.work.k.a> future2 = this$2.f16157i;
                    Intrinsics.checkNotNullExpressionValue(future2, "future");
                    future2.k(new androidx.work.k.a.C0206a());
                    return;
                }
                C cB = C.b(this$2.getApplicationContext());
                Intrinsics.checkNotNullExpressionValue(cB, "getInstance(applicationContext)");
                V1.s sVarV = cB.f4883c.v();
                String string2 = this$2.getId().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "id.toString()");
                V1.r rVarQ = sVarV.q(string2);
                if (rVarQ == null) {
                    androidx.work.impl.utils.futures.b<androidx.work.k.a> future3 = this$2.f16157i;
                    Intrinsics.checkNotNullExpressionValue(future3, "future");
                    String str3 = Y1.a.f9875a;
                    future3.k(new androidx.work.k.a.C0206a());
                    return;
                }
                T1.m mVar = cB.f4890j;
                Intrinsics.checkNotNullExpressionValue(mVar, "workManagerImpl.trackers");
                R1.e eVar = new R1.e(mVar, this$2);
                eVar.b(C2979o.c(rVarQ));
                String string3 = this$2.getId().toString();
                Intrinsics.checkNotNullExpressionValue(string3, "id.toString()");
                if (!eVar.a(string3)) {
                    lVarE.a(Y1.a.f9875a, "Constraints not met for delegate " + strB + ". Requesting retry.");
                    androidx.work.impl.utils.futures.b<androidx.work.k.a> future4 = this$2.f16157i;
                    Intrinsics.checkNotNullExpressionValue(future4, "future");
                    future4.k(new androidx.work.k.a.b());
                    return;
                }
                lVarE.a(Y1.a.f9875a, "Constraints met for delegate ".concat(strB));
                try {
                    androidx.work.k kVar2 = this$2.f16158j;
                    Intrinsics.c(kVar2);
                    ListenableFuture<androidx.work.k.a> listenableFutureStartWork = kVar2.startWork();
                    Intrinsics.checkNotNullExpressionValue(listenableFutureStartWork, "delegate!!.startWork()");
                    listenableFutureStartWork.c(new A3.d(18, this$2, listenableFutureStartWork), this$2.getBackgroundExecutor());
                    return;
                } catch (Throwable th2) {
                    String str4 = Y1.a.f9875a;
                    lVarE.b(str4, android.support.v4.media.session.c.k("Delegated worker ", strB, " threw exception in startWork."), th2);
                    synchronized (this$2.f16155g) {
                        try {
                            if (!this$2.f16156h) {
                                androidx.work.impl.utils.futures.b<androidx.work.k.a> future5 = this$2.f16157i;
                                Intrinsics.checkNotNullExpressionValue(future5, "future");
                                future5.k(new androidx.work.k.a.C0206a());
                                return;
                            } else {
                                lVarE.a(str4, "Constraints were unmet, Retrying.");
                                androidx.work.impl.utils.futures.b<androidx.work.k.a> future6 = this$2.f16157i;
                                Intrinsics.checkNotNullExpressionValue(future6, "future");
                                future6.k(new androidx.work.k.a.b());
                                return;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            case 17:
                Iterator<androidx.fragment.app.t.m> it2 = ((androidx.fragment.app.t) this.f2030b).f15164o.iterator();
                while (it2.hasNext()) {
                    it2.next().getClass();
                }
                return;
            case 18:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new Cc.f((Context) this.f2030b, i10));
                return;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                ((p020b4.i) this.f2030b).f16253e = false;
                return;
            case 20:
                AFLogger.getMediationNetwork((AFg1gSDK[]) this.f2030b);
                return;
            case 21:
                ((AFj1nSDK) this.f2030b).component3();
                return;
            case Build.API_LEVELS.API_22 /* 22 */:
                StringBuilder sb2 = new StringBuilder("Service took too long to process intent: ");
                O.a aVar = (O.a) this.f2030b;
                sb2.append(aVar.f22298a.getAction());
                sb2.append(" finishing.");
                Log.w("FirebaseMessaging", sb2.toString());
                aVar.f22299b.d(null);
                return;
            case Build.API_LEVELS.API_23 /* 23 */:
                C2639a c2639a = (C2639a) this.f2030b;
                AtomicBoolean atomicBoolean = c2639a.f25667b;
                ConcurrentLinkedQueue<C2650l> concurrentLinkedQueue = c2639a.f25666a;
                while (true) {
                    try {
                        C2650l c2650lPoll = concurrentLinkedQueue.poll();
                        if (c2650lPoll == null) {
                            atomicBoolean.set(false);
                            if (concurrentLinkedQueue.isEmpty()) {
                                return;
                            }
                            c2639a.b();
                            return;
                        }
                        try {
                            c2650lPoll.g1();
                        } catch (Throwable th4) {
                            com.onesignal.common.threading.z.f25743a.d("bootstrap lane failed", th4);
                            c2650lPoll.f1("OneSignal dispatcher bootstrap thread failed to start");
                        }
                    } catch (Throwable th5) {
                        atomicBoolean.set(false);
                        if (!concurrentLinkedQueue.isEmpty()) {
                            c2639a.b();
                        }
                        throw th5;
                    }
                }
                break;
            case 24:
                int i13 = BottomAppBar.f19588u0;
                ((View) this.f2030b).requestLayout();
                return;
            case 25:
                int i14 = f8.c.i.f27335d;
                ((f8.c.i) this.f2030b).sendEmptyMessage(1);
                return;
            case 26:
                ((p097g2.a) this.f2030b).f27437b.notImplemented();
                return;
            case 27:
                SpeechRecognizer speechRecognizer = ((p097g2.g) this.f2030b).f27476p;
                if (speechRecognizer != null) {
                    speechRecognizer.cancel();
                    return;
                }
                return;
            case 28:
                ((CarouselLayoutManager) this.f2030b).S0();
                return;
            default:
                p207n1.a this$3 = (p207n1.a) this.f2030b;
                int i15 = p207n1.a.f33427m;
                Intrinsics.checkNotNullParameter(this$3, "this$0");
                synchronized (this$3.f33431d) {
                    try {
                        if (SystemClock.uptimeMillis() - this$3.f33435h < this$3.f33432e) {
                            return;
                        }
                        if (this$3.f33434g != 0) {
                            return;
                        }
                        C6.h hVar2 = this$3.f33430c;
                        if (hVar2 != null) {
                            hVar2.run();
                            unit = Unit.f31176a;
                        } else {
                            unit = null;
                        }
                        if (unit == null) {
                            throw new IllegalStateException("onAutoCloseCallback is null but it should have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                        }
                        p287s1.g gVar = this$3.f33436i;
                        if (gVar != null && gVar.isOpen()) {
                            gVar.close();
                        }
                        this$3.f33436i = null;
                        Unit unit2 = Unit.f31176a;
                        return;
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
        }
    }
}
