package io.sentry.android.core;

import B.AbstractC0025m0;
import H.C0097r0;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.util.DisplayMetrics;
import io.sentry.Breadcrumb;
import io.sentry.C1174q;
import io.sentry.EventProcessor;
import io.sentry.Hint;
import io.sentry.ILogger;
import io.sentry.ProfileChunk;
import io.sentry.Sentry;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.cache.PersistingScopeObserver;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.Request;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.User;
import io.sentry.w1;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class M implements EventProcessor {

    /* renamed from: H, reason: collision with root package name */
    public final Context f8943H;

    /* renamed from: L, reason: collision with root package name */
    public final SentryAndroidOptions f8944L;

    /* renamed from: M, reason: collision with root package name */
    public final Q f8945M;

    /* renamed from: Q, reason: collision with root package name */
    public final io.flutter.plugins.googlemaps.r f8946Q;

    /* renamed from: X, reason: collision with root package name */
    public final PersistingScopeObserver f8947X;

    /* renamed from: Y, reason: collision with root package name */
    public final List f8948Y = Collections.singletonList(new K(this));

    public M(Context context, Q q6, SentryAndroidOptions sentryAndroidOptions) {
        Context applicationContext = context.getApplicationContext();
        this.f8943H = applicationContext != null ? applicationContext : context;
        this.f8944L = sentryAndroidOptions;
        this.f8945M = q6;
        this.f8947X = sentryAndroidOptions.findPersistingScopeObserver();
        this.f8946Q = new io.flutter.plugins.googlemaps.r(new C1174q(sentryAndroidOptions));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0811  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0913  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0c71  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0c81  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0bd4  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0803  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x0230 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0263  */
    /* JADX WARN: Type inference failed for: r0v111, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v150, types: [io.sentry.protocol.profiling.d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v163, types: [io.sentry.protocol.profiling.c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v196, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v200, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v271, types: [io.sentry.protocol.t, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v21, types: [java.lang.Object, io.sentry.protocol.k] */
    /* JADX WARN: Type inference failed for: r14v2, types: [io.sentry.protocol.Contexts] */
    /* JADX WARN: Type inference failed for: r15v11, types: [io.sentry.protocol.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15, types: [io.sentry.protocol.u] */
    /* JADX WARN: Type inference failed for: r15v16, types: [io.sentry.protocol.u, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v19, types: [io.sentry.protocol.u] */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v21 */
    /* JADX WARN: Type inference failed for: r16v22 */
    /* JADX WARN: Type inference failed for: r16v23 */
    /* JADX WARN: Type inference failed for: r16v24 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r1v39, types: [java.lang.Object, io.sentry.protocol.k] */
    /* JADX WARN: Type inference failed for: r1v9, types: [io.sentry.protocol.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v10, types: [io.sentry.protocol.DebugMeta, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v23, types: [io.sentry.protocol.profiling.c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v11, types: [io.sentry.protocol.Contexts] */
    /* JADX WARN: Type inference failed for: r42v0, types: [io.sentry.android.core.M] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r5v33, types: [io.sentry.protocol.r, java.lang.Object] */
    @Override // io.sentry.EventProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SentryEvent c(SentryEvent sentryEvent, Hint hint) {
        K k6;
        SentryAndroidOptions sentryAndroidOptions;
        int i6;
        Long l4;
        Long valueOf;
        String str;
        io.sentry.hints.b bVar;
        boolean z3;
        Long l6;
        String str2;
        Long valueOf2;
        io.sentry.hints.b bVar2;
        ?? r19;
        PackageInfo f2;
        long j;
        L l7;
        String str3;
        List<Breadcrumb> list;
        K k7;
        String str4;
        String str5;
        String d6;
        File[] fileArr;
        String str6;
        ?? r42;
        ?? r16;
        SentryAndroidOptions sentryAndroidOptions2;
        List<SentryException> exceptions;
        List<io.sentry.protocol.r> list2;
        io.sentry.protocol.a e5;
        io.sentry.protocol.a aVar;
        String cacheDirPath;
        long time;
        C1133v c1133v;
        ArrayList arrayList;
        io.sentry.android.core.anr.a aVar2;
        SentryAndroidOptions sentryAndroidOptions3;
        int i7;
        Iterator it;
        HashMap hashMap;
        io.sentry.android.core.anr.f fVar;
        DebugMeta debugMeta;
        SentryId sentryId;
        String str7;
        Integer num;
        io.sentry.hints.b bVar3;
        File file;
        int i8;
        DisplayMetrics displayMetrics;
        String str8;
        String str9;
        boolean z4;
        String str10;
        io.sentry.protocol.u uVar;
        ArrayList arrayList2;
        SentryEvent sentryEvent2 = sentryEvent;
        Object obj = hint.get("sentry:typeCheckHint");
        boolean z6 = obj instanceof io.sentry.hints.b;
        SentryAndroidOptions sentryAndroidOptions4 = this.f8944L;
        if (!z6) {
            sentryAndroidOptions4.getLogger().r(SentryLevel.WARNING, "The event is not Backfillable, but has been passed to BackfillingEventProcessor, skipping.", new Object[0]);
            return sentryEvent2;
        }
        io.sentry.hints.b bVar4 = (io.sentry.hints.b) obj;
        Iterator it2 = this.f8948Y.iterator();
        while (true) {
            if (it2.hasNext()) {
                k6 = (K) it2.next();
                k6.getClass();
                if (obj instanceof io.sentry.hints.a) {
                    break;
                }
            } else {
                k6 = null;
                break;
            }
        }
        String str11 = "anr_background";
        if (k6 != null) {
            if (bVar4 instanceof io.sentry.hints.a) {
                z4 = "anr_background".equals(((io.sentry.hints.a) bVar4).d());
            } else {
                z4 = false;
            }
            M m6 = k6.f8939a;
            if (sentryEvent2.getPlatform() == null) {
                sentryEvent2.setPlatform(SentryBaseEvent.DEFAULT_PLATFORM);
            }
            if (sentryEvent2.getExceptions() == null) {
                ?? obj2 = new Object();
                if (!bVar4.shouldEnrich()) {
                    obj2.f10128H = "HistoricalAppExitInfo";
                } else {
                    obj2.f10128H = "AppExitInfo";
                }
                if (!z4) {
                    str10 = "ANR";
                } else {
                    str10 = "Background ANR";
                }
                ApplicationNotResponding applicationNotResponding = new ApplicationNotResponding(str10, Thread.currentThread());
                List<io.sentry.protocol.u> threads = sentryEvent2.getThreads();
                if (threads != null) {
                    Iterator<io.sentry.protocol.u> it3 = threads.iterator();
                    while (it3.hasNext()) {
                        uVar = it3.next();
                        String str12 = uVar.f10215M;
                        if (str12 != null && str12.equals("main")) {
                            break;
                        }
                    }
                }
                uVar = 0;
                if (uVar == 0) {
                    uVar = new Object();
                    uVar.f10221b0 = new Object();
                }
                m6.f8946Q.getClass();
                io.sentry.protocol.t tVar = uVar.f10221b0;
                if (tVar == null) {
                    arrayList2 = new ArrayList(0);
                } else {
                    ArrayList arrayList3 = new ArrayList(1);
                    arrayList3.add(io.flutter.plugins.googlemaps.r.G(applicationNotResponding, obj2, uVar.f10213H, tVar.f10208H, true));
                    arrayList2 = arrayList3;
                }
                sentryEvent2.setExceptions(arrayList2);
            }
        }
        io.sentry.protocol.l h6 = sentryEvent2.getContexts().h();
        Context context = this.f8943H;
        sentryEvent2.getContexts().t(V.c(context, sentryAndroidOptions4).f9021g);
        if (h6 != null) {
            String str13 = h6.f10139H;
            if (str13 != null && !str13.isEmpty()) {
                str9 = "os_" + str13.trim().toLowerCase(Locale.ROOT);
            } else {
                str9 = "os_1";
            }
            sentryEvent2.getContexts().l(str9, h6);
        }
        io.sentry.protocol.f f6 = sentryEvent2.getContexts().f();
        String str14 = "Error getting installationId.";
        Q q6 = this.f8945M;
        if (f6 == null) {
            ?? contexts = sentryEvent2.getContexts();
            ?? obj3 = new Object();
            obj3.f10081L = Build.MANUFACTURER;
            obj3.f10082M = Build.BRAND;
            obj3.f10083Q = P.c(sentryAndroidOptions4.getLogger());
            obj3.f10084X = Build.MODEL;
            obj3.f10085Y = Build.ID;
            obj3.f10086Z = Build.SUPPORTED_ABIS;
            ActivityManager.MemoryInfo d7 = P.d(context, sentryAndroidOptions4.getLogger());
            sentryAndroidOptions = sentryAndroidOptions4;
            if (d7 != null) {
                obj3.f10092f0 = Long.valueOf(d7.totalMem);
            }
            obj3.f10091e0 = q6.b();
            ILogger logger = sentryAndroidOptions.getLogger();
            try {
                displayMetrics = context.getResources().getDisplayMetrics();
                i6 = 1;
            } catch (Throwable th) {
                i6 = 1;
                logger.E(SentryLevel.ERROR, "Error getting DisplayMetrics.", th);
                displayMetrics = null;
            }
            if (displayMetrics != null) {
                obj3.f10099n0 = Integer.valueOf(displayMetrics.widthPixels);
                obj3.f10100o0 = Integer.valueOf(displayMetrics.heightPixels);
                obj3.f10101p0 = Float.valueOf(displayMetrics.density);
                obj3.f10102q0 = Integer.valueOf(displayMetrics.densityDpi);
            }
            if (obj3.t0 == null) {
                try {
                    str8 = AbstractC1105b0.a(context);
                } catch (Throwable th2) {
                    sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Error getting installationId.", th2);
                    str8 = null;
                }
                obj3.t0 = str8;
            }
            ArrayList a6 = io.sentry.android.core.internal.util.f.f9266c.a();
            if (!a6.isEmpty()) {
                obj3.f10109y0 = Double.valueOf(((Integer) Collections.max(a6)).doubleValue());
                obj3.f10108x0 = Integer.valueOf(a6.size());
            }
            contexts.q(obj3);
        } else {
            sentryAndroidOptions = sentryAndroidOptions4;
            i6 = 1;
        }
        boolean z7 = bVar4 instanceof io.sentry.hints.a;
        if (z7) {
            valueOf = ((io.sentry.hints.a) bVar4).a();
        } else if (bVar4 instanceof io.sentry.hints.g) {
            valueOf = Long.valueOf(((J0) ((io.sentry.hints.g) bVar4)).f8937Q);
        } else {
            l4 = null;
            SentryAndroidOptions sentryAndroidOptions5 = sentryAndroidOptions;
            str = (String) io.sentry.cache.b.c(sentryAndroidOptions5, ".options-cache", "app-last-update-time.json", String.class);
            if (str != null) {
                bVar = bVar4;
                z3 = z7;
                l6 = l4;
                str2 = "ANR";
            } else {
                try {
                    valueOf2 = Long.valueOf(str);
                    bVar2 = bVar4;
                    r19 = z7;
                    l6 = l4;
                    str2 = "ANR";
                } catch (NumberFormatException e6) {
                    bVar = bVar4;
                    z3 = z7;
                    l6 = l4;
                    str2 = "ANR";
                    sentryAndroidOptions5.getLogger().C(SentryLevel.ERROR, e6, "Failed to read options cache generation.", new Object[0]);
                }
                f2 = P.f(context, q6);
                if (f2 == null) {
                    j = 0;
                } else {
                    j = f2.lastUpdateTime;
                }
                if (l6 == null && j > 0 && j <= l6.longValue()) {
                    if (valueOf2 != null && valueOf2.longValue() == j) {
                        l7 = L.PERSISTED_WITH_CURRENT_FALLBACK;
                    } else {
                        l7 = L.CURRENT;
                    }
                } else if (valueOf2 == null) {
                    l7 = L.PERSISTED;
                } else if (l6 != null && valueOf2.longValue() > 0 && valueOf2.longValue() <= l6.longValue()) {
                    l7 = L.PERSISTED;
                } else {
                    l7 = L.NONE;
                }
                L l8 = l7;
                if (!bVar2.shouldEnrich()) {
                    if (sentryEvent2.getRelease() == null) {
                        sentryEvent2.setRelease((String) e("release.json", String.class, sentryAndroidOptions5.getRelease(), l8));
                    }
                    if (sentryEvent2.getEnvironment() == null) {
                        sentryEvent2.setEnvironment((String) e("environment.json", String.class, sentryAndroidOptions5.getEnvironment(), l8));
                    }
                    h(sentryEvent2, l8);
                    g(sentryEvent);
                    sentryAndroidOptions5.getLogger().r(SentryLevel.DEBUG, "The event is Backfillable, but should not be enriched, skipping.", new Object[0]);
                    return sentryEvent2;
                }
                if (sentryEvent2.getRequest() == null) {
                    sentryEvent2.setRequest((Request) f(sentryAndroidOptions5, "request.json", Request.class));
                }
                if (sentryEvent2.getUser() == null) {
                    sentryEvent2.setUser((User) f(sentryAndroidOptions5, "user.json", User.class));
                }
                Map map = (Map) f(sentryAndroidOptions5, "tags.json", Map.class);
                if (map == null) {
                    str3 = "main";
                } else if (sentryEvent2.getTags() == null) {
                    str3 = "main";
                    sentryEvent2.setTags(new HashMap(map));
                } else {
                    str3 = "main";
                    Iterator it4 = map.entrySet().iterator();
                    while (it4.hasNext()) {
                        Map.Entry entry = (Map.Entry) it4.next();
                        Iterator it5 = it4;
                        if (!sentryEvent2.getTags().containsKey(entry.getKey())) {
                            sentryEvent2.setTag((String) entry.getKey(), (String) entry.getValue());
                        }
                        it4 = it5;
                    }
                }
                List<Breadcrumb> breadcrumbs = sentryEvent2.getBreadcrumbs();
                if ((breadcrumbs == null || breadcrumbs.isEmpty()) && (list = (List) f(sentryAndroidOptions5, "breadcrumbs.json", List.class)) != null) {
                    sentryEvent2.setBreadcrumbs(list);
                }
                Map map2 = (Map) f(sentryAndroidOptions5, "extras.json", Map.class);
                if (map2 == null) {
                    k7 = k6;
                } else if (sentryEvent2.getExtras() == null) {
                    k7 = k6;
                    sentryEvent2.setExtras(new HashMap(map2));
                } else {
                    k7 = k6;
                    Iterator it6 = map2.entrySet().iterator();
                    while (it6.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it6.next();
                        Iterator it7 = it6;
                        if (!sentryEvent2.getExtras().containsKey(entry2.getKey())) {
                            str4 = str11;
                            sentryEvent2.getExtras().put((String) entry2.getKey(), entry2.getValue());
                        } else {
                            str4 = str11;
                        }
                        it6 = it7;
                        str11 = str4;
                    }
                }
                String str15 = str11;
                Contexts contexts2 = (Contexts) f(sentryAndroidOptions5, "contexts.json", Contexts.class);
                if (contexts2 != null) {
                    Contexts contexts3 = sentryEvent2.getContexts();
                    Iterator it8 = new Contexts(contexts2).f10001H.entrySet().iterator();
                    while (it8.hasNext()) {
                        Map.Entry entry3 = (Map.Entry) it8.next();
                        Iterator it9 = it8;
                        Object value = entry3.getValue();
                        String str16 = str14;
                        if ((!"trace".equals(entry3.getKey()) || !(value instanceof w1)) && !contexts3.b(entry3.getKey())) {
                            contexts3.l((String) entry3.getKey(), value);
                        }
                        it8 = it9;
                        str14 = str16;
                    }
                }
                String str17 = str14;
                String str18 = (String) f(sentryAndroidOptions5, "transaction.json", String.class);
                if (sentryEvent2.getTransaction() == null) {
                    sentryEvent2.setTransaction(str18);
                }
                List<String> list3 = (List) f(sentryAndroidOptions5, "fingerprint.json", List.class);
                if (sentryEvent2.getFingerprints() == null) {
                    sentryEvent2.setFingerprints(list3);
                }
                SentryLevel sentryLevel = (SentryLevel) f(sentryAndroidOptions5, "level.json", SentryLevel.class);
                if (sentryEvent2.getLevel() == null) {
                    sentryEvent2.setLevel(sentryLevel);
                }
                w1 w1Var = (w1) f(sentryAndroidOptions5, "trace.json", w1.class);
                if (sentryEvent2.getContexts().j() == null && w1Var != null) {
                    sentryEvent2.getContexts().x(w1Var);
                }
                String str19 = (String) f(sentryAndroidOptions5, "replay.json", String.class);
                String cacheDirPath2 = sentryAndroidOptions5.getCacheDirPath();
                if (cacheDirPath2 == null) {
                    str5 = "tags.json";
                } else {
                    str5 = "tags.json";
                    if (!new File(cacheDirPath2, AbstractC0025m0.C("replay_", str19)).exists()) {
                        Double onErrorSampleRate = sentryAndroidOptions5.getSessionReplay().getOnErrorSampleRate();
                        if (onErrorSampleRate == null) {
                            d6 = null;
                        } else {
                            d6 = onErrorSampleRate.toString();
                        }
                        String str20 = (String) e("replay-error-sample-rate.json", String.class, d6, l8);
                        if (str20 != null) {
                            try {
                                if (Double.parseDouble(str20) < io.sentry.util.n.a().c()) {
                                    sentryAndroidOptions5.getLogger().r(SentryLevel.DEBUG, "Not capturing replay for ANR %s due to not being sampled.", sentryEvent2.getEventId());
                                } else {
                                    File[] listFiles = new File(cacheDirPath2).listFiles();
                                    if (listFiles != null) {
                                        int length = listFiles.length;
                                        long j6 = Long.MIN_VALUE;
                                        String str21 = null;
                                        int i9 = 0;
                                        while (i9 < length) {
                                            File file2 = listFiles[i9];
                                            if (file2.isDirectory()) {
                                                fileArr = listFiles;
                                                if (file2.getName().startsWith("replay_") && file2.lastModified() > j6 && file2.lastModified() <= sentryEvent2.getTimestamp().getTime()) {
                                                    j6 = file2.lastModified();
                                                    str21 = file2.getName().substring(7);
                                                }
                                            } else {
                                                fileArr = listFiles;
                                            }
                                            i9++;
                                            listFiles = fileArr;
                                        }
                                        str19 = str21;
                                    } else {
                                        str19 = null;
                                    }
                                }
                            } catch (Throwable th3) {
                                sentryAndroidOptions5.getLogger().E(SentryLevel.ERROR, "Error parsing replay sample rate.", th3);
                            }
                        }
                    }
                    if (str19 != null) {
                        Charset charset = PersistingScopeObserver.f9802f;
                        io.sentry.cache.b.d(sentryAndroidOptions5, str19, ".scope-cache", "replay.json");
                        sentryEvent2.getContexts().l(SentryReplayEvent.JsonKeys.REPLAY_ID, str19);
                    }
                }
                if (sentryEvent2.getRelease() == null) {
                    sentryEvent2.setRelease((String) e("release.json", String.class, sentryAndroidOptions5.getRelease(), l8));
                }
                if (sentryEvent2.getEnvironment() == null) {
                    sentryEvent2.setEnvironment((String) e("environment.json", String.class, sentryAndroidOptions5.getEnvironment(), l8));
                }
                h(sentryEvent2, l8);
                DebugMeta debugMeta2 = sentryEvent2.getDebugMeta();
                DebugMeta debugMeta3 = debugMeta2;
                if (debugMeta2 == null) {
                    debugMeta3 = new Object();
                }
                if (debugMeta3.f10004L == null) {
                    debugMeta3.b(new ArrayList());
                }
                List list4 = debugMeta3.f10004L;
                String str22 = DebugImage.PROGUARD;
                String str23 = "proguard-uuid.json";
                if (list4 != null) {
                    String str24 = (String) d("proguard-uuid.json", String.class, sentryAndroidOptions5.getProguardUuid(), l8);
                    if (str24 != null) {
                        DebugImage debugImage = new DebugImage();
                        debugImage.setType(DebugImage.PROGUARD);
                        debugImage.setUuid(str24);
                        list4.add(debugImage);
                    }
                    sentryEvent2.setDebugMeta(debugMeta3);
                }
                if (sentryEvent2.getSdk() == null) {
                    sentryEvent2.setSdk((SdkVersion) d("sdk-version.json", SdkVersion.class, sentryAndroidOptions5.getSdkVersion(), l8));
                }
                io.sentry.protocol.a e7 = sentryEvent2.getContexts().e();
                io.sentry.protocol.a aVar3 = e7;
                if (e7 == null) {
                    aVar3 = new Object();
                }
                io.sentry.protocol.a aVar4 = aVar3;
                aVar4.f10053X = (String) P.f8963c.a(context);
                PackageInfo f7 = P.f(context, q6);
                if (f7 != null) {
                    aVar4.f10049H = f7.packageName;
                }
                try {
                    R4.s sVar = V.c(context, sentryAndroidOptions5).f9020f;
                    if (sVar != null) {
                        aVar4.f10060e0 = Boolean.valueOf(sVar.f3989a);
                        String[] strArr = (String[]) sVar.f3990b;
                        if (strArr != null) {
                            aVar4.f10061f0 = Arrays.asList(strArr);
                        }
                    }
                } catch (Throwable th4) {
                    sentryAndroidOptions5.getLogger().E(SentryLevel.ERROR, "Error getting split apks info.", th4);
                }
                sentryEvent2.getContexts().o(aVar4);
                g(sentryEvent);
                Map map3 = (Map) e(str5, Map.class, sentryAndroidOptions5.getTags(), l8);
                if (map3 != null) {
                    if (sentryEvent2.getTags() == null) {
                        sentryEvent2.setTags(new HashMap(map3));
                    } else {
                        for (Map.Entry entry4 : map3.entrySet()) {
                            if (!sentryEvent2.getTags().containsKey(entry4.getKey())) {
                                sentryEvent2.setTag((String) entry4.getKey(), (String) entry4.getValue());
                            }
                        }
                    }
                }
                User user = sentryEvent2.getUser();
                if (user == null) {
                    user = new User();
                    sentryEvent2.setUser(user);
                }
                User user2 = user;
                if (user2.getId() == null) {
                    try {
                        str6 = AbstractC1105b0.a(context);
                    } catch (Throwable th5) {
                        sentryAndroidOptions5.getLogger().E(SentryLevel.ERROR, str17, th5);
                        str6 = null;
                    }
                    user2.setId(str6);
                }
                if (user2.getIpAddress() == null && sentryAndroidOptions5.isSendDefaultPii()) {
                    user2.setIpAddress("{{auto}}");
                }
                try {
                    G1.p pVar = V.c(context, sentryAndroidOptions5).f9019e;
                    if (pVar != null) {
                        HashMap hashMap2 = new HashMap();
                        hashMap2.put("isSideLoaded", String.valueOf(pVar.f1088b));
                        String str25 = pVar.f1089c;
                        if (str25 != null) {
                            hashMap2.put("installerStore", str25);
                        }
                        for (Map.Entry entry5 : hashMap2.entrySet()) {
                            sentryEvent2.setTag((String) entry5.getKey(), (String) entry5.getValue());
                        }
                    }
                } catch (Throwable th6) {
                    sentryAndroidOptions5.getLogger().E(SentryLevel.ERROR, "Error getting side loaded info.", th6);
                }
                if (k7 != null) {
                    if (r19 != 0) {
                        r42 = str15.equals(((io.sentry.hints.a) bVar2).d());
                    } else {
                        r42 = false;
                    }
                    M m7 = k7.f8939a;
                    SentryAndroidOptions sentryAndroidOptions6 = m7.f8944L;
                    if (sentryAndroidOptions6.isAnrProfilingEnabled() && r42 == false && (cacheDirPath = sentryAndroidOptions6.getCacheDirPath()) != null) {
                        File file3 = new File(cacheDirPath);
                        if (r19 != 0) {
                            Long a7 = ((io.sentry.hints.a) bVar2).a();
                            if (a7 != null) {
                                time = a7.longValue();
                            } else if (sentryEvent2.getTimestamp() != null) {
                                time = sentryEvent2.getTimestamp().getTime();
                            }
                            try {
                                io.sentry.android.core.anr.e.b(file3);
                                File file4 = new File(file3, "anr_profile_old");
                                try {
                                    if (file4.exists()) {
                                        bVar2 = r42;
                                        r19 = file3;
                                        sentryAndroidOptions6.getLogger().r(SentryLevel.DEBUG, "Reading ANR profile", new Object[0]);
                                        io.sentry.android.core.anr.d dVar = new io.sentry.android.core.anr.d(sentryAndroidOptions6, file4);
                                        try {
                                            c1133v = new C1133v(dVar.f9077H.Q());
                                            try {
                                                dVar.close();
                                                i8 = 0;
                                                bVar3 = bVar2;
                                                file = r19;
                                            } catch (Throwable th7) {
                                                th = th7;
                                                try {
                                                    ILogger logger2 = sentryAndroidOptions6.getLogger();
                                                    SentryLevel sentryLevel2 = SentryLevel.INFO;
                                                    logger2.E(sentryLevel2, "Could not retrieve ANR profile", th);
                                                    r16 = bVar2;
                                                    if (!io.sentry.android.core.anr.e.a(r19)) {
                                                    }
                                                    if (c1133v != null) {
                                                    }
                                                    sentryAndroidOptions2 = sentryAndroidOptions6;
                                                    if (sentryEvent2.getFingerprints() == null) {
                                                    }
                                                    ?? r02 = r16 ^ 1;
                                                    e5 = sentryEvent2.getContexts().e();
                                                    aVar = e5;
                                                    if (e5 == null) {
                                                    }
                                                    if (aVar.f10059d0 == null) {
                                                    }
                                                    return sentryEvent2;
                                                } catch (Throwable th8) {
                                                    if (!io.sentry.android.core.anr.e.a(r19)) {
                                                        sentryAndroidOptions6.getLogger().r(SentryLevel.INFO, "Could not delete ANR profile file", new Object[0]);
                                                    }
                                                    throw th8;
                                                }
                                            }
                                        } finally {
                                        }
                                    } else {
                                        bVar3 = r42;
                                        file = file3;
                                        i8 = 0;
                                        sentryAndroidOptions6.getLogger().r(SentryLevel.DEBUG, "No ANR profile file found", new Object[0]);
                                        c1133v = null;
                                    }
                                    r16 = bVar3;
                                    if (!io.sentry.android.core.anr.e.a(file)) {
                                        sentryAndroidOptions6.getLogger().r(SentryLevel.INFO, "Could not delete ANR profile file", new Object[i8]);
                                        r16 = bVar3;
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    c1133v = null;
                                    ILogger logger22 = sentryAndroidOptions6.getLogger();
                                    SentryLevel sentryLevel22 = SentryLevel.INFO;
                                    logger22.E(sentryLevel22, "Could not retrieve ANR profile", th);
                                    r16 = bVar2;
                                    if (!io.sentry.android.core.anr.e.a(r19)) {
                                        sentryAndroidOptions6.getLogger().r(sentryLevel22, "Could not delete ANR profile file", new Object[0]);
                                        r16 = bVar2;
                                    }
                                    if (c1133v != null) {
                                    }
                                    sentryAndroidOptions2 = sentryAndroidOptions6;
                                    if (sentryEvent2.getFingerprints() == null) {
                                    }
                                    ?? r022 = r16 ^ 1;
                                    e5 = sentryEvent2.getContexts().e();
                                    aVar = e5;
                                    if (e5 == null) {
                                    }
                                    if (aVar.f10059d0 == null) {
                                    }
                                    return sentryEvent2;
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                bVar2 = r42;
                                r19 = file3;
                            }
                            if (c1133v != null) {
                                ArrayList arrayList4 = (ArrayList) c1133v.f9424c;
                                sentryAndroidOptions6.getLogger().r(SentryLevel.INFO, "ANR profile found", new Object[0]);
                                if (time < c1133v.f9422a || time > c1133v.f9423b) {
                                    sentryAndroidOptions2 = sentryAndroidOptions6;
                                    sentryAndroidOptions2.getLogger().r(SentryLevel.DEBUG, "ANR profile found, but doesn't match", new Object[0]);
                                } else {
                                    ArrayList arrayList5 = io.sentry.android.core.anr.c.f9076a;
                                    if (arrayList4.isEmpty()) {
                                        arrayList = arrayList4;
                                        sentryAndroidOptions2 = sentryAndroidOptions6;
                                    } else {
                                        HashMap hashMap3 = new HashMap();
                                        Iterator it10 = arrayList4.iterator();
                                        while (it10.hasNext()) {
                                            io.sentry.android.core.anr.f fVar2 = (io.sentry.android.core.anr.f) it10.next();
                                            StackTraceElement[] stackTraceElementArr = fVar2.f9080H;
                                            if (stackTraceElementArr.length >= 2) {
                                                int length2 = stackTraceElementArr.length - 1;
                                                int i10 = 0;
                                                while (length2 >= 0) {
                                                    ArrayList arrayList6 = arrayList4;
                                                    String className = stackTraceElementArr[length2].getClassName();
                                                    Iterator it11 = io.sentry.android.core.anr.c.f9076a.iterator();
                                                    while (true) {
                                                        if (it11.hasNext()) {
                                                            sentryAndroidOptions3 = sentryAndroidOptions6;
                                                            if (className.startsWith((String) it11.next())) {
                                                                break;
                                                            }
                                                            sentryAndroidOptions6 = sentryAndroidOptions3;
                                                        } else {
                                                            sentryAndroidOptions3 = sentryAndroidOptions6;
                                                            i10++;
                                                            break;
                                                        }
                                                    }
                                                    float length3 = i10 / (stackTraceElementArr.length - length2);
                                                    io.sentry.android.core.anr.b bVar5 = new io.sentry.android.core.anr.b(stackTraceElementArr, length2, stackTraceElementArr.length - 1);
                                                    io.sentry.android.core.anr.a aVar5 = (io.sentry.android.core.anr.a) hashMap3.get(bVar5);
                                                    if (aVar5 == null) {
                                                        i7 = length2;
                                                        it = it10;
                                                        hashMap3.put(bVar5, new io.sentry.android.core.anr.a(fVar2.f9080H, i7, r8.length - 1, fVar2.f9081L, length3));
                                                        hashMap = hashMap3;
                                                        fVar = fVar2;
                                                    } else {
                                                        i7 = length2;
                                                        it = it10;
                                                        long j7 = fVar2.f9081L;
                                                        hashMap = hashMap3;
                                                        fVar = fVar2;
                                                        aVar5.f9070g = Math.min(aVar5.f9070g, j7);
                                                        aVar5.f9071h = Math.max(aVar5.f9071h, j7);
                                                        aVar5.f9069f++;
                                                    }
                                                    it10 = it;
                                                    fVar2 = fVar;
                                                    hashMap3 = hashMap;
                                                    sentryAndroidOptions6 = sentryAndroidOptions3;
                                                    length2 = i7 - 1;
                                                    arrayList4 = arrayList6;
                                                }
                                            }
                                        }
                                        arrayList = arrayList4;
                                        HashMap hashMap4 = hashMap3;
                                        sentryAndroidOptions2 = sentryAndroidOptions6;
                                        if (!hashMap4.isEmpty()) {
                                            aVar2 = (io.sentry.android.core.anr.a) Collections.max(hashMap4.values(), new C0097r0(5));
                                            if (aVar2 != null) {
                                                io.sentry.protocol.profiling.a aVar6 = new io.sentry.protocol.profiling.a();
                                                ArrayList arrayList7 = new ArrayList();
                                                HashMap hashMap5 = new HashMap();
                                                ArrayList arrayList8 = new ArrayList();
                                                HashMap hashMap6 = new HashMap();
                                                Iterator it12 = arrayList.iterator();
                                                while (true) {
                                                    Iterator it13 = it12;
                                                    if (!it12.hasNext()) {
                                                        break;
                                                    }
                                                    StackTraceElement[] stackTraceElementArr2 = ((io.sentry.android.core.anr.f) it13.next()).f9080H;
                                                    io.sentry.android.core.anr.a aVar7 = aVar2;
                                                    ArrayList arrayList9 = new ArrayList();
                                                    String str26 = str22;
                                                    int length4 = stackTraceElementArr2.length;
                                                    int i11 = 0;
                                                    while (i11 < length4) {
                                                        StackTraceElement stackTraceElement = stackTraceElementArr2[i11];
                                                        int i12 = i11;
                                                        StringBuilder sb = new StringBuilder();
                                                        int i13 = length4;
                                                        sb.append(stackTraceElement.getClassName());
                                                        sb.append("#");
                                                        L l9 = l8;
                                                        sb.append(stackTraceElement.getMethodName());
                                                        sb.append("#");
                                                        sb.append(stackTraceElement.getFileName());
                                                        sb.append("#");
                                                        sb.append(stackTraceElement.getLineNumber());
                                                        String sb2 = sb.toString();
                                                        Integer num2 = (Integer) hashMap5.get(sb2);
                                                        if (num2 == null) {
                                                            num2 = Integer.valueOf(arrayList7.size());
                                                            ?? obj4 = new Object();
                                                            str7 = str23;
                                                            obj4.f10190Q = stackTraceElement.getFileName();
                                                            obj4.f10191X = stackTraceElement.getMethodName();
                                                            obj4.f10192Y = stackTraceElement.getClassName();
                                                            if (stackTraceElement.getLineNumber() > 0) {
                                                                num = Integer.valueOf(stackTraceElement.getLineNumber());
                                                            } else {
                                                                num = null;
                                                            }
                                                            obj4.f10193Z = num;
                                                            if (stackTraceElement.isNativeMethod()) {
                                                                obj4.f10199f0 = Boolean.TRUE;
                                                            }
                                                            arrayList7.add(obj4);
                                                            hashMap5.put(sb2, num2);
                                                        } else {
                                                            str7 = str23;
                                                        }
                                                        arrayList9.add(num2);
                                                        i11 = i12 + 1;
                                                        length4 = i13;
                                                        l8 = l9;
                                                        str23 = str7;
                                                    }
                                                    L l10 = l8;
                                                    String str27 = str23;
                                                    StringBuilder sb3 = new StringBuilder();
                                                    Iterator it14 = arrayList9.iterator();
                                                    while (it14.hasNext()) {
                                                        Integer num3 = (Integer) it14.next();
                                                        if (sb3.length() > 0) {
                                                            sb3.append(",");
                                                        }
                                                        sb3.append(num3);
                                                    }
                                                    String sb4 = sb3.toString();
                                                    Integer num4 = (Integer) hashMap6.get(sb4);
                                                    if (num4 == null) {
                                                        num4 = Integer.valueOf(arrayList8.size());
                                                        arrayList8.add(new ArrayList(arrayList9));
                                                        hashMap6.put(sb4, num4);
                                                    }
                                                    ?? obj5 = new Object();
                                                    obj5.f10167H = r15.f9081L / 1000.0d;
                                                    obj5.f10168L = num4.intValue();
                                                    obj5.f10169M = "0";
                                                    aVar6.f10161H.add(obj5);
                                                    it12 = it13;
                                                    aVar2 = aVar7;
                                                    str22 = str26;
                                                    l8 = l10;
                                                    str23 = str27;
                                                }
                                                io.sentry.android.core.anr.a aVar8 = aVar2;
                                                L l11 = l8;
                                                String str28 = str22;
                                                String str29 = str23;
                                                if (aVar6.f10161H.size() == i6) {
                                                    io.sentry.protocol.profiling.c cVar = (io.sentry.protocol.profiling.c) aVar6.f10161H.get(0);
                                                    ?? obj6 = new Object();
                                                    obj6.f10167H = cVar.f10167H;
                                                    obj6.f10168L = cVar.f10168L;
                                                    obj6.f10169M = cVar.f10169M;
                                                    obj6.f10170Q = io.sentry.util.a.p(cVar.f10170Q);
                                                    obj6.f10167H = cVar.f10167H + 0.033d;
                                                    aVar6.f10161H.add(obj6);
                                                }
                                                aVar6.f10163M = arrayList7;
                                                aVar6.f10162L = arrayList8;
                                                ?? obj7 = new Object();
                                                obj7.f10171H = str3;
                                                obj7.f10172L = 5;
                                                aVar6.f10164Q = Collections.singletonMap("0", obj7);
                                                ProfileChunk profileChunk = new ProfileChunk(new SentryId(), new SentryId(), null, new HashMap(0), Double.valueOf(time / 1000.0d), "android", m7.f8944L);
                                                profileChunk.f8617g0 = aVar6;
                                                String str30 = (String) m7.d(str29, String.class, sentryAndroidOptions2.getProguardUuid(), l11);
                                                if (str30 == null) {
                                                    debugMeta = null;
                                                } else {
                                                    ?? obj8 = new Object();
                                                    DebugImage debugImage2 = new DebugImage();
                                                    debugImage2.setType(str28);
                                                    debugImage2.setUuid(str30);
                                                    obj8.b(Collections.singletonList(debugImage2));
                                                    debugMeta = obj8;
                                                }
                                                profileChunk.f8604H = debugMeta;
                                                if (SentryId.EMPTY_ID.equals(Sentry.getCurrentScopes().captureProfileChunk(profileChunk))) {
                                                    sentryId = null;
                                                } else {
                                                    sentryId = profileChunk.f8605L;
                                                }
                                                StackTraceElement[] stackTraceElementArr3 = (StackTraceElement[]) Arrays.copyOfRange(aVar8.f9066c, aVar8.f9067d, aVar8.f9068e + 1);
                                                if (stackTraceElementArr3.length > 0) {
                                                    StackTraceElement stackTraceElement2 = stackTraceElementArr3[0];
                                                    ApplicationNotResponding applicationNotResponding2 = new ApplicationNotResponding(stackTraceElement2.getClassName() + "." + stackTraceElement2.getMethodName());
                                                    applicationNotResponding2.setStackTrace(stackTraceElementArr3);
                                                    ?? obj9 = new Object();
                                                    obj9.f10128H = str2;
                                                    io.sentry.exception.a aVar9 = new io.sentry.exception.a(obj9, applicationNotResponding2, null, false);
                                                    io.flutter.plugins.googlemaps.r rVar = m7.f8946Q;
                                                    rVar.getClass();
                                                    AtomicInteger atomicInteger = new AtomicInteger(-1);
                                                    HashSet hashSet = new HashSet();
                                                    ArrayDeque arrayDeque = new ArrayDeque();
                                                    rVar.p(aVar9, atomicInteger, hashSet, arrayDeque, null);
                                                    sentryEvent2 = sentryEvent;
                                                    sentryEvent2.setExceptions(new ArrayList(arrayDeque));
                                                    if (sentryId != null) {
                                                        sentryEvent2.getContexts().l("profile", new io.sentry.B0(sentryId));
                                                    }
                                                } else {
                                                    sentryEvent2 = sentryEvent;
                                                }
                                            }
                                        }
                                    }
                                    aVar2 = null;
                                    if (aVar2 != null) {
                                    }
                                }
                                if (sentryEvent2.getFingerprints() == null) {
                                    String str31 = "foreground-anr";
                                    if (sentryAndroidOptions2.isEnableAnrFingerprinting() && (exceptions = sentryEvent2.getExceptions()) != null && !exceptions.isEmpty()) {
                                        Iterator<SentryException> it15 = exceptions.iterator();
                                        while (it15.hasNext()) {
                                            io.sentry.protocol.t tVar2 = it15.next().f10039X;
                                            if (tVar2 != null && (list2 = tVar2.f10208H) != null && !list2.isEmpty()) {
                                                for (io.sentry.protocol.r rVar2 : list2) {
                                                    Boolean bool = rVar2.f10197d0;
                                                    if (bool == null || !bool.booleanValue()) {
                                                        String str32 = rVar2.f10192Y;
                                                        if (str32 != null) {
                                                            Iterator it16 = io.sentry.android.core.anr.c.f9076a.iterator();
                                                            while (it16.hasNext()) {
                                                                if (str32.startsWith((String) it16.next())) {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        if (r16 != 0) {
                                            str31 = "background-anr";
                                        }
                                        sentryEvent2.setFingerprints(Arrays.asList("system-frames-only-anr", str31));
                                    }
                                    if (r16 != 0) {
                                        str31 = "background-anr";
                                    }
                                    sentryEvent2.setFingerprints(Arrays.asList("{{ default }}", str31));
                                }
                                ?? r0222 = r16 ^ 1;
                                e5 = sentryEvent2.getContexts().e();
                                aVar = e5;
                                if (e5 == null) {
                                    ?? obj10 = new Object();
                                    sentryEvent2.getContexts().o(obj10);
                                    aVar = obj10;
                                }
                                if (aVar.f10059d0 == null) {
                                    aVar.f10059d0 = Boolean.valueOf((boolean) r0222);
                                }
                            }
                            sentryAndroidOptions2 = sentryAndroidOptions6;
                            if (sentryEvent2.getFingerprints() == null) {
                            }
                            ?? r02222 = r16 ^ 1;
                            e5 = sentryEvent2.getContexts().e();
                            aVar = e5;
                            if (e5 == null) {
                            }
                            if (aVar.f10059d0 == null) {
                            }
                        }
                    }
                    r16 = r42;
                    sentryAndroidOptions2 = sentryAndroidOptions6;
                    if (sentryEvent2.getFingerprints() == null) {
                    }
                    ?? r022222 = r16 ^ 1;
                    e5 = sentryEvent2.getContexts().e();
                    aVar = e5;
                    if (e5 == null) {
                    }
                    if (aVar.f10059d0 == null) {
                    }
                }
                return sentryEvent2;
            }
            valueOf2 = null;
            bVar2 = bVar;
            r19 = z3;
            f2 = P.f(context, q6);
            if (f2 == null) {
            }
            if (l6 == null) {
            }
            if (valueOf2 == null) {
            }
            L l82 = l7;
            if (!bVar2.shouldEnrich()) {
            }
        }
        l4 = valueOf;
        SentryAndroidOptions sentryAndroidOptions52 = sentryAndroidOptions;
        str = (String) io.sentry.cache.b.c(sentryAndroidOptions52, ".options-cache", "app-last-update-time.json", String.class);
        if (str != null) {
        }
        valueOf2 = null;
        bVar2 = bVar;
        r19 = z3;
        f2 = P.f(context, q6);
        if (f2 == null) {
        }
        if (l6 == null) {
        }
        if (valueOf2 == null) {
        }
        L l822 = l7;
        if (!bVar2.shouldEnrich()) {
        }
    }

    public final Object d(String str, Class cls, Object obj, L l4) {
        if (l4 != L.CURRENT && l4 != L.PERSISTED_WITH_CURRENT_FALLBACK) {
            if (l4 == L.NONE) {
                return null;
            }
            return io.sentry.cache.b.c(this.f8944L, ".options-cache", str, cls);
        }
        return obj;
    }

    public final Object e(String str, Class cls, Object obj, L l4) {
        if (l4 != L.CURRENT) {
            if (l4 == L.NONE) {
                return null;
            }
            Object c6 = io.sentry.cache.b.c(this.f8944L, ".options-cache", str, cls);
            if (c6 != null || l4 == L.PERSISTED) {
                return c6;
            }
        }
        return obj;
    }

    public final Object f(SentryOptions sentryOptions, String str, Class cls) {
        PersistingScopeObserver persistingScopeObserver = this.f8947X;
        if (persistingScopeObserver == null) {
            return null;
        }
        return persistingScopeObserver.k(sentryOptions, str, cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(SentryEvent sentryEvent) {
        String release = sentryEvent.getRelease();
        if (release != null) {
            try {
                io.sentry.protocol.a e5 = sentryEvent.getContexts().e();
                io.sentry.protocol.a aVar = e5;
                if (e5 == null) {
                    aVar = new Object();
                }
                String substring = release.substring(release.indexOf(64) + 1, release.indexOf(43));
                String substring2 = release.substring(release.indexOf(43) + 1);
                aVar.f10054Y = substring;
                aVar.f10055Z = substring2;
                sentryEvent.getContexts().o(aVar);
            } catch (Throwable unused) {
                this.f8944L.getLogger().r(SentryLevel.WARNING, "Failed to parse release from scope cache: %s", release);
            }
        }
    }

    @Override // io.sentry.EventProcessor
    public final Long getOrder() {
        return 12000L;
    }

    public final void h(SentryEvent sentryEvent, L l4) {
        String release;
        String dist = sentryEvent.getDist();
        SentryAndroidOptions sentryAndroidOptions = this.f8944L;
        if (dist == null) {
            sentryEvent.setDist((String) e("dist.json", String.class, sentryAndroidOptions.getDist(), l4));
        }
        if (sentryEvent.getDist() == null && (release = sentryEvent.getRelease()) != null) {
            try {
                sentryEvent.setDist(release.substring(release.indexOf(43) + 1));
            } catch (Throwable unused) {
                sentryAndroidOptions.getLogger().r(SentryLevel.WARNING, "Failed to parse release from scope cache: %s", release);
            }
        }
    }

    @Override // io.sentry.EventProcessor
    public final SentryTransaction b(SentryTransaction sentryTransaction, Hint hint) {
        return sentryTransaction;
    }
}
