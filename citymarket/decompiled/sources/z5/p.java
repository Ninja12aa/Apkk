package z5;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import com.genexus.android.core.activities.ActivityHelper;
import com.google.firebase.analytics.FirebaseAnalytics;
import q5.q0;
import q5.r0;
import q5.s0;
import u3.g0;
import y3.t2;

/* loaded from: classes.dex */
public abstract class p extends com.genexus.android.core.activities.y {

    /* renamed from: y, reason: collision with root package name */
    public static final a f36849y = new a(null);

    /* renamed from: r, reason: collision with root package name */
    private final i4.o f36850r;

    /* renamed from: s, reason: collision with root package name */
    private q f36851s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f36852t;

    /* renamed from: u, reason: collision with root package name */
    private LinearLayout f36853u;

    /* renamed from: v, reason: collision with root package name */
    private Object f36854v;

    /* renamed from: w, reason: collision with root package name */
    private Object f36855w;

    /* renamed from: x, reason: collision with root package name */
    private View f36856x;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    protected static final class b extends IllegalStateException {
        public b() {
            super("There was an error setting up the map view. Did you forget to select a provider or configure your Maps API Key?");
        }
    }

    public p(i4.o oVar) {
        aa.k.f(oVar, "options");
        this.f36850r = oVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void g0(Bundle bundle) {
        boolean z10;
        String stringExtra;
        if (getIntent().getBooleanExtra("showMyLocation", false)) {
            u3.v vVar = g0.f34478w;
            String[] m10 = g0.f34464i.m();
            aa.k.e(m10, "Location.requiredPermissions");
            if (vVar.e(m10)) {
                z10 = true;
                this.f36852t = getIntent().getBooleanExtra("autocompleteEnabled", false);
                int intExtra = getIntent().getIntExtra("mapType", 1);
                int intExtra2 = getIntent().getIntExtra("mapZoom", 15);
                stringExtra = getIntent().getStringExtra(FirebaseAnalytics.Param.LOCATION);
                if (!x3.v.d(stringExtra)) {
                    stringExtra = x3.c.p(g0.f34464i.b());
                }
                f0(bundle, z10, i4.e.f29257c.a(intExtra), intExtra2, x3.c.v(stringExtra));
            }
        }
        z10 = false;
        this.f36852t = getIntent().getBooleanExtra("autocompleteEnabled", false);
        int intExtra3 = getIntent().getIntExtra("mapType", 1);
        int intExtra22 = getIntent().getIntExtra("mapZoom", 15);
        stringExtra = getIntent().getStringExtra(FirebaseAnalytics.Param.LOCATION);
        if (!x3.v.d(stringExtra)) {
        }
        f0(bundle, z10, i4.e.f29257c.a(intExtra3), intExtra22, x3.c.v(stringExtra));
    }

    public final Object c0() {
        return this.f36854v;
    }

    public final View d0() {
        return this.f36856x;
    }

    public final Object e0() {
        return this.f36855w;
    }

    public abstract void f0(Bundle bundle, boolean z10, i4.e eVar, int i10, i4.d dVar);

    public final void h0(Object obj) {
        this.f36854v = obj;
    }

    public final void i0(Object obj) {
        this.f36855w = obj;
    }

    public final void j0(i4.m mVar) {
        aa.k.f(mVar, "position");
        q qVar = this.f36851s;
        if (qVar != null) {
            qVar.c(mVar);
        }
    }

    public abstract void k0();

    @Override // com.genexus.android.core.activities.y, androidx.fragment.app.e, androidx.activity.ComponentActivity, androidx.core.app.g, android.app.Activity
    public void onCreate(Bundle bundle) {
        ActivityHelper.E(this);
        super.onCreate(bundle);
        ActivityHelper.q(this, bundle);
        setContentView(r0.f32952a);
        ActivityHelper.U(this);
        this.f36851s = new q(this, false);
        this.f36853u = (LinearLayout) findViewById(q0.f32943c);
        i4.r c10 = g0.f34466k.c();
        View d10 = c10 != null ? c10.d(this, this.f36850r) : null;
        if (d10 == null) {
            throw new b();
        }
        setMapView(d10);
        g0(bundle);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        aa.k.f(menu, "menu");
        MenuItem add = menu.add(0, 2, 0, s0.f32965m);
        t2.i(this, add, "Save");
        add.setShowAsAction(2);
        MenuItem add2 = menu.add(0, 3, 0, s0.f32963k);
        t2.i(this, add2, "Cancel");
        add2.setShowAsAction(2);
        if (this.f36852t) {
            MenuItem add3 = menu.add(0, 4, 0, s0.f32964l);
            t2.i(this, add3, "Search");
            add3.setShowAsAction(2);
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.genexus.android.core.activities.y, androidx.appcompat.app.d, androidx.fragment.app.e, android.app.Activity
    protected void onDestroy() {
        ActivityHelper.t(this);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        ActivityHelper.v(this, intent);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        aa.k.f(menuItem, "item");
        int itemId = menuItem.getItemId();
        if (itemId == 2) {
            q qVar = this.f36851s;
            if (qVar != null) {
                qVar.b();
            }
        } else if (itemId == 3) {
            q qVar2 = this.f36851s;
            if (qVar2 != null) {
                qVar2.a();
            }
        } else if (itemId == 4) {
            k0();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.e, android.app.Activity
    protected void onPause() {
        ActivityHelper.w(this);
        super.onPause();
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.e, android.app.Activity
    protected void onStart() {
        super.onStart();
        ActivityHelper.A(this);
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.e, android.app.Activity
    protected void onStop() {
        ActivityHelper.B(this);
        super.onStop();
    }

    public final void setMapView(View view) {
        this.f36856x = view;
        LinearLayout linearLayout = this.f36853u;
        if (linearLayout != null) {
            linearLayout.addView(view, new LinearLayout.LayoutParams(-1, -1));
        }
    }
}
