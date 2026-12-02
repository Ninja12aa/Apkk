package io.sentry.android.replay.capture;

import B0.RunnableC0053p;
import O2.U7;
import U1.y;
import android.view.MotionEvent;
import io.sentry.IScopes;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.android.replay.ReplayCache;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.protocol.SentryId;
import io.sentry.rrweb.RRWebOptionsEvent;
import io.sentry.transport.ICurrentDateProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.functions.Function1;
import t5.AbstractC1729h;
import t5.AbstractC1731j;
import t5.AbstractC1735n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class d implements CaptureStrategy {

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ M5.d[] f9530v = {new G5.k("recorderConfig", "getRecorderConfig$sentry_android_replay_release()Lio/sentry/android/replay/ScreenshotRecorderConfig;"), new G5.k("segmentTimestamp", "getSegmentTimestamp()Ljava/util/Date;"), new G5.k("screenAtStart", "getScreenAtStart()Ljava/lang/String;"), new G5.k("currentReplayId", "getCurrentReplayId()Lio/sentry/protocol/SentryId;"), new G5.k("currentSegment", "getCurrentSegment()I"), new G5.k("replayType", "getReplayType()Lio/sentry/SentryReplayEvent$ReplayType;"), new G5.k("isFlushed", "isFlushed()Z")};

    /* renamed from: a, reason: collision with root package name */
    public final SentryOptions f9531a;

    /* renamed from: b, reason: collision with root package name */
    public final IScopes f9532b;

    /* renamed from: c, reason: collision with root package name */
    public final ICurrentDateProvider f9533c;

    /* renamed from: d, reason: collision with root package name */
    public final ScheduledExecutorService f9534d;

    /* renamed from: e, reason: collision with root package name */
    public final ScheduledExecutorService f9535e;

    /* renamed from: f, reason: collision with root package name */
    public final Function1 f9536f;

    /* renamed from: g, reason: collision with root package name */
    public final io.sentry.android.replay.gestures.b f9537g;

    /* renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f9538h;

    /* renamed from: i, reason: collision with root package name */
    public ReplayCache f9539i;
    public final b j;

    /* renamed from: k, reason: collision with root package name */
    public final b f9540k;

    /* renamed from: l, reason: collision with root package name */
    public final AtomicLong f9541l;

    /* renamed from: m, reason: collision with root package name */
    public final b f9542m;

    /* renamed from: n, reason: collision with root package name */
    public final b f9543n;

    /* renamed from: o, reason: collision with root package name */
    public final b f9544o;

    /* renamed from: p, reason: collision with root package name */
    public final b f9545p;

    /* renamed from: q, reason: collision with root package name */
    public final b f9546q;

    /* renamed from: r, reason: collision with root package name */
    public final ConcurrentLinkedDeque f9547r;

    /* renamed from: s, reason: collision with root package name */
    public final Object f9548s;

    /* renamed from: t, reason: collision with root package name */
    public final LinkedHashSet f9549t;

    /* renamed from: u, reason: collision with root package name */
    public final LinkedHashSet f9550u;

    public d(SentryOptions sentryOptions, IScopes iScopes, ICurrentDateProvider iCurrentDateProvider, ScheduledExecutorService scheduledExecutorService, ScheduledExecutorService scheduledExecutorService2, Function1 function1) {
        G5.i.f(RRWebOptionsEvent.EVENT_TAG, sentryOptions);
        G5.i.f("dateProvider", iCurrentDateProvider);
        G5.i.f("replayExecutor", scheduledExecutorService);
        G5.i.f("persistingExecutor", scheduledExecutorService2);
        this.f9531a = sentryOptions;
        this.f9532b = iScopes;
        this.f9533c = iCurrentDateProvider;
        this.f9534d = scheduledExecutorService;
        this.f9535e = scheduledExecutorService2;
        this.f9536f = function1;
        this.f9537g = new io.sentry.android.replay.gestures.b(iCurrentDateProvider);
        this.f9538h = new AtomicBoolean(false);
        this.j = new b(this, this, 4);
        this.f9540k = new b(this, this, 5);
        this.f9541l = new AtomicLong();
        this.f9542m = new b(this, this, 6);
        this.f9543n = new b(SentryId.EMPTY_ID, this, this);
        this.f9544o = new b(this, this, 1);
        this.f9545p = new b(this, this, 2);
        this.f9546q = new b(this, this, 3);
        this.f9547r = new ConcurrentLinkedDeque();
        this.f9548s = new Object();
        this.f9549t = new LinkedHashSet();
        this.f9550u = new LinkedHashSet();
    }

    public static l l(d dVar, long j, Date date, SentryId sentryId, int i6, int i7, int i8, int i9, int i10) {
        List x6;
        List x7;
        b bVar = dVar.f9545p;
        M5.d[] dVarArr = f9530v;
        M5.d dVar2 = dVarArr[5];
        bVar.getClass();
        G5.i.f("property", dVar2);
        SentryReplayEvent.ReplayType replayType = (SentryReplayEvent.ReplayType) bVar.f9523a.get();
        ReplayCache replayCache = dVar.f9539i;
        b bVar2 = dVar.f9542m;
        M5.d dVar3 = dVarArr[2];
        bVar2.getClass();
        G5.i.f("property", dVar3);
        String str = (String) bVar2.f9523a.get();
        ConcurrentLinkedDeque concurrentLinkedDeque = dVar.f9547r;
        G5.i.f("replayId", sentryId);
        G5.i.f("replayType", replayType);
        G5.i.f("events", concurrentLinkedDeque);
        synchronized (dVar.f9548s) {
            x6 = AbstractC1729h.x(dVar.f9549t);
            x7 = AbstractC1729h.x(dVar.f9550u);
            dVar.f9549t.clear();
            dVar.f9550u.clear();
        }
        return i.a(dVar.f9532b, dVar.f9531a, j, date, sentryId, i6, i7, i8, replayType, replayCache, i9, i10, str, null, concurrentLinkedDeque, x6, x7);
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void a(int i6) {
        M5.d dVar = f9530v[4];
        Integer valueOf = Integer.valueOf(i6);
        b bVar = this.f9544o;
        bVar.getClass();
        G5.i.f("property", dVar);
        Object andSet = bVar.f9523a.getAndSet(valueOf);
        if (!G5.i.a(andSet, valueOf)) {
            c cVar = new c(andSet, valueOf, bVar.f9525c, 0);
            d dVar2 = bVar.f9524b;
            SentryOptions sentryOptions = dVar2.f9531a;
            if (sentryOptions.getThreadChecker().c()) {
                dVar2.f9535e.submit(new io.sentry.android.replay.util.i(new RunnableC0053p(17, cVar), "CaptureStrategy.runInBackground"));
                return;
            }
            try {
                cVar.invoke();
            } catch (Throwable th) {
                sentryOptions.getLogger().E(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
            }
        }
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final File c() {
        ReplayCache replayCache = this.f9539i;
        if (replayCache != null) {
            return replayCache.c();
        }
        return null;
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final int d() {
        M5.d dVar = f9530v[4];
        b bVar = this.f9544o;
        bVar.getClass();
        G5.i.f("property", dVar);
        return ((Number) bVar.f9523a.get()).intValue();
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final SentryId f() {
        M5.d dVar = f9530v[3];
        b bVar = this.f9543n;
        bVar.getClass();
        G5.i.f("property", dVar);
        return (SentryId) bVar.f9523a.get();
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public void h(int i6, SentryId sentryId, SentryReplayEvent.ReplayType replayType) {
        ReplayCache replayCache;
        G5.i.f("replayId", sentryId);
        Function1 function1 = this.f9536f;
        if (function1 == null || (replayCache = (ReplayCache) function1.invoke(sentryId)) == null) {
            replayCache = new ReplayCache(this.f9531a, sentryId);
        }
        this.f9539i = replayCache;
        M5.d[] dVarArr = f9530v;
        M5.d dVar = dVarArr[3];
        b bVar = this.f9543n;
        bVar.getClass();
        G5.i.f("property", dVar);
        Object andSet = bVar.f9523a.getAndSet(sentryId);
        if (!G5.i.a(andSet, sentryId)) {
            a aVar = new a(andSet, sentryId, bVar.f9525c, 0);
            d dVar2 = bVar.f9524b;
            SentryOptions sentryOptions = dVar2.f9531a;
            if (sentryOptions.getThreadChecker().c()) {
                dVar2.f9535e.submit(new io.sentry.android.replay.util.i(new RunnableC0053p(16, aVar), "CaptureStrategy.runInBackground"));
            } else {
                try {
                    aVar.invoke();
                } catch (Throwable th) {
                    sentryOptions.getLogger().E(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
                }
            }
        }
        a(i6);
        if (replayType == null) {
            if (this instanceof p) {
                replayType = SentryReplayEvent.ReplayType.SESSION;
            } else {
                replayType = SentryReplayEvent.ReplayType.BUFFER;
            }
        }
        G5.i.f("<set-?>", replayType);
        M5.d dVar3 = dVarArr[5];
        b bVar2 = this.f9545p;
        bVar2.getClass();
        G5.i.f("property", dVar3);
        Object andSet2 = bVar2.f9523a.getAndSet(replayType);
        if (!G5.i.a(andSet2, replayType)) {
            c cVar = new c(andSet2, replayType, bVar2.f9525c, 1);
            d dVar4 = bVar2.f9524b;
            SentryOptions sentryOptions2 = dVar4.f9531a;
            if (sentryOptions2.getThreadChecker().c()) {
                dVar4.f9535e.submit(new io.sentry.android.replay.util.i(new RunnableC0053p(18, cVar), "CaptureStrategy.runInBackground"));
            } else {
                try {
                    cVar.invoke();
                } catch (Throwable th2) {
                    sentryOptions2.getLogger().E(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th2);
                }
            }
        }
        k(new Date());
        this.f9541l.set(this.f9533c.b());
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void j() {
        M5.d dVar = f9530v[6];
        Boolean bool = Boolean.TRUE;
        b bVar = this.f9546q;
        bVar.getClass();
        G5.i.f("property", dVar);
        Object andSet = bVar.f9523a.getAndSet(bool);
        if (!G5.i.a(andSet, bool)) {
            c cVar = new c(andSet, bool, bVar.f9525c, 2);
            d dVar2 = bVar.f9524b;
            SentryOptions sentryOptions = dVar2.f9531a;
            if (sentryOptions.getThreadChecker().c()) {
                dVar2.f9535e.submit(new io.sentry.android.replay.util.i(new RunnableC0053p(19, cVar), "CaptureStrategy.runInBackground"));
                return;
            }
            try {
                cVar.invoke();
            } catch (Throwable th) {
                sentryOptions.getLogger().E(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
            }
        }
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void k(Date date) {
        M5.d dVar = f9530v[1];
        b bVar = this.f9540k;
        bVar.getClass();
        G5.i.f("property", dVar);
        Object andSet = bVar.f9523a.getAndSet(date);
        if (!G5.i.a(andSet, date)) {
            a aVar = new a(andSet, date, bVar.f9525c, 2);
            d dVar2 = bVar.f9524b;
            SentryOptions sentryOptions = dVar2.f9531a;
            if (sentryOptions.getThreadChecker().c()) {
                dVar2.f9535e.submit(new io.sentry.android.replay.util.i(new RunnableC0053p(21, aVar), "CaptureStrategy.runInBackground"));
                return;
            }
            try {
                aVar.invoke();
            } catch (Throwable th) {
                sentryOptions.getLogger().E(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
            }
        }
    }

    public final ScreenshotRecorderConfig m() {
        M5.d dVar = f9530v[0];
        b bVar = this.j;
        bVar.getClass();
        G5.i.f("property", dVar);
        return (ScreenshotRecorderConfig) bVar.f9523a.get();
    }

    public final void n(ScreenshotRecorderConfig screenshotRecorderConfig) {
        M5.d dVar = f9530v[0];
        b bVar = this.j;
        bVar.getClass();
        G5.i.f("property", dVar);
        Object andSet = bVar.f9523a.getAndSet(screenshotRecorderConfig);
        if (!G5.i.a(andSet, screenshotRecorderConfig)) {
            a aVar = new a(andSet, screenshotRecorderConfig, bVar.f9525c, 1);
            d dVar2 = bVar.f9524b;
            SentryOptions sentryOptions = dVar2.f9531a;
            if (sentryOptions.getThreadChecker().c()) {
                dVar2.f9535e.submit(new io.sentry.android.replay.util.i(new RunnableC0053p(20, aVar), "CaptureStrategy.runInBackground"));
                return;
            }
            try {
                aVar.invoke();
            } catch (Throwable th) {
                sentryOptions.getLogger().E(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        if (r6 != 6) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0076, code lost:
    
        if ((r12 + 50) > r10) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v6, types: [io.sentry.rrweb.i, java.lang.Object] */
    @Override // io.sentry.android.replay.capture.CaptureStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onTouchEvent(MotionEvent motionEvent) {
        long j;
        G5.i.f("event", motionEvent);
        ScreenshotRecorderConfig m6 = m();
        if (m6 != null) {
            io.sentry.android.replay.gestures.b bVar = this.f9537g;
            ICurrentDateProvider iCurrentDateProvider = bVar.f9607a;
            LinkedHashMap linkedHashMap = bVar.f9608b;
            int actionMasked = motionEvent.getActionMasked();
            List list = null;
            list = null;
            list = null;
            list = null;
            list = null;
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (actionMasked != 5) {
                            }
                        } else {
                            linkedHashMap.clear();
                            io.sentry.rrweb.g gVar = new io.sentry.rrweb.g();
                            gVar.setTimestamp(iCurrentDateProvider.b());
                            gVar.f10264Q = m6.getScaleFactorX() * motionEvent.getX();
                            gVar.f10265X = m6.getScaleFactorY() * motionEvent.getY();
                            gVar.f10263M = 0;
                            gVar.f10267Z = 0;
                            gVar.f10262L = io.sentry.rrweb.f.TouchCancel;
                            list = U7.a(gVar);
                        }
                    } else {
                        long b6 = iCurrentDateProvider.b();
                        long j6 = bVar.f9610d;
                        if (j6 != 0) {
                            j = 0;
                        } else {
                            j = 0;
                        }
                        bVar.f9610d = b6;
                        Set<Integer> keySet = linkedHashMap.keySet();
                        G5.i.e("<get-keys>(...)", keySet);
                        for (Integer num : keySet) {
                            G5.i.c(num);
                            int findPointerIndex = motionEvent.findPointerIndex(num.intValue());
                            if (findPointerIndex != -1) {
                                if (bVar.f9609c == j) {
                                    bVar.f9609c = b6;
                                }
                                Object obj = linkedHashMap.get(num);
                                G5.i.c(obj);
                                ?? obj2 = new Object();
                                obj2.f10271L = m6.getScaleFactorX() * motionEvent.getX(findPointerIndex);
                                obj2.f10272M = m6.getScaleFactorY() * motionEvent.getY(findPointerIndex);
                                obj2.f10270H = 0;
                                obj2.f10273Q = b6 - bVar.f9609c;
                                ((Collection) obj).add(obj2);
                            }
                        }
                        long j7 = b6 - bVar.f9609c;
                        if (j7 > 500) {
                            ArrayList arrayList = new ArrayList(linkedHashMap.size());
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                int intValue = ((Number) entry.getKey()).intValue();
                                ArrayList<io.sentry.rrweb.i> arrayList2 = (ArrayList) entry.getValue();
                                if (!arrayList2.isEmpty()) {
                                    io.sentry.rrweb.j jVar = new io.sentry.rrweb.j();
                                    jVar.setTimestamp(b6);
                                    ArrayList arrayList3 = new ArrayList(AbstractC1731j.f(arrayList2));
                                    for (io.sentry.rrweb.i iVar : arrayList2) {
                                        iVar.f10273Q -= j7;
                                        arrayList3.add(iVar);
                                    }
                                    jVar.f10276M = arrayList3;
                                    jVar.f10275L = intValue;
                                    arrayList.add(jVar);
                                    Object obj3 = linkedHashMap.get(Integer.valueOf(intValue));
                                    G5.i.c(obj3);
                                    ((ArrayList) obj3).clear();
                                }
                            }
                            bVar.f9609c = j;
                            list = arrayList;
                        }
                    }
                    if (list != null) {
                        AbstractC1735n.h(list, this.f9547r);
                        return;
                    }
                    return;
                }
                int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                int findPointerIndex2 = motionEvent.findPointerIndex(pointerId);
                if (findPointerIndex2 != -1) {
                    linkedHashMap.remove(Integer.valueOf(pointerId));
                    io.sentry.rrweb.g gVar2 = new io.sentry.rrweb.g();
                    gVar2.setTimestamp(iCurrentDateProvider.b());
                    gVar2.f10264Q = m6.getScaleFactorX() * motionEvent.getX(findPointerIndex2);
                    gVar2.f10265X = m6.getScaleFactorY() * motionEvent.getY(findPointerIndex2);
                    gVar2.f10263M = 0;
                    gVar2.f10267Z = pointerId;
                    gVar2.f10262L = io.sentry.rrweb.f.TouchEnd;
                    list = U7.a(gVar2);
                }
                if (list != null) {
                }
            }
            int pointerId2 = motionEvent.getPointerId(motionEvent.getActionIndex());
            int findPointerIndex3 = motionEvent.findPointerIndex(pointerId2);
            if (findPointerIndex3 != -1) {
                linkedHashMap.put(Integer.valueOf(pointerId2), new ArrayList(10));
                io.sentry.rrweb.g gVar3 = new io.sentry.rrweb.g();
                gVar3.setTimestamp(iCurrentDateProvider.b());
                gVar3.f10264Q = m6.getScaleFactorX() * motionEvent.getX(findPointerIndex3);
                gVar3.f10265X = m6.getScaleFactorY() * motionEvent.getY(findPointerIndex3);
                gVar3.f10263M = 0;
                gVar3.f10267Z = pointerId2;
                gVar3.f10262L = io.sentry.rrweb.f.TouchStart;
                list = U7.a(gVar3);
            }
            if (list != null) {
            }
        }
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void registerSegmentName(String str) {
        G5.i.f("segmentName", str);
        if (str.length() > 0) {
            synchronized (this.f9548s) {
                if (this.f9550u.size() < 100) {
                    this.f9550u.add(str);
                }
            }
        }
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void registerTraceId(SentryId sentryId) {
        G5.i.f("traceId", sentryId);
        if (!sentryId.equals(SentryId.EMPTY_ID)) {
            synchronized (this.f9548s) {
                if (this.f9549t.size() < 100) {
                    LinkedHashSet linkedHashSet = this.f9549t;
                    String sentryId2 = sentryId.toString();
                    G5.i.e("toString(...)", sentryId2);
                    linkedHashSet.add(sentryId2);
                }
            }
        }
    }

    @Override // io.sentry.android.replay.capture.CaptureStrategy
    public final void resume() {
        this.f9534d.submit(new io.sentry.android.replay.util.i(new y(this, 19, new Date()), "CaptureStrategy.resume"));
    }
}
