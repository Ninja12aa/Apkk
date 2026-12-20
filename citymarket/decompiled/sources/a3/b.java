package a3;

import aa.x;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import com.genexus.android.core.activities.e0;
import com.genexus.android.core.application.ApplicationTrimCacheHelper;
import com.genexus.android.core.controls.s1;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import e3.z;
import j5.v;
import j5.w;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import u3.c0;
import u3.g0;
import x2.h1;
import y3.a2;

/* loaded from: classes.dex */
public final class b implements u3.d {

    /* renamed from: a, reason: collision with root package name */
    private final Application f436a;

    /* renamed from: b, reason: collision with root package name */
    private final u3.g f437b;

    /* renamed from: c, reason: collision with root package name */
    private z f438c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f439d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f440e;

    /* renamed from: f, reason: collision with root package name */
    private final Set f441f;

    /* renamed from: g, reason: collision with root package name */
    private String f442g;

    /* renamed from: h, reason: collision with root package name */
    private final v4.a f443h;

    /* renamed from: i, reason: collision with root package name */
    private final c f444i;

    /* renamed from: j, reason: collision with root package name */
    private final com.genexus.android.core.externalapi.l f445j;

    /* renamed from: k, reason: collision with root package name */
    private final j5.u f446k;

    /* renamed from: l, reason: collision with root package name */
    private a2 f447l;

    /* renamed from: m, reason: collision with root package name */
    private Configuration f448m;

    public b(Application application, u3.g gVar) {
        aa.k.f(application, "application");
        aa.k.f(gVar, "entityProvider");
        this.f436a = application;
        this.f437b = gVar;
        this.f441f = new LinkedHashSet();
        this.f442g = "";
        this.f443h = new v4.a();
        this.f444i = new c(this);
        this.f445j = new com.genexus.android.core.externalapi.l();
        this.f446k = new j5.u();
    }

    private final void w() {
        e0.a(new com.genexus.android.core.activities.p());
    }

    private final void x() {
        Iterator it = this.f441f.iterator();
        while (it.hasNext()) {
            ((t4.a) it.next()).initialize(this.f436a);
        }
        this.f439d = true;
    }

    private final void y() {
        w[] wVarArr = {new w("Check Box", com.genexus.android.core.controls.k.class), new w("Dynamic Combo Box", com.genexus.android.core.controls.g.class), new w("SDAdsView", f4.c.class), new w("SearchBox", s1.class)};
        for (int i10 = 0; i10 < 4; i10++) {
            v.a(wVarArr[i10]);
        }
    }

    private final boolean z() {
        return true;
    }

    @Override // u3.d
    public void a() {
        Application application = this.f436a;
        e3.c definition = getDefinition();
        x4.c.h(application, definition != null ? definition.h() : null);
        ApplicationTrimCacheHelper.f6659a.a();
    }

    @Override // u3.d
    public boolean b(h1 h1Var, Intent intent, r3.b bVar) {
        return e0.b(h1Var, intent, bVar);
    }

    @Override // u3.d
    public j5.u c() {
        return this.f446k;
    }

    @Override // u3.d
    public u3.a d(String str) {
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        return new f(this.f436a, g0.f34470o.c(str));
    }

    @Override // u3.d
    public boolean e() {
        return this.f440e;
    }

    @Override // u3.d
    public a2 f() {
        a2 a2Var = this.f447l;
        if (a2Var != null) {
            return a2Var;
        }
        aa.k.s("servicesLinker");
        return null;
    }

    @Override // u3.d
    public void g(Context context) {
    }

    @Override // u3.d
    public z get() {
        if (z()) {
            return this.f438c;
        }
        return null;
    }

    @Override // u3.d
    public e3.c getDefinition() {
        z zVar = get();
        if (zVar != null) {
            return zVar.h();
        }
        throw new IllegalStateException("Current application is null, it is too soon to call this method!");
    }

    @Override // u3.d
    public c getLifecycle() {
        return this.f444i;
    }

    @Override // u3.d
    public u3.g h() {
        return this.f437b;
    }

    @Override // u3.d
    public Context i() {
        return this.f436a.getApplicationContext();
    }

    @Override // u3.d
    public boolean j() {
        return this.f436a.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    @Override // u3.d
    public void k(z zVar) {
        aa.k.f(zVar, "genexusApplication");
        if (!(!this.f439d)) {
            throw new IllegalStateException("Application has already been initialized".toString());
        }
        this.f438c = zVar;
        this.f448m = new Configuration(this.f436a.getResources().getConfiguration());
        a2 a10 = a2.f36242d.a(this);
        this.f447l = a10;
        Configuration configuration = null;
        if (a10 == null) {
            aa.k.s("servicesLinker");
            a10 = null;
        }
        a10.h();
        x3.n.n();
        y();
        w();
        x();
        u6.c.a();
        c0 c0Var = g0.f34475t;
        Configuration configuration2 = this.f448m;
        if (configuration2 == null) {
            aa.k.s("prevConfig");
        } else {
            configuration = configuration2;
        }
        c0Var.d((configuration.uiMode & 32) != 0);
        g0.f34470o.a().a("BCMessages_");
        b2.a.f5233a = new i2.e(i());
        this.f444i.h(this);
    }

    @Override // u3.d
    public Application l() {
        return this.f436a;
    }

    @Override // u3.d
    public z m() {
        return this.f438c;
    }

    @Override // u3.d
    public boolean n() {
        return !z();
    }

    @Override // u3.d
    public boolean o() {
        e3.c definition = getDefinition();
        return definition != null && definition.A();
    }

    @Override // u3.d
    public void onConfigurationChanged(Configuration configuration) {
        boolean z10;
        if (configuration == null) {
            return;
        }
        g0.f34465j.b("App on onConfigurationChanged");
        Configuration configuration2 = this.f448m;
        if (configuration2 == null) {
            aa.k.s("prevConfig");
            configuration2 = null;
        }
        int diff = configuration.diff(configuration2);
        if ((diff & 1024) != 0) {
            g0.f34465j.b("Screen size has been changed.");
            z10 = true;
        } else {
            z10 = false;
        }
        if ((diff & 128) != 0) {
            g0.f34465j.b("Orientation has been changed.");
            z10 = false;
        }
        if ((diff & 4) != 0) {
            g0.f34465j.b("Locale has been changed.");
        }
        g0.f34475t.d((configuration.uiMode & 32) != 0);
        if (z10) {
            y2.a.b();
        }
        this.f448m = new Configuration(configuration);
    }

    @Override // u3.d
    public boolean p() {
        return false;
    }

    @Override // u3.d
    public void q(t4.a aVar) {
        aa.k.f(aVar, "module");
        if (!(!this.f439d)) {
            throw new IllegalStateException("Cannot register new modules at this point -- initialization has already been completed.".toString());
        }
        if (!this.f441f.contains(aVar)) {
            this.f441f.add(aVar);
            return;
        }
        x xVar = x.f550a;
        String format = String.format("Module '%s' has already been registered.", Arrays.copyOf(new Object[]{aVar.getClass()}, 1));
        aa.k.e(format, "format(format, *args)");
        throw new IllegalArgumentException(format.toString());
    }

    @Override // u3.d
    public boolean r() {
        e3.c definition = getDefinition();
        return definition != null && definition.B();
    }

    @Override // u3.d
    public s3.b s(f3.b bVar) {
        return this.f443h.a(bVar);
    }

    @Override // u3.d
    public com.genexus.android.core.externalapi.l t() {
        return this.f445j;
    }

    @Override // u3.d
    public a5.a u() {
        return null;
    }

    @Override // u3.d
    public void v(String str) {
        g0.f34470o.c("DynamicUrlPreference").setString("dynamicUrl", str);
    }
}
