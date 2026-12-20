package com.medallia.digital.mobilesdk;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
final class q3 implements Application.ActivityLifecycleCallbacks, l8 {

    /* renamed from: m, reason: collision with root package name */
    private static q3 f24146m;

    /* renamed from: b, reason: collision with root package name */
    private long f24148b;

    /* renamed from: c, reason: collision with root package name */
    private long f24149c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f24150d;

    /* renamed from: h, reason: collision with root package name */
    private Integer f24154h;

    /* renamed from: i, reason: collision with root package name */
    private String f24155i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f24156j;

    /* renamed from: l, reason: collision with root package name */
    private ComponentCallbacks2 f24158l;

    /* renamed from: a, reason: collision with root package name */
    private int f24147a = 0;

    /* renamed from: e, reason: collision with root package name */
    private final ArrayList<g> f24151e = new ArrayList<>();

    /* renamed from: f, reason: collision with root package name */
    private final ArrayList<h> f24152f = new ArrayList<>();

    /* renamed from: g, reason: collision with root package name */
    private final ArrayList<f> f24153g = new ArrayList<>();

    /* renamed from: k, reason: collision with root package name */
    private final List<Activity> f24157k = new ArrayList();

    class a implements ComponentCallbacks2 {
        a() {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
            int i10 = g4.c().b().getResources().getConfiguration().orientation;
            if ((i10 == 1 || i10 == 2) && !q3.this.f24150d && q3.this.f24157k.size() > 0) {
                q3.this.f24156j = true;
            }
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i10) {
        }
    }

    class b extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f24160a;

        b(long j10) {
            this.f24160a = j10;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            if (q3.this.f24151e != null) {
                Iterator it = new ArrayList(q3.this.f24151e).iterator();
                while (it.hasNext()) {
                    g gVar = (g) it.next();
                    if (gVar != null) {
                        gVar.a(this.f24160a);
                    }
                }
            }
        }
    }

    class c extends t4 {
        c() {
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            if (q3.this.f24152f != null) {
                Iterator it = new ArrayList(q3.this.f24152f).iterator();
                while (it.hasNext()) {
                    h hVar = (h) it.next();
                    if (hVar != null) {
                        hVar.onBackground();
                    }
                }
            }
        }
    }

    class d extends t4 {
        d() {
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            if (q3.this.f24152f != null) {
                Iterator it = q3.this.f24152f.iterator();
                while (it.hasNext()) {
                    h hVar = (h) it.next();
                    if (hVar != null) {
                        hVar.onForeground();
                    }
                }
            }
        }
    }

    class e extends t4 {
        e() {
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            if (q3.this.f24153g != null) {
                Iterator it = q3.this.f24153g.iterator();
                while (it.hasNext()) {
                    f fVar = (f) it.next();
                    if (fVar != null) {
                        fVar.b();
                    }
                }
            }
        }
    }

    protected interface f {
        void a();

        void b();
    }

    protected interface g {
        void a(long j10);
    }

    protected interface h {
        void onBackground();

        void onForeground();
    }

    private q3() {
        j();
    }

    public static q3 b() {
        if (f24146m == null) {
            f24146m = new q3();
        }
        return f24146m;
    }

    private void g() {
        v7.b().a().execute(new e());
    }

    private void h() {
        v7.b().a().execute(new c());
    }

    private void i() {
        v7.b().a().execute(new d());
    }

    private void j() {
        try {
            g4.c().a().registerActivityLifecycleCallbacks(this);
            k();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    private void k() {
        this.f24158l = new a();
        g4.c().b().registerComponentCallbacks(this.f24158l);
    }

    private void m() {
        if (this.f24158l != null) {
            g4.c().b().unregisterComponentCallbacks(this.f24158l);
        }
    }

    String a() {
        return this.f24155i;
    }

    protected Long c() {
        if (this.f24148b == 0) {
            return 0L;
        }
        return Long.valueOf(System.currentTimeMillis() - this.f24148b);
    }

    @Override // com.medallia.digital.mobilesdk.l8
    public void clearAndDisconnect() {
        ArrayList<h> arrayList = this.f24152f;
        if (arrayList != null) {
            arrayList.clear();
        }
        ArrayList<g> arrayList2 = this.f24151e;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        l();
        f24146m = null;
    }

    protected Long d() {
        if (this.f24149c == 0) {
            return 0L;
        }
        return Long.valueOf(System.currentTimeMillis() - this.f24149c);
    }

    protected boolean f() {
        return this.f24150d;
    }

    protected void l() {
        try {
            g4.c().a().unregisterActivityLifecycleCallbacks(this);
            m();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        this.f24155i = activity.getClass().getName();
        this.f24154h = Integer.valueOf(activity.hashCode());
        int i10 = this.f24147a + 1;
        this.f24147a = i10;
        if (i10 == 1) {
            b(activity);
        }
        g4.c().a(activity);
        this.f24156j = false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.f24157k.remove(activity);
        if (this.f24157k.isEmpty()) {
            return;
        }
        g4.c().a(this.f24157k.get(0));
        g();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        try {
            this.f24157k.add(activity);
            g();
            this.f24155i = activity.getClass().getName();
            this.f24154h = Integer.valueOf(activity.hashCode());
            Context baseContext = g4.c().d().getBaseContext();
            if (baseContext == null || baseContext.getClass().getName().equals(this.f24155i)) {
                return;
            }
            g4.c().a(activity);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Integer num = this.f24154h;
        if (num == null || num.intValue() != activity.hashCode() || this.f24147a < 1) {
            this.f24155i = activity.getClass().getName();
            this.f24154h = Integer.valueOf(activity.hashCode());
            int i10 = this.f24147a + 1;
            this.f24147a = i10;
            if (i10 == 1 && (!this.f24156j || !activity.isChangingConfigurations())) {
                b(activity);
            }
            this.f24156j = false;
            g4.c().a(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        try {
            int i10 = this.f24147a - 1;
            this.f24147a = i10;
            if (i10 == 0) {
                this.f24150d = true;
            }
            if (this.f24150d && (!this.f24156j || !activity.isChangingConfigurations())) {
                g4.c().a((Context) null);
                h();
                this.f24148b = System.currentTimeMillis();
                this.f24149c = 0L;
                this.f24154h = null;
                z3.b("Application is in background");
            }
            if (this.f24153g == null || !this.f24157k.isEmpty()) {
                return;
            }
            Iterator<f> it = this.f24153g.iterator();
            while (it.hasNext()) {
                f next = it.next();
                if (next != null) {
                    next.a();
                }
            }
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    private void a(long j10) {
        v7.b().a().execute(new b(j10));
    }

    boolean e() {
        return a("com.medallia.digital.mobilesdk.MedalliaFullFormActivity") || a("com.medallia.digital.mobilesdk.MedalliaModalFormActivity");
    }

    private void b(Activity activity) {
        if (this.f24150d) {
            this.f24150d = false;
            g4.a(activity.getApplication());
            a(c().longValue());
            i();
            this.f24149c = System.currentTimeMillis();
            this.f24148b = 0L;
            z3.b("Application is in foreground");
        }
    }

    protected void a(Activity activity) {
        if (activity == null || this.f24154h != null) {
            return;
        }
        this.f24147a++;
        this.f24155i = activity.getClass().getName();
        this.f24154h = Integer.valueOf(activity.hashCode());
        this.f24157k.add(activity);
        this.f24150d = false;
    }

    public void a(f fVar) {
        ArrayList<f> arrayList = this.f24153g;
        if (arrayList == null || fVar == null) {
            return;
        }
        arrayList.add(fVar);
    }

    public void b(f fVar) {
        ArrayList<f> arrayList = this.f24153g;
        if (arrayList == null || fVar == null) {
            return;
        }
        arrayList.remove(fVar);
    }

    public void a(g gVar) {
        ArrayList<g> arrayList = this.f24151e;
        if (arrayList == null || gVar == null) {
            return;
        }
        arrayList.add(gVar);
    }

    public void b(g gVar) {
        ArrayList<g> arrayList = this.f24151e;
        if (arrayList == null || gVar == null) {
            return;
        }
        arrayList.remove(gVar);
    }

    public void a(h hVar) {
        if (hVar != null) {
            try {
                ArrayList<h> arrayList = this.f24152f;
                if (arrayList == null || arrayList.contains(hVar)) {
                    return;
                }
                this.f24152f.add(hVar);
            } catch (Exception e10) {
                z3.c(e10.getMessage());
            }
        }
    }

    public void b(h hVar) {
        if (hVar != null) {
            try {
                ArrayList<h> arrayList = this.f24152f;
                if (arrayList == null) {
                    return;
                }
                arrayList.remove(hVar);
            } catch (Exception e10) {
                z3.c(e10.getMessage());
            }
        }
    }

    protected boolean a(String str) {
        String a10 = a();
        List<Activity> list = this.f24157k;
        if (list != null && !list.isEmpty()) {
            a10 = this.f24157k.get(0).getClass().getName();
        }
        return a10 != null && a10.equals(str);
    }
}
