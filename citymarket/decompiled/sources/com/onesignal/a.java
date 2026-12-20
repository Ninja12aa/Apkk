package com.onesignal;

import android.app.Activity;
import android.content.res.Configuration;
import android.view.ViewTreeObserver;
import com.google.maps.android.BuildConfig;
import com.onesignal.f3;
import com.onesignal.w3;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
class a implements f3.b {

    /* renamed from: d, reason: collision with root package name */
    private static final Map f24902d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    private static final Map f24903e = new ConcurrentHashMap();

    /* renamed from: f, reason: collision with root package name */
    private static final Map f24904f = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    private final OSFocusHandler f24905a;

    /* renamed from: b, reason: collision with root package name */
    private Activity f24906b = null;

    /* renamed from: c, reason: collision with root package name */
    private boolean f24907c = false;

    static abstract class b {
        b() {
        }

        abstract void a(Activity activity);

        void b(Activity activity) {
        }
    }

    static class c implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a, reason: collision with root package name */
        private final f3.c f24908a;

        /* renamed from: b, reason: collision with root package name */
        private final f3.b f24909b;

        /* renamed from: c, reason: collision with root package name */
        private final String f24910c;

        private c(f3.b bVar, f3.c cVar, String str) {
            this.f24909b = bVar;
            this.f24908a = cVar;
            this.f24910c = str;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (s3.l(new WeakReference(w3.R()))) {
                return;
            }
            this.f24909b.a(this.f24910c, this);
            this.f24908a.c();
        }
    }

    public a(OSFocusHandler oSFocusHandler) {
        this.f24905a = oSFocusHandler;
    }

    private void e() {
        w3.w wVar = w3.w.DEBUG;
        w3.g1(wVar, "ActivityLifecycleHandler handleFocus, nextResumeIsFirstActivity: " + this.f24907c);
        if (!this.f24905a.f() && !this.f24907c) {
            w3.g1(wVar, "ActivityLifecycleHandler cancel background lost focus worker");
            this.f24905a.e("FOCUS_LOST_WORKER_TAG", w3.f25638b);
        } else {
            w3.g1(wVar, "ActivityLifecycleHandler reset background state, call app focus");
            this.f24907c = false;
            this.f24905a.j();
        }
    }

    private void f() {
        w3.g1(w3.w.DEBUG, "ActivityLifecycleHandler Handling lost focus");
        OSFocusHandler oSFocusHandler = this.f24905a;
        if (oSFocusHandler != null) {
            if (!oSFocusHandler.f() || this.f24905a.g()) {
                w3.d0().c();
                this.f24905a.k("FOCUS_LOST_WORKER_TAG", 2000L, w3.f25638b);
            }
        }
    }

    private void g() {
        String str;
        w3.w wVar = w3.w.DEBUG;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("curActivity is NOW: ");
        if (this.f24906b != null) {
            str = "" + this.f24906b.getClass().getName() + ":" + this.f24906b;
        } else {
            str = BuildConfig.TRAVIS;
        }
        sb2.append(str);
        w3.a(wVar, sb2.toString());
    }

    private void h(int i10, Activity activity) {
        w3.w wVar;
        StringBuilder sb2;
        String str;
        if (i10 == 2) {
            wVar = w3.w.DEBUG;
            sb2 = new StringBuilder();
            str = "Configuration Orientation Change: LANDSCAPE (";
        } else {
            if (i10 != 1) {
                return;
            }
            wVar = w3.w.DEBUG;
            sb2 = new StringBuilder();
            str = "Configuration Orientation Change: PORTRAIT (";
        }
        sb2.append(str);
        sb2.append(i10);
        sb2.append(") on activity: ");
        sb2.append(activity);
        w3.g1(wVar, sb2.toString());
    }

    private void p(Activity activity) {
        f();
        Iterator it = f24902d.entrySet().iterator();
        while (it.hasNext()) {
            ((b) ((Map.Entry) it.next()).getValue()).b(activity);
        }
        Iterator it2 = f24902d.entrySet().iterator();
        while (it2.hasNext()) {
            ((b) ((Map.Entry) it2.next()).getValue()).a(this.f24906b);
        }
        ViewTreeObserver viewTreeObserver = this.f24906b.getWindow().getDecorView().getViewTreeObserver();
        for (Map.Entry entry : f24903e.entrySet()) {
            c cVar = new c(this, (f3.c) entry.getValue(), (String) entry.getKey());
            viewTreeObserver.addOnGlobalLayoutListener(cVar);
            f24904f.put((String) entry.getKey(), cVar);
        }
        e();
    }

    @Override // com.onesignal.f3.b
    public void a(String str, c cVar) {
        Activity activity = this.f24906b;
        if (activity != null) {
            activity.getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(cVar);
        }
        f24904f.remove(str);
        f24903e.remove(str);
    }

    void b(String str, b bVar) {
        f24902d.put(str, bVar);
        Activity activity = this.f24906b;
        if (activity != null) {
            bVar.a(activity);
        }
    }

    void c(String str, f3.c cVar) {
        Activity activity = this.f24906b;
        if (activity != null) {
            ViewTreeObserver viewTreeObserver = activity.getWindow().getDecorView().getViewTreeObserver();
            c cVar2 = new c(this, cVar, str);
            viewTreeObserver.addOnGlobalLayoutListener(cVar2);
            f24904f.put(str, cVar2);
        }
        f24903e.put(str, cVar);
    }

    public Activity d() {
        return this.f24906b;
    }

    void i(Activity activity) {
    }

    void j(Activity activity) {
        w3.a(w3.w.DEBUG, "onActivityDestroyed: " + activity);
        f24904f.clear();
        if (activity == this.f24906b) {
            this.f24906b = null;
            f();
        }
        g();
    }

    void k(Activity activity) {
        w3.a(w3.w.DEBUG, "onActivityPaused: " + activity);
        if (activity == this.f24906b) {
            this.f24906b = null;
            f();
        }
        g();
    }

    void l(Activity activity) {
        w3.a(w3.w.DEBUG, "onActivityResumed: " + activity);
        r(activity);
        g();
        e();
    }

    void m(Activity activity) {
        this.f24905a.l();
    }

    void n(Activity activity) {
        w3.a(w3.w.DEBUG, "onActivityStopped: " + activity);
        if (activity == this.f24906b) {
            this.f24906b = null;
            f();
        }
        Iterator it = f24902d.entrySet().iterator();
        while (it.hasNext()) {
            ((b) ((Map.Entry) it.next()).getValue()).b(activity);
        }
        g();
        if (this.f24906b == null) {
            this.f24905a.m();
        }
    }

    void o(Configuration configuration, Activity activity) {
        Activity activity2 = this.f24906b;
        if (activity2 == null || !OSUtils.q(activity2, 128)) {
            return;
        }
        h(configuration.orientation, activity);
        p(activity);
    }

    void q(String str) {
        f24902d.remove(str);
    }

    public void r(Activity activity) {
        this.f24906b = activity;
        Iterator it = f24902d.entrySet().iterator();
        while (it.hasNext()) {
            ((b) ((Map.Entry) it.next()).getValue()).a(this.f24906b);
        }
        try {
            ViewTreeObserver viewTreeObserver = this.f24906b.getWindow().getDecorView().getViewTreeObserver();
            for (Map.Entry entry : f24903e.entrySet()) {
                c cVar = new c(this, (f3.c) entry.getValue(), (String) entry.getKey());
                viewTreeObserver.addOnGlobalLayoutListener(cVar);
                f24904f.put((String) entry.getKey(), cVar);
            }
        } catch (RuntimeException e10) {
            e10.printStackTrace();
        }
    }

    void s(boolean z10) {
        this.f24907c = z10;
    }
}
