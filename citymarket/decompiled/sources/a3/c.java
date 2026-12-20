package a3;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import com.genexus.android.core.activities.StartupActivity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import u3.g0;
import va.z;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final u3.d f449a;

    /* renamed from: b, reason: collision with root package name */
    private final List f450b;

    /* renamed from: c, reason: collision with root package name */
    private final List f451c;

    /* renamed from: d, reason: collision with root package name */
    private final List f452d;

    /* renamed from: e, reason: collision with root package name */
    private final List f453e;

    /* renamed from: f, reason: collision with root package name */
    private final List f454f;

    /* renamed from: g, reason: collision with root package name */
    private final HashSet f455g;

    /* renamed from: h, reason: collision with root package name */
    private final HashSet f456h;

    /* renamed from: i, reason: collision with root package name */
    private final HashSet f457i;

    /* renamed from: j, reason: collision with root package name */
    private final HashSet f458j;

    /* renamed from: k, reason: collision with root package name */
    private final AtomicInteger f459k;

    /* renamed from: l, reason: collision with root package name */
    private final b3.b f460l;

    /* renamed from: m, reason: collision with root package name */
    private final Application.ActivityLifecycleCallbacks f461m;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        a() {
        }

        private final boolean a(Activity activity) {
            if (activity instanceof StartupActivity) {
                return true;
            }
            if (g0.f34456a.p()) {
                g0.f34456a.m();
            }
            return false;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            aa.k.f(activity, "activity");
            Iterator it = c.this.f456h.iterator();
            while (it.hasNext()) {
                ((Application.ActivityLifecycleCallbacks) it.next()).onActivityCreated(activity, bundle);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            aa.k.f(activity, "activity");
            Iterator it = c.this.f456h.iterator();
            while (it.hasNext()) {
                ((Application.ActivityLifecycleCallbacks) it.next()).onActivityDestroyed(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            aa.k.f(activity, "activity");
            Iterator it = c.this.f456h.iterator();
            while (it.hasNext()) {
                ((Application.ActivityLifecycleCallbacks) it.next()).onActivityPaused(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            aa.k.f(activity, "activity");
            Iterator it = c.this.f456h.iterator();
            while (it.hasNext()) {
                ((Application.ActivityLifecycleCallbacks) it.next()).onActivityResumed(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            aa.k.f(activity, "activity");
            aa.k.f(bundle, "outState");
            Iterator it = c.this.f456h.iterator();
            while (it.hasNext()) {
                ((Application.ActivityLifecycleCallbacks) it.next()).onActivitySaveInstanceState(activity, bundle);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            aa.k.f(activity, "activity");
            if (!a(activity) && c.this.f459k.incrementAndGet() == 1) {
                Iterator it = c.this.f455g.iterator();
                while (it.hasNext()) {
                    ((k) it.next()).a(activity);
                }
            }
            Iterator it2 = c.this.f456h.iterator();
            while (it2.hasNext()) {
                ((Application.ActivityLifecycleCallbacks) it2.next()).onActivityStarted(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            aa.k.f(activity, "activity");
            if (!a(activity)) {
                int decrementAndGet = c.this.f459k.decrementAndGet();
                if (decrementAndGet < 0) {
                    throw new IllegalStateException("Internal error in activity count tracking. Counter is less than zero!".toString());
                }
                if (decrementAndGet == 0) {
                    Iterator it = c.this.f455g.iterator();
                    while (it.hasNext()) {
                        ((k) it.next()).b(activity);
                    }
                }
            }
            Iterator it2 = c.this.f456h.iterator();
            while (it2.hasNext()) {
                ((Application.ActivityLifecycleCallbacks) it2.next()).onActivityStopped(activity);
            }
        }
    }

    public c(u3.d dVar) {
        aa.k.f(dVar, "application");
        this.f449a = dVar;
        this.f450b = new ArrayList();
        this.f451c = new ArrayList();
        this.f452d = new ArrayList();
        this.f453e = new ArrayList();
        this.f454f = new ArrayList();
        this.f455g = new HashSet();
        this.f456h = new HashSet();
        this.f457i = new HashSet();
        this.f458j = new HashSet();
        this.f459k = new AtomicInteger(0);
        b3.b bVar = new b3.b();
        this.f460l = bVar;
        a aVar = new a();
        this.f461m = aVar;
        d(bVar);
        dVar.l().registerActivityLifecycleCallbacks(aVar);
    }

    private final boolean e() {
        Object systemService = this.f449a.l().getSystemService("activity");
        aa.k.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
        return runningAppProcesses != null && (runningAppProcesses.isEmpty() ^ true) && runningAppProcesses.get(0).importance <= 100;
    }

    public final void d(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        aa.k.f(activityLifecycleCallbacks, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f456h.add(activityLifecycleCallbacks);
    }

    public final boolean f() {
        return this.f459k.get() > 0 || !e();
    }

    public final void g(Activity activity, Context context) {
        aa.k.f(activity, "activity");
        HashSet<Application.ActivityLifecycleCallbacks> hashSet = this.f456h;
        ArrayList arrayList = new ArrayList();
        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : hashSet) {
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Application.ActivityLifecycleCallbacks activityLifecycleCallbacks2 = (Application.ActivityLifecycleCallbacks) it.next();
            aa.k.d(activityLifecycleCallbacks2, "null cannot be cast to non-null type com.genexus.android.core.application.LifecycleListeners.OnAttachActivityBaseContext");
            android.support.v4.media.session.b.a(activityLifecycleCallbacks2);
            throw null;
        }
    }

    public final void h(u3.d dVar) {
        aa.k.f(dVar, "application");
        Iterator it = this.f453e.iterator();
        while (it.hasNext()) {
            ((i) it.next()).a(dVar);
        }
        this.f453e.clear();
    }

    public final void i(s4.j jVar) {
        aa.k.f(jVar, "component");
        Iterator it = new ArrayList(this.f451c).iterator();
        while (it.hasNext()) {
            ((j) it.next()).b(jVar);
        }
    }

    public final void j(Dialog dialog) {
        aa.k.f(dialog, "dialog");
        Iterator it = this.f452d.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    public final void k(Dialog dialog) {
        aa.k.f(dialog, "dialog");
        Iterator it = this.f452d.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    public final void l(z zVar) {
        aa.k.f(zVar, "client");
        Iterator it = new ArrayList(this.f457i).iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    public final void m() {
        Iterator it = new ArrayList(this.f450b).iterator();
        while (it.hasNext()) {
            ((l) it.next()).c(this.f449a);
        }
    }

    public final void n(i iVar) {
        aa.k.f(iVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f453e.add(iVar);
    }

    public final void o(j jVar) {
        aa.k.f(jVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f451c.add(jVar);
    }

    public final void p(m mVar) {
        aa.k.f(mVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f454f.add(mVar);
    }

    public final void q(l lVar) {
        aa.k.f(lVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f450b.add(lVar);
    }

    public final void r(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        aa.k.f(activityLifecycleCallbacks, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f456h.remove(activityLifecycleCallbacks);
    }

    public final void s(j jVar) {
        aa.k.f(jVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f451c.remove(jVar);
    }

    public final void t(m mVar) {
        aa.k.f(mVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f454f.remove(mVar);
    }

    public final void u(l lVar) {
        aa.k.f(lVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f450b.remove(lVar);
    }
}
