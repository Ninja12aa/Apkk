package f5;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.n;
import androidx.fragment.app.w;
import com.genexus.android.core.activities.ActivityHelper;
import com.genexus.android.core.activities.GenexusActivity;
import com.genexus.android.core.activities.StartupActivity;
import com.genexus.android.layout.u;
import e3.e0;
import e3.f;
import e3.h0;
import e5.j;
import e5.l;
import i2.t;
import i2.x;
import java.util.ArrayList;
import java.util.List;
import s4.p;
import u3.g0;
import x2.e;
import x2.h1;
import z2.d;

/* loaded from: classes.dex */
public class b extends a {

    /* renamed from: b, reason: collision with root package name */
    private static final z2.a f27796b = new z2.a(null, "POPUP");

    /* renamed from: a, reason: collision with root package name */
    private final GenexusActivity f27797a;

    public b(GenexusActivity genexusActivity) {
        this.f27797a = genexusActivity;
    }

    private static void o(GenexusActivity genexusActivity, l lVar, e5.a aVar) {
        s4.a Q = genexusActivity.Q(f27796b, lVar.f(), new d(false, null, e5.b.d(lVar, aVar)), lVar.a().h());
        if (e5.b.f(aVar)) {
            Q.setStyle(1, ((Integer) y4.b.c(genexusActivity, Integer.valueOf(x.f29208a), Integer.valueOf(x.f29209b), Integer.valueOf(x.f29209b))).intValue());
        } else {
            Q.setStyle(1, 0);
        }
        if (aVar.a() == e5.d.CALLOUT) {
            Q.G(lVar.a().g());
        }
        u.l(genexusActivity, "GX::ShowingPopup");
        n supportFragmentManager = genexusActivity.getSupportFragmentManager();
        if (supportFragmentManager.E0()) {
            g0.f34465j.d("Popup not called. fragmentManager destroyed.");
        } else {
            Q.show(supportFragmentManager, "genexus");
        }
    }

    public static boolean p(GenexusActivity genexusActivity, l lVar) {
        e5.a a10 = e5.b.a(lVar.d(), lVar.c());
        if (a10.a() != e5.d.CALLOUT && a10.a() != e5.d.POPUP) {
            return false;
        }
        o(genexusActivity, lVar, a10);
        e5.b.g(lVar.d().Y());
        return true;
    }

    public static boolean q(e3.a aVar) {
        return aVar.Q0().equalsIgnoreCase("Action") && aVar.Z0().size() == 0 && aVar.V0().size() == 0 && aVar.T0() == 0 && e.a(new h1(g0.f34456a.i(), f3.b.Online), aVar, null, true).X();
    }

    private void r(d5.a aVar, h0 h0Var) {
        e3.a f10;
        if (aVar == null || h0Var == null || (f10 = h0Var.f("Flip.Start")) == null) {
            return;
        }
        aVar.a(f10, null);
    }

    public static void s(Activity activity, e0 e0Var, boolean z10, boolean z11) {
        Toolbar toolbar;
        if (e0Var != null) {
            if (z11) {
                if (e0Var.e()) {
                    ActivityHelper.N(activity, true);
                } else {
                    ActivityHelper.N(activity, false);
                }
            }
            if (!e0Var.b()) {
                ViewGroup viewGroup = (ViewGroup) activity.findViewById(t.f29124v);
                if (viewGroup != null) {
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewGroup.getLayoutParams();
                    layoutParams.addRule(3, e0Var.e() ? t.f29118s : t.f29089d0);
                    viewGroup.setLayoutParams(layoutParams);
                }
                if (z10 && (toolbar = (Toolbar) activity.findViewById(t.f29118s)) != null) {
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) toolbar.getLayoutParams();
                    layoutParams2.setMargins(0, 0, 0, 0);
                    toolbar.setLayoutParams(layoutParams2);
                }
                if (e0Var.d() != null) {
                    ActivityHelper.J(activity, e0Var.d());
                    return;
                }
                return;
            }
            if (e0Var.h() != null) {
                ActivityHelper.G(activity, e0Var, false);
            }
            ViewGroup viewGroup2 = (ViewGroup) activity.findViewById(t.f29124v);
            if (viewGroup2 == null) {
                g0.f34465j.d("Content layout is null");
            } else {
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) viewGroup2.getLayoutParams();
                layoutParams3.addRule(3, t.f29123u0);
                viewGroup2.setLayoutParams(layoutParams3);
            }
            if (z10) {
                Toolbar toolbar2 = (Toolbar) activity.findViewById(t.f29118s);
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) toolbar2.getLayoutParams();
                layoutParams4.setMargins(0, y2.a.n(activity), 0, 0);
                toolbar2.setLayoutParams(layoutParams4);
            }
        }
    }

    @Override // f5.a, e5.i
    public boolean a(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return false;
        }
        if (this.f27797a.K() == g0.f34456a.get().m()) {
            return true;
        }
        if (this.f27797a.n() == null || !this.f27797a.n().s()) {
            com.genexus.android.core.activities.d.f(this.f27797a);
        }
        return true;
    }

    @Override // e5.i
    public boolean b(String str) {
        return false;
    }

    @Override // f5.a, e5.i
    public List d() {
        ArrayList arrayList = new ArrayList(this.f27797a.g0());
        ActivityHelper.b(this.f27797a, arrayList);
        return arrayList;
    }

    @Override // e5.i
    public Pair e(Bundle bundle, z2.b bVar) {
        boolean z10;
        if (this.f27797a.v() == null || !this.f27797a.v().b()) {
            z10 = false;
        } else {
            ActivityHelper.H(this.f27797a);
            ActivityHelper.S(this.f27797a);
            z10 = true;
        }
        this.f27797a.setContentView(i2.u.f29153w);
        return new Pair(this.f27797a.findViewById(t.S), Boolean.valueOf(z10));
    }

    @Override // e5.i
    public boolean g(String str) {
        return true;
    }

    @Override // e5.i
    public boolean h(z2.b bVar, p pVar) {
        s4.a Q = this.f27797a.Q(z2.a.f36695c, bVar, d.b(), null);
        androidx.appcompat.app.a supportActionBar = this.f27797a.getSupportActionBar();
        if (supportActionBar != null) {
            if (!this.f27797a.getIntent().hasExtra("IsStartupActivity")) {
                supportActionBar.x(true);
                supportActionBar.F(true);
            }
            if (this.f27797a.K() != null) {
                String i10 = g0.f34456a.get().X() ? g0.f34456a.get().i() : "";
                String Y = this.f27797a.i0() != null ? this.f27797a.i0().getDefinition().Y() : null;
                boolean z10 = this.f27797a.getCallingActivity() != null && this.f27797a.getCallingActivity().getClassName().equals(StartupActivity.class.getName());
                e3.a f10 = this.f27797a.K().f("Back");
                if ((f10 != null && q(f10)) || (z10 && i10.equalsIgnoreCase(Y))) {
                    supportActionBar.x(false);
                }
            }
        }
        Q.E(true);
        w m10 = this.f27797a.getSupportFragmentManager().m();
        m10.p(t.f29124v, Q);
        m10.h();
        if (pVar == null) {
            r(Q, bVar.f36699b);
        }
        return true;
    }

    @Override // e5.i
    public j j(l lVar, Intent intent) {
        return p(this.f27797a, lVar) ? j.HANDLED_WAIT_FOR_RESULT : j.NOT_HANDLED;
    }

    @Override // e5.i
    public f m(String str) {
        return null;
    }

    @Override // e5.i
    public boolean n(String str) {
        return false;
    }

    @Override // e5.i
    public void onCreate(Bundle bundle) {
        ActivityHelper.V(this.f27797a);
        GenexusActivity genexusActivity = this.f27797a;
        s(genexusActivity, genexusActivity.v(), true, false);
    }
}
