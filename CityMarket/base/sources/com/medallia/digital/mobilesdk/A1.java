package com.medallia.digital.mobilesdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.InterfaceC1494q;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
final class A1 implements Application.ActivityLifecycleCallbacks, InterfaceC2533g4, DefaultLifecycleObserver {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static A1 f23122l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f23123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f23124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f23125c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Integer f23129g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f23130h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f23132j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f23133k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList<g> f23126d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayList<h> f23127e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayList<f> f23128f = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<Activity> f23131i = new ArrayList();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            androidx.lifecycle.C.f15228i.getClass();
            androidx.lifecycle.C.f15229j.f15235f.a(A1.this);
        }
    }

    public class b extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f23135a;

        public b(long j10) {
            this.f23135a = j10;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            if (A1.this.f23126d != null) {
                ArrayList arrayList = new ArrayList(A1.this.f23126d);
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    g gVar = (g) obj;
                    if (gVar != null) {
                        gVar.a(this.f23135a);
                    }
                }
            }
        }
    }

    public class c extends RunnableC2573n2 {
        public c() {
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            if (A1.this.f23127e != null) {
                ArrayList arrayList = new ArrayList(A1.this.f23127e);
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    h hVar = (h) obj;
                    if (hVar != null) {
                        hVar.onBackground();
                    }
                }
            }
        }
    }

    public class d extends RunnableC2573n2 {
        public d() {
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            ArrayList arrayList = A1.this.f23127e;
            if (arrayList != null) {
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    h hVar = (h) obj;
                    if (hVar != null) {
                        hVar.onForeground();
                    }
                }
            }
        }
    }

    public class e extends RunnableC2573n2 {
        public e() {
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            ArrayList arrayList = A1.this.f23128f;
            if (arrayList != null) {
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    f fVar = (f) obj;
                    if (fVar != null) {
                        fVar.b();
                    }
                }
            }
        }
    }

    public interface f {
        void a();

        void b();
    }

    public interface g {
        void a(long j10);
    }

    public interface h {
        void onBackground();

        void onForeground();
    }

    private A1() {
        j();
    }

    private void a(long j10) {
        S3.b().a().execute(new b(j10));
    }

    public static synchronized A1 b() {
        try {
            if (f23122l == null) {
                f23122l = new A1();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f23122l;
    }

    private void b(Activity activity) {
        if (this.f23125c) {
            this.f23125c = false;
            S1.a(activity.getApplication());
            a(c().longValue());
            i();
            this.f23124b = System.currentTimeMillis();
            this.f23123a = 0L;
            J1.b("Application is in foreground");
        }
    }

    private void g() {
        S3.b().a().execute(new e());
    }

    private void h() {
        S3.b().a().execute(new c());
    }

    private void i() {
        S3.b().a().execute(new d());
    }

    private void j() {
        try {
            S1.c().a().registerActivityLifecycleCallbacks(this);
            S3.b().c().execute(new a());
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public String a() {
        return this.f23130h;
    }

    public void a(Activity activity) {
        J1.b("setCurrentActivityRunning was called");
        if (this.f23132j || activity == null || this.f23129g != null) {
            return;
        }
        this.f23130h = activity.getClass().getName();
        this.f23129g = Integer.valueOf(activity.hashCode());
        this.f23131i.add(activity);
        b(activity);
        this.f23125c = false;
        this.f23132j = true;
        this.f23133k = true;
        J1.b("setCurrentActivityRunning done");
    }

    public void a(f fVar) {
        ArrayList<f> arrayList = this.f23128f;
        if (arrayList == null || fVar == null) {
            return;
        }
        arrayList.add(fVar);
    }

    public void a(g gVar) {
        ArrayList<g> arrayList = this.f23126d;
        if (arrayList == null || gVar == null) {
            return;
        }
        arrayList.add(gVar);
    }

    public void a(h hVar) {
        if (hVar != null) {
            try {
                ArrayList<h> arrayList = this.f23127e;
                if (arrayList == null || arrayList.contains(hVar)) {
                    return;
                }
                this.f23127e.add(hVar);
            } catch (Exception e10) {
                J1.c(e10.getMessage());
            }
        }
    }

    public boolean a(String str) {
        String strA = a();
        if (this.f23132j && strA != null && strA.equals(str)) {
            J1.b("isActivityRunning current activity: ".concat(strA));
            return true;
        }
        List<Activity> list = this.f23131i;
        if (list != null && !list.isEmpty()) {
            strA = this.f23131i.get(0).getClass().getName();
        }
        J1.b(B.l.k("isActivityRunning current activity: ", strA));
        return strA != null && strA.equals(str);
    }

    public void b(f fVar) {
        ArrayList<f> arrayList = this.f23128f;
        if (arrayList == null || fVar == null) {
            return;
        }
        arrayList.remove(fVar);
    }

    public void b(g gVar) {
        ArrayList<g> arrayList = this.f23126d;
        if (arrayList == null || gVar == null) {
            return;
        }
        arrayList.remove(gVar);
    }

    public void b(h hVar) {
        if (hVar != null) {
            try {
                ArrayList<h> arrayList = this.f23127e;
                if (arrayList == null) {
                    return;
                }
                arrayList.remove(hVar);
            } catch (Exception e10) {
                J1.c(e10.getMessage());
            }
        }
    }

    public Long c() {
        if (this.f23123a == 0) {
            return 0L;
        }
        return Long.valueOf(System.currentTimeMillis() - this.f23123a);
    }

    @Override // com.medallia.digital.mobilesdk.InterfaceC2533g4
    public void clearAndDisconnect() {
        ArrayList<h> arrayList = this.f23127e;
        if (arrayList != null) {
            arrayList.clear();
        }
        ArrayList<g> arrayList2 = this.f23126d;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        k();
        f23122l = null;
    }

    public Long d() {
        if (this.f23124b == 0) {
            return 0L;
        }
        return Long.valueOf(System.currentTimeMillis() - this.f23124b);
    }

    public boolean e() {
        return a("com.medallia.digital.mobilesdk.MedalliaFullFormActivity") || a("com.medallia.digital.mobilesdk.MedalliaModalFormActivity");
    }

    public boolean f() {
        return this.f23125c;
    }

    public void k() {
        try {
            S1.c().a().unregisterActivityLifecycleCallbacks(this);
            androidx.lifecycle.C.f15228i.getClass();
            androidx.lifecycle.C.f15229j.f15235f.c(this);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        this.f23130h = activity.getClass().getName();
        this.f23129g = Integer.valueOf(activity.hashCode());
        if (this.f23125c) {
            b(activity);
        }
        S1.c().a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.f23131i.remove(activity);
        if (this.f23131i.isEmpty()) {
            return;
        }
        S1.c().a(this.f23131i.get(0));
        g();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        try {
            if (this.f23132j && this.f23133k) {
                this.f23133k = false;
            } else {
                this.f23131i.add(activity);
            }
            g();
            this.f23130h = activity.getClass().getName();
            this.f23129g = Integer.valueOf(activity.hashCode());
            Context baseContext = S1.c().d().getBaseContext();
            if (baseContext == null || baseContext.getClass().getName().equals(this.f23130h)) {
                return;
            }
            S1.c().a(activity);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Integer num = this.f23129g;
        if (num == null || num.intValue() != activity.hashCode()) {
            this.f23130h = activity.getClass().getName();
            this.f23129g = Integer.valueOf(activity.hashCode());
            if (this.f23125c) {
                b(activity);
            }
            S1.c().a(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onCreate(@NotNull InterfaceC1494q interfaceC1494q) {
        super.onCreate(interfaceC1494q);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onDestroy(@NotNull InterfaceC1494q interfaceC1494q) {
        super.onDestroy(interfaceC1494q);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onPause(@NotNull InterfaceC1494q interfaceC1494q) {
        super.onPause(interfaceC1494q);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onResume(@NotNull InterfaceC1494q interfaceC1494q) {
        super.onResume(interfaceC1494q);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onStart(@NotNull InterfaceC1494q interfaceC1494q) {
        super.onStart(interfaceC1494q);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(@NonNull InterfaceC1494q interfaceC1494q) {
        try {
            J1.b("LifecycleOwner onStop");
            this.f23125c = true;
            S1.c().a((Context) null);
            h();
            this.f23123a = System.currentTimeMillis();
            this.f23124b = 0L;
            this.f23129g = null;
            ArrayList<f> arrayList = this.f23128f;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                f fVar = arrayList.get(i10);
                i10++;
                f fVar2 = fVar;
                if (fVar2 != null) {
                    fVar2.a();
                }
            }
            J1.b("Application is in background");
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }
}
