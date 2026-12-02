package B0;

import B.w0;
import H.C0063a;
import H.C0090n0;
import H.C0099s0;
import O2.AbstractC0283m8;
import O2.AbstractC0293n8;
import O3.AbstractServiceC0419g;
import U1.C0613c;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.os.Bundle;
import android.util.Log;
import android.util.Rational;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import c2.InterfaceC0775f;
import com.google.android.libraries.barhopper.RecognitionOptions;
import d3.InterfaceFutureC0908a;
import g2.C1004a;
import io.sentry.ndk.NativeScope;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import kotlin.jvm.internal.Ref$ObjectRef;
import q2.C1567k;
import t.C1688a;
import u.C1750j;
import u.C1752l;
import u.InterfaceC1751k;
import v.C1825e;
import w0.C1865k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0042e implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f546H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f547L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f548M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ Object f549Q;

    public /* synthetic */ RunnableC0042e(P.c cVar, B.E e5, a0.i iVar) {
        this.f546H = 8;
        Map map = Collections.EMPTY_MAP;
        this.f547L = cVar;
        this.f548M = e5;
        this.f549Q = iVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:201:0x048a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v97, types: [u.k, u.W] */
    /* JADX WARN: Type inference failed for: r6v23, types: [H.n, java.lang.Object] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Object obj;
        Object obj2;
        androidx.lifecycle.B n6;
        Rational rational;
        int intValue;
        int intValue2;
        int intValue3;
        final long x6;
        switch (this.f546H) {
            case 0:
                ViewGroup viewGroup = (ViewGroup) this.f547L;
                View view = (View) this.f548M;
                C0044g c0044g = (C0044g) this.f549Q;
                G5.i.f("$container", viewGroup);
                G5.i.f("this$0", c0044g);
                viewGroup.endViewTransition(view);
                ((k0) c0044g.f560c.f602a).c(c0044g);
                return;
            case 1:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.f547L;
                E1.v vVar = (E1.v) this.f548M;
                Context context = (Context) this.f549Q;
                if (!R1.a.b(E1.g.class)) {
                    try {
                        ((E1.h) ref$ObjectRef.f11428H).a(E1.w.SUBS, new E1.f(vVar, context, 1));
                        return;
                    } catch (Throwable th) {
                        R1.a.a(th, E1.g.class);
                        return;
                    }
                }
                return;
            case 2:
                E1.n nVar = (E1.n) this.f547L;
                E1.w wVar = (E1.w) this.f548M;
                Runnable runnable = (Runnable) this.f549Q;
                if (!R1.a.b(E1.n.class)) {
                    try {
                        Class cls = nVar.f828f;
                        G5.i.f("$productType", wVar);
                        Object newProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new E1.k(nVar, wVar, runnable));
                        Class cls2 = nVar.f824b;
                        Method method = nVar.j;
                        Object obj3 = null;
                        if (!R1.a.b(nVar)) {
                            try {
                                obj3 = nVar.f823a;
                            } catch (Throwable th2) {
                                R1.a.a(th2, nVar);
                            }
                        }
                        E1.x.i(cls2, method, obj3, wVar.a(), newProxyInstance);
                        return;
                    } catch (Throwable th3) {
                        R1.a.a(th3, E1.n.class);
                        return;
                    }
                }
                return;
            case 3:
                E1.o oVar = (E1.o) this.f547L;
                E1.w wVar2 = (E1.w) this.f548M;
                Runnable runnable2 = (Runnable) this.f549Q;
                if (!R1.a.b(E1.o.class)) {
                    try {
                        Class cls3 = oVar.f858o;
                        G5.i.f("$productType", wVar2);
                        Object newProxyInstance2 = Proxy.newProxyInstance(cls3.getClassLoader(), new Class[]{cls3}, new E1.m(oVar, new Object[]{wVar2, runnable2}, 1));
                        Class cls4 = oVar.f846b;
                        Method method2 = oVar.f860q;
                        Object obj4 = null;
                        if (!R1.a.b(oVar)) {
                            try {
                                obj = oVar.f845a;
                            } catch (Throwable th4) {
                                R1.a.a(th4, oVar);
                            }
                            Class cls5 = oVar.f854k;
                            if (!R1.a.b(oVar)) {
                                try {
                                    obj4 = E1.x.i(cls5, oVar.f862s, E1.x.i(cls5, oVar.f863t, E1.x.i(oVar.f853i, oVar.f861r, null, new Object[0]), wVar2.a()), new Object[0]);
                                } catch (Throwable th5) {
                                    R1.a.a(th5, oVar);
                                }
                            }
                            E1.x.i(cls4, method2, obj, obj4, newProxyInstance2);
                            return;
                        }
                        obj = null;
                        Class cls52 = oVar.f854k;
                        if (!R1.a.b(oVar)) {
                        }
                        E1.x.i(cls4, method2, obj, obj4, newProxyInstance2);
                        return;
                    } catch (Throwable th6) {
                        R1.a.a(th6, E1.o.class);
                        return;
                    }
                }
                return;
            case 4:
                Throwable th7 = (Throwable) this.f547L;
                C0063a c0063a = (C0063a) this.f548M;
                List list = (List) this.f549Q;
                if (th7 != null) {
                    c0063a.f1271b.onError(th7);
                    return;
                } else {
                    c0063a.f1271b.l(list);
                    return;
                }
            case 5:
                ArrayList arrayList = (ArrayList) this.f547L;
                androidx.lifecycle.E e5 = (androidx.lifecycle.E) this.f548M;
                String str = (String) this.f549Q;
                try {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj2 = it.next();
                            if (G5.i.a(((H.C) obj2).d(), str)) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    H.C c6 = (H.C) obj2;
                    if (c6 != null && (n6 = c6.n()) != null) {
                        n6.j(e5);
                        return;
                    }
                    return;
                } catch (IllegalArgumentException unused) {
                    return;
                }
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                AbstractServiceC0419g abstractServiceC0419g = (AbstractServiceC0419g) this.f547L;
                Intent intent = (Intent) this.f548M;
                b3.j jVar = (b3.j) this.f549Q;
                try {
                    abstractServiceC0419g.b(intent);
                    return;
                } finally {
                    jVar.b(null);
                }
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                P.c cVar = (P.c) this.f547L;
                Runnable runnable3 = (Runnable) this.f548M;
                Runnable runnable4 = (Runnable) this.f549Q;
                if (cVar.j) {
                    runnable3.run();
                    return;
                } else {
                    runnable4.run();
                    return;
                }
            case 8:
                P.c cVar2 = (P.c) this.f547L;
                B.E e6 = (B.E) this.f548M;
                Map map = Collections.EMPTY_MAP;
                a0.i iVar = (a0.i) this.f549Q;
                try {
                    cVar2.f3327a.e(e6);
                    iVar.a(null);
                    return;
                } catch (RuntimeException e7) {
                    iVar.b(e7);
                    return;
                }
            case 9:
                ((C1567k) this.f547L).h((P.l) this.f548M, (Map.Entry) this.f549Q);
                return;
            case 10:
                Q.e eVar = (Q.e) this.f547L;
                B.E e8 = (B.E) this.f548M;
                Map map2 = Collections.EMPTY_MAP;
                a0.i iVar2 = (a0.i) this.f549Q;
                try {
                    eVar.f3842a.e(e8);
                    iVar2.a(null);
                    return;
                } catch (RuntimeException e9) {
                    iVar2.b(e9);
                    return;
                }
            case 11:
                Q.e eVar2 = (Q.e) this.f547L;
                Runnable runnable5 = (Runnable) this.f548M;
                Runnable runnable6 = (Runnable) this.f549Q;
                if (eVar2.f3847f) {
                    runnable5.run();
                    return;
                } else {
                    runnable6.run();
                    return;
                }
            case 12:
                C0613c c0613c = (C0613c) this.f547L;
                U1.s sVar = (U1.s) this.f548M;
                Bundle bundle = (Bundle) this.f549Q;
                try {
                    c0613c.i(sVar, bundle);
                    c0613c.q(sVar, bundle, null);
                    return;
                } catch (t1.n e10) {
                    c0613c.q(sVar, null, e10);
                    return;
                }
            case 13:
                U1.K k6 = (U1.K) this.f547L;
                U1.s sVar2 = (U1.s) this.f548M;
                Bundle bundle2 = (Bundle) this.f549Q;
                try {
                    k6.i(sVar2, bundle2);
                    k6.p(sVar2, bundle2);
                    return;
                } catch (t1.u e11) {
                    t1.r rVar = e11.f13014L;
                    k6.o(sVar2, rVar.f12990Q, rVar.a(), String.valueOf(rVar.f12988L));
                    return;
                } catch (t1.n e12) {
                    k6.o(sVar2, null, e12.getMessage(), null);
                    return;
                }
            case 14:
                C1004a c1004a = (C1004a) this.f547L;
                b2.i iVar3 = (b2.i) this.f548M;
                String str2 = iVar3.f6206a;
                b2.h hVar = (b2.h) this.f549Q;
                c1004a.getClass();
                Logger logger = C1004a.f7598f;
                try {
                    InterfaceC0775f a6 = c1004a.f7601c.a(str2);
                    if (a6 == null) {
                        String str3 = "Transport backend '" + str2 + "' is not registered";
                        logger.warning(str3);
                        new IllegalArgumentException(str3);
                    } else {
                        ((i2.h) c1004a.f7603e).t(new H.Z(c1004a, iVar3, ((Z1.b) a6).a(hVar), 2));
                    }
                    return;
                } catch (Exception e13) {
                    logger.warning("Error scheduling event " + e13.getMessage());
                    return;
                }
            case 15:
                io.sentry.android.ndk.d dVar = (io.sentry.android.ndk.d) this.f547L;
                byte[] bArr = (byte[]) this.f548M;
                String str4 = (String) this.f549Q;
                dVar.f9477b.getClass();
                NativeScope.nativeAddAttachmentBytes(bArr, str4);
                return;
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                io.sentry.android.replay.screenshot.k kVar = (io.sentry.android.replay.screenshot.k) this.f547L;
                View view2 = (View) this.f548M;
                Object obj5 = this.f549Q;
                io.sentry.android.replay.util.c cVar3 = kVar.f9683d;
                if (cVar3.getCallback() == null) {
                    view2.getOverlay().add(cVar3);
                }
                cVar3.f9718c = obj5;
                cVar3.invalidateSelf();
                view2.postInvalidate();
                return;
            case 17:
                final u.Z z3 = (u.Z) this.f547L;
                a0.i iVar4 = (a0.i) this.f548M;
                B.G g6 = (B.G) this.f549Q;
                if (!z3.f13186d) {
                    iVar4.b(new Exception("Camera is not active."));
                    return;
                }
                Rect e14 = z3.f13183a.f13296i.f13410e.e();
                if (z3.f13187e != null) {
                    rational = z3.f13187e;
                } else {
                    Rect e15 = z3.f13183a.f13296i.f13410e.e();
                    rational = new Rational(e15.width(), e15.height());
                }
                List list2 = (List) g6.f123b;
                Integer num = (Integer) z3.f13183a.f13292e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
                final boolean z4 = false;
                if (num == null) {
                    intValue = 0;
                } else {
                    intValue = num.intValue();
                }
                List b6 = z3.b(list2, intValue, rational, e14, 1);
                List list3 = (List) g6.f124c;
                Integer num2 = (Integer) z3.f13183a.f13292e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AE);
                if (num2 == null) {
                    intValue2 = 0;
                } else {
                    intValue2 = num2.intValue();
                }
                List b7 = z3.b(list3, intValue2, rational, e14, 2);
                List list4 = (List) g6.f125d;
                Integer num3 = (Integer) z3.f13183a.f13292e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AWB);
                if (num3 == null) {
                    intValue3 = 0;
                } else {
                    intValue3 = num3.intValue();
                }
                List b8 = z3.b(list4, intValue3, rational, e14, 4);
                if (b6.isEmpty() && b7.isEmpty() && b8.isEmpty()) {
                    iVar4.b(new IllegalArgumentException("None of the specified AF/AE/AWB MeteringPoints is supported on this camera."));
                    return;
                }
                ((HashSet) z3.f13183a.f13289b.f13258b).remove(z3.f13195n);
                a0.i iVar5 = z3.f13199r;
                if (iVar5 != null) {
                    iVar5.b(new Exception("Cancelled by another startFocusAndMetering()"));
                    z3.f13199r = null;
                }
                ((HashSet) z3.f13183a.f13289b.f13258b).remove(null);
                ScheduledFuture scheduledFuture = z3.f13191i;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                    z3.f13191i = null;
                }
                z3.f13199r = iVar4;
                MeteringRectangle[] meteringRectangleArr = u.Z.f13182t;
                MeteringRectangle[] meteringRectangleArr2 = (MeteringRectangle[]) b6.toArray(meteringRectangleArr);
                MeteringRectangle[] meteringRectangleArr3 = (MeteringRectangle[]) b7.toArray(meteringRectangleArr);
                MeteringRectangle[] meteringRectangleArr4 = (MeteringRectangle[]) b8.toArray(meteringRectangleArr);
                J.c cVar4 = z3.f13185c;
                C1752l c1752l = z3.f13183a;
                ((HashSet) c1752l.f13289b.f13258b).remove(z3.f13195n);
                ScheduledFuture scheduledFuture2 = z3.f13191i;
                if (scheduledFuture2 != null) {
                    scheduledFuture2.cancel(true);
                    z3.f13191i = null;
                }
                ScheduledFuture scheduledFuture3 = z3.j;
                if (scheduledFuture3 != null) {
                    scheduledFuture3.cancel(true);
                    z3.j = null;
                }
                z3.f13196o = meteringRectangleArr2;
                z3.f13197p = meteringRectangleArr3;
                z3.f13198q = meteringRectangleArr4;
                if (meteringRectangleArr2.length > 0) {
                    z3.f13189g = true;
                    z3.f13193l = false;
                    x6 = c1752l.x();
                    if (z3.f13186d) {
                        w0 w0Var = new w0();
                        w0Var.f325H = z3.f13194m;
                        w0Var.f326L = true;
                        C0090n0 k7 = C0090n0.k();
                        k7.r(C1688a.Y(CaptureRequest.CONTROL_AF_TRIGGER), 1);
                        k7.q(C1688a.Y(CaptureRequest.CONTROL_AE_MODE), H.T.HIGH_PRIORITY_REQUIRED, Integer.valueOf(C1752l.p(z3.f13183a.f13292e, 1)));
                        w0Var.c(new A.j(0, C0099s0.c(k7)));
                        w0Var.b(new Object());
                        z3.f13183a.w(Collections.singletonList(w0Var.d()));
                    }
                } else {
                    z3.f13189g = false;
                    z3.f13193l = true;
                    x6 = c1752l.x();
                }
                z3.f13190h = 0;
                if (c1752l.q(1) == 1) {
                    z4 = true;
                }
                ?? r02 = new InterfaceC1751k() { // from class: u.W
                    @Override // u.InterfaceC1751k
                    public final boolean b(TotalCaptureResult totalCaptureResult) {
                        Z z6 = Z.this;
                        z6.getClass();
                        Integer num4 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
                        if (z6.f13196o.length > 0) {
                            if (z4 && num4 != null) {
                                if (z6.f13190h.intValue() == 3) {
                                    if (num4.intValue() == 4) {
                                        z6.f13193l = true;
                                    } else if (num4.intValue() == 5) {
                                        z6.f13193l = true;
                                    }
                                }
                            } else {
                                z6.f13193l = true;
                            }
                        }
                        if (z6.f13193l && C1752l.t(totalCaptureResult, x6)) {
                            ScheduledFuture scheduledFuture4 = z6.j;
                            if (scheduledFuture4 != null) {
                                scheduledFuture4.cancel(true);
                                z6.j = null;
                            }
                            a0.i iVar6 = z6.f13199r;
                            if (iVar6 != null) {
                                iVar6.a(new Object());
                                z6.f13199r = null;
                            }
                            return true;
                        }
                        if (!z6.f13190h.equals(num4) && num4 != null) {
                            z6.f13190h = num4;
                        }
                        return false;
                    }
                };
                z3.f13195n = r02;
                c1752l.l(r02);
                long j = z3.f13192k + 1;
                z3.f13192k = j;
                u.X x7 = new u.X(z3, j, 0);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                z3.j = cVar4.schedule(x7, 5000L, timeUnit);
                long j6 = g6.f122a;
                if (j6 > 0) {
                    z3.f13191i = cVar4.schedule(new u.X(z3, j, 1), j6, timeUnit);
                    return;
                }
                return;
            case 18:
                ((C1825e) this.f547L).f13656a.onSurfacePrepared((CameraCaptureSession) this.f548M, (Surface) this.f549Q);
                return;
            case 19:
                io.flutter.plugins.googlemaps.r rVar2 = (io.flutter.plugins.googlemaps.r) this.f547L;
                AbstractC0293n8 abstractC0293n8 = (AbstractC0293n8) this.f548M;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f549Q;
                try {
                    w0.o a7 = AbstractC0283m8.a((Context) rVar2.f8262H);
                    if (a7 != null) {
                        w0.n nVar2 = (w0.n) a7.f13903a;
                        synchronized (nVar2.f13897Q) {
                            nVar2.f13899Y = threadPoolExecutor;
                        }
                        a7.f13903a.b(new C1865k(abstractC0293n8, threadPoolExecutor));
                        return;
                    }
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                } catch (Throwable th8) {
                    abstractC0293n8.a(th8);
                    threadPoolExecutor.shutdown();
                    return;
                }
            default:
                R4.s sVar3 = (R4.s) this.f547L;
                C1750j c1750j = (C1750j) this.f548M;
                InterfaceFutureC0908a interfaceFutureC0908a = (InterfaceFutureC0908a) this.f549Q;
                sVar3.getClass();
                Log.d("RequestMonitor", "RequestListener " + c1750j + " done " + sVar3);
                ((List) sVar3.f3990b).remove(interfaceFutureC0908a);
                return;
        }
    }

    public /* synthetic */ RunnableC0042e(Q.e eVar, B.E e5, a0.i iVar) {
        this.f546H = 10;
        Map map = Collections.EMPTY_MAP;
        this.f547L = eVar;
        this.f548M = e5;
        this.f549Q = iVar;
    }

    public /* synthetic */ RunnableC0042e(C1004a c1004a, b2.i iVar, B1.a aVar, b2.h hVar) {
        this.f546H = 14;
        this.f547L = c1004a;
        this.f548M = iVar;
        this.f549Q = hVar;
    }

    public /* synthetic */ RunnableC0042e(Object obj, Object obj2, Object obj3, int i6) {
        this.f546H = i6;
        this.f547L = obj;
        this.f548M = obj2;
        this.f549Q = obj3;
    }
}
