package x2;

import android.app.Activity;
import android.content.Intent;
import com.genexus.android.core.externalobjects.ActionsAPI;
import com.google.firebase.analytics.FirebaseAnalytics;
import g3.q;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public class m extends b implements u0 {

    /* renamed from: h, reason: collision with root package name */
    private final boolean f35970h;

    /* renamed from: i, reason: collision with root package name */
    private final String f35971i;

    /* renamed from: j, reason: collision with root package name */
    private final String f35972j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f35973k;

    /* renamed from: l, reason: collision with root package name */
    private final e3.b f35974l;

    /* renamed from: m, reason: collision with root package name */
    private com.genexus.android.core.externalapi.m f35975m;

    /* renamed from: n, reason: collision with root package name */
    private int f35976n;

    /* renamed from: o, reason: collision with root package name */
    private String f35977o;

    /* renamed from: p, reason: collision with root package name */
    private final com.genexus.android.core.externalapi.l f35978p;

    /* renamed from: q, reason: collision with root package name */
    private com.genexus.android.core.externalapi.h f35979q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f35980r;

    /* renamed from: s, reason: collision with root package name */
    public Intent f35981s;

    /* renamed from: t, reason: collision with root package name */
    public int f35982t;

    /* renamed from: u, reason: collision with root package name */
    public int f35983u;

    /* renamed from: v, reason: collision with root package name */
    public Activity f35984v;

    /* renamed from: w, reason: collision with root package name */
    private Boolean f35985w;

    public m(h1 h1Var, e3.a aVar, g gVar, boolean z10) {
        super(h1Var, aVar, gVar);
        this.f35976n = 0;
        this.f35977o = "";
        this.f35979q = null;
        this.f35980r = false;
        this.f35981s = null;
        this.f35982t = 20;
        this.f35983u = -1;
        this.f35984v = null;
        this.f35970h = z10;
        this.f35971i = aVar.S0();
        this.f35972j = aVar.k("@exoMethod");
        this.f35973k = aVar.R("@isEvent");
        this.f35974l = f.e(aVar, "@returnValue", "assignExpression");
        this.f35978p = u3.g0.f34456a.t();
    }

    private boolean M() {
        n2.a.a(getContext(), this.f35971i, this.f35972j, w());
        return true;
    }

    private List P() {
        return g3.v.i(w());
    }

    private boolean X() {
        if (this.f35979q == null) {
            this.f35979q = this.f35978p.h(this.f35971i, this);
        }
        com.genexus.android.core.externalapi.h hVar = this.f35979q;
        if (hVar == null) {
            this.f35977o = String.format(u3.g0.f34473r.q(i2.w.f29200u), this.f35971i);
            return false;
        }
        if (!hVar.allowedByContext(this.f35972j)) {
            return false;
        }
        com.genexus.android.core.externalapi.m execute = this.f35979q.execute(this.f35972j, P());
        if (execute == null) {
            throw new IllegalStateException("External API '" + this.f35979q.toString() + " returned a null ExternalAPIResult. This should never happen!");
        }
        if (execute.h() != null) {
            this.f35975m = execute;
            E(this.f35974l, q.b.I(execute.h()));
        }
        this.f35976n = execute.f();
        this.f35977o = execute.g();
        this.f35985w = Boolean.valueOf(execute.e() == i.SUCCESS_WAIT);
        return execute.e().b();
    }

    private i Z(com.genexus.android.core.externalapi.m mVar) {
        if (mVar == null) {
            return i.SUCCESS_CONTINUE;
        }
        this.f35976n = mVar.f();
        this.f35977o = mVar.g();
        this.f35975m = mVar;
        if (mVar.h() != null) {
            Y(q.b.I(mVar.h()));
        }
        return mVar.e();
    }

    @Override // x2.b
    protected boolean I() {
        com.genexus.android.core.externalapi.h hVar = this.f35979q;
        return hVar != null ? hVar.shouldClearErrorCode(this.f35972j) : super.I();
    }

    public com.genexus.android.core.externalapi.m L() {
        com.genexus.android.core.externalapi.m mVar = this.f35975m;
        this.f35975m = null;
        return mVar;
    }

    public boolean N() {
        return this.f35970h;
    }

    public String O() {
        return this.f35972j;
    }

    public boolean Q() {
        return this.f35974l.a() != null || x3.v.d(this.f35974l.c());
    }

    public boolean R() {
        return this.f35971i.equalsIgnoreCase(ActionsAPI.OBJECT_NAME) && this.f35972j.toLowerCase(Locale.US).startsWith("cancel");
    }

    public boolean S() {
        return this.f35971i.equalsIgnoreCase(ActionsAPI.OBJECT_NAME) && this.f35972j.equalsIgnoreCase(FirebaseAnalytics.Event.LOGIN);
    }

    public boolean T() {
        return this.f35971i.equalsIgnoreCase(ActionsAPI.OBJECT_NAME) && this.f35972j.equalsIgnoreCase("loginexternal");
    }

    public boolean U() {
        return this.f35971i.equalsIgnoreCase(ActionsAPI.OBJECT_NAME) && this.f35972j.equalsIgnoreCase("refresh");
    }

    public boolean V() {
        return this.f35971i.equalsIgnoreCase(ActionsAPI.OBJECT_NAME) && this.f35972j.equalsIgnoreCase("return");
    }

    public boolean W() {
        return this.f35971i.equalsIgnoreCase(ActionsAPI.OBJECT_NAME) && this.f35972j.equalsIgnoreCase("do");
    }

    public void Y(q.b bVar) {
        if (this.f35975m == null) {
            this.f35975m = com.genexus.android.core.externalapi.m.i(bVar);
        }
        E(this.f35974l, bVar);
    }

    @Override // x2.u0
    public c3.g a() {
        return u3.g0.f34473r.i(this.f35977o) ? c3.g.a(this.f35977o) : c3.g.g();
    }

    @Override // x2.b, x2.u0
    public Activity b() {
        return super.b();
    }

    @Override // x2.b
    public boolean d() {
        u3.g0.f34465j.b("ApiAction Do , action: api: " + this.f35971i + " method: " + this.f35972j + " action: " + p().getName());
        this.f35985w = Boolean.FALSE;
        return this.f35973k ? M() : X();
    }

    @Override // x2.b
    public i f(int i10, int i11, Intent intent) {
        com.genexus.android.core.externalapi.h hVar = this.f35979q;
        return hVar != null ? Z(hVar.afterActivityResult(i10, i11, intent, this.f35972j, P())) : i.SUCCESS_CONTINUE;
    }

    @Override // x2.b
    public i g(int i10, String[] strArr, int[] iArr) {
        com.genexus.android.core.externalapi.h hVar = this.f35979q;
        return hVar != null ? Z(hVar.afterRequestPermissionsResult(i10, strArr, iArr)) : i.SUCCESS_CONTINUE;
    }

    @Override // x2.b
    public boolean h() {
        if (this.f35985w == null) {
            u3.g0.f34465j.c("catchOnActivityResult() has been called BEFORE Do(). This is not allowed.");
            u3.g0.f34465j.c("ApiAction catchOnActivityResult , action: api: " + this.f35971i + " method: " + this.f35972j + " action: " + toString());
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException unused) {
            }
            if (this.f35985w == null) {
                throw new IllegalStateException("catchOnActivityResult() has been called BEFORE Do(). This is not allowed.");
            }
            u3.g0.f34465j.b("ApiAction catchOnActivityResult , api mCatchOnActivityResult: " + this.f35985w);
        }
        return this.f35985w.booleanValue();
    }

    @Override // x2.b
    public int q() {
        return this.f35976n;
    }

    @Override // x2.b
    public String r() {
        return this.f35977o;
    }
}
