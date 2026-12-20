package com.google.firebase.crashlytics.internal.common;

import W5.C1246k;
import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.ProfilingManager;
import android.os.ProfilingResult;
import android.os.ProfilingTrigger;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Base64;
import android.util.JsonReader;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.model.C2460b;
import com.google.firebase.crashlytics.internal.model.C2461c;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.function.Predicate;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.common.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CrashlyticsController.java */
/* JADX INFO: loaded from: classes.dex */
public class C2449q {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final A7.c f21596t = new A7.c(1);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Charset f21597u = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f21598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H f21599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C f21600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p357w7.o f21601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p341v7.f f21602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final M f21603f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final A7.i f21604g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C2433a f21605h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p357w7.f f21606i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p293s7.a f21607j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p309t7.a f21608k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C2444l f21609l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Z f21610m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public F f21611n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.google.firebase.crashlytics.internal.settings.f f21612o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C1246k<Boolean> f21613p = new C1246k<>();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C1246k<Boolean> f21614q = new C1246k<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C1246k<Void> f21615r = new C1246k<>();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final AtomicBoolean f21616s = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.common.q$a */
    /* JADX INFO: compiled from: CrashlyticsController.java */
    public class a implements Callable<Task<Void>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f21617a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Throwable f21618b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Thread f21619c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.google.firebase.crashlytics.internal.settings.i f21620d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f21621e;

        public a(long j10, Throwable th, Thread thread, com.google.firebase.crashlytics.internal.settings.i iVar, boolean z10) {
            this.f21617a = j10;
            this.f21618b = th;
            this.f21619c = thread;
            this.f21620d = iVar;
            this.f21621e = z10;
        }

        @Override // java.util.concurrent.Callable
        public final Task<Void> call() throws Throwable {
            A7.c cVar = C2449q.f21596t;
            long j10 = this.f21617a;
            long j11 = j10 / 1000;
            C2449q c2449q = C2449q.this;
            String strI = c2449q.i();
            if (strI == null) {
                p293s7.f.f35828b.c("Tried to write a fatal exception while no session was open.", null);
                return W5.m.e(null);
            }
            c2449q.f21600c.a();
            Z z10 = c2449q.f21610m;
            z10.getClass();
            p293s7.f.f35828b.f("Persisting fatal event for session ".concat(strI));
            z10.g(this.f21618b, this.f21619c, CrashHianalyticsData.EVENT_ID_CRASH, new p357w7.c(strI, j11), true);
            c2449q.f(j10);
            com.google.firebase.crashlytics.internal.settings.i iVar = this.f21620d;
            c2449q.d(false, iVar, false);
            c2449q.e(new C2440h().f21582a, Boolean.valueOf(this.f21621e));
            return !c2449q.f21599b.b() ? W5.m.e(null) : ((com.google.firebase.crashlytics.internal.settings.f) iVar).f22089i.get().f8920a.m(c2449q.f21602e.f36690a, new C2448p(this, strI));
        }
    }

    public C2449q(Context context, M m10, H h10, A7.i iVar, C c10, C2433a c2433a, p357w7.o oVar, p357w7.f fVar, Z z10, p293s7.a aVar, p309t7.a aVar2, C2444l c2444l, p341v7.f fVar2) {
        this.f21598a = context;
        this.f21603f = m10;
        this.f21599b = h10;
        this.f21604g = iVar;
        this.f21600c = c10;
        this.f21605h = c2433a;
        this.f21601d = oVar;
        this.f21606i = fVar;
        this.f21607j = aVar;
        this.f21608k = aVar2;
        this.f21609l = c2444l;
        this.f21610m = z10;
        this.f21602e = fVar2;
    }

    public static void a(C2449q c2449q, String str, ProfilingResult profilingResult) {
        String resultFilePath;
        c2449q.getClass();
        if (profilingResult.getTriggerType() != 8 || (resultFilePath = profilingResult.getResultFilePath()) == null || resultFilePath.isEmpty()) {
            return;
        }
        try {
            c(c2449q.f21604g, str, "trigger-heap-dump-generated");
            p293s7.f.f35828b.b("Wrote heap dump generation marker", null);
        } catch (IOException unused) {
            p293s7.f.f35828b.c("Unable to create trigger file trigger-heap-dump-generated", null);
        }
    }

    public static W5.K b(C2449q c2449q) {
        W5.K kC;
        c2449q.getClass();
        ArrayList arrayList = new ArrayList();
        for (File file : A7.i.f(c2449q.f21604g.f164c.listFiles(f21596t))) {
            try {
                long j10 = Long.parseLong(file.getName().substring(3));
                try {
                    Class.forName("com.google.firebase.crash.FirebaseCrash");
                    p293s7.f.f35828b.g("Skipping logging Crashlytics event to Firebase, FirebaseCrash exists", null);
                    kC = W5.m.e(null);
                } catch (ClassNotFoundException unused) {
                    p293s7.f.f35828b.b("Logging app exception event to Firebase Analytics", null);
                    kC = W5.m.c(new ScheduledThreadPoolExecutor(1), new CallableC2452u(c2449q, j10));
                }
                arrayList.add(kC);
            } catch (NumberFormatException unused2) {
                p293s7.f.f35828b.g("Could not parse app exception timestamp from file " + file.getName(), null);
            }
            file.delete();
        }
        return W5.m.f(arrayList);
    }

    public static void c(A7.i iVar, String str, String str2) {
        if (iVar.c(str, str2).createNewFile()) {
            return;
        }
        p293s7.f.f35828b.b(androidx.camera.camera2.pipe.internal.j.m("Trigger file ", str2, " exists for session: ", str), null);
    }

    /* JADX WARN: Code duplicated, block: B:218:0x07fa  */
    /* JADX WARN: Code duplicated, block: B:35:0x0101  */
    /* JADX WARN: Code duplicated, block: B:80:0x0290  */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x0101, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v28, types: [int] */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r21v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24, types: [int] */
    /* JADX WARN: Type inference failed for: r8v65 */
    public final void d(boolean z10, com.google.firebase.crashlytics.internal.settings.i iVar, boolean z11) throws Throwable {
        ArrayList arrayList;
        boolean z12;
        String str;
        boolean z13;
        String[] list;
        InputStream inputStream;
        InputStream inputStreamH;
        List listEmptyList;
        String strC;
        List<CrashlyticsReport.a.AbstractC0251a> listUnmodifiableList;
        FileInputStream fileInputStream;
        p341v7.f.a();
        ArrayList arrayList2 = new ArrayList(this.f21610m.f21551b.d());
        if (arrayList2.size() <= z10) {
            p293s7.f.f35828b.f("No open sessions to be closed.");
            return;
        }
        final String str2 = (String) arrayList2.get(z10 == true ? 1 : 0);
        ?? r14 = 0;
        if (z11 && ((com.google.firebase.crashlytics.internal.settings.f) iVar).b().f22067b.f22074b) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.f21598a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons.size() != 0) {
                    p357w7.f fVar = new p357w7.f(this.f21604g, str2);
                    A7.i iVar2 = this.f21604g;
                    p341v7.f fVar2 = this.f21602e;
                    p357w7.h hVar = new p357w7.h(iVar2);
                    p357w7.o oVar = new p357w7.o(str2, iVar2, fVar2);
                    oVar.f36861d.f36865a.getReference().c(hVar.c(str2, false));
                    oVar.f36862e.f36865a.getReference().c(hVar.c(str2, true));
                    oVar.f36864g.set(hVar.d(str2), false);
                    p357w7.m mVar = oVar.f36863f;
                    File fileC = hVar.f36829a.c(str2, "rollouts-state");
                    arrayList = arrayList2;
                    if (fileC.exists()) {
                        ?? r13 = (fileC.length() > 0L ? 1 : (fileC.length() == 0L ? 0 : -1));
                        try {
                            if (r13 == 0) {
                                p357w7.h.g(fileC, "The file has a length of zero for session: " + str2);
                                listEmptyList = Collections.emptyList();
                            } else {
                                try {
                                    fileInputStream = new FileInputStream(fileC);
                                    try {
                                        listEmptyList = p357w7.h.b(CommonUtils.k(fileInputStream));
                                        p293s7.f.f35828b.b("Loaded rollouts state:\n" + listEmptyList + "\nfor session " + str2, null);
                                        CommonUtils.b(fileInputStream, "Failed to close rollouts state file.");
                                        r13 = fileInputStream;
                                    } catch (Exception e10) {
                                        e = e10;
                                        p293s7.f.f35828b.g("Error deserializing rollouts state.", e);
                                        p357w7.h.f(fileC);
                                        CommonUtils.b(fileInputStream, "Failed to close rollouts state file.");
                                        listEmptyList = Collections.emptyList();
                                        r13 = fileInputStream;
                                    }
                                } catch (Exception e11) {
                                    e = e11;
                                    fileInputStream = null;
                                } catch (Throwable th) {
                                    th = th;
                                    CommonUtils.b(r14, "Failed to close rollouts state file.");
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            r14 = r13;
                        }
                    } else {
                        p357w7.h.g(fileC, "The file has a length of zero for session: " + str2);
                        listEmptyList = Collections.emptyList();
                    }
                    synchronized (mVar) {
                        mVar.f36854a.clear();
                        if (listEmptyList.size() > mVar.f36855b) {
                            p293s7.f.f35828b.g("Ignored 0 entries when adding rollout assignments. Maximum allowable: " + mVar.f36855b, null);
                            mVar.f36854a.addAll(listEmptyList.subList(0, mVar.f36855b));
                        } else {
                            mVar.f36854a.addAll(listEmptyList);
                        }
                    }
                    Z z14 = this.f21610m;
                    ApplicationExitInfo applicationExitInfoE = z14.e(str2, historicalProcessExitReasons, new T());
                    if (applicationExitInfoE == null) {
                        p293s7.f.f35828b.f("No relevant ApplicationExitInfo occurred during session: " + str2);
                    } else {
                        try {
                            InputStream traceInputStream = applicationExitInfoE.getTraceInputStream();
                            strC = traceInputStream != null ? Z.c(traceInputStream) : null;
                        } catch (IOException e12) {
                            p293s7.f.f35828b.g("Could not get input trace in application exit info: " + applicationExitInfoE.toString() + " Error: " + e12, null);
                        }
                        C2461c.b bVar = new C2461c.b();
                        bVar.f21847d = applicationExitInfoE.getImportance();
                        bVar.f21853j = (byte) (bVar.f21853j | 4);
                        String processName = applicationExitInfoE.getProcessName();
                        if (processName == null) {
                            throw new NullPointerException("Null processName");
                        }
                        bVar.f21845b = processName;
                        bVar.f21846c = applicationExitInfoE.getReason();
                        bVar.f21853j = (byte) (bVar.f21853j | 2);
                        bVar.f21850g = applicationExitInfoE.getTimestamp();
                        bVar.f21853j = (byte) (bVar.f21853j | 32);
                        bVar.f21844a = applicationExitInfoE.getPid();
                        bVar.f21853j = (byte) (bVar.f21853j | 1);
                        bVar.f21848e = applicationExitInfoE.getPss();
                        bVar.f21853j = (byte) (bVar.f21853j | 8);
                        bVar.f21849f = applicationExitInfoE.getRss();
                        bVar.f21853j = (byte) (bVar.f21853j | 16);
                        bVar.f21851h = strC;
                        C2461c c2461cA = bVar.a();
                        D d10 = z14.f21550a;
                        int i11 = d10.f21497a.getResources().getConfiguration().orientation;
                        com.google.firebase.crashlytics.internal.model.n.b bVar2 = new com.google.firebase.crashlytics.internal.model.n.b();
                        bVar2.f21947b = "anr";
                        bVar2.f21946a = c2461cA.f21841g / 1000;
                        bVar2.f21952g = (byte) (bVar2.f21952g | 1);
                        if (((com.google.firebase.crashlytics.internal.settings.f) d10.f21501e).b().f22067b.f22075c) {
                            C2433a c2433a = d10.f21499c;
                            if (c2433a.f21559c.size() > 0) {
                                ArrayList arrayList3 = new ArrayList();
                                for (C2438f c2438f : c2433a.f21559c) {
                                    com.google.firebase.crashlytics.internal.model.d.b bVar3 = new com.google.firebase.crashlytics.internal.model.d.b();
                                    String str3 = c2438f.f21574a;
                                    if (str3 == null) {
                                        throw new NullPointerException("Null libraryName");
                                    }
                                    bVar3.f21858b = str3;
                                    String str4 = c2438f.f21575b;
                                    if (str4 == null) {
                                        throw new NullPointerException("Null arch");
                                    }
                                    bVar3.f21857a = str4;
                                    String str5 = c2438f.f21576c;
                                    if (str5 == null) {
                                        throw new NullPointerException("Null buildId");
                                    }
                                    bVar3.f21859c = str5;
                                    arrayList3.add(bVar3.a());
                                }
                                listUnmodifiableList = Collections.unmodifiableList(arrayList3);
                            } else {
                                listUnmodifiableList = null;
                            }
                        } else {
                            listUnmodifiableList = null;
                        }
                        C2461c.b bVar4 = new C2461c.b();
                        bVar4.f21847d = c2461cA.f21838d;
                        byte b10 = (byte) (bVar4.f21853j | 4);
                        bVar4.f21853j = b10;
                        String str6 = c2461cA.f21836b;
                        if (str6 == null) {
                            throw new NullPointerException("Null processName");
                        }
                        bVar4.f21845b = str6;
                        bVar4.f21846c = c2461cA.f21837c;
                        bVar4.f21850g = c2461cA.f21841g;
                        bVar4.f21844a = c2461cA.f21835a;
                        bVar4.f21848e = c2461cA.f21839e;
                        bVar4.f21849f = c2461cA.f21840f;
                        bVar4.f21853j = (byte) (((byte) (((byte) (((byte) (((byte) (b10 | 2)) | 32)) | 1)) | 8)) | 16);
                        bVar4.f21851h = c2461cA.f21842h;
                        bVar4.f21852i = listUnmodifiableList;
                        C2461c c2461cA2 = bVar4.a();
                        boolean z15 = c2461cA2.f21838d != 100;
                        com.google.firebase.crashlytics.internal.model.o.b bVar5 = new com.google.firebase.crashlytics.internal.model.o.b();
                        bVar5.f21963d = Boolean.valueOf(z15);
                        String processName2 = c2461cA2.f21836b;
                        int i12 = c2461cA2.f21835a;
                        int i13 = c2461cA2.f21838d;
                        p293s7.h hVar2 = d10.f21502f;
                        hVar2.getClass();
                        Intrinsics.checkNotNullParameter(processName2, "processName");
                        bVar5.f21964e = p293s7.h.a(hVar2, processName2, i12, i13, 8);
                        bVar5.f21966g = i11;
                        bVar5.f21967h = (byte) (bVar5.f21967h | 1);
                        com.google.firebase.crashlytics.internal.model.p.b bVar6 = new com.google.firebase.crashlytics.internal.model.p.b();
                        bVar6.f21976c = c2461cA2;
                        com.google.firebase.crashlytics.internal.model.s.b bVar7 = new com.google.firebase.crashlytics.internal.model.s.b();
                        bVar7.f22003a = "0";
                        bVar7.f22004b = "0";
                        bVar7.f22005c = 0L;
                        bVar7.f22006d = (byte) (bVar7.f22006d | 1);
                        bVar6.f21978e = bVar7.a();
                        List<CrashlyticsReport.f.d.a.b.AbstractC0255a> listA = d10.a();
                        if (listA == null) {
                            throw new NullPointerException("Null binaries");
                        }
                        bVar6.f21979f = listA;
                        bVar5.f21960a = bVar6.a();
                        bVar2.f21948c = bVar5.a();
                        bVar2.f21949d = d10.b(i11);
                        com.google.firebase.crashlytics.internal.model.n nVarA = bVar2.a();
                        p293s7.f.f35828b.b("Persisting anr for session " + str2, null);
                        z14.f21551b.e(Z.b(Z.a(nVarA, fVar, oVar, Collections.emptyMap()), oVar), str2, true);
                    }
                } else {
                    arrayList = arrayList2;
                    p293s7.f.f35828b.f("No ApplicationExitInfo available. Session: " + str2);
                }
            } else {
                arrayList = arrayList2;
                p293s7.f.f35828b.f("ANR feature enabled, but device is API " + i10);
            }
        } else {
            arrayList = arrayList2;
            p293s7.f.f35828b.f("ANR feature disabled.");
        }
        if (z11 && this.f21607j.hasCrashDataForSession(str2)) {
            p293s7.f fVar3 = p293s7.f.f35828b;
            fVar3.f("Finalizing native report for session " + str2);
            p293s7.g sessionFileProvider = this.f21607j.getSessionFileProvider(str2);
            File fileE = sessionFileProvider.e();
            CrashlyticsReport.a aVarD = sessionFileProvider.d();
            if (fileE == null || !fileE.exists()) {
                fVar3.g("No minidump data found for session " + str2, null);
            }
            if (aVarD == null) {
                fVar3.e("No Tombstones data found for session " + str2);
            }
            if ((fileE == null || !fileE.exists()) && aVarD == null) {
                fVar3.g("No native core present", null);
            } else {
                long jLastModified = fileE.lastModified();
                A7.i iVar3 = this.f21604g;
                p357w7.f fVar4 = new p357w7.f(iVar3, str2);
                File fileB = iVar3.b(str2);
                if (fileB.isDirectory()) {
                    f(jLastModified);
                    byte[] bArrC = fVar4.f36827b.c();
                    File fileC2 = iVar3.c(str2, "user-data");
                    File fileC3 = iVar3.c(str2, "keys");
                    File fileC4 = iVar3.c(str2, "rollouts-state");
                    ArrayList<P> arrayList4 = new ArrayList();
                    arrayList4.add(new C2439g("logs_file", "logs", bArrC));
                    arrayList4.add(new K("crash_meta_file", "metadata", sessionFileProvider.g()));
                    arrayList4.add(new K("session_meta_file", "session", sessionFileProvider.f()));
                    arrayList4.add(new K("app_meta_file", "app", sessionFileProvider.a()));
                    arrayList4.add(new K("device_meta_file", "device", sessionFileProvider.c()));
                    arrayList4.add(new K("os_meta_file", "os", sessionFileProvider.b()));
                    File fileE2 = sessionFileProvider.e();
                    arrayList4.add((fileE2 == null || !fileE2.exists()) ? new C2439g("minidump_file", "minidump", new byte[]{0}) : new K("minidump_file", "minidump", fileE2));
                    arrayList4.add(new K("user_meta_file", "user", fileC2));
                    arrayList4.add(new K("keys_file", "keys", fileC3));
                    arrayList4.add(new K("rollouts_file", "rollouts", fileC4));
                    for (P p10 : arrayList4) {
                        try {
                            inputStreamH = p10.h();
                            if (inputStreamH != null) {
                                try {
                                    Q.a(new File(fileB, p10.a()), inputStreamH);
                                } catch (IOException unused) {
                                } catch (Throwable th3) {
                                    th = th3;
                                    inputStream = inputStreamH;
                                    CommonUtils.c(inputStream);
                                    throw th;
                                }
                            }
                        } catch (IOException unused2) {
                            inputStreamH = null;
                        } catch (Throwable th4) {
                            th = th4;
                            inputStream = null;
                        }
                        CommonUtils.c(inputStreamH);
                    }
                    p293s7.f fVar5 = p293s7.f.f35828b;
                    fVar5.b("CrashlyticsController#finalizePreviousNativeSession", null);
                    Z z16 = this.f21610m;
                    z16.getClass();
                    fVar5.b("SessionReportingCoordinator#finalizeSessionWithNativeEvent", null);
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it = arrayList4.iterator();
                    while (it.hasNext()) {
                        CrashlyticsReport.d.b bVarB = ((P) it.next()).b();
                        if (bVarB != null) {
                            arrayList5.add(bVarB);
                        }
                    }
                    com.google.firebase.crashlytics.internal.model.f.b bVar8 = new com.google.firebase.crashlytics.internal.model.f.b();
                    List<CrashlyticsReport.d.b> listUnmodifiableList2 = Collections.unmodifiableList(arrayList5);
                    if (listUnmodifiableList2 == null) {
                        throw new NullPointerException("Null files");
                    }
                    bVar8.f21866a = listUnmodifiableList2;
                    com.google.firebase.crashlytics.internal.model.f fVar6 = new com.google.firebase.crashlytics.internal.model.f(listUnmodifiableList2, bVar8.f21867b);
                    A7.g gVar = z16.f21551b;
                    A7.i iVar4 = gVar.f158b;
                    File fileC5 = iVar4.c(str2, "report");
                    p293s7.f.f35828b.b("Writing native session report for " + str2 + " to file: " + fileC5, null);
                    String strD = gVar.f160d.d(str2);
                    try {
                        p388y7.a aVar = A7.g.f154g;
                        String strF = A7.g.f(fileC5);
                        aVar.getClass();
                        C2460b.C0269b c0269b = new C2460b.C0269b((C2460b) p388y7.a.j(strF));
                        c0269b.f21831j = null;
                        c0269b.f21832k = fVar6;
                        C2460b c2460bA = c0269b.a();
                        if (aVarD != null) {
                            C2460b.C0269b c0269b2 = new C2460b.C0269b(c2460bA);
                            c0269b2.f21833l = aVarD;
                            c2460bA = c0269b2.a();
                        }
                        A7.g.g(new File(iVar4.f168g, str2), p388y7.a.f37852a.a(c2460bA.n(strD)));
                    } catch (IOException e13) {
                        p293s7.f.f35828b.g("Could not synthesize final native report file for " + fileC5, e13);
                    }
                    fVar4.f36827b.d();
                } else {
                    fVar3.g("Couldn't create directory to store native session files, aborting.", null);
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 37) {
            Context context = this.f21598a;
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            p293s7.f.f35828b.b("Collecting ProfilingManager info...", null);
            C2441i c2441i = new C2441i(1);
            A7.i iVar5 = this.f21604g;
            iVar5.getClass();
            File file = new File(iVar5.f165d, str2);
            file.mkdirs();
            List listF = A7.i.f(file.listFiles(c2441i));
            List<ApplicationExitInfo> historicalProcessExitReasons2 = activityManager.getHistoricalProcessExitReasons(null, 0, 0);
            final boolean zAnyMatch = listF.stream().anyMatch(new A7.d(1));
            final boolean zAnyMatch2 = listF.stream().anyMatch(new C2445m());
            final File filesDir = context.getFilesDir();
            W w10 = new W();
            final Z z17 = this.f21610m;
            (z17.e(str2, historicalProcessExitReasons2, w10) != null ? Optional.of(7) : z17.e(str2, historicalProcessExitReasons2, new X()) != null ? Optional.of(8) : Optional.empty()).ifPresent(new Consumer() { // from class: com.google.firebase.crashlytics.internal.common.U
                /* JADX WARN: Code duplicated, block: B:21:0x0069  */
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    boolean z18;
                    boolean zAnyMatch3;
                    Integer num = (Integer) obj;
                    A7.g gVar2 = z17.f21551b;
                    com.google.firebase.crashlytics.internal.model.h.a aVar2 = null;
                    boolean z19 = zAnyMatch2;
                    String str7 = str2;
                    if (z19) {
                        z18 = true;
                    } else {
                        z18 = false;
                        if (num.intValue() == 7) {
                            final long jLastModified2 = gVar2.f158b.c(str7, "start-time").lastModified();
                            File file2 = new File(filesDir, "profiling");
                            if (file2.exists() && file2.isDirectory()) {
                                File[] fileArrListFiles = file2.listFiles(new A7.b(1));
                                if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                                    p293s7.f.f35828b.b("No heap dumps present", null);
                                } else {
                                    zAnyMatch3 = Arrays.stream(fileArrListFiles).anyMatch(new Predicate() { // from class: com.google.firebase.crashlytics.internal.common.V
                                        @Override // java.util.function.Predicate
                                        public final boolean test(Object obj2) {
                                            File file3 = (File) obj2;
                                            long jLastModified3 = file3.lastModified();
                                            p293s7.f fVar7 = p293s7.f.f35828b;
                                            StringBuilder sbM = android.support.v4.media.session.c.m(jLastModified3, "Perfetto file [lmt=", ", sst=");
                                            long j10 = jLastModified2;
                                            sbM.append(j10);
                                            sbM.append("] ");
                                            sbM.append(file3.getName());
                                            fVar7.b(sbM.toString(), null);
                                            return jLastModified3 >= j10;
                                        }
                                    });
                                }
                                if (zAnyMatch3) {
                                    z18 = true;
                                }
                            } else {
                                p293s7.f.f35828b.b("Directory profiling/ doesn't exit", null);
                            }
                            zAnyMatch3 = false;
                            if (zAnyMatch3) {
                                z18 = true;
                            }
                        }
                    }
                    p293s7.f fVar7 = p293s7.f.f35828b;
                    StringBuilder sb2 = new StringBuilder("Trigger present; ");
                    sb2.append(num);
                    sb2.append(", heap dump collection enabled? ");
                    boolean z20 = zAnyMatch;
                    sb2.append(z20 ? "yes" : "no");
                    sb2.append(", heap dump generated? ");
                    sb2.append(z18 ? "yes" : "no");
                    fVar7.b(sb2.toString(), null);
                    com.google.firebase.crashlytics.internal.model.h.b bVar9 = new com.google.firebase.crashlytics.internal.model.h.b();
                    com.google.firebase.crashlytics.internal.model.i.b bVar10 = new com.google.firebase.crashlytics.internal.model.i.b();
                    bVar10.f21877a = num.intValue();
                    byte b11 = (byte) (bVar10.f21880d | 1);
                    bVar10.f21878b = z20;
                    bVar10.f21879c = z18;
                    bVar10.f21880d = (byte) (((byte) (b11 | 2)) | 4);
                    com.google.firebase.crashlytics.internal.model.i iVarA = bVar10.a();
                    bVar9.f21873a = iVarA;
                    com.google.firebase.crashlytics.internal.model.h hVar3 = new com.google.firebase.crashlytics.internal.model.h(iVarA, aVar2);
                    gVar2.getClass();
                    try {
                        A7.g.f154g.getClass();
                        A7.g.g(gVar2.f158b.c(str7, "profiling-manager-info"), p388y7.a.f37852a.a(hVar3));
                    } catch (IOException e14) {
                        p293s7.f.f35828b.g("Could not persist Profiling Manager info " + str7, e14);
                    }
                }
            });
        }
        if (z10 != 0) {
            z12 = false;
            str = (String) arrayList.get(0);
        } else {
            z12 = false;
            this.f21609l.e(null);
            str = null;
        }
        Z z18 = this.f21610m;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        A7.g gVar2 = z18.f21551b;
        A7.i iVar6 = gVar2.f158b;
        iVar6.a(".com.google.firebase.crashlytics");
        iVar6.a(".com.google.firebase.crashlytics-ndk");
        if (!iVar6.f162a.isEmpty()) {
            iVar6.a(".com.google.firebase.crashlytics.files.v1");
            final String str7 = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator;
            File file2 = iVar6.f163b;
            if (file2.exists() && (list = file2.list(new FilenameFilter() { // from class: A7.h
                @Override // java.io.FilenameFilter
                public final boolean accept(File file3, String str8) {
                    return str8.startsWith(str7);
                }
            })) != null) {
                int length = list.length;
                for (?? r10 = z12; r10 < length; r10++) {
                    iVar6.a(list[r10]);
                }
            }
        }
        NavigableSet<String> navigableSetD = gVar2.d();
        if (str != null) {
            navigableSetD.remove(str);
        }
        if (navigableSetD.size() > 8) {
            while (navigableSetD.size() > 8) {
                String str8 = (String) navigableSetD.last();
                p293s7.f.f35828b.b("Removing session over cap: " + str8, null);
                A7.i.e(new File(iVar6.f165d, str8));
                navigableSetD.remove(str8);
            }
        }
        for (String str9 : navigableSetD) {
            p293s7.f fVar7 = p293s7.f.f35828b;
            fVar7.f("Finalizing report for session " + str9);
            A7.b bVar9 = A7.g.f156i;
            File file3 = new File(iVar6.f165d, str9);
            file3.mkdirs();
            List listF2 = A7.i.f(file3.listFiles(bVar9));
            if (listF2.isEmpty()) {
                fVar7.f("Session " + str9 + " has no events.");
            } else {
                Collections.sort(listF2);
                ArrayList arrayList6 = new ArrayList();
                Iterator it2 = listF2.iterator();
                boolean z19 = z12;
                while (true) {
                    boolean zHasNext = it2.hasNext();
                    p388y7.a aVar2 = A7.g.f154g;
                    if (!zHasNext) {
                        if (!arrayList6.isEmpty()) {
                            String strD2 = new p357w7.h(iVar6).d(str9);
                            String strD3 = gVar2.f160d.d(str9);
                            File fileC6 = iVar6.c(str9, "report");
                            try {
                                String strF2 = A7.g.f(fileC6);
                                aVar2.getClass();
                                CrashlyticsReport crashlyticsReportN = p388y7.a.j(strF2).o(jCurrentTimeMillis, strD2, z19).n(strD3);
                                if (((C2460b) crashlyticsReportN).f21819k == null) {
                                    throw new IllegalStateException("Reports without sessions cannot have events added to them.");
                                }
                                C2460b.C0269b c0269b3 = new C2460b.C0269b((C2460b) crashlyticsReportN);
                                com.google.firebase.crashlytics.internal.model.j.b bVarM = ((C2460b) crashlyticsReportN).f21819k.m();
                                bVarM.f21903k = arrayList6;
                                c0269b3.f21831j = bVarM.a();
                                C2460b c2460bA2 = c0269b3.a();
                                CrashlyticsReport.f fVar8 = c2460bA2.f21819k;
                                if (fVar8 != null) {
                                    try {
                                        p293s7.f.f35828b.b("appQualitySessionId: " + strD3, null);
                                        A7.g.g(z19 ? new File(iVar6.f167f, fVar8.h()) : new File(iVar6.f166e, fVar8.h()), p388y7.a.f37852a.a(c2460bA2));
                                        break;
                                    } catch (IOException e14) {
                                        e = e14;
                                        p293s7.f.f35828b.g("Could not synthesize final report file for " + fileC6, e);
                                        break;
                                    }
                                }
                                e = e14;
                            } catch (IOException e15) {
                                e = e15;
                            }
                            p293s7.f.f35828b.g("Could not synthesize final report file for " + fileC6, e);
                            break;
                            break;
                        }
                        p293s7.f.f35828b.g("Could not parse event files for session " + str9, null);
                    } else {
                        File file4 = (File) it2.next();
                        try {
                            String strF3 = A7.g.f(file4);
                            aVar2.getClass();
                            try {
                                JsonReader jsonReader = new JsonReader(new StringReader(strF3));
                                try {
                                    CrashlyticsReport.f.d dVarE = p388y7.a.e(jsonReader);
                                    jsonReader.close();
                                    arrayList6.add(gVar2.a(str9, dVarE));
                                    if (z19) {
                                        z13 = true;
                                    } else {
                                        String name = file4.getName();
                                        if (name.startsWith("event") && name.endsWith(BundleUtil.UNDERLINE_TAG)) {
                                            z13 = true;
                                        } else {
                                            z13 = z12;
                                        }
                                    }
                                    z19 = z13;
                                } catch (Throwable th5) {
                                    try {
                                        jsonReader.close();
                                    } catch (Throwable th6) {
                                        th5.addSuppressed(th6);
                                    }
                                    throw th5;
                                }
                            } catch (IllegalStateException e16) {
                                throw new IOException(e16);
                            }
                        } catch (IOException e17) {
                            p293s7.f.f35828b.g("Could not add event to report for " + file4, e17);
                        }
                    }
                }
                A7.i.e(new File(iVar6.f165d, str9));
            }
            A7.i.e(new File(iVar6.f165d, str9));
        }
        int i14 = ((com.google.firebase.crashlytics.internal.settings.f) gVar2.f159c).b().f22066a.f22078b;
        ArrayList arrayListC = gVar2.c();
        int size = arrayListC.size();
        if (size <= i14) {
            return;
        }
        Iterator it3 = arrayListC.subList(i14, size).iterator();
        while (it3.hasNext()) {
            ((File) it3.next()).delete();
        }
    }

    public final void e(String str, Boolean bool) {
        Integer num;
        Map mapUnmodifiableMap;
        List listUnmodifiableList;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        p293s7.f fVar = p293s7.f.f35828b;
        fVar.b("Opening a new session with ID " + str, null);
        Locale locale = Locale.US;
        M m10 = this.f21603f;
        C2433a c2433a = this.f21605h;
        p372x7.b bVar = new p372x7.b(m10.f21533c, c2433a.f21562f, c2433a.f21563g, ((C2435c) m10.c()).f21569a, DeliveryMechanism.determineFrom(c2433a.f21560d).getId(), c2433a.f21564h);
        String str2 = Build.VERSION.RELEASE;
        String str3 = Build.VERSION.CODENAME;
        p372x7.d dVar = new p372x7.d(str2, str3, CommonUtils.i());
        Context context = this.f21598a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        int iOrdinal = CommonUtils.Architecture.getValue().ordinal();
        String str4 = Build.MODEL;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jA = CommonUtils.a(context);
        boolean zH = CommonUtils.h();
        int iE = CommonUtils.e();
        String str5 = Build.MANUFACTURER;
        String str6 = Build.PRODUCT;
        this.f21607j.prepareNativeSession(str, "Crashlytics Android SDK/21.0.1", jCurrentTimeMillis, new p372x7.a(bVar, dVar, new p372x7.c(iOrdinal, str4, iAvailableProcessors, jA, blockCount, zH, iE, str5, str6)));
        if (bool.booleanValue() && str != null) {
            p357w7.o oVar = this.f21601d;
            synchronized (oVar.f36860c) {
                oVar.f36860c = str;
                p357w7.e reference = oVar.f36861d.f36865a.getReference();
                synchronized (reference) {
                    mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(reference.f36822a));
                }
                p357w7.m mVar = oVar.f36863f;
                synchronized (mVar) {
                    listUnmodifiableList = Collections.unmodifiableList(new ArrayList(mVar.f36854a));
                }
                oVar.f36859b.f36691b.a(new Cc.e(oVar, str, mapUnmodifiableMap, listUnmodifiableList));
            }
        }
        p357w7.f fVar2 = this.f21606i;
        fVar2.f36827b.a();
        fVar2.f36827b = p357w7.f.f36825c;
        if (str != null) {
            fVar2.f36827b = new p357w7.k(fVar2.f36826a.c(str, "userlog"), 65536);
        }
        this.f21609l.e(str);
        Z z10 = this.f21610m;
        D d10 = z10.f21550a;
        d10.getClass();
        Charset charset = CrashlyticsReport.f21655a;
        C2460b.C0269b c0269b = new C2460b.C0269b();
        c0269b.f21822a = "21.0.1";
        C2433a c2433a2 = d10.f21499c;
        String str7 = c2433a2.f21557a;
        if (str7 == null) {
            throw new NullPointerException("Null gmpAppId");
        }
        c0269b.f21823b = str7;
        M m11 = d10.f21498b;
        String str8 = ((C2435c) m11.c()).f21569a;
        if (str8 == null) {
            throw new NullPointerException("Null installationUuid");
        }
        c0269b.f21825d = str8;
        c0269b.f21826e = ((C2435c) m11.c()).f21570b;
        c0269b.f21827f = ((C2435c) m11.c()).f21571c;
        String str9 = c2433a2.f21562f;
        if (str9 == null) {
            throw new NullPointerException("Null buildVersion");
        }
        c0269b.f21829h = str9;
        String str10 = c2433a2.f21563g;
        if (str10 == null) {
            throw new NullPointerException("Null displayVersion");
        }
        c0269b.f21830i = str10;
        c0269b.f21824c = 4;
        c0269b.f21834m = (byte) (c0269b.f21834m | 1);
        com.google.firebase.crashlytics.internal.model.j.b bVar2 = new com.google.firebase.crashlytics.internal.model.j.b();
        bVar2.b(false);
        bVar2.f21896d = jCurrentTimeMillis;
        bVar2.f21905m = (byte) (bVar2.f21905m | 1);
        if (str == null) {
            throw new NullPointerException("Null identifier");
        }
        bVar2.f21894b = str;
        String str11 = D.f21496h;
        if (str11 == null) {
            throw new NullPointerException("Null generator");
        }
        bVar2.f21893a = str11;
        com.google.firebase.crashlytics.internal.model.k.b bVar3 = new com.google.firebase.crashlytics.internal.model.k.b();
        String str12 = m11.f21533c;
        if (str12 == null) {
            throw new NullPointerException("Null identifier");
        }
        bVar3.f21913a = str12;
        bVar3.f21914b = str9;
        bVar3.f21915c = str10;
        bVar3.f21917e = ((C2435c) m11.c()).f21569a;
        p293s7.e eVar = c2433a2.f21564h;
        bVar3.f21918f = eVar.a().f35826a;
        bVar3.f21919g = eVar.a().f35827b;
        bVar2.f21899g = bVar3.a();
        com.google.firebase.crashlytics.internal.model.B.b bVar4 = new com.google.firebase.crashlytics.internal.model.B.b();
        bVar4.f21648a = 3;
        bVar4.f21652e = (byte) (bVar4.f21652e | 1);
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        bVar4.f21649b = str2;
        if (str3 == null) {
            throw new NullPointerException("Null buildVersion");
        }
        bVar4.f21650c = str3;
        bVar4.f21651d = CommonUtils.i();
        bVar4.f21652e = (byte) (bVar4.f21652e | 2);
        bVar2.f21901i = bVar4.a();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        String str13 = Build.CPU_ABI;
        int iIntValue = 7;
        if (!TextUtils.isEmpty(str13) && (num = (Integer) D.f21495g.get(str13.toLowerCase(locale))) != null) {
            iIntValue = num.intValue();
        }
        int iAvailableProcessors2 = Runtime.getRuntime().availableProcessors();
        long jA2 = CommonUtils.a(d10.f21497a);
        long blockCount2 = ((long) statFs2.getBlockCount()) * ((long) statFs2.getBlockSize());
        boolean zH2 = CommonUtils.h();
        int iE2 = CommonUtils.e();
        com.google.firebase.crashlytics.internal.model.m.b bVar5 = new com.google.firebase.crashlytics.internal.model.m.b();
        bVar5.f21930a = iIntValue;
        byte b10 = (byte) (bVar5.f21939j | 1);
        bVar5.f21939j = b10;
        if (str4 == null) {
            throw new NullPointerException("Null model");
        }
        bVar5.f21931b = str4;
        bVar5.f21932c = iAvailableProcessors2;
        bVar5.f21933d = jA2;
        bVar5.f21934e = blockCount2;
        bVar5.f21935f = zH2;
        bVar5.f21936g = iE2;
        bVar5.f21939j = (byte) (((byte) (((byte) (((byte) (((byte) (b10 | 2)) | 4)) | 8)) | 16)) | 32);
        if (str5 == null) {
            throw new NullPointerException("Null manufacturer");
        }
        bVar5.f21937h = str5;
        if (str6 == null) {
            throw new NullPointerException("Null modelClass");
        }
        bVar5.f21938i = str6;
        bVar2.f21902j = bVar5.a();
        bVar2.f21904l = 3;
        bVar2.f21905m = (byte) (bVar2.f21905m | 4);
        c0269b.f21831j = bVar2.a();
        C2460b c2460bA = c0269b.a();
        A7.i iVar = z10.f21551b.f158b;
        CrashlyticsReport.f fVar3 = c2460bA.f21819k;
        if (fVar3 == null) {
            fVar.b("Could not get session for report", null);
            return;
        }
        String strH = fVar3.h();
        try {
            A7.g.f154g.getClass();
            A7.g.g(iVar.c(strH, "report"), p388y7.a.f37852a.a(c2460bA));
            File fileC = iVar.c(strH, "start-time");
            long j10 = fVar3.j();
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(fileC), A7.g.f152e);
            try {
                outputStreamWriter.write("");
                fileC.setLastModified(j10 * 1000);
                outputStreamWriter.close();
            } catch (Throwable th) {
                try {
                    outputStreamWriter.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (IOException e10) {
            p293s7.f.f35828b.b("Could not persist report for session " + strH, e10);
        }
    }

    public final void f(long j10) {
        try {
            A7.i iVar = this.f21604g;
            String str = ".ae" + j10;
            iVar.getClass();
            if (new File(iVar.f164c, str).createNewFile()) {
            } else {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e10) {
            p293s7.f.f35828b.g("Could not create app exception marker file.", e10);
        }
    }

    /* JADX WARN: Type inference failed for: r2v8, types: [com.google.firebase.crashlytics.internal.common.n] */
    public final void g(final String str) {
        ExecutorService executorService = this.f21602e.f36691b.f36686a;
        ProfilingManager profilingManagerD = Bc.b.d(this.f21598a.getSystemService(Bc.a.f()));
        boolean z10 = this.f21612o.b().f22072g.f22076a;
        p293s7.f.d().e("Registering with ProfilingManager; heap dump collection is ".concat(z10 ? "enabled" : "disabled"));
        if (z10) {
            try {
                c(this.f21604g, str, "trigger-heap-dump-collection-enabled");
                p293s7.f.f35828b.b("Wrote heap dump collection enabled marker", null);
            } catch (IOException unused) {
                p293s7.f.f35828b.c("Unable to create trigger file trigger-heap-dump-collection-enabled", null);
            }
        }
        profilingManagerD.addProfilingTriggers(androidx.camera.camera2.pipe.internal.j.q(new ProfilingTrigger.Builder(7).build(), new ProfilingTrigger.Builder(8).build()));
        profilingManagerD.registerForAllProfilingResults(executorService, new Consumer() { // from class: com.google.firebase.crashlytics.internal.common.n
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                C2449q.a(this.f21591a, str, (ProfilingResult) obj);
            }
        });
    }

    public final boolean h(com.google.firebase.crashlytics.internal.settings.f fVar) throws Throwable {
        p341v7.f.a();
        F f10 = this.f21611n;
        if (f10 != null && f10.f21508e.get()) {
            p293s7.f.f35828b.g("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        p293s7.f fVar2 = p293s7.f.f35828b;
        fVar2.f("Finalizing previously open sessions.");
        try {
            d(true, fVar, true);
            fVar2.f("Closed all previously open sessions.");
            return true;
        } catch (Exception e10) {
            p293s7.f.f35828b.c("Unable to finalize previously open sessions.", e10);
            return false;
        }
    }

    public final String i() {
        NavigableSet navigableSetD = this.f21610m.f21551b.d();
        if (navigableSetD.isEmpty()) {
            return null;
        }
        return (String) navigableSetD.first();
    }

    public final String j() throws IOException {
        InputStream resourceAsStream;
        Context context = this.f21598a;
        int iF = CommonUtils.f(context, "com.google.firebase.crashlytics.version_control_info", "string");
        String string = iF == 0 ? null : context.getResources().getString(iF);
        if (string != null) {
            p293s7.f.f35828b.b("Read version control info from string resource", null);
            return Base64.encodeToString(string.getBytes(f21597u), 0);
        }
        ClassLoader classLoader = getClass().getClassLoader();
        if (classLoader == null) {
            p293s7.f.f35828b.g("Couldn't get Class Loader", null);
            resourceAsStream = null;
        } else {
            resourceAsStream = classLoader.getResourceAsStream("META-INF/version-control-info.textproto");
        }
        if (resourceAsStream == null) {
            if (resourceAsStream != null) {
                resourceAsStream.close();
            }
            p293s7.f.f35828b.e("No version control information found");
            return null;
        }
        try {
            p293s7.f.f35828b.b("Read version control info from file", null);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i10 = resourceAsStream.read(bArr);
                    if (i10 == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        String strEncodeToString = Base64.encodeToString(byteArray, 0);
                        resourceAsStream.close();
                        return strEncodeToString;
                    }
                    byteArrayOutputStream.write(bArr, 0, i10);
                    try {
                        resourceAsStream.close();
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
            resourceAsStream.close();
            throw th4;
        }
    }

    public final synchronized void k(@NonNull com.google.firebase.crashlytics.internal.settings.i iVar, @NonNull Thread thread, @NonNull Throwable th, boolean z10) {
        try {
            p293s7.f.f35828b.b("Handling uncaught exception \"" + th + "\" from thread " + thread.getName(), null);
            if (!z10) {
                Z7.a.a();
            }
            Task taskB = this.f21602e.f36690a.b(new a(System.currentTimeMillis(), th, thread, iVar, z10));
            if (!z10) {
                try {
                    try {
                        b0.a(taskB);
                    } catch (Exception e10) {
                        p293s7.f.f35828b.c("Error handling uncaught exception", e10);
                    }
                } catch (TimeoutException unused) {
                    p293s7.f.f35828b.c("Cannot send reports. Timed out while fetching settings.", null);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void l() {
        try {
            String strJ = j();
            if (strJ != null) {
                m("com.crashlytics.version-control-info", strJ);
                p293s7.f.f35828b.e("Saved version control info");
            }
        } catch (IOException e10) {
            p293s7.f.f35828b.g("Unable to save version control info", e10);
        }
    }

    public final void m(String str, String str2) {
        try {
            this.f21601d.f36862e.b(str, str2);
        } catch (IllegalArgumentException e10) {
            Context context = this.f21598a;
            if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                throw e10;
            }
            p293s7.f.f35828b.c("Attempting to set custom attribute with null key, ignoring.", null);
        }
    }

    public final void n(W5.K k10) {
        W5.K k11;
        W5.K kA;
        A7.i iVar = this.f21610m.f21551b.f158b;
        boolean zIsEmpty = A7.i.f(iVar.f166e.listFiles()).isEmpty();
        C1246k<Boolean> c1246k = this.f21613p;
        if (zIsEmpty && A7.i.f(iVar.f167f.listFiles()).isEmpty() && A7.i.f(iVar.f168g.listFiles()).isEmpty()) {
            p293s7.f.f35828b.f("No crash reports are available to be sent.");
            c1246k.d(Boolean.FALSE);
            return;
        }
        p293s7.f fVar = p293s7.f.f35828b;
        fVar.f("Crash reports are available to be sent.");
        H h10 = this.f21599b;
        if (h10.b()) {
            fVar.b("Automatic data collection is enabled. Allowing upload.", null);
            c1246k.d(Boolean.FALSE);
            kA = W5.m.e(Boolean.TRUE);
        } else {
            fVar.b("Automatic data collection is disabled.", null);
            fVar.f("Notifying that unsent reports are available.");
            c1246k.d(Boolean.TRUE);
            synchronized (h10.f21511c) {
                k11 = h10.f21512d.f8920a;
            }
            Task taskL = k11.l(new r(this));
            fVar.b("Waiting for send/deleteUnsentReports to be called.", null);
            kA = p341v7.a.a(taskL, this.f21614q.f8920a);
        }
        kA.m(this.f21602e.f36690a, new C2451t(this, k10));
    }
}
