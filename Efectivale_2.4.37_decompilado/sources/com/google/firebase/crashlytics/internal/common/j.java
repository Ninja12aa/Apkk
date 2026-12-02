package com.google.firebase.crashlytics.internal.common;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.crashlytics.internal.NativeSessionFileProvider;
import com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.common.CrashlyticsUncaughtExceptionHandler;
import com.google.firebase.crashlytics.internal.log.LogFileManager;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import com.google.firebase.crashlytics.internal.settings.SettingsDataProvider;
import com.onesignal.outcomes.data.OutcomeEventsTable;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import q3.f;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class j {

    /* renamed from: t, reason: collision with root package name */
    static final FilenameFilter f10423t = new FilenameFilter() { // from class: com.google.firebase.crashlytics.internal.common.i
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            boolean startsWith;
            startsWith = str.startsWith(".ae");
            return startsWith;
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final Context f10424a;

    /* renamed from: b, reason: collision with root package name */
    private final p f10425b;

    /* renamed from: c, reason: collision with root package name */
    private final m f10426c;

    /* renamed from: d, reason: collision with root package name */
    private final c0 f10427d;

    /* renamed from: e, reason: collision with root package name */
    private final h f10428e;

    /* renamed from: f, reason: collision with root package name */
    private final t f10429f;

    /* renamed from: g, reason: collision with root package name */
    private final FileStore f10430g;

    /* renamed from: h, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.common.a f10431h;

    /* renamed from: i, reason: collision with root package name */
    private final LogFileManager.DirectoryProvider f10432i;

    /* renamed from: j, reason: collision with root package name */
    private final LogFileManager f10433j;

    /* renamed from: k, reason: collision with root package name */
    private final CrashlyticsNativeComponent f10434k;

    /* renamed from: l, reason: collision with root package name */
    private final String f10435l;

    /* renamed from: m, reason: collision with root package name */
    private final AnalyticsEventLogger f10436m;

    /* renamed from: n, reason: collision with root package name */
    private final a0 f10437n;

    /* renamed from: o, reason: collision with root package name */
    private CrashlyticsUncaughtExceptionHandler f10438o;

    /* renamed from: p, reason: collision with root package name */
    final com.google.android.gms.tasks.d f10439p = new com.google.android.gms.tasks.d();

    /* renamed from: q, reason: collision with root package name */
    final com.google.android.gms.tasks.d f10440q = new com.google.android.gms.tasks.d();

    /* renamed from: r, reason: collision with root package name */
    final com.google.android.gms.tasks.d f10441r = new com.google.android.gms.tasks.d();

    /* renamed from: s, reason: collision with root package name */
    final AtomicBoolean f10442s = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements Callable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f10443b;

        a(long j6) {
            this.f10443b = j6;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            Bundle bundle = new Bundle();
            bundle.putInt("fatal", 1);
            bundle.putLong("timestamp", this.f10443b);
            j.this.f10436m.a("_ae", bundle);
            return null;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements CrashlyticsUncaughtExceptionHandler.CrashListener {
        b() {
        }

        @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsUncaughtExceptionHandler.CrashListener
        public void a(SettingsDataProvider settingsDataProvider, Thread thread, Throwable th) {
            j.this.I(settingsDataProvider, thread, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class c implements Callable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f10446b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Throwable f10447e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ Thread f10448f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ SettingsDataProvider f10449g;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public class a implements SuccessContinuation {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Executor f10451a;

            a(Executor executor) {
                this.f10451a = executor;
            }

            @Override // com.google.android.gms.tasks.SuccessContinuation
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.google.android.gms.tasks.c a(u3.a aVar) {
                if (aVar == null) {
                    n3.e.f().k("Received null app settings, cannot send reports at crash time.");
                    return com.google.android.gms.tasks.f.e(null);
                }
                return com.google.android.gms.tasks.f.g(j.this.O(), j.this.f10437n.s(this.f10451a));
            }
        }

        c(long j6, Throwable th, Thread thread, SettingsDataProvider settingsDataProvider) {
            this.f10446b = j6;
            this.f10447e = th;
            this.f10448f = thread;
            this.f10449g = settingsDataProvider;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.google.android.gms.tasks.c call() {
            long H = j.H(this.f10446b);
            String C = j.this.C();
            if (C == null) {
                n3.e.f().d("Tried to write a fatal exception while no session was open.");
                return com.google.android.gms.tasks.f.e(null);
            }
            j.this.f10426c.a();
            j.this.f10437n.q(this.f10447e, this.f10448f, C, H);
            j.this.v(this.f10446b);
            j.this.s(this.f10449g);
            j.this.u();
            if (!j.this.f10425b.d()) {
                return com.google.android.gms.tasks.f.e(null);
            }
            Executor c7 = j.this.f10428e.c();
            return this.f10449g.a().p(c7, new a(c7));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class d implements SuccessContinuation {
        d() {
        }

        @Override // com.google.android.gms.tasks.SuccessContinuation
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.google.android.gms.tasks.c a(Void r12) {
            return com.google.android.gms.tasks.f.e(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class e implements SuccessContinuation {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.android.gms.tasks.c f10454a;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public class a implements Callable {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Boolean f10456b;

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
            /* renamed from: com.google.firebase.crashlytics.internal.common.j$e$a$a, reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public class C0100a implements SuccessContinuation {

                /* renamed from: a, reason: collision with root package name */
                final /* synthetic */ Executor f10458a;

                C0100a(Executor executor) {
                    this.f10458a = executor;
                }

                @Override // com.google.android.gms.tasks.SuccessContinuation
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public com.google.android.gms.tasks.c a(u3.a aVar) {
                    if (aVar != null) {
                        j.this.O();
                        j.this.f10437n.s(this.f10458a);
                        j.this.f10441r.e(null);
                        return com.google.android.gms.tasks.f.e(null);
                    }
                    n3.e.f().k("Received null app settings at app startup. Cannot send cached reports");
                    return com.google.android.gms.tasks.f.e(null);
                }
            }

            a(Boolean bool) {
                this.f10456b = bool;
            }

            @Override // java.util.concurrent.Callable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public com.google.android.gms.tasks.c call() {
                if (!this.f10456b.booleanValue()) {
                    n3.e.f().i("Deleting cached crash reports...");
                    j.q(j.this.K());
                    j.this.f10437n.r();
                    j.this.f10441r.e(null);
                    return com.google.android.gms.tasks.f.e(null);
                }
                n3.e.f().b("Sending cached crash reports...");
                j.this.f10425b.c(this.f10456b.booleanValue());
                Executor c7 = j.this.f10428e.c();
                return e.this.f10454a.p(c7, new C0100a(c7));
            }
        }

        e(com.google.android.gms.tasks.c cVar) {
            this.f10454a = cVar;
        }

        @Override // com.google.android.gms.tasks.SuccessContinuation
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.google.android.gms.tasks.c a(Boolean bool) {
            return j.this.f10428e.h(new a(bool));
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class f implements Callable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f10460b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f10461e;

        f(long j6, String str) {
            this.f10460b = j6;
            this.f10461e = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            if (!j.this.J()) {
                j.this.f10433j.g(this.f10460b, this.f10461e);
                return null;
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class g implements Callable {
        g() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            j.this.u();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(Context context, h hVar, t tVar, p pVar, FileStore fileStore, m mVar, com.google.firebase.crashlytics.internal.common.a aVar, c0 c0Var, LogFileManager logFileManager, LogFileManager.DirectoryProvider directoryProvider, a0 a0Var, CrashlyticsNativeComponent crashlyticsNativeComponent, AnalyticsEventLogger analyticsEventLogger) {
        this.f10424a = context;
        this.f10428e = hVar;
        this.f10429f = tVar;
        this.f10425b = pVar;
        this.f10430g = fileStore;
        this.f10426c = mVar;
        this.f10431h = aVar;
        this.f10427d = c0Var;
        this.f10433j = logFileManager;
        this.f10432i = directoryProvider;
        this.f10434k = crashlyticsNativeComponent;
        this.f10435l = aVar.f10377g.a();
        this.f10436m = analyticsEventLogger;
        this.f10437n = a0Var;
    }

    private static boolean A() {
        try {
            Class.forName("com.google.firebase.crash.FirebaseCrash");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private Context B() {
        return this.f10424a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String C() {
        List l6 = this.f10437n.l();
        if (!l6.isEmpty()) {
            return (String) l6.get(0);
        }
        return null;
    }

    private static long D() {
        return H(System.currentTimeMillis());
    }

    static List F(NativeSessionFileProvider nativeSessionFileProvider, String str, File file, byte[] bArr) {
        w wVar = new w(file);
        File c7 = wVar.c(str);
        File b7 = wVar.b(str);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.google.firebase.crashlytics.internal.common.e("logs_file", "logs", bArr));
        arrayList.add(new s("crash_meta_file", "metadata", nativeSessionFileProvider.f()));
        arrayList.add(new s("session_meta_file", OutcomeEventsTable.COLUMN_NAME_SESSION, nativeSessionFileProvider.e()));
        arrayList.add(new s("app_meta_file", "app", nativeSessionFileProvider.a()));
        arrayList.add(new s("device_meta_file", "device", nativeSessionFileProvider.c()));
        arrayList.add(new s("os_meta_file", "os", nativeSessionFileProvider.b()));
        arrayList.add(new s("minidump_file", "minidump", nativeSessionFileProvider.d()));
        arrayList.add(new s("user_meta_file", "user", c7));
        arrayList.add(new s("keys_file", "keys", b7));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long H(long j6) {
        return j6 / 1000;
    }

    private static File[] L(File file, FilenameFilter filenameFilter) {
        return x(file.listFiles(filenameFilter));
    }

    private File[] M(FilenameFilter filenameFilter) {
        return L(E(), filenameFilter);
    }

    private com.google.android.gms.tasks.c N(long j6) {
        if (A()) {
            n3.e.f().k("Skipping logging Crashlytics event to Firebase, FirebaseCrash exists");
            return com.google.android.gms.tasks.f.e(null);
        }
        n3.e.f().b("Logging app exception event to Firebase Analytics");
        return com.google.android.gms.tasks.f.c(new ScheduledThreadPoolExecutor(1), new a(j6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.android.gms.tasks.c O() {
        ArrayList arrayList = new ArrayList();
        for (File file : K()) {
            try {
                arrayList.add(N(Long.parseLong(file.getName().substring(3))));
            } catch (NumberFormatException unused) {
                n3.e.f().k("Could not parse app exception timestamp from file " + file.getName());
            }
            file.delete();
        }
        return com.google.android.gms.tasks.f.f(arrayList);
    }

    private com.google.android.gms.tasks.c R() {
        if (this.f10425b.d()) {
            n3.e.f().b("Automatic data collection is enabled. Allowing upload.");
            this.f10439p.e(Boolean.FALSE);
            return com.google.android.gms.tasks.f.e(Boolean.TRUE);
        }
        n3.e.f().b("Automatic data collection is disabled.");
        n3.e.f().i("Notifying that unsent reports are available.");
        this.f10439p.e(Boolean.TRUE);
        com.google.android.gms.tasks.c o6 = this.f10425b.g().o(new d());
        n3.e.f().b("Waiting for send/deleteUnsentReports to be called.");
        return e0.d(o6, this.f10440q.a());
    }

    private void S(String str) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30) {
            List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.f10424a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 1);
            if (historicalProcessExitReasons.size() != 0) {
                LogFileManager logFileManager = new LogFileManager(this.f10424a, this.f10432i, str);
                c0 c0Var = new c0();
                c0Var.c(new w(E()).e(str));
                this.f10437n.o(str, androidx.work.impl.utils.c.a(historicalProcessExitReasons.get(0)), logFileManager, c0Var);
                return;
            }
            return;
        }
        n3.e.f().i("ANR feature enabled, but device is API " + i6);
    }

    private static f.a n(t tVar, com.google.firebase.crashlytics.internal.common.a aVar, String str) {
        return f.a.b(tVar.f(), aVar.f10375e, aVar.f10376f, tVar.a(), q.a(aVar.f10373c).b(), str);
    }

    private static f.b o(Context context) {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return f.b.c(com.google.firebase.crashlytics.internal.common.g.l(), Build.MODEL, Runtime.getRuntime().availableProcessors(), com.google.firebase.crashlytics.internal.common.g.s(), statFs.getBlockCount() * statFs.getBlockSize(), com.google.firebase.crashlytics.internal.common.g.x(context), com.google.firebase.crashlytics.internal.common.g.m(context), Build.MANUFACTURER, Build.PRODUCT);
    }

    private static f.c p(Context context) {
        return f.c.a(Build.VERSION.RELEASE, Build.VERSION.CODENAME, com.google.firebase.crashlytics.internal.common.g.y(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void q(File[] fileArr) {
        if (fileArr != null) {
            for (File file : fileArr) {
                file.delete();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void t(boolean z6, SettingsDataProvider settingsDataProvider) {
        String str;
        List l6 = this.f10437n.l();
        if (l6.size() <= z6) {
            n3.e.f().i("No open sessions to be closed.");
            return;
        }
        String str2 = (String) l6.get(z6 ? 1 : 0);
        if (settingsDataProvider.b().a().f15270b) {
            S(str2);
        }
        if (this.f10434k.d(str2)) {
            y(str2);
            this.f10434k.a(str2);
        }
        if (z6 != 0) {
            str = (String) l6.get(0);
        } else {
            str = null;
        }
        this.f10437n.i(D(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        long D = D();
        String fVar = new com.google.firebase.crashlytics.internal.common.f(this.f10429f).toString();
        n3.e.f().b("Opening a new session with ID " + fVar);
        this.f10434k.b(fVar, String.format(Locale.US, "Crashlytics Android SDK/%s", l.i()), D, q3.f.b(n(this.f10429f, this.f10431h, this.f10435l), p(B()), o(B())));
        this.f10433j.e(fVar);
        this.f10437n.m(fVar, D);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(long j6) {
        try {
            new File(E(), ".ae" + j6).createNewFile();
        } catch (IOException e6) {
            n3.e.f().l("Could not create app exception marker file.", e6);
        }
    }

    private static File[] x(File[] fileArr) {
        if (fileArr == null) {
            return new File[0];
        }
        return fileArr;
    }

    private void y(String str) {
        n3.e.f().i("Finalizing native report for session " + str);
        NativeSessionFileProvider c7 = this.f10434k.c(str);
        File d6 = c7.d();
        if (d6 != null && d6.exists()) {
            long lastModified = d6.lastModified();
            LogFileManager logFileManager = new LogFileManager(this.f10424a, this.f10432i, str);
            File file = new File(G(), str);
            if (!file.mkdirs()) {
                n3.e.f().k("Couldn't create directory to store native session files, aborting.");
                return;
            }
            v(lastModified);
            List F = F(c7, str, E(), logFileManager.b());
            x.b(file, F);
            this.f10437n.h(str, F);
            logFileManager.a();
            return;
        }
        n3.e.f().k("No minidump data found for session " + str);
    }

    File E() {
        return this.f10430g.b();
    }

    File G() {
        return new File(E(), "native-sessions");
    }

    synchronized void I(SettingsDataProvider settingsDataProvider, Thread thread, Throwable th) {
        try {
            n3.e.f().b("Handling uncaught exception \"" + th + "\" from thread " + thread.getName());
            try {
                try {
                    e0.b(this.f10428e.h(new c(System.currentTimeMillis(), th, thread, settingsDataProvider)));
                } catch (Exception e6) {
                    n3.e.f().e("Error handling uncaught exception", e6);
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    boolean J() {
        CrashlyticsUncaughtExceptionHandler crashlyticsUncaughtExceptionHandler = this.f10438o;
        if (crashlyticsUncaughtExceptionHandler != null && crashlyticsUncaughtExceptionHandler.a()) {
            return true;
        }
        return false;
    }

    File[] K() {
        return M(f10423t);
    }

    void P() {
        this.f10428e.g(new g());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.android.gms.tasks.c Q(com.google.android.gms.tasks.c cVar) {
        if (!this.f10437n.k()) {
            n3.e.f().i("No crash reports are available to be sent.");
            this.f10439p.e(Boolean.FALSE);
            return com.google.android.gms.tasks.f.e(null);
        }
        n3.e.f().i("Crash reports are available to be sent.");
        return R().o(new e(cVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void T(long j6, String str) {
        this.f10428e.g(new f(j6, str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean r() {
        if (!this.f10426c.c()) {
            String C = C();
            if (C != null && this.f10434k.d(C)) {
                return true;
            }
            return false;
        }
        n3.e.f().i("Found previous crash marker.");
        this.f10426c.d();
        return true;
    }

    void s(SettingsDataProvider settingsDataProvider) {
        t(false, settingsDataProvider);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, SettingsDataProvider settingsDataProvider) {
        P();
        CrashlyticsUncaughtExceptionHandler crashlyticsUncaughtExceptionHandler = new CrashlyticsUncaughtExceptionHandler(new b(), settingsDataProvider, uncaughtExceptionHandler);
        this.f10438o = crashlyticsUncaughtExceptionHandler;
        Thread.setDefaultUncaughtExceptionHandler(crashlyticsUncaughtExceptionHandler);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean z(SettingsDataProvider settingsDataProvider) {
        this.f10428e.b();
        if (J()) {
            n3.e.f().k("Skipping session finalization because a crash has already occurred.");
            return false;
        }
        n3.e.f().i("Finalizing previously open sessions.");
        try {
            t(true, settingsDataProvider);
            n3.e.f().i("Closed all previously open sessions.");
            return true;
        } catch (Exception e6) {
            n3.e.f().e("Unable to finalize previously open sessions.", e6);
            return false;
        }
    }
}
