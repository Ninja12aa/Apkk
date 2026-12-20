package y3;

import android.app.Activity;
import com.genexus.android.core.activities.ActivityHelper;
import com.genexus.android.core.activities.GenexusActivity;
import com.genexus.android.core.externalobjects.DesignSystemAPI;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class r2 implements u3.c0 {

    /* renamed from: e, reason: collision with root package name */
    public static final a f36316e = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private p3.l f36317a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f36318b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f36319c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f36320d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final boolean a() {
            e3.i0 n10 = u3.g0.f34456a.get().n();
            if (n10 != null) {
                return n10.R("idEnablePreferredColorScheme");
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void m(Activity activity) {
        aa.k.f(activity, "$activity");
        ((com.genexus.android.core.activities.b0) activity).h(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void n(Activity activity) {
        aa.k.f(activity, "$activity");
        ((com.genexus.android.core.activities.b0) activity).h(true);
    }

    private final p3.l o() {
        String f10 = f();
        if (f10 == null || f10.length() == 0) {
            return null;
        }
        return u3.g0.f34456a.getDefinition().w(f10);
    }

    private final void r(p3.l lVar) {
        this.f36317a = lVar;
        this.f36318b = true;
        t();
        s();
    }

    private final void s() {
        if (this.f36317a == null || !f36316e.a()) {
            return;
        }
        u3.g0.f34456a.getDefinition().M(DesignSystemAPI.OPTION_COLOR_SCHEMA, this.f36319c ? DesignSystemAPI.OPTION_COLOR_VALUE_DARK : DesignSystemAPI.OPTION_COLOR_VALUE_LIGHT);
    }

    private final void t() {
        p3.l lVar = this.f36317a;
        if (lVar != null) {
            u3.g0.f34456a.getDefinition().b();
            u(lVar);
        }
    }

    private static final void u(p3.l lVar) {
        Iterator it = lVar.i().iterator();
        while (it.hasNext()) {
            u((p3.l) it.next());
        }
        p3.s n10 = lVar.n();
        if (n10 != null) {
            x3.l z02 = n10.z0();
            aa.k.e(z02, "defaultOptions.internalProperties");
            Iterator it2 = z02.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                u3.g0.f34456a.getDefinition().M((String) entry.getKey(), entry.getValue().toString());
            }
        }
    }

    private final boolean v() {
        if (this.f36320d) {
            return false;
        }
        e3.i0 n10 = u3.g0.f34456a.get().n();
        if (n10 == null || n10.R("idEnablePreferredColorScheme")) {
            return this.f36319c;
        }
        e3.i0 n11 = u3.g0.f34456a.get().n();
        return aa.k.a("AndroidBaseStyleDark", n11 != null ? n11.k("AndroidBaseStyle") : null);
    }

    @Override // u3.c0
    public void a(final Activity activity) {
        aa.k.f(activity, "activity");
        if (activity instanceof com.genexus.android.core.activities.b0) {
            activity.runOnUiThread(new Runnable() { // from class: y3.q2
                @Override // java.lang.Runnable
                public final void run() {
                    r2.n(activity);
                }
            });
        }
    }

    @Override // u3.c0
    public boolean b(Activity activity, String str) {
        aa.k.f(activity, "activity");
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        return q(activity, null, str);
    }

    @Override // u3.c0
    public String c() {
        p3.l e10 = e();
        if (e10 != null) {
            return e10.j();
        }
        return null;
    }

    @Override // u3.c0
    public void d(boolean z10) {
        this.f36319c = z10;
        s();
    }

    @Override // u3.c0
    public p3.l e() {
        p3.l f10;
        if (!this.f36318b || this.f36317a == null) {
            r(o());
        }
        p3.l lVar = this.f36317a;
        return (lVar == null || (f10 = lVar.f()) == null || !v()) ? this.f36317a : f10;
    }

    @Override // u3.c0
    public String f() {
        e3.z zVar = u3.g0.f34456a.get();
        aa.k.e(zVar, "Application.get()");
        return p(zVar);
    }

    @Override // u3.c0
    public void g(final Activity activity) {
        aa.k.f(activity, "activity");
        if (activity instanceof com.genexus.android.core.activities.b0) {
            activity.runOnUiThread(new Runnable() { // from class: y3.p2
                @Override // java.lang.Runnable
                public final void run() {
                    r2.m(activity);
                }
            });
        }
    }

    @Override // u3.c0
    public p3.j h(GenexusActivity genexusActivity) {
        p3.j d10;
        if (genexusActivity == null) {
            return null;
        }
        e3.e0 v10 = genexusActivity.v();
        return (v10 == null || (d10 = v10.d()) == null) ? ActivityHelper.f(genexusActivity) : d10;
    }

    @Override // u3.c0
    public p3.j i(String str) {
        String x10;
        p3.j jVar = null;
        if (str != null && str.length() != 0) {
            p3.l e10 = e();
            if (e10 == null) {
                return null;
            }
            x10 = ha.q.x(str, ".", "", false, 4, null);
            jVar = e10.e(x10);
            if (jVar == null && !ha.q.n(str, "(None)", true)) {
                u3.g0.f34465j.d("Class '" + str + "' not found in theme '" + e10.j() + "'.");
            }
        }
        return jVar;
    }

    @Override // u3.c0
    public p3.j j() {
        p3.l e10 = e();
        if (e10 == null) {
            return null;
        }
        return e10.c();
    }

    public String p(e3.z zVar) {
        Object obj;
        aa.k.f(zVar, "app");
        List j10 = x3.n.j(zVar);
        aa.k.e(j10, "getValidPlatforms(app)");
        List list = j10;
        ArrayList arrayList = new ArrayList(o9.p.p(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((o3.a) it.next()).g());
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            String str = (String) obj;
            if (!(str == null || str.length() == 0)) {
                break;
            }
        }
        return (String) obj;
    }

    public boolean q(Activity activity, e3.z zVar, String str) {
        aa.k.f(activity, "activity");
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        p3.l a10 = l3.j.f30478a.a(activity, zVar, str);
        if (a10 == null) {
            return false;
        }
        this.f36320d = true;
        r(a10);
        return true;
    }

    @Override // u3.c0
    public void reset() {
        this.f36317a = null;
        this.f36318b = false;
    }
}
