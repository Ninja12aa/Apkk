package com.google.firebase.crashlytics.internal.common;

import android.app.ApplicationExitInfo;
import android.content.Context;
import com.google.android.gms.tasks.Continuation;
import com.google.firebase.crashlytics.internal.log.LogFileManager;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import com.google.firebase.crashlytics.internal.settings.SettingsDataProvider;
import com.google.firebase.crashlytics.internal.stacktrace.StackTraceTrimmingStrategy;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a0 implements CrashlyticsLifecycleEvents {

    /* renamed from: a, reason: collision with root package name */
    private final n f10378a;

    /* renamed from: b, reason: collision with root package name */
    private final s3.g f10379b;

    /* renamed from: c, reason: collision with root package name */
    private final t3.c f10380c;

    /* renamed from: d, reason: collision with root package name */
    private final LogFileManager f10381d;

    /* renamed from: e, reason: collision with root package name */
    private final c0 f10382e;

    a0(n nVar, s3.g gVar, t3.c cVar, LogFileManager logFileManager, c0 c0Var) {
        this.f10378a = nVar;
        this.f10379b = gVar;
        this.f10380c = cVar;
        this.f10381d = logFileManager;
        this.f10382e = c0Var;
    }

    private CrashlyticsReport.e.d c(CrashlyticsReport.e.d dVar) {
        return d(dVar, this.f10381d, this.f10382e);
    }

    private CrashlyticsReport.e.d d(CrashlyticsReport.e.d dVar, LogFileManager logFileManager, c0 c0Var) {
        CrashlyticsReport.e.d.b g6 = dVar.g();
        String c7 = logFileManager.c();
        if (c7 != null) {
            g6.d(CrashlyticsReport.e.d.AbstractC0116d.a().b(c7).a());
        } else {
            n3.e.f().i("No log data to include with this event.");
        }
        List j6 = j(c0Var.a());
        List j7 = j(c0Var.b());
        if (!j6.isEmpty()) {
            g6.b(dVar.b().g().c(q3.e.a(j6)).e(q3.e.a(j7)).a());
        }
        return g6.a();
    }

    private static CrashlyticsReport.a e(ApplicationExitInfo applicationExitInfo) {
        String str;
        try {
            str = f(applicationExitInfo.getTraceInputStream());
        } catch (IOException | NullPointerException e6) {
            n3.e.f().k("Could not get input trace in application exit info: " + applicationExitInfo.toString() + " Error: " + e6);
            str = null;
        }
        return CrashlyticsReport.a.a().b(applicationExitInfo.getImportance()).d(applicationExitInfo.getProcessName()).f(applicationExitInfo.getReason()).h(applicationExitInfo.getTimestamp()).c(applicationExitInfo.getPid()).e(applicationExitInfo.getPss()).g(applicationExitInfo.getRss()).i(str).a();
    }

    public static String f(InputStream inputStream) {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charset.forName(StandardCharsets.UTF_8.name())));
        while (true) {
            try {
                int read = bufferedReader.read();
                if (read != -1) {
                    sb.append((char) read);
                } else {
                    String sb2 = sb.toString();
                    bufferedReader.close();
                    return sb2;
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    public static a0 g(Context context, t tVar, FileStore fileStore, a aVar, LogFileManager logFileManager, c0 c0Var, StackTraceTrimmingStrategy stackTraceTrimmingStrategy, SettingsDataProvider settingsDataProvider) {
        return new a0(new n(context, tVar, aVar, stackTraceTrimmingStrategy), new s3.g(new File(fileStore.a()), settingsDataProvider), t3.c.c(context), logFileManager, c0Var);
    }

    private static List j(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(CrashlyticsReport.c.a().b((String) entry.getKey()).c((String) entry.getValue()).a());
        }
        Collections.sort(arrayList, new Comparator() { // from class: com.google.firebase.crashlytics.internal.common.y
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int compareTo;
                compareTo = ((CrashlyticsReport.c) obj).b().compareTo(((CrashlyticsReport.c) obj2).b());
                return compareTo;
            }
        });
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n(com.google.android.gms.tasks.c cVar) {
        if (cVar.n()) {
            o oVar = (o) cVar.j();
            n3.e.f().b("Crashlytics report successfully enqueued to DataTransport: " + oVar.c());
            this.f10379b.m(oVar.c());
            return true;
        }
        n3.e.f().l("Crashlytics report could not be enqueued to DataTransport", cVar.i());
        return false;
    }

    private void p(Throwable th, Thread thread, String str, String str2, long j6, boolean z6) {
        this.f10379b.E(c(this.f10378a.c(th, thread, str2, j6, 4, 8, z6)), str, str2.equals("crash"));
    }

    public void h(String str, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CrashlyticsReport.d.b c7 = ((NativeSessionFile) it.next()).c();
            if (c7 != null) {
                arrayList.add(c7);
            }
        }
        this.f10379b.o(str, CrashlyticsReport.d.a().b(q3.e.a(arrayList)).a());
    }

    public void i(long j6, String str) {
        this.f10379b.n(str, j6);
    }

    public boolean k() {
        return this.f10379b.x();
    }

    public List l() {
        return this.f10379b.A();
    }

    public void m(String str, long j6) {
        this.f10379b.F(this.f10378a.d(str, j6));
    }

    public void o(String str, ApplicationExitInfo applicationExitInfo, LogFileManager logFileManager, c0 c0Var) {
        if (applicationExitInfo.getTimestamp() < this.f10379b.w(str) || applicationExitInfo.getReason() != 6) {
            return;
        }
        CrashlyticsReport.e.d b7 = this.f10378a.b(e(applicationExitInfo));
        n3.e.f().b("Persisting anr for session " + str);
        this.f10379b.E(d(b7, logFileManager, c0Var), str, true);
    }

    public void q(Throwable th, Thread thread, String str, long j6) {
        n3.e.f().i("Persisting fatal event for session " + str);
        p(th, thread, str, "crash", j6, true);
    }

    public void r() {
        this.f10379b.l();
    }

    public com.google.android.gms.tasks.c s(Executor executor) {
        List B = this.f10379b.B();
        ArrayList arrayList = new ArrayList();
        Iterator it = B.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f10380c.e((o) it.next()).g(executor, new Continuation() { // from class: com.google.firebase.crashlytics.internal.common.z
                @Override // com.google.android.gms.tasks.Continuation
                public final Object a(com.google.android.gms.tasks.c cVar) {
                    boolean n6;
                    n6 = a0.this.n(cVar);
                    return Boolean.valueOf(n6);
                }
            }));
        }
        return com.google.android.gms.tasks.f.f(arrayList);
    }
}
