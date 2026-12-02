package com.google.firebase.crashlytics.internal.common;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.stacktrace.StackTraceTrimmingStrategy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class n {

    /* renamed from: e, reason: collision with root package name */
    private static final Map f10488e;

    /* renamed from: f, reason: collision with root package name */
    static final String f10489f;

    /* renamed from: a, reason: collision with root package name */
    private final Context f10490a;

    /* renamed from: b, reason: collision with root package name */
    private final t f10491b;

    /* renamed from: c, reason: collision with root package name */
    private final a f10492c;

    /* renamed from: d, reason: collision with root package name */
    private final StackTraceTrimmingStrategy f10493d;

    static {
        HashMap hashMap = new HashMap();
        f10488e = hashMap;
        hashMap.put("armeabi", 5);
        hashMap.put("armeabi-v7a", 6);
        hashMap.put("arm64-v8a", 9);
        hashMap.put("x86", 0);
        hashMap.put("x86_64", 1);
        f10489f = String.format(Locale.US, "Crashlytics Android SDK/%s", "18.2.1");
    }

    public n(Context context, t tVar, a aVar, StackTraceTrimmingStrategy stackTraceTrimmingStrategy) {
        this.f10490a = context;
        this.f10491b = tVar;
        this.f10492c = aVar;
        this.f10493d = stackTraceTrimmingStrategy;
    }

    private CrashlyticsReport.b a() {
        return CrashlyticsReport.b().h("18.2.1").d(this.f10492c.f10371a).e(this.f10491b.a()).b(this.f10492c.f10375e).c(this.f10492c.f10376f).g(4);
    }

    private static int e() {
        Integer num;
        String str = Build.CPU_ABI;
        if (TextUtils.isEmpty(str) || (num = (Integer) f10488e.get(str.toLowerCase(Locale.US))) == null) {
            return 7;
        }
        return num.intValue();
    }

    private CrashlyticsReport.e.d.a.b.AbstractC0106a f() {
        return CrashlyticsReport.e.d.a.b.AbstractC0106a.a().b(0L).d(0L).c(this.f10492c.f10374d).e(this.f10492c.f10372b).a();
    }

    private q3.e g() {
        return q3.e.b(f());
    }

    private CrashlyticsReport.e.d.a h(int i6, CrashlyticsReport.a aVar) {
        boolean z6;
        if (aVar.b() != 100) {
            z6 = true;
        } else {
            z6 = false;
        }
        return CrashlyticsReport.e.d.a.a().b(Boolean.valueOf(z6)).f(i6).d(m(aVar)).a();
    }

    private CrashlyticsReport.e.d.a i(int i6, w3.d dVar, Thread thread, int i7, int i8, boolean z6) {
        Boolean bool;
        boolean z7;
        ActivityManager.RunningAppProcessInfo j6 = g.j(this.f10492c.f10374d, this.f10490a);
        if (j6 != null) {
            if (j6.importance != 100) {
                z7 = true;
            } else {
                z7 = false;
            }
            bool = Boolean.valueOf(z7);
        } else {
            bool = null;
        }
        return CrashlyticsReport.e.d.a.a().b(bool).f(i6).d(n(dVar, thread, i7, i8, z6)).a();
    }

    private CrashlyticsReport.e.d.c j(int i6) {
        Double d6;
        d a7 = d.a(this.f10490a);
        Float b7 = a7.b();
        if (b7 != null) {
            d6 = Double.valueOf(b7.doubleValue());
        } else {
            d6 = null;
        }
        int c7 = a7.c();
        boolean o6 = g.o(this.f10490a);
        long s6 = g.s() - g.a(this.f10490a);
        return CrashlyticsReport.e.d.c.a().b(d6).c(c7).f(o6).e(i6).g(s6).d(g.b(Environment.getDataDirectory().getPath())).a();
    }

    private CrashlyticsReport.e.d.a.b.c k(w3.d dVar, int i6, int i7) {
        return l(dVar, i6, i7, 0);
    }

    private CrashlyticsReport.e.d.a.b.c l(w3.d dVar, int i6, int i7, int i8) {
        String str = dVar.f15381b;
        String str2 = dVar.f15380a;
        StackTraceElement[] stackTraceElementArr = dVar.f15382c;
        int i9 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        w3.d dVar2 = dVar.f15383d;
        if (i8 >= i7) {
            w3.d dVar3 = dVar2;
            while (dVar3 != null) {
                dVar3 = dVar3.f15383d;
                i9++;
            }
        }
        CrashlyticsReport.e.d.a.b.c.AbstractC0109a d6 = CrashlyticsReport.e.d.a.b.c.a().f(str).e(str2).c(q3.e.a(p(stackTraceElementArr, i6))).d(i9);
        if (dVar2 != null && i9 == 0) {
            d6.b(l(dVar2, i6, i7, i8 + 1));
        }
        return d6.a();
    }

    private CrashlyticsReport.e.d.a.b m(CrashlyticsReport.a aVar) {
        return CrashlyticsReport.e.d.a.b.a().b(aVar).e(u()).c(g()).a();
    }

    private CrashlyticsReport.e.d.a.b n(w3.d dVar, Thread thread, int i6, int i7, boolean z6) {
        return CrashlyticsReport.e.d.a.b.a().f(x(dVar, thread, i6, z6)).d(k(dVar, i6, i7)).e(u()).c(g()).a();
    }

    private CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b o(StackTraceElement stackTraceElement, CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b.AbstractC0115a abstractC0115a) {
        long j6;
        long j7 = 0;
        if (stackTraceElement.isNativeMethod()) {
            j6 = Math.max(stackTraceElement.getLineNumber(), 0L);
        } else {
            j6 = 0;
        }
        String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
        String fileName = stackTraceElement.getFileName();
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            j7 = stackTraceElement.getLineNumber();
        }
        return abstractC0115a.e(j6).f(str).b(fileName).d(j7).a();
    }

    private q3.e p(StackTraceElement[] stackTraceElementArr, int i6) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            arrayList.add(o(stackTraceElement, CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b.a().c(i6)));
        }
        return q3.e.a(arrayList);
    }

    private CrashlyticsReport.e.a q() {
        CrashlyticsReport.e.a.AbstractC0104a f6 = CrashlyticsReport.e.a.a().e(this.f10491b.f()).g(this.f10492c.f10375e).d(this.f10492c.f10376f).f(this.f10491b.a());
        String a7 = this.f10492c.f10377g.a();
        if (a7 != null) {
            f6.b("Unity").c(a7);
        }
        return f6.a();
    }

    private CrashlyticsReport.e r(String str, long j6) {
        return CrashlyticsReport.e.a().l(j6).i(str).g(f10489f).b(q()).k(t()).d(s()).h(3).a();
    }

    private CrashlyticsReport.e.c s() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        int e6 = e();
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long s6 = g.s();
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        boolean x6 = g.x(this.f10490a);
        int m6 = g.m(this.f10490a);
        return CrashlyticsReport.e.c.a().b(e6).f(Build.MODEL).c(availableProcessors).h(s6).d(blockCount).i(x6).j(m6).e(Build.MANUFACTURER).g(Build.PRODUCT).a();
    }

    private CrashlyticsReport.e.AbstractC0117e t() {
        return CrashlyticsReport.e.AbstractC0117e.a().d(3).e(Build.VERSION.RELEASE).b(Build.VERSION.CODENAME).c(g.y(this.f10490a)).a();
    }

    private CrashlyticsReport.e.d.a.b.AbstractC0110d u() {
        return CrashlyticsReport.e.d.a.b.AbstractC0110d.a().d("0").c("0").b(0L).a();
    }

    private CrashlyticsReport.e.d.a.b.AbstractC0112e v(Thread thread, StackTraceElement[] stackTraceElementArr) {
        return w(thread, stackTraceElementArr, 0);
    }

    private CrashlyticsReport.e.d.a.b.AbstractC0112e w(Thread thread, StackTraceElement[] stackTraceElementArr, int i6) {
        return CrashlyticsReport.e.d.a.b.AbstractC0112e.a().d(thread.getName()).c(i6).b(q3.e.a(p(stackTraceElementArr, i6))).a();
    }

    private q3.e x(w3.d dVar, Thread thread, int i6, boolean z6) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(w(thread, dVar.f15382c, i6));
        if (z6) {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if (!key.equals(thread)) {
                    arrayList.add(v(key, this.f10493d.a(entry.getValue())));
                }
            }
        }
        return q3.e.a(arrayList);
    }

    public CrashlyticsReport.e.d b(CrashlyticsReport.a aVar) {
        int i6 = this.f10490a.getResources().getConfiguration().orientation;
        return CrashlyticsReport.e.d.a().f("anr").e(aVar.h()).b(h(i6, aVar)).c(j(i6)).a();
    }

    public CrashlyticsReport.e.d c(Throwable th, Thread thread, String str, long j6, int i6, int i7, boolean z6) {
        int i8 = this.f10490a.getResources().getConfiguration().orientation;
        return CrashlyticsReport.e.d.a().f(str).e(j6).b(i(i8, new w3.d(th, this.f10493d), thread, i6, i7, z6)).c(j(i8)).a();
    }

    public CrashlyticsReport d(String str, long j6) {
        return a().i(r(str, j6)).a();
    }
}
