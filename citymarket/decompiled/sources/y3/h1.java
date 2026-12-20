package y3;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import x3.g;

/* loaded from: classes.dex */
public final class h1 implements u3.n {

    /* renamed from: i, reason: collision with root package name */
    public static final a f36258i = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final u3.d f36259a;

    /* renamed from: b, reason: collision with root package name */
    private final e3.z f36260b;

    /* renamed from: c, reason: collision with root package name */
    private x3.g f36261c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f36262d;

    /* renamed from: e, reason: collision with root package name */
    private final u3.c f36263e;

    /* renamed from: f, reason: collision with root package name */
    private final c f36264f;

    /* renamed from: g, reason: collision with root package name */
    private final d f36265g;

    /* renamed from: h, reason: collision with root package name */
    private final b f36266h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public static final class b extends a3.h {
        b() {
        }

        @Override // a3.h, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            j3.a e10;
            aa.k.f(activity, "activity");
            if (activity instanceof com.genexus.android.core.activities.y) {
                if ((!h1.this.f36260b.Z() || h1.this.f36262d) && (e10 = h1.this.e()) != null) {
                    h1 h1Var = h1.this;
                    g.a aVar = x3.g.f36050d;
                    h1Var.f36261c = aVar.b();
                    Locale q10 = h1.this.f36261c.q();
                    if (h1.this.f36262d) {
                        h1.this.f36262d = false;
                        h1 h1Var2 = h1.this;
                        String name = e10.getName();
                        aa.k.e(name, "language.name");
                        h1Var2.t(name, q10);
                    }
                    if (q10 == null) {
                        return;
                    }
                    boolean z10 = h1.this.f36260b.h().p().f(q10.getLanguage(), q10.getCountry()) != null;
                    Locale c10 = aVar.c(activity);
                    Locale locale = new Locale(e10.g(), e10.b());
                    if (aa.k.a(q10, c10) && !aa.k.a(q10, locale) && z10) {
                        h1 h1Var3 = h1.this;
                        String name2 = e10.getName();
                        aa.k.e(name2, "language.name");
                        h1Var3.f(activity, name2);
                    }
                }
            }
        }
    }

    public static final class c implements a3.i {
        c() {
        }

        @Override // a3.i
        public void a(u3.d dVar) {
            aa.k.f(dVar, "application");
            h1.this.s();
        }
    }

    public static final class d implements a3.m {
        d() {
        }

        public void a(a5.a aVar) {
            aa.k.f(aVar, "miniApp");
            h1.this.s();
        }
    }

    public h1(u3.d dVar, e3.z zVar) {
        aa.k.f(dVar, "application");
        aa.k.f(zVar, "genexusApplication");
        this.f36259a = dVar;
        this.f36260b = zVar;
        this.f36261c = x3.g.f36050d.b();
        this.f36263e = u3.g0.f34470o.d(zVar);
        c cVar = new c();
        this.f36264f = cVar;
        d dVar2 = new d();
        this.f36265g = dVar2;
        b bVar = new b();
        this.f36266h = bVar;
        if (zVar.Z()) {
            zVar.a();
            dVar2.a(null);
        } else {
            dVar.getLifecycle().n(cVar);
            dVar.getLifecycle().p(dVar2);
        }
        dVar.getLifecycle().d(bVar);
    }

    private final void A(Configuration configuration) {
        Resources resources = u3.g0.f34456a.i().getResources();
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }

    private final void p() {
        u3.c cVar = this.f36263e;
        cVar.a("ApplicationCurrentLanguage");
        cVar.a("ApplicationCurrentLocaleLanguage");
        cVar.a("ApplicationCurrentLocaleCountry");
    }

    private final String q() {
        return this.f36263e.getString("ApplicationCurrentLanguage");
    }

    private final Locale r() {
        if (q().length() == 0) {
            return null;
        }
        return new Locale(this.f36263e.getString("ApplicationCurrentLocaleLanguage"), this.f36263e.getString("ApplicationCurrentLocaleCountry"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s() {
        u3.g0.f34465j.h("LanguageManager", "LocaleList onApplicationCreate: " + this.f36261c);
        Context i10 = this.f36259a.i();
        Locale r10 = r();
        boolean z10 = false;
        if (this.f36260b.Z() && r10 != null) {
            aa.k.e(i10, "context");
            if (z(i10, r10)) {
                this.f36262d = false;
                return;
            }
        }
        g.a aVar = x3.g.f36050d;
        aa.k.e(i10, "context");
        Locale c10 = aVar.c(i10);
        if (r10 == null || ha.q.n(r10.toString(), String.valueOf(c10), true)) {
            if (r10 != null) {
                z(i10, r10);
                return;
            } else if (c10 != null) {
                u(i10, c10);
                return;
            } else {
                u3.g0.f34465j.t("LanguageManager", "Main system locale is null");
                return;
            }
        }
        u3.g0.f34465j.h("LanguageManager", "Language was changed from system settings to: " + c10);
        j3.a e10 = e();
        String name = e10 != null ? e10.getName() : null;
        if (name == null) {
            name = "";
        }
        if (name.length() == 0) {
            this.f36262d = true;
        } else {
            z10 = true;
        }
        y(i10, name, c10, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t(String str, Locale locale) {
        if (str.length() > 0) {
            this.f36263e.setString("ApplicationCurrentLanguage", str);
        }
        if (locale != null) {
            this.f36263e.setString("ApplicationCurrentLocaleLanguage", locale.getLanguage());
            this.f36263e.setString("ApplicationCurrentLocaleCountry", locale.getCountry());
        }
    }

    private final boolean u(Context context, Locale locale) {
        boolean w10;
        Configuration configuration = context.getResources().getConfiguration();
        if (Build.VERSION.SDK_INT < 24) {
            aa.k.e(configuration, "config");
            w10 = v(configuration, locale);
        } else {
            int size = this.f36261c.size();
            if (!this.f36261c.contains(locale)) {
                size++;
            }
            Locale[] localeArr = new Locale[size];
            localeArr[0] = locale;
            Iterator it = this.f36261c.iterator();
            int i10 = 1;
            while (it.hasNext()) {
                Locale locale2 = (Locale) it.next();
                if (!aa.k.a(locale2, locale)) {
                    Object clone = locale2.clone();
                    aa.k.d(clone, "null cannot be cast to non-null type java.util.Locale");
                    localeArr[i10] = (Locale) clone;
                    i10++;
                }
            }
            w10 = w(localeArr);
        }
        if (w10) {
            configuration.setLayoutDirection(locale);
            aa.k.e(configuration, "config");
            A(configuration);
            context.createConfigurationContext(configuration);
        }
        return w10;
    }

    private final boolean v(Configuration configuration, Locale locale) {
        Locale q10 = this.f36261c.q();
        if (q10 != null && aa.k.a(q10, locale)) {
            return false;
        }
        this.f36261c = new x3.g(locale);
        if (u3.g0.f34456a.n()) {
            return true;
        }
        Locale.setDefault(locale);
        configuration.setLocale(locale);
        return true;
    }

    private final boolean w(Locale[] localeArr) {
        final x3.g gVar = new x3.g(localeArr);
        if (aa.k.a(this.f36261c, gVar)) {
            return false;
        }
        this.f36261c = gVar;
        if (u3.g0.f34456a.n()) {
            return true;
        }
        u3.g0.f34458c.h(new Runnable() { // from class: y3.g1
            @Override // java.lang.Runnable
            public final void run() {
                h1.x(x3.g.this);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(x3.g gVar) {
        aa.k.f(gVar, "$newList");
        androidx.appcompat.app.h.O(gVar.u());
    }

    private final boolean y(Context context, String str, Locale locale, boolean z10) {
        if (locale == null) {
            return false;
        }
        boolean u10 = u(context, locale);
        if (u10) {
            if (z10) {
                t(str, locale);
            }
            x4.d.d();
        }
        return u10;
    }

    private final boolean z(Context context, Locale locale) {
        String q10 = q();
        u3.g0.f34465j.h("LanguageManager", "Restore last language used: " + q10);
        return y(context, q10, locale, false);
    }

    @Override // u3.n
    public String a(String str, String str2) {
        return this.f36260b.h().p().i(str, str2);
    }

    @Override // u3.n
    public String b(String str) {
        return this.f36260b.h().p().d(str);
    }

    @Override // u3.n
    public List c() {
        return o9.w.U(this.f36261c);
    }

    @Override // u3.n
    public String d(String str) {
        return this.f36260b.h().p().g(str);
    }

    @Override // u3.n
    public void destroy() {
        this.f36259a.getLifecycle().t(this.f36265g);
        this.f36259a.getLifecycle().r(this.f36266h);
    }

    @Override // u3.n
    public j3.a e() {
        return this.f36260b.h().p().c();
    }

    @Override // u3.n
    public boolean f(Context context, String str) {
        aa.k.f(context, "context");
        aa.k.f(str, "languageName");
        j3.a e10 = this.f36260b.h().p().e(str);
        if (e10 != null) {
            Locale q10 = this.f36261c.q();
            Locale locale = new Locale(e10.g(), e10.b());
            if (q10 == null || !ha.q.n(q10.toString(), locale.toString(), true)) {
                return y(context, str, locale, true);
            }
            return false;
        }
        u3.g0.f34465j.t("LanguageManager", "Language '" + str + "' not found in catalog");
        return false;
    }

    @Override // u3.n
    public void g(Context context) {
        aa.k.f(context, "context");
        Locale c10 = x3.g.f36050d.c(context);
        Locale q10 = this.f36261c.q();
        j3.a e10 = e();
        if (this.f36260b.h().p().k() == 1 && e10 != null) {
            c10 = new Locale(e10.g(), e10.b());
        }
        if (aa.k.a(q10, c10)) {
            return;
        }
        y(context, "", c10, false);
        p();
    }
}
