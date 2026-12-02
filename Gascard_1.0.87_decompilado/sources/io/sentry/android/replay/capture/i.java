package io.sentry.android.replay.capture;

import N2.s;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import io.sentry.Breadcrumb;
import io.sentry.IScopes;
import io.sentry.ReplayRecording;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.android.core.Z;
import io.sentry.android.replay.ReplayCache;
import io.sentry.protocol.SentryId;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.RRWebOptionsEvent;
import io.sentry.util.AutoClosableReentrantLock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import t5.AbstractC1729h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i {
    /* JADX WARN: Code restructure failed: missing block: B:138:0x01c8, code lost:
    
        G5.t.d("kotlin.collections.MutableCollection", r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x01ce, code lost:
    
        throw null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01f5 A[LOOP:2: B:117:0x0136->B:146:0x01f5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0203 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03ce A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0399  */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, kotlin.Lazy] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static l a(IScopes iScopes, SentryOptions sentryOptions, long j, Date date, SentryId sentryId, int i6, int i7, int i8, SentryReplayEvent.ReplayType replayType, ReplayCache replayCache, int i9, int i10, String str, List list, Deque deque, List list2, List list3) {
        AutoClosableReentrantLock autoClosableReentrantLock;
        Throwable th;
        ArrayList arrayList;
        int i11;
        L5.h hVar;
        ReplayCache replayCache2;
        int i12;
        Breadcrumb breadcrumb;
        io.sentry.android.replay.e eVar;
        Object obj;
        long j6;
        Object obj2;
        int i13;
        long j7;
        Bitmap decodeFile;
        AutoClosableReentrantLock autoClosableReentrantLock2;
        ArrayList arrayList2;
        List<Breadcrumb> list4;
        boolean z3;
        RRWebEvent a6;
        io.sentry.rrweb.b bVar;
        Object obj3;
        G5.i.f(RRWebOptionsEvent.EVENT_TAG, sentryOptions);
        G5.i.f("replayId", sentryId);
        G5.i.f("traceIds", list2);
        G5.i.f("segmentNames", list3);
        if (replayCache != null) {
            SentryOptions sentryOptions2 = replayCache.f9497H;
            long min = Math.min(j, 300000L);
            long time = date.getTime();
            File file = new File(replayCache.c(), i6 + ".mp4");
            AutoClosableReentrantLock autoClosableReentrantLock3 = replayCache.f9501X;
            ArrayList arrayList3 = replayCache.f9504a0;
            long j8 = 0;
            if (file.exists() && file.length() > 0) {
                file.delete();
            }
            autoClosableReentrantLock3.a();
            try {
                if (arrayList3.isEmpty()) {
                    try {
                        arrayList = new ArrayList();
                    } catch (Throwable th2) {
                        th = th2;
                        autoClosableReentrantLock = autoClosableReentrantLock3;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            s.a(autoClosableReentrantLock, th);
                            throw th3;
                        }
                    }
                } else {
                    arrayList = AbstractC1729h.y(arrayList3);
                }
                ArrayList arrayList4 = arrayList;
                s.a(autoClosableReentrantLock3, null);
                if (arrayList4.isEmpty()) {
                    sentryOptions2.getLogger().r(SentryLevel.DEBUG, "No captured frames, skipping generating a video segment", new Object[0]);
                    i11 = i9;
                } else {
                    AutoClosableReentrantLock autoClosableReentrantLock4 = autoClosableReentrantLock3;
                    i11 = i9;
                    io.sentry.android.replay.video.d dVar = new io.sentry.android.replay.video.d(sentryOptions2, new io.sentry.android.replay.video.a(file, i8, i7, i11, i10));
                    try {
                        MediaCodec mediaCodec = dVar.f9751d;
                        mediaCodec.configure((MediaFormat) dVar.f9752e.getValue(), (Surface) null, (MediaCrypto) null, 1);
                        dVar.f9755h = mediaCodec.createInputSurface();
                        mediaCodec.start();
                        dVar.a(false);
                        replayCache.f9502Y = dVar;
                        long j9 = 1000 / i11;
                        Object o6 = AbstractC1729h.o(arrayList4);
                        long j10 = time + min;
                        if (j10 <= Long.MIN_VALUE) {
                            hVar = L5.h.f1954Q;
                        } else {
                            hVar = new L5.h(time, j10 - 1);
                        }
                        G5.i.f("<this>", hVar);
                        boolean z4 = j9 > 0;
                        Long valueOf = Long.valueOf(j9);
                        if (z4) {
                            long j11 = hVar.f1947H;
                            long j12 = hVar.f1948L;
                            long j13 = hVar.f1949M > 0 ? j9 : -j9;
                            long j14 = new L5.f(j11, j12, j13).f1948L;
                            if ((j13 <= 0 || j11 > j14) && (j13 >= 0 || j14 > j11)) {
                                replayCache2 = replayCache;
                                i12 = 0;
                            } else {
                                long j15 = j11;
                                int i14 = 0;
                                while (true) {
                                    Iterator it = arrayList4.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            obj = o6;
                                            j6 = j15;
                                            break;
                                        }
                                        obj = o6;
                                        io.sentry.android.replay.l lVar = (io.sentry.android.replay.l) it.next();
                                        long j16 = j15 + j9;
                                        j6 = j15;
                                        long j17 = lVar.f9620b;
                                        if (j6 <= j17 && j17 <= j16) {
                                            obj2 = lVar;
                                            break;
                                        }
                                        if (j17 > j16) {
                                            break;
                                        }
                                        o6 = obj;
                                        j15 = j6;
                                    }
                                    obj2 = obj;
                                    io.sentry.android.replay.l lVar2 = (io.sentry.android.replay.l) obj2;
                                    if (lVar2 != null) {
                                        try {
                                            decodeFile = BitmapFactory.decodeFile(lVar2.f9619a.getAbsolutePath());
                                            replayCache2 = replayCache;
                                            i13 = i14;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            replayCache2 = replayCache;
                                            i13 = i14;
                                        }
                                        try {
                                            io.sentry.android.replay.video.d dVar2 = replayCache2.f9502Y;
                                            if (dVar2 != null) {
                                                G5.i.c(decodeFile);
                                                dVar2.b(decodeFile);
                                            }
                                            decodeFile.recycle();
                                            i13++;
                                            o6 = obj2;
                                            j7 = j9;
                                            autoClosableReentrantLock2 = autoClosableReentrantLock4;
                                            arrayList2 = arrayList4;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            j7 = j9;
                                            sentryOptions2.getLogger().E(SentryLevel.WARNING, "Unable to decode bitmap and encode it into a video, skipping frame", th);
                                            if (obj2 == null) {
                                            }
                                            if (j6 == j14) {
                                            }
                                        }
                                        if (j6 == j14) {
                                            i12 = i13;
                                            break;
                                        }
                                        autoClosableReentrantLock4 = autoClosableReentrantLock2;
                                        arrayList4 = arrayList2;
                                        i14 = i13;
                                        j9 = j7;
                                        j15 = j6 + j13;
                                    } else {
                                        replayCache2 = replayCache;
                                        i13 = i14;
                                        j7 = j9;
                                    }
                                    if (obj2 == null) {
                                        replayCache2.b(((io.sentry.android.replay.l) obj2).f9619a);
                                        autoClosableReentrantLock4.a();
                                        try {
                                            if ((arrayList3 instanceof H5.a) && !(arrayList3 instanceof H5.b)) {
                                                break;
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                        }
                                        try {
                                            arrayList3.remove(obj2);
                                            autoClosableReentrantLock2 = autoClosableReentrantLock4;
                                            s.a(autoClosableReentrantLock2, null);
                                            arrayList2 = arrayList4;
                                            arrayList2.remove(obj2);
                                            o6 = null;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            AutoClosableReentrantLock autoClosableReentrantLock5 = autoClosableReentrantLock4;
                                            Throwable th8 = th;
                                            try {
                                                throw th8;
                                            } catch (Throwable th9) {
                                                s.a(autoClosableReentrantLock5, th8);
                                                throw th9;
                                            }
                                        }
                                    } else {
                                        arrayList2 = arrayList4;
                                        autoClosableReentrantLock2 = autoClosableReentrantLock4;
                                        o6 = obj2;
                                    }
                                    if (j6 == j14) {
                                    }
                                }
                            }
                            if (i12 == 0) {
                                sentryOptions2.getLogger().r(SentryLevel.DEBUG, "Generated a video with no frames, not capturing a replay segment", new Object[0]);
                                io.sentry.android.replay.video.d dVar3 = replayCache2.f9502Y;
                                if (dVar3 != null) {
                                    dVar3.c();
                                }
                                replayCache2.f9502Y = null;
                                replayCache2.b(file);
                            } else {
                                io.sentry.android.replay.video.d dVar4 = replayCache2.f9502Y;
                                if (dVar4 != null) {
                                    dVar4.c();
                                }
                                io.sentry.android.replay.video.d dVar5 = replayCache2.f9502Y;
                                if (dVar5 != null) {
                                    io.sentry.android.replay.video.b bVar2 = dVar5.f9754g;
                                    if (bVar2.f9745e != 0) {
                                        j8 = TimeUnit.MILLISECONDS.convert(bVar2.f9746f + bVar2.f9741a, TimeUnit.MICROSECONDS);
                                    }
                                }
                                breadcrumb = null;
                                replayCache2.f9502Y = null;
                                replayCache2.q(j10);
                                eVar = new io.sentry.android.replay.e(file, i12, j8);
                                if (eVar != null) {
                                    File file2 = eVar.f9588a;
                                    int i15 = eVar.f9589b;
                                    long j18 = eVar.f9590c;
                                    if (list == null) {
                                        ?? obj4 = new Object();
                                        obj4.f11428H = t5.p.f13078H;
                                        if (iScopes != null) {
                                            iScopes.configureScope(new Z(8, (Object) obj4));
                                        }
                                        list4 = (List) obj4.f11428H;
                                    } else {
                                        list4 = list;
                                    }
                                    Date date2 = new Date(date.getTime() + j18);
                                    SentryReplayEvent sentryReplayEvent = new SentryReplayEvent();
                                    sentryReplayEvent.setEventId(sentryId);
                                    sentryReplayEvent.setReplayId(sentryId);
                                    sentryReplayEvent.setSegmentId(i6);
                                    sentryReplayEvent.setTimestamp(date2);
                                    sentryReplayEvent.setReplayStartTimestamp(date);
                                    sentryReplayEvent.setReplayType(replayType);
                                    sentryReplayEvent.setVideoFile(file2);
                                    sentryReplayEvent.setTraceIds(list2);
                                    sentryReplayEvent.setSegmentNames(list3);
                                    ArrayList arrayList5 = new ArrayList();
                                    io.sentry.rrweb.l lVar3 = new io.sentry.rrweb.l();
                                    lVar3.setTimestamp(date.getTime());
                                    lVar3.f10280L = i7;
                                    lVar3.f10281M = i8;
                                    arrayList5.add(lVar3);
                                    io.sentry.rrweb.p pVar = new io.sentry.rrweb.p();
                                    pVar.setTimestamp(date.getTime());
                                    pVar.f10293L = i6;
                                    pVar.f10295Q = j18;
                                    pVar.f10300b0 = i15;
                                    pVar.f10294M = file2.length();
                                    pVar.f10302d0 = i11;
                                    pVar.f10298Z = i7;
                                    pVar.f10299a0 = i8;
                                    pVar.f10303e0 = 0;
                                    pVar.f10304f0 = 0;
                                    arrayList5.add(pVar);
                                    LinkedList linkedList = new LinkedList();
                                    Breadcrumb breadcrumb2 = breadcrumb;
                                    for (Breadcrumb breadcrumb3 : list4) {
                                        if (breadcrumb2 != null && G5.i.a(breadcrumb2.getCategory(), "network.event")) {
                                            Map<String, Object> data = breadcrumb2.getData();
                                            G5.i.e("getData(...)", data);
                                            Object obj5 = data.get("action");
                                            if (obj5 == null) {
                                                obj5 = breadcrumb;
                                            }
                                            if (G5.i.a(obj5, "NETWORK_AVAILABLE") && G5.i.a(breadcrumb3.getCategory(), "network.event") && breadcrumb3.getData().containsKey("network_type") && breadcrumb3.getTimestamp().getTime() + 5000 >= date.getTime()) {
                                                z3 = true;
                                                if ((breadcrumb3.getTimestamp().getTime() < date.getTime() || z3) && breadcrumb3.getTimestamp().getTime() < date2.getTime() && (a6 = sentryOptions.getReplayController().getBreadcrumbConverter().a(breadcrumb3)) != null) {
                                                    arrayList5.add(a6);
                                                    bVar = !(a6 instanceof io.sentry.rrweb.b) ? (io.sentry.rrweb.b) a6 : breadcrumb;
                                                    if (G5.i.a(bVar == 0 ? bVar.f10254Q : breadcrumb, "navigation")) {
                                                        io.sentry.rrweb.b bVar3 = (io.sentry.rrweb.b) a6;
                                                        ConcurrentHashMap concurrentHashMap = bVar3.f10257Z;
                                                        if (concurrentHashMap == null || (obj3 = concurrentHashMap.get("to")) == null) {
                                                            obj3 = breadcrumb;
                                                        }
                                                        if (obj3 instanceof String) {
                                                            ConcurrentHashMap concurrentHashMap2 = bVar3.f10257Z;
                                                            G5.i.c(concurrentHashMap2);
                                                            V v6 = concurrentHashMap2.get("to");
                                                            G5.i.d("null cannot be cast to non-null type kotlin.String", v6);
                                                            linkedList.add((String) v6);
                                                        }
                                                    }
                                                }
                                                breadcrumb2 = breadcrumb3;
                                            }
                                        }
                                        z3 = false;
                                        if (breadcrumb3.getTimestamp().getTime() < date.getTime()) {
                                        }
                                        arrayList5.add(a6);
                                        if (!(a6 instanceof io.sentry.rrweb.b)) {
                                        }
                                        if (G5.i.a(bVar == 0 ? bVar.f10254Q : breadcrumb, "navigation")) {
                                        }
                                        breadcrumb2 = breadcrumb3;
                                    }
                                    if (str != null && !G5.i.a(AbstractC1729h.o(linkedList), str)) {
                                        linkedList.addFirst(str);
                                    }
                                    long time2 = date2.getTime();
                                    h hVar2 = new h(date, arrayList5);
                                    Iterator it2 = deque.iterator();
                                    G5.i.e("iterator(...)", it2);
                                    while (it2.hasNext()) {
                                        RRWebEvent rRWebEvent = (RRWebEvent) it2.next();
                                        if (rRWebEvent.getTimestamp() < time2) {
                                            hVar2.invoke(rRWebEvent);
                                            it2.remove();
                                        }
                                    }
                                    if (i6 == 0) {
                                        arrayList5.add(new RRWebOptionsEvent(sentryOptions));
                                    }
                                    ReplayRecording replayRecording = new ReplayRecording();
                                    replayRecording.setSegmentId(Integer.valueOf(i6));
                                    replayRecording.setPayload(AbstractC1729h.v(arrayList5, new A4.c(5)));
                                    sentryReplayEvent.setUrls(linkedList);
                                    return new j(sentryReplayEvent, replayRecording);
                                }
                            }
                        } else {
                            throw new IllegalArgumentException("Step must be positive, was: " + valueOf + '.');
                        }
                    } catch (Throwable th10) {
                        dVar.c();
                        throw th10;
                    }
                }
                breadcrumb = null;
                eVar = null;
                if (eVar != null) {
                }
            } catch (Throwable th11) {
                autoClosableReentrantLock = autoClosableReentrantLock3;
                th = th11;
            }
        }
        return k.f9567a;
    }
}
