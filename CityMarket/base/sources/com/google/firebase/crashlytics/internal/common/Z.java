package com.google.firebase.crashlytics.internal.common;

import W5.C1246k;
import android.app.ApplicationExitInfo;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.C2460b;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.function.Predicate;
import okio.Segment;

/* JADX INFO: compiled from: SessionReportingCoordinator.java */
/* JADX INFO: loaded from: classes.dex */
public class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D f21550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A7.g f21551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B7.a f21552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p357w7.f f21553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p357w7.o f21554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final M f21555f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p341v7.f f21556g;

    public Z(D d10, A7.g gVar, B7.a aVar, p357w7.f fVar, p357w7.o oVar, M m10, p341v7.f fVar2) {
        this.f21550a = d10;
        this.f21551b = gVar;
        this.f21552c = aVar;
        this.f21553d = fVar;
        this.f21554e = oVar;
        this.f21555f = m10;
        this.f21556g = fVar2;
    }

    public static CrashlyticsReport.f.d a(com.google.firebase.crashlytics.internal.model.n nVar, p357w7.f fVar, p357w7.o oVar, Map map) {
        Map mapUnmodifiableMap;
        Map mapUnmodifiableMap2;
        Map mapUnmodifiableMap3;
        com.google.firebase.crashlytics.internal.model.n.b bVar = new com.google.firebase.crashlytics.internal.model.n.b(nVar);
        String strB = fVar.f36827b.b();
        com.google.firebase.crashlytics.internal.model.x.a aVar = null;
        if (strB != null) {
            new com.google.firebase.crashlytics.internal.model.x.b().f22048a = strB;
            bVar.f21950e = new com.google.firebase.crashlytics.internal.model.x(strB);
        } else {
            p293s7.f.f35828b.f("No log data to include with this event.");
        }
        oVar.getClass();
        boolean zIsEmpty = map.isEmpty();
        w7.o.a aVar2 = oVar.f36861d;
        if (zIsEmpty) {
            p357w7.e reference = aVar2.f36865a.getReference();
            synchronized (reference) {
                mapUnmodifiableMap2 = Collections.unmodifiableMap(new HashMap(reference.f36822a));
            }
        } else {
            p357w7.e reference2 = aVar2.f36865a.getReference();
            synchronized (reference2) {
                mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(reference2.f36822a));
            }
            HashMap map2 = new HashMap(mapUnmodifiableMap);
            int i10 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String strA = p357w7.e.a(1024, (String) entry.getKey());
                if (map2.size() < 64 || map2.containsKey(strA)) {
                    map2.put(strA, p357w7.e.a(1024, (String) entry.getValue()));
                } else {
                    i10++;
                }
            }
            if (i10 > 0) {
                p293s7.f.f35828b.g("Ignored " + i10 + " keys when adding event specific keys. Maximum allowable: 1024", null);
            }
            mapUnmodifiableMap2 = Collections.unmodifiableMap(map2);
        }
        List<CrashlyticsReport.c> listF = f(mapUnmodifiableMap2);
        p357w7.e reference3 = oVar.f36862e.f36865a.getReference();
        synchronized (reference3) {
            mapUnmodifiableMap3 = Collections.unmodifiableMap(new HashMap(reference3.f36822a));
        }
        List<CrashlyticsReport.c> listF2 = f(mapUnmodifiableMap3);
        if (!listF.isEmpty() || !listF2.isEmpty()) {
            com.google.firebase.crashlytics.internal.model.o.b bVarH = nVar.f21942c.h();
            bVarH.f21961b = listF;
            bVarH.f21962c = listF2;
            bVar.f21948c = bVarH.a();
        }
        return bVar.a();
    }

    public static CrashlyticsReport.f.d b(CrashlyticsReport.f.d dVar, p357w7.o oVar) {
        List listUnmodifiableList;
        p357w7.m mVar = oVar.f36863f;
        synchronized (mVar) {
            listUnmodifiableList = Collections.unmodifiableList(new ArrayList(mVar.f36854a));
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < listUnmodifiableList.size(); i10++) {
            p357w7.l lVar = (p357w7.l) listUnmodifiableList.get(i10);
            lVar.getClass();
            com.google.firebase.crashlytics.internal.model.y.b bVar = new com.google.firebase.crashlytics.internal.model.y.b();
            com.google.firebase.crashlytics.internal.model.z.b bVar2 = new com.google.firebase.crashlytics.internal.model.z.b();
            String strF = lVar.f();
            if (strF == null) {
                throw new NullPointerException("Null variantId");
            }
            bVar2.f22061b = strF;
            String strD = lVar.d();
            if (strD == null) {
                throw new NullPointerException("Null rolloutId");
            }
            bVar2.f22060a = strD;
            bVar.f22053a = bVar2.a();
            String strB = lVar.b();
            if (strB == null) {
                throw new NullPointerException("Null parameterKey");
            }
            bVar.f22054b = strB;
            String strC = lVar.c();
            if (strC == null) {
                throw new NullPointerException("Null parameterValue");
            }
            bVar.f22055c = strC;
            bVar.f22056d = lVar.e();
            bVar.f22057e = (byte) (bVar.f22057e | 1);
            arrayList.add(bVar.a());
        }
        if (arrayList.isEmpty()) {
            return dVar;
        }
        com.google.firebase.crashlytics.internal.model.n.b bVarG = dVar.g();
        new com.google.firebase.crashlytics.internal.model.A.b().f21643a = arrayList;
        bVarG.f21951f = new com.google.firebase.crashlytics.internal.model.A(arrayList);
        return bVarG.a();
    }

    public static String c(InputStream inputStream) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[Segment.SIZE];
                while (true) {
                    int i10 = bufferedInputStream.read(bArr);
                    if (i10 == -1) {
                        String string = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                        byteArrayOutputStream.close();
                        bufferedInputStream.close();
                        return string;
                    }
                    byteArrayOutputStream.write(bArr, 0, i10);
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            bufferedInputStream.close();
            throw th4;
        }
    }

    public static Z d(Context context, M m10, A7.i iVar, C2433a c2433a, p357w7.f fVar, p357w7.o oVar, C7.a aVar, com.google.firebase.crashlytics.internal.settings.f fVar2, S s10, C2444l c2444l, p341v7.f fVar3) {
        D d10 = new D(context, m10, c2433a, aVar, fVar2);
        A7.g gVar = new A7.g(iVar, fVar2, c2444l);
        p388y7.a aVar2 = B7.a.f484b;
        X4.r.b(context);
        X4.o oVarC = X4.r.a().c(new V4.a(B7.a.f485c, B7.a.f486d));
        U4.c cVarA = U4.c.a("json");
        B.l lVar = B7.a.f487e;
        return new Z(d10, gVar, new B7.a(new B7.c(oVarC.a("FIREBASE_CRASHLYTICS_REPORT", cVarA, lVar), fVar2.b(), s10), lVar), fVar, oVar, m10, fVar3);
    }

    @NonNull
    public static List<CrashlyticsReport.c> f(@NonNull Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            com.google.firebase.crashlytics.internal.model.e.b bVar = new com.google.firebase.crashlytics.internal.model.e.b();
            String key = entry.getKey();
            if (key == null) {
                throw new NullPointerException("Null key");
            }
            bVar.f21862a = key;
            String value = entry.getValue();
            if (value == null) {
                throw new NullPointerException("Null value");
            }
            bVar.f21863b = value;
            arrayList.add(bVar.a());
        }
        Collections.sort(arrayList, new A7.a(3));
        return Collections.unmodifiableList(arrayList);
    }

    public final ApplicationExitInfo e(String str, List<ApplicationExitInfo> list, Predicate<ApplicationExitInfo> predicate) {
        long jLastModified = this.f21551b.f158b.c(str, "start-time").lastModified();
        Iterator<ApplicationExitInfo> it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoF = E0.B.f(it.next());
            if (applicationExitInfoF.getTimestamp() >= jLastModified && predicate.test(applicationExitInfoF)) {
                return applicationExitInfoF;
            }
        }
        return null;
    }

    public final void g(@NonNull Throwable th, @NonNull Thread thread, @NonNull String str, @NonNull final p357w7.c cVar, boolean z10) {
        Boolean boolValueOf;
        final boolean zEquals = str.equals(CrashHianalyticsData.EVENT_ID_CRASH);
        D d10 = this.f21550a;
        Context context = d10.f21497a;
        int i10 = context.getResources().getConfiguration().orientation;
        C7.d dVar = d10.f21500d;
        C7.e eVarA = C7.e.a(th, dVar);
        com.google.firebase.crashlytics.internal.model.n.b bVar = new com.google.firebase.crashlytics.internal.model.n.b();
        bVar.f21947b = str;
        bVar.f21946a = cVar.f36820b;
        bVar.f21952g = (byte) (bVar.f21952g | 1);
        CrashlyticsReport.f.d.a.c cVarC = d10.f21502f.c(context);
        if (cVarC.a() > 0) {
            boolValueOf = Boolean.valueOf(cVarC.a() != 100);
        } else {
            boolValueOf = null;
        }
        com.google.firebase.crashlytics.internal.model.o.b bVar2 = new com.google.firebase.crashlytics.internal.model.o.b();
        bVar2.f21963d = boolValueOf;
        bVar2.f21964e = cVarC;
        bVar2.f21965f = p293s7.h.b(context);
        bVar2.f21966g = i10;
        bVar2.f21967h = (byte) (bVar2.f21967h | 1);
        com.google.firebase.crashlytics.internal.model.p.b bVar3 = new com.google.firebase.crashlytics.internal.model.p.b();
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = eVarA.f1002c;
        com.google.firebase.crashlytics.internal.model.t.b bVar4 = new com.google.firebase.crashlytics.internal.model.t.b();
        String name = thread.getName();
        if (name == null) {
            throw new NullPointerException("Null name");
        }
        bVar4.f22010a = name;
        bVar4.f22011b = 4;
        bVar4.f22013d = (byte) (bVar4.f22013d | 1);
        List<CrashlyticsReport.f.d.a.b.e.AbstractC0262b> listD = D.d(stackTraceElementArr, 4);
        if (listD == null) {
            throw new NullPointerException("Null frames");
        }
        bVar4.f22012c = listD;
        arrayList.add(bVar4.a());
        if (z10) {
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it = Thread.getAllStackTraces().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<Thread, StackTraceElement[]> next = it.next();
                Thread key = next.getKey();
                Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = it;
                if (!key.equals(thread)) {
                    StackTraceElement[] stackTraceElementArrA = dVar.a(next.getValue());
                    com.google.firebase.crashlytics.internal.model.t.b bVar5 = new com.google.firebase.crashlytics.internal.model.t.b();
                    String name2 = key.getName();
                    if (name2 == null) {
                        throw new NullPointerException("Null name");
                    }
                    bVar5.f22010a = name2;
                    bVar5.f22011b = 0;
                    bVar5.f22013d = (byte) (bVar5.f22013d | 1);
                    List<CrashlyticsReport.f.d.a.b.e.AbstractC0262b> listD2 = D.d(stackTraceElementArrA, 0);
                    if (listD2 == null) {
                        throw new NullPointerException("Null frames");
                    }
                    bVar5.f22012c = listD2;
                    arrayList.add(bVar5.a());
                }
                it = it2;
                dVar = dVar;
            }
        }
        bVar3.f21974a = Collections.unmodifiableList(arrayList);
        bVar3.f21975b = D.c(eVarA, 0);
        com.google.firebase.crashlytics.internal.model.s.b bVar6 = new com.google.firebase.crashlytics.internal.model.s.b();
        bVar6.f22003a = "0";
        bVar6.f22004b = "0";
        bVar6.f22005c = 0L;
        bVar6.f22006d = (byte) (bVar6.f22006d | 1);
        bVar3.f21978e = bVar6.a();
        List<CrashlyticsReport.f.d.a.b.AbstractC0255a> listA = d10.a();
        if (listA == null) {
            throw new NullPointerException("Null binaries");
        }
        bVar3.f21979f = listA;
        bVar2.f21960a = bVar3.a();
        bVar.f21948c = bVar2.a();
        bVar.f21949d = d10.b(i10);
        com.google.firebase.crashlytics.internal.model.n nVarA = bVar.a();
        Map<String, String> map = cVar.f36821c;
        p357w7.f fVar = this.f21553d;
        p357w7.o oVar = this.f21554e;
        final CrashlyticsReport.f.d dVarB = b(a(nVarA, fVar, oVar, map), oVar);
        if (z10) {
            this.f21551b.e(dVarB, cVar.f36819a, zEquals);
        } else {
            this.f21556g.f36691b.a(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.Y
                @Override // java.lang.Runnable
                public final void run() {
                    Z z11 = this.f21546a;
                    z11.getClass();
                    p293s7.f.f35828b.b("disk worker: log non-fatal event to persistence", null);
                    p357w7.c cVar2 = cVar;
                    z11.f21551b.e(dVarB, cVar2.f36819a, zEquals);
                }
            });
        }
    }

    public final W5.K h(String str, @NonNull Executor executor) {
        C1246k<E> c1246k;
        ArrayList<File> arrayListC = this.f21551b.c();
        ArrayList<E> arrayList = new ArrayList();
        for (File file : arrayListC) {
            try {
                p388y7.a aVar = A7.g.f154g;
                String strF = A7.g.f(file);
                aVar.getClass();
                arrayList.add(new C2434b(p388y7.a.j(strF), file.getName(), file));
            } catch (IOException e10) {
                p293s7.f.f35828b.g("Could not load report file " + file + "; deleting", e10);
                file.delete();
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (E c2434b : arrayList) {
            if (str == null || str.equals(c2434b.c())) {
                B7.a aVar2 = this.f21552c;
                boolean z10 = true;
                if (c2434b.a().f() == null || c2434b.a().e() == null) {
                    L lB = this.f21555f.b(true);
                    C2460b.C0269b c0269bM = c2434b.a().m();
                    c0269bM.f21826e = lB.f21527a;
                    C2460b.C0269b c0269b = new C2460b.C0269b(c0269bM.a());
                    c0269b.f21827f = lB.f21528b;
                    c2434b = new C2434b(c0269b.a(), c2434b.c(), c2434b.b());
                }
                boolean z11 = str != null;
                B7.c cVar = aVar2.f488a;
                synchronized (cVar.f498f) {
                    try {
                        c1246k = new C1246k<>();
                        if (z11) {
                            cVar.f501i.f21538a.getAndIncrement();
                            if (cVar.f498f.size() >= cVar.f497e) {
                                z10 = false;
                            }
                            B7.c.a aVar3 = null;
                            if (z10) {
                                p293s7.f fVar = p293s7.f.f35828b;
                                fVar.b("Enqueueing report: " + c2434b.c(), null);
                                fVar.b("Queue size: " + cVar.f498f.size(), null);
                                cVar.f499g.execute(new B7.c.b(c2434b, c1246k));
                                fVar.b("Closing task for report: " + c2434b.c(), null);
                                c1246k.d(c2434b);
                            } else {
                                cVar.a();
                                p293s7.f.f35828b.b("Dropping report due to queue being full: " + c2434b.c(), null);
                                cVar.f501i.f21539b.getAndIncrement();
                                c1246k.d(c2434b);
                            }
                        } else {
                            cVar.b(c2434b, c1246k);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                arrayList2.add(c1246k.f8920a.g(executor, new B.q(this, 18)));
            }
        }
        return W5.m.f(arrayList2);
    }
}
