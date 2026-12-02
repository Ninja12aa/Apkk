package U1;

import B.n0;
import B.x0;
import H.D0;
import H.G0;
import H.T0;
import O2.R6;
import android.app.Activity;
import android.app.Application;
import android.app.job.JobParameters;
import android.content.Intent;
import android.graphics.Typeface;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Bundle;
import android.util.Log;
import android.util.Pair;
import android.view.Choreographer;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.libraries.barhopper.RecognitionOptions;
import e.C0914f;
import io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService;
import io.flutter.plugins.googlemaps.K0;
import io.flutter.plugins.googlemaps.t0;
import io.sentry.Breadcrumb;
import io.sentry.H0;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.ISentryExecutorService;
import io.sentry.ISpan;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.A0;
import io.sentry.android.core.ActivityLifecycleIntegration;
import io.sentry.android.core.E0;
import io.sentry.android.core.FeedbackShakeIntegration;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.anr.AnrProfilingIntegration;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.android.replay.util.ReplayExecutorService;
import io.sentry.ndk.NativeScope;
import io.sentry.protocol.User;
import io.sentry.w1;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import l5.C1386d;
import t1.C1696b;
import t1.C1697c;
import t1.C1699e;
import t1.EnumC1700f;
import u.C1737A;
import u.C1750j;
import u.InterfaceC1751k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class y implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f4418H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f4419L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f4420M;

    public /* synthetic */ y(ActivityLifecycleIntegration activityLifecycleIntegration, ISpan iSpan, ISpan iSpan2) {
        this.f4418H = 8;
        this.f4419L = iSpan;
        this.f4420M = iSpan2;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0154 A[Catch: all -> 0x012e, TryCatch #6 {all -> 0x012e, blocks: (B:46:0x00f2, B:49:0x0102, B:51:0x0109, B:57:0x0119, B:59:0x0121, B:61:0x0150, B:63:0x0154, B:64:0x0156, B:67:0x0168, B:70:0x0174, B:73:0x0180, B:75:0x0189, B:78:0x019c, B:79:0x019e, B:82:0x0197, B:83:0x017d, B:84:0x0171, B:85:0x0165, B:86:0x0132, B:88:0x0136), top: B:45:0x00f2 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0189 A[Catch: all -> 0x012e, TryCatch #6 {all -> 0x012e, blocks: (B:46:0x00f2, B:49:0x0102, B:51:0x0109, B:57:0x0119, B:59:0x0121, B:61:0x0150, B:63:0x0154, B:64:0x0156, B:67:0x0168, B:70:0x0174, B:73:0x0180, B:75:0x0189, B:78:0x019c, B:79:0x019e, B:82:0x0197, B:83:0x017d, B:84:0x0171, B:85:0x0165, B:86:0x0132, B:88:0x0136), top: B:45:0x00f2 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x019c A[Catch: all -> 0x012e, TryCatch #6 {all -> 0x012e, blocks: (B:46:0x00f2, B:49:0x0102, B:51:0x0109, B:57:0x0119, B:59:0x0121, B:61:0x0150, B:63:0x0154, B:64:0x0156, B:67:0x0168, B:70:0x0174, B:73:0x0180, B:75:0x0189, B:78:0x019c, B:79:0x019e, B:82:0x0197, B:83:0x017d, B:84:0x0171, B:85:0x0165, B:86:0x0132, B:88:0x0136), top: B:45:0x00f2 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0197 A[Catch: all -> 0x012e, TryCatch #6 {all -> 0x012e, blocks: (B:46:0x00f2, B:49:0x0102, B:51:0x0109, B:57:0x0119, B:59:0x0121, B:61:0x0150, B:63:0x0154, B:64:0x0156, B:67:0x0168, B:70:0x0174, B:73:0x0180, B:75:0x0189, B:78:0x019c, B:79:0x019e, B:82:0x0197, B:83:0x017d, B:84:0x0171, B:85:0x0165, B:86:0x0132, B:88:0x0136), top: B:45:0x00f2 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x017d A[Catch: all -> 0x012e, TryCatch #6 {all -> 0x012e, blocks: (B:46:0x00f2, B:49:0x0102, B:51:0x0109, B:57:0x0119, B:59:0x0121, B:61:0x0150, B:63:0x0154, B:64:0x0156, B:67:0x0168, B:70:0x0174, B:73:0x0180, B:75:0x0189, B:78:0x019c, B:79:0x019e, B:82:0x0197, B:83:0x017d, B:84:0x0171, B:85:0x0165, B:86:0x0132, B:88:0x0136), top: B:45:0x00f2 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0171 A[Catch: all -> 0x012e, TryCatch #6 {all -> 0x012e, blocks: (B:46:0x00f2, B:49:0x0102, B:51:0x0109, B:57:0x0119, B:59:0x0121, B:61:0x0150, B:63:0x0154, B:64:0x0156, B:67:0x0168, B:70:0x0174, B:73:0x0180, B:75:0x0189, B:78:0x019c, B:79:0x019e, B:82:0x0197, B:83:0x017d, B:84:0x0171, B:85:0x0165, B:86:0x0132, B:88:0x0136), top: B:45:0x00f2 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0165 A[Catch: all -> 0x012e, TryCatch #6 {all -> 0x012e, blocks: (B:46:0x00f2, B:49:0x0102, B:51:0x0109, B:57:0x0119, B:59:0x0121, B:61:0x0150, B:63:0x0154, B:64:0x0156, B:67:0x0168, B:70:0x0174, B:73:0x0180, B:75:0x0189, B:78:0x019c, B:79:0x019e, B:82:0x0197, B:83:0x017d, B:84:0x0171, B:85:0x0165, B:86:0x0132, B:88:0x0136), top: B:45:0x00f2 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        E0 e02;
        String str;
        String str2;
        String str3;
        String str4;
        boolean z3;
        String str5;
        Date date;
        Date date2;
        boolean z4;
        boolean z6 = false;
        switch (this.f4418H) {
            case 0:
                z zVar = (z) this.f4419L;
                Bundle bundle = (Bundle) this.f4420M;
                if (!R1.a.b(z.class)) {
                    try {
                        G5.i.f("this$0", zVar);
                        G5.i.f("$bundle", bundle);
                        zVar.f4423b.J("fb_mobile_login_heartbeat", bundle);
                        return;
                    } catch (Throwable th) {
                        R1.a.a(th, z.class);
                        return;
                    }
                }
                return;
            case 1:
                D.c cVar = (D.c) this.f4419L;
                n0 n0Var = (n0) this.f4420M;
                HashSet hashSet = new HashSet();
                if (cVar != null) {
                    hashSet.addAll(cVar.f734a);
                }
                ((x0) n0Var.f278g).getClass();
                return;
            case 2:
                B0.H h6 = (B0.H) this.f4419L;
                e.w wVar = (e.w) this.f4420M;
                int i6 = e.l.f7214k0;
                h6.f6331H.a(new C0914f(wVar, h6));
                return;
            case 3:
                ((E4.b) this.f4419L).c((Typeface) this.f4420M);
                return;
            case 4:
                JobInfoSchedulerService jobInfoSchedulerService = (JobInfoSchedulerService) this.f4419L;
                JobParameters jobParameters = (JobParameters) this.f4420M;
                int i7 = JobInfoSchedulerService.f6478H;
                jobInfoSchedulerService.jobFinished(jobParameters, false);
                return;
            case 5:
                K0 k02 = (K0) this.f4419L;
                t0 t0Var = (t0) this.f4420M;
                e3.m mVar = (e3.m) k02.f8055f;
                V0.a aVar = (V0.a) mVar.f7338Q;
                String str6 = (String) mVar.f7337M;
                Long valueOf = Long.valueOf(k02.f8052c);
                String str7 = "dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.getTileOverlayTile" + ((String) aVar.f4559M);
                new O3.y(aVar.f4558L, str7, (Object) io.flutter.plugins.googlemaps.D.f8017d, (Object) null).H(new ArrayList(Arrays.asList(str6, t0Var, valueOf)), new A.h(k02, 17, str7));
                return;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                ((ISentryExecutorService) this.f4420M).a(((H0) this.f4419L).getOptions().getShutdownTimeoutMillis());
                return;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                ((IScopes) this.f4419L).flush(((SentryOptions) this.f4420M).getFlushTimeoutMillis());
                return;
            case 8:
                ActivityLifecycleIntegration.c((ISpan) this.f4419L, (ISpan) this.f4420M);
                return;
            case 9:
                ((io.sentry.android.core.J) this.f4419L).b((ILogger) this.f4420M);
                return;
            case 10:
                FeedbackShakeIntegration feedbackShakeIntegration = (FeedbackShakeIntegration) this.f4419L;
                SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f4420M;
                A0 a02 = feedbackShakeIntegration.f8906L;
                Application application = feedbackShakeIntegration.f8905H;
                ILogger logger = sentryAndroidOptions.getLogger();
                synchronized (a02) {
                    a02.f8817f = logger;
                    a02.b(application);
                }
                return;
            case 11:
                FeedbackShakeIntegration feedbackShakeIntegration2 = (FeedbackShakeIntegration) this.f4419L;
                Activity activity = (Activity) this.f4420M;
                if (feedbackShakeIntegration2.f8908Q && !feedbackShakeIntegration2.a(activity) && !activity.isFinishing() && !activity.isDestroyed()) {
                    try {
                        feedbackShakeIntegration2.f8911Z.getClass();
                        E0 e03 = new E0(activity, null, null);
                        try {
                            e03.show();
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            e02 = e03;
                            if (e02 != null) {
                                feedbackShakeIntegration2.b(e02);
                            }
                            feedbackShakeIntegration2.f8907M.getLogger().E(SentryLevel.ERROR, "Failed to show feedback dialog on shake.", th);
                            return;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        e02 = null;
                    }
                } else {
                    return;
                }
                break;
            case 12:
                E0 e04 = (E0) this.f4419L;
                Activity activity2 = (Activity) this.f4420M;
                e04.getClass();
                if (!activity2.isFinishing() && !activity2.isDestroyed()) {
                    e04.show();
                    return;
                }
                return;
            case 13:
                AnrProfilingIntegration anrProfilingIntegration = (AnrProfilingIntegration) this.f4419L;
                io.sentry.android.core.anr.d dVar = (io.sentry.android.core.anr.d) this.f4420M;
                anrProfilingIntegration.getClass();
                if (dVar != null) {
                    try {
                        dVar.close();
                        return;
                    } catch (IOException unused) {
                        anrProfilingIntegration.f9058b0.r(SentryLevel.WARNING, "Failed to close AnrProfileManager", new Object[0]);
                        return;
                    }
                }
                return;
            case 14:
                SentryFrameMetricsCollector sentryFrameMetricsCollector = (SentryFrameMetricsCollector) this.f4419L;
                ILogger iLogger = (ILogger) this.f4420M;
                int i8 = SentryFrameMetricsCollector.f9229k0;
                try {
                    sentryFrameMetricsCollector.f9240d0 = Choreographer.getInstance();
                } catch (Throwable th4) {
                    iLogger.E(SentryLevel.ERROR, "Error retrieving Choreographer instance. Slow and frozen frames will not be reported.", th4);
                }
                try {
                    sentryFrameMetricsCollector.f9241e0 = Choreographer.class.getDeclaredField("mLastFrameTimeNanos");
                    sentryFrameMetricsCollector.f9241e0.setAccessible(true);
                    return;
                } catch (NoSuchFieldException e5) {
                    iLogger.E(SentryLevel.ERROR, "Unable to get the frame timestamp from the choreographer: ", e5);
                    return;
                }
            case 15:
                io.sentry.android.ndk.d dVar2 = (io.sentry.android.ndk.d) this.f4419L;
                w1 w1Var = (w1) this.f4420M;
                NativeScope nativeScope = dVar2.f9477b;
                String sentryId = w1Var.f10461H.toString();
                String a6 = w1Var.f10462L.a();
                nativeScope.getClass();
                NativeScope.nativeSetTrace(sentryId, a6);
                return;
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                io.sentry.android.ndk.d dVar3 = (io.sentry.android.ndk.d) this.f4419L;
                Breadcrumb breadcrumb = (Breadcrumb) this.f4420M;
                SentryOptions sentryOptions = dVar3.f9476a;
                if (breadcrumb.getLevel() != null) {
                    str = breadcrumb.getLevel().name().toLowerCase(Locale.ROOT);
                } else {
                    str = null;
                }
                String c6 = R6.c(breadcrumb.getTimestamp());
                try {
                    Map<String, Object> data = breadcrumb.getData();
                    if (!data.isEmpty()) {
                        str3 = sentryOptions.getSerializer().e(data);
                    } else {
                        str3 = null;
                    }
                    str2 = str3;
                } catch (Throwable th5) {
                    sentryOptions.getLogger().C(SentryLevel.ERROR, th5, "Breadcrumb data is not serializable.", new Object[0]);
                    str2 = null;
                }
                NativeScope nativeScope2 = dVar3.f9477b;
                String message = breadcrumb.getMessage();
                String category = breadcrumb.getCategory();
                String type = breadcrumb.getType();
                nativeScope2.getClass();
                NativeScope.nativeAddBreadcrumb(str, message, category, type, c6, str2);
                return;
            case 17:
                io.sentry.android.ndk.d dVar4 = (io.sentry.android.ndk.d) this.f4419L;
                User user = (User) this.f4420M;
                NativeScope nativeScope3 = dVar4.f9477b;
                if (user == null) {
                    nativeScope3.getClass();
                    NativeScope.nativeRemoveUser();
                    return;
                }
                String id = user.getId();
                String email = user.getEmail();
                String ipAddress = user.getIpAddress();
                String username = user.getUsername();
                nativeScope3.getClass();
                NativeScope.nativeSetUser(id, email, ipAddress, username);
                return;
            case 18:
                ReplayIntegration.t((ReplayIntegration) this.f4419L, (CountDownLatch) this.f4420M);
                return;
            case 19:
                ((io.sentry.android.replay.capture.d) this.f4419L).k((Date) this.f4420M);
                return;
            case 20:
                File file = (File) this.f4419L;
                io.sentry.android.replay.capture.g gVar = (io.sentry.android.replay.capture.g) this.f4420M;
                io.sentry.util.a.g(file);
                gVar.a(-1);
                return;
            case 21:
                io.sentry.android.replay.m mVar2 = (io.sentry.android.replay.m) this.f4419L;
                SentryOptions sentryOptions2 = (SentryOptions) this.f4420M;
                try {
                    mVar2.run();
                    return;
                } catch (Throwable th6) {
                    sentryOptions2.getLogger().E(SentryLevel.ERROR, "Failed to execute task ReplayIntegration.finalize_previous_replay", th6);
                    return;
                }
            case 22:
                Runnable runnable = (Runnable) this.f4419L;
                ReplayExecutorService replayExecutorService = (ReplayExecutorService) this.f4420M;
                try {
                    runnable.run();
                    return;
                } catch (Throwable th7) {
                    ILogger logger2 = replayExecutorService.f9711L.getLogger();
                    SentryLevel sentryLevel = SentryLevel.ERROR;
                    StringBuilder sb = new StringBuilder("Failed to execute task ");
                    if (runnable instanceof io.sentry.android.replay.util.i) {
                        str4 = ((io.sentry.android.replay.util.i) runnable).f9731H;
                    } else {
                        str4 = "";
                    }
                    sb.append(str4);
                    logger2.E(sentryLevel, sb.toString(), th7);
                    return;
                }
            case 23:
                io.sentry.flutter.c cVar2 = (io.sentry.flutter.c) this.f4419L;
                ScreenshotRecorderConfig screenshotRecorderConfig = (ScreenshotRecorderConfig) this.f4420M;
                try {
                    cVar2.f9905H.replayConfigChanged(screenshotRecorderConfig.getRecordingWidth(), screenshotRecorderConfig.getRecordingHeight(), screenshotRecorderConfig.getFrameRate());
                    return;
                } catch (Exception e6) {
                    Log.w("Sentry", "Failed to propagate configuration change to Flutter", e6);
                    return;
                }
            case 24:
                String str8 = (String) this.f4419L;
                b3.j jVar = (b3.j) this.f4420M;
                HashMap hashMap = C1386d.f11550M;
                try {
                    try {
                        t3.f.e(str8).b();
                    } catch (IllegalStateException unused2) {
                    }
                    jVar.b(null);
                    return;
                } catch (Exception e7) {
                    jVar.a(e7);
                    return;
                }
            case 25:
                FlutterFirebaseMessagingBackgroundService.f7997b0.a((Intent) this.f4419L, (CountDownLatch) this.f4420M);
                return;
            case 26:
                ArrayList arrayList = (ArrayList) this.f4419L;
                t1.C c7 = (t1.C) this.f4420M;
                G5.i.f("$requests", c7);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    t1.w wVar2 = (t1.w) pair.first;
                    Object obj = pair.second;
                    G5.i.e("pair.second", obj);
                    wVar2.a((t1.D) obj);
                }
                Iterator it2 = c7.f12891Q.iterator();
                while (it2.hasNext()) {
                    C1697c c1697c = (C1697c) it2.next();
                    O3.s sVar = c1697c.f12933a;
                    C1696b c1696b = c1697c.f12934b;
                    AtomicBoolean atomicBoolean = c1697c.f12935c;
                    Collection collection = c1697c.f12936d;
                    Collection collection2 = c1697c.f12937e;
                    Collection collection3 = c1697c.f12938f;
                    AtomicBoolean atomicBoolean2 = c1697c.f12939g.f12945d;
                    String str9 = (String) sVar.f3260d;
                    int i9 = sVar.f3257a;
                    Long l4 = (Long) sVar.f3259c;
                    String str10 = (String) sVar.f3261e;
                    try {
                        N2.u uVar = C1699e.f12940f;
                        if (uVar.d().f12944c != null) {
                            try {
                                C1696b c1696b2 = uVar.d().f12944c;
                                if (c1696b2 != null) {
                                    str5 = c1696b2.f12930b0;
                                } else {
                                    str5 = null;
                                }
                                if (str5 == c1696b.f12930b0) {
                                    if (!atomicBoolean.get() && str9 == null && i9 == 0) {
                                        atomicBoolean2.set(z6);
                                        z4 = z6;
                                    } else {
                                        Date date3 = c1696b.f12922H;
                                        if (sVar.f3257a != 0) {
                                            date3 = new Date(sVar.f3257a * 1000);
                                        } else if (sVar.f3258b != 0) {
                                            date = new Date((sVar.f3258b * 1000) + new Date().getTime());
                                            l4 = l4;
                                            if (str9 == null) {
                                                str9 = c1696b.f12926X;
                                            }
                                            String str11 = str9;
                                            String str12 = c1696b.f12929a0;
                                            String str13 = c1696b.f12930b0;
                                            if (!atomicBoolean.get()) {
                                                collection = c1696b.f12923L;
                                            }
                                            Collection collection4 = collection;
                                            if (!atomicBoolean.get()) {
                                                collection2 = c1696b.f12924M;
                                            }
                                            Collection collection5 = collection2;
                                            if (!atomicBoolean.get()) {
                                                collection3 = c1696b.f12925Q;
                                            }
                                            Collection collection6 = collection3;
                                            EnumC1700f enumC1700f = c1696b.f12927Y;
                                            Date date4 = new Date();
                                            if (l4 == null) {
                                                date2 = new Date(l4.longValue() * 1000);
                                            } else {
                                                date2 = c1696b.f12931c0;
                                            }
                                            Date date5 = date2;
                                            if (str10 == null) {
                                                str10 = c1696b.f12932d0;
                                            }
                                            uVar.d().c(new C1696b(str11, str12, str13, collection4, collection5, collection6, enumC1700f, date, date4, date5, str10), true);
                                            atomicBoolean2.set(false);
                                            z4 = false;
                                        }
                                        date = date3;
                                        if (str9 == null) {
                                        }
                                        String str112 = str9;
                                        String str122 = c1696b.f12929a0;
                                        String str132 = c1696b.f12930b0;
                                        if (!atomicBoolean.get()) {
                                        }
                                        Collection collection42 = collection;
                                        if (!atomicBoolean.get()) {
                                        }
                                        Collection collection52 = collection2;
                                        if (!atomicBoolean.get()) {
                                        }
                                        Collection collection62 = collection3;
                                        EnumC1700f enumC1700f2 = c1696b.f12927Y;
                                        Date date42 = new Date();
                                        if (l4 == null) {
                                        }
                                        Date date52 = date2;
                                        if (str10 == null) {
                                        }
                                        uVar.d().c(new C1696b(str112, str122, str132, collection42, collection52, collection62, enumC1700f2, date, date42, date52, str10), true);
                                        atomicBoolean2.set(false);
                                        z4 = false;
                                    }
                                    z6 = z4;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                z3 = false;
                                atomicBoolean2.set(z3);
                                throw th;
                            }
                        }
                        z4 = z6;
                        atomicBoolean2.set(z4);
                        z6 = z4;
                    } catch (Throwable th9) {
                        th = th9;
                        z3 = z6;
                    }
                }
                return;
            case 27:
                C1750j c1750j = (C1750j) this.f4419L;
                TotalCaptureResult totalCaptureResult = (TotalCaptureResult) this.f4420M;
                HashSet hashSet2 = new HashSet();
                HashSet hashSet3 = (HashSet) c1750j.f13258b;
                Iterator it3 = hashSet3.iterator();
                while (it3.hasNext()) {
                    InterfaceC1751k interfaceC1751k = (InterfaceC1751k) it3.next();
                    if (interfaceC1751k.b(totalCaptureResult)) {
                        hashSet2.add(interfaceC1751k);
                    }
                }
                if (!hashSet2.isEmpty()) {
                    hashSet3.removeAll(hashSet2);
                    return;
                }
                return;
            case 28:
                C1737A c1737a = (C1737A) this.f4419L;
                String str14 = (String) this.f4420M;
                c1737a.u("Use case " + str14 + " INACTIVE", null);
                LinkedHashMap linkedHashMap = (LinkedHashMap) c1737a.f13089H.f9934M;
                if (linkedHashMap.containsKey(str14)) {
                    T0 t0 = (T0) linkedHashMap.get(str14);
                    t0.f1233f = false;
                    if (!t0.f1232e) {
                        linkedHashMap.remove(str14);
                    }
                }
                c1737a.K();
                return;
            default:
                ((D0) this.f4419L).a((G0) this.f4420M, H.E0.SESSION_ERROR_SURFACE_NEEDS_RESET);
                return;
        }
    }

    public /* synthetic */ y(Object obj, int i6, Object obj2) {
        this.f4418H = i6;
        this.f4419L = obj;
        this.f4420M = obj2;
    }
}
