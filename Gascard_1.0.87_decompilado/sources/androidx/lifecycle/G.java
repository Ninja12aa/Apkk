package androidx.lifecycle;

import B.C0036y;
import B0.RunnableC0053p;
import android.app.Activity;
import android.hardware.camera2.CameraDevice;
import android.os.SystemClock;
import androidx.core.app.FrameMetricsAggregator;
import c0.WindowOnFrameMetricsAvailableListenerC0755d;
import com.google.android.libraries.barhopper.RecognitionOptions;
import io.sentry.IScopes;
import io.sentry.Sentry;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.Y0;
import io.sentry.android.core.A0;
import io.sentry.android.core.C1102a;
import io.sentry.android.core.C1113f0;
import io.sentry.android.core.C1118i;
import io.sentry.android.core.C1134w;
import io.sentry.android.core.SystemEventsBreadcrumbsIntegration;
import io.sentry.android.core.anr.AnrProfilingIntegration;
import io.sentry.android.core.o0;
import io.sentry.android.core.s0;
import io.sentry.android.core.z0;
import io.sentry.android.replay.ReplayCache;
import io.sentry.ndk.NativeScope;
import io.sentry.protocol.SentryId;
import io.sentry.transport.RateLimiter;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.util.LazyEvaluator;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.function.Consumer;
import m0.AbstractC1394c;
import n.H0;
import t1.C1699e;
import u.EnumC1763x;
import u.RunnableC1764y;
import u.f0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class G implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f5992H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f5993L;

    public /* synthetic */ G(int i6, Object obj) {
        this.f5992H = i6;
        this.f5993L = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        io.sentry.android.core.internal.profiling.a aVar;
        int i6 = 0;
        boolean z3 = false;
        switch (this.f5992H) {
            case 0:
                ProcessLifecycleOwner processLifecycleOwner = (ProcessLifecycleOwner) this.f5993L;
                C0724w c0724w = processLifecycleOwner.f6014Y;
                ProcessLifecycleOwner processLifecycleOwner2 = ProcessLifecycleOwner.f6008b0;
                if (processLifecycleOwner.f6010L == 0) {
                    processLifecycleOwner.f6011M = true;
                    c0724w.e(EnumC0716n.ON_PAUSE);
                }
                if (processLifecycleOwner.f6009H == 0 && processLifecycleOwner.f6011M) {
                    c0724w.e(EnumC0716n.ON_STOP);
                    processLifecycleOwner.f6012Q = true;
                    return;
                }
                return;
            case 1:
                ((d4.h) this.f5993L).sendEmptyMessage(1);
                return;
            case 2:
                e.i iVar = (e.i) this.f5993L;
                G5.i.f("this$0", iVar);
                Runnable runnable = iVar.f7201L;
                if (runnable != null) {
                    runnable.run();
                    iVar.f7201L = null;
                    return;
                }
                return;
            case 3:
                e.m.d((e.m) this.f5993L);
                return;
            case 4:
                ((E4.b) this.f5993L).getClass();
                return;
            case 5:
                O3.y yVar = (O3.y) this.f5993L;
                ((i2.h) ((j2.c) yVar.f3287Q)).t(new C0036y(26, yVar));
                return;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                ((io.flutter.plugin.platform.u) this.f5993L).e(false);
                return;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                Sentry.f((File) this.f5993L);
                return;
            case 8:
                C1102a c1102a = (C1102a) this.f5993L;
                c1102a.f9044a0 = SystemClock.uptimeMillis();
                c1102a.f9045b0.set(false);
                return;
            case 9:
                r2.o oVar = ((FrameMetricsAggregator) ((LazyEvaluator) ((H0) this.f5993L).f11847H).a()).f5790a;
                ArrayList arrayList = (ArrayList) oVar.f12533c;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    WeakReference weakReference = (WeakReference) arrayList.get(size);
                    Activity activity = (Activity) weakReference.get();
                    if (weakReference.get() != null) {
                        activity.getWindow().removeOnFrameMetricsAvailableListener((WindowOnFrameMetricsAvailableListenerC0755d) oVar.f12534d);
                        arrayList.remove(size);
                    }
                }
                return;
            case 10:
                ((C1118i) this.f5993L).h(true);
                return;
            case 11:
                ((C1134w) this.f5993L).a(null, true);
                return;
            case 12:
                io.sentry.android.core.I i7 = (io.sentry.android.core.I) this.f5993L;
                if (i7 != null) {
                    ProcessLifecycleOwner.f6008b0.f6014Y.b(i7);
                    return;
                }
                return;
            case 13:
                C1113f0 c1113f0 = (C1113f0) this.f5993L;
                IScopes iScopes = c1113f0.f9119X;
                if (c1113f0.f9120Y) {
                    iScopes.endSession();
                }
                iScopes.getOptions().getReplayController().onAppSessionEnded();
                iScopes.getOptions().getContinuousProfiler().close(false);
                return;
            case 14:
                o0 o0Var = (o0) this.f5993L;
                AutoClosableReentrantLock autoClosableReentrantLock = o0Var.f9350k0;
                autoClosableReentrantLock.a();
                try {
                    o0Var.i(true);
                    autoClosableReentrantLock.close();
                    return;
                } catch (Throwable th) {
                    try {
                        autoClosableReentrantLock.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            case 15:
                final s0 s0Var = (s0) this.f5993L;
                synchronized (s0Var.f9404e) {
                    try {
                        if (s0Var.f9406g != null) {
                            s0Var.f9400a.r(SentryLevel.WARNING, "Timed out waiting for Perfetto profiling result.", new Object[0]);
                            s0Var.f9406g.accept(null);
                            s0Var.f9406g = new Consumer() { // from class: io.sentry.android.core.r0
                                @Override // java.util.function.Consumer
                                public final void accept(Object obj) {
                                    File file = (File) obj;
                                    s0 s0Var2 = s0.this;
                                    s0Var2.getClass();
                                    if (file != null && !file.delete()) {
                                        s0Var2.f9400a.r(SentryLevel.WARNING, "Failed to delete late Perfetto trace file %s", file.getPath());
                                    }
                                }
                            };
                            i6 = 1;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                if (i6 != 0 && (aVar = s0Var.f9408i) != null) {
                    aVar.a(io.sentry.profiling.c.NOT_RECORDED);
                    return;
                }
                return;
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                O3.s sVar = ((A0) this.f5993L).f8819h;
                while (true) {
                    z0 z0Var = (z0) sVar.f3260d;
                    if (z0Var != null) {
                        sVar.f3260d = z0Var.f9464c;
                        io.sentry.android.core.Q q6 = (io.sentry.android.core.Q) sVar.f3259c;
                        z0Var.f9464c = (z0) q6.f8967a;
                        q6.f8967a = z0Var;
                    } else {
                        sVar.f3261e = null;
                        sVar.f3257a = 0;
                        sVar.f3258b = 0;
                        return;
                    }
                }
            case 17:
                SystemEventsBreadcrumbsIntegration systemEventsBreadcrumbsIntegration = (SystemEventsBreadcrumbsIntegration) this.f5993L;
                systemEventsBreadcrumbsIntegration.c(systemEventsBreadcrumbsIntegration.f8990M);
                return;
            case 18:
                AnrProfilingIntegration anrProfilingIntegration = (AnrProfilingIntegration) this.f5993L;
                anrProfilingIntegration.getClass();
                anrProfilingIntegration.f9054X = SystemClock.uptimeMillis();
                return;
            case 19:
                ((io.sentry.internal.modules.e) this.f5993L).a();
                return;
            case 20:
                ((io.sentry.android.ndk.d) this.f5993L).f9477b.getClass();
                NativeScope.nativeClearAttachments();
                return;
            case 21:
                io.sentry.android.replay.capture.d dVar = (io.sentry.android.replay.capture.d) this.f5993L;
                ReplayCache replayCache = dVar.f9539i;
                if (replayCache != null) {
                    replayCache.close();
                }
                dVar.f9541l.set(0L);
                dVar.k(null);
                SentryId sentryId = SentryId.EMPTY_ID;
                G5.i.e("EMPTY_ID", sentryId);
                io.sentry.android.replay.capture.b bVar = dVar.f9543n;
                M5.d dVar2 = io.sentry.android.replay.capture.d.f9530v[3];
                bVar.getClass();
                G5.i.f("property", dVar2);
                Object andSet = bVar.f9523a.getAndSet(sentryId);
                if (!G5.i.a(andSet, sentryId)) {
                    io.sentry.android.replay.capture.a aVar2 = new io.sentry.android.replay.capture.a(andSet, sentryId, bVar.f9525c, i6);
                    io.sentry.android.replay.capture.d dVar3 = bVar.f9524b;
                    SentryOptions sentryOptions = dVar3.f9531a;
                    if (sentryOptions.getThreadChecker().c()) {
                        dVar3.f9535e.submit(new io.sentry.android.replay.util.i(new RunnableC0053p(16, aVar2), "CaptureStrategy.runInBackground"));
                        return;
                    }
                    try {
                        aVar2.invoke();
                        return;
                    } catch (Throwable th4) {
                        sentryOptions.getLogger().E(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th4);
                        return;
                    }
                }
                return;
            case 22:
                l3.q qVar = (l3.q) this.f5993L;
                ((Y0) qVar.f11527Q).a(((SentryOptions) qVar.f11524H).getShutdownTimeoutMillis());
                return;
            case 23:
                f0 f0Var = (f0) this.f5993L;
                ((Y0) f0Var.f13242Q).a(((SentryOptions) f0Var.f13239H).getShutdownTimeoutMillis());
                return;
            case 24:
                RateLimiter rateLimiter = (RateLimiter) this.f5993L;
                Iterator it = rateLimiter.f10342Q.iterator();
                while (it.hasNext()) {
                    ((io.sentry.transport.m) it.next()).onRateLimitChanged(rateLimiter);
                }
                return;
            case 25:
                ((C1699e) this.f5993L).a();
                return;
            case 26:
                ((CameraDevice) this.f5993L).close();
                return;
            case 27:
                RunnableC1764y runnableC1764y = (RunnableC1764y) this.f5993L;
                if (!runnableC1764y.f13413L) {
                    if (runnableC1764y.f13414M.f13424f.f13093X == EnumC1763x.REOPENING || runnableC1764y.f13414M.f13424f.f13093X == EnumC1763x.REOPENING_QUIRK) {
                        z3 = true;
                    }
                    AbstractC1394c.f(null, z3);
                    if (runnableC1764y.f13414M.c()) {
                        runnableC1764y.f13414M.f13424f.I(true);
                        return;
                    } else {
                        runnableC1764y.f13414M.f13424f.J(true);
                        return;
                    }
                }
                return;
            case 28:
                u.T t6 = (u.T) this.f5993L;
                synchronized (t6.f13149a) {
                    if (!t6.f13150b.isEmpty()) {
                        try {
                            t6.j(t6.f13150b);
                            return;
                        } finally {
                            t6.f13150b.clear();
                        }
                    }
                    return;
                }
            default:
                for (u.o0 o0Var2 : (LinkedHashSet) this.f5993L) {
                    o0Var2.getClass();
                    o0Var2.c(o0Var2);
                }
                return;
        }
    }

    public /* synthetic */ G(C1102a c1102a, f3.p pVar) {
        this.f5992H = 8;
        this.f5993L = c1102a;
    }

    public /* synthetic */ G(io.sentry.android.core.J j, io.sentry.android.core.I i6) {
        this.f5992H = 12;
        this.f5993L = i6;
    }
}
