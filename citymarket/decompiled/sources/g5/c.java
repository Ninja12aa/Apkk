package g5;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.util.Pair;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.w;
import com.genexus.android.core.activities.ActivityHelper;
import com.genexus.android.core.activities.GenexusActivity;
import com.genexus.android.core.activities.x;
import com.genexus.android.core.ui.navigation.CustomInsetsRelativeLayout;
import d4.n;
import e3.e0;
import e5.f;
import e5.l;
import g5.b;
import i2.s;
import i2.t;
import i2.u;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import n5.i;
import s4.j;
import s4.m;
import s4.p;
import u3.g0;

/* loaded from: classes.dex */
public class c extends f5.a {

    /* renamed from: a, reason: collision with root package name */
    private final GenexusActivity f28162a;

    /* renamed from: b, reason: collision with root package name */
    private DrawerLayout f28163b;

    /* renamed from: c, reason: collision with root package name */
    private androidx.appcompat.app.b f28164c;

    /* renamed from: d, reason: collision with root package name */
    private g5.a f28165d;

    /* renamed from: e, reason: collision with root package name */
    private d f28166e;

    /* renamed from: f, reason: collision with root package name */
    private Pair f28167f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f28168g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f28169h;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f28170a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ b.a f28171b;

        a(l lVar, b.a aVar) {
            this.f28170a = lVar;
            this.f28171b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.y(this.f28170a, this.f28171b);
        }
    }

    private class b extends androidx.appcompat.app.b {
        public b(Activity activity, DrawerLayout drawerLayout) {
            super(activity, drawerLayout, 0, 0);
        }

        private j m(View view) {
            d dVar;
            b.a aVar;
            if (view.getId() == t.Y) {
                dVar = c.this.f28166e;
                aVar = b.a.Right;
            } else {
                dVar = c.this.f28166e;
                aVar = b.a.Left;
            }
            return dVar.b(aVar);
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.d
        public void a(View view) {
            i.a(c.this.f28162a);
            j m10 = m(view);
            if (m10 != null) {
                m10.L(true);
                if (c.this.f28168g) {
                    g0.f34465j.b("open drawer started, implicit refresh");
                    m10.o(n.f26143c);
                }
            }
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.d
        public void b(View view) {
            j m10 = m(view);
            if (m10 != null) {
                m10.L(false);
            }
        }
    }

    public c(GenexusActivity genexusActivity) {
        this.f28162a = genexusActivity;
    }

    private void A(b.a aVar, e0 e0Var) {
        int i10 = t.L;
        int i11 = t.Y;
        if (aVar == b.a.Right) {
            i10 = t.Y;
            i11 = t.L;
        }
        View findViewById = this.f28162a.findViewById(i10);
        View findViewById2 = this.f28162a.findViewById(i11);
        if (e0Var.b()) {
            return;
        }
        if (findViewById.getFitsSystemWindows()) {
            findViewById.setFitsSystemWindows(false);
        }
        if (findViewById2.getFitsSystemWindows()) {
            findViewById2.setFitsSystemWindows(false);
        }
    }

    private void B(b.a aVar, g5.a aVar2) {
        z2.b a10 = aVar2.a(aVar);
        if (a10 != null) {
            l lVar = new l(this.f28162a.p(), a10);
            if (lVar.e() != null) {
                A(aVar, lVar.e());
            }
        }
    }

    private void C() {
        androidx.appcompat.app.b bVar = this.f28164c;
        if (bVar != null) {
            bVar.k();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003d, code lost:
    
        if (r3.f28165d.f28154e != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001b, code lost:
    
        if (r3.f28165d.f28154e != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001d, code lost:
    
        r3.f28166e.b(r2).a(r3.f28165d.f28154e, null);
        r3.f28165d.f28154e = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void s() {
        b.a aVar;
        if (g0.f34456a.get().H()) {
            d dVar = this.f28166e;
            aVar = b.a.Right;
            if (dVar.b(aVar) != null) {
            }
        } else {
            d dVar2 = this.f28166e;
            aVar = b.a.Left;
            if (dVar2.b(aVar) != null) {
            }
        }
        this.f28168g = true;
        C();
    }

    private boolean t(l lVar) {
        return lVar.d() != null && lVar.c() == 0;
    }

    private void u(b.a aVar) {
        try {
            this.f28163b.d(d.c(aVar));
        } catch (IllegalArgumentException unused) {
            g0.f34465j.d(String.format("Tried to close drawer %s when it isn't available", aVar.toString()));
        }
    }

    private j v(w wVar, b.a aVar, boolean z10) {
        if (this.f28165d.a(aVar) != null) {
            return w(wVar, aVar, z10);
        }
        this.f28163b.T(1, d.c(aVar));
        return null;
    }

    private j w(w wVar, b.a aVar, boolean z10) {
        z2.b a10 = this.f28165d.a(aVar);
        if (a10 == null) {
            return null;
        }
        s4.a Q = this.f28162a.Q(d.a(aVar), a10, new z2.d(z10, null, this.f28166e.d(this.f28162a, aVar, a10)), null);
        wVar.p(d.e(aVar), Q);
        l lVar = new l(this.f28162a.p(), a10);
        if (lVar.e() != null) {
            e0 e10 = lVar.e();
            if (aVar == b.a.Content) {
                f5.b.s(this.f28162a, e10, false, true);
                Q.E(true);
            } else {
                A(aVar, e10);
            }
        }
        return (j) n5.d.a(j.class, Q);
    }

    private static void x(w wVar, l lVar) {
        f.a(wVar, lVar.d(), e5.b.a(lVar.d(), lVar.c()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void y(l lVar, b.a aVar) {
        if (!this.f28162a.isActive()) {
            this.f28167f = new Pair(lVar, aVar);
            return;
        }
        i.a(this.f28162a);
        m b10 = this.f28166e.b(aVar);
        if (b10 != null) {
            this.f28162a.E((s4.a) b10);
        }
        z2.b f10 = lVar.f();
        this.f28165d.d(aVar, f10);
        z2.a a10 = d.a(aVar);
        b.a aVar2 = b.a.Content;
        z2.d dVar = new z2.d(aVar == aVar2, null, this.f28166e.d(this.f28162a, aVar, f10));
        dVar.f36710d = aVar == aVar2;
        s4.a Q = this.f28162a.Q(a10, f10, dVar, lVar.a().h());
        j jVar = (j) Q;
        this.f28166e.f(aVar, jVar);
        w m10 = this.f28162a.getSupportFragmentManager().m();
        x(m10, lVar);
        m10.p(d.e(aVar), Q);
        if (this.f28162a.getSupportFragmentManager().K0()) {
            g0.f34465j.d("Committing transaction allowing state loss");
            m10.i();
        } else {
            m10.h();
        }
        e0 e10 = lVar.e() != null ? lVar.e() : null;
        if (aVar != aVar2) {
            if (e10 != null) {
                A(aVar, e10);
            }
            this.f28163b.T(0, d.c(aVar));
            if (this.f28163b.C(d.c(aVar))) {
                jVar.L(true);
                return;
            }
            return;
        }
        x.a(this.f28162a, jVar, lVar.d().getCaption());
        u(b.a.Left);
        u(b.a.Right);
        if (e10 != null) {
            f5.b.s(this.f28162a, e10, false, true);
        }
        Q.E(true);
        androidx.appcompat.app.a supportActionBar = this.f28162a.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.x(true);
            e3.a f11 = jVar.getDefinition().f("Back");
            if (f11 == null || this.f28165d.f28150a || !f5.b.q(f11)) {
                return;
            }
            supportActionBar.x(false);
        }
    }

    private void z(int i10) {
        View findViewById = this.f28162a.findViewById(i10);
        GenexusActivity genexusActivity = this.f28162a;
        Integer valueOf = Integer.valueOf(R.drawable.screen_background_dark);
        Integer valueOf2 = Integer.valueOf(R.drawable.screen_background_light);
        findViewById.setBackgroundResource(((Integer) y4.b.c(genexusActivity, valueOf, valueOf2, valueOf2)).intValue());
    }

    @Override // f5.a, e5.i
    public boolean a(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return false;
        }
        if (this.f28165d.f28150a) {
            this.f28164c.g(menuItem);
            return true;
        }
        if (this.f28162a.n() == null || !this.f28162a.n().s()) {
            com.genexus.android.core.activities.d.f(this.f28162a);
        }
        return true;
    }

    @Override // e5.i
    public boolean b(String str) {
        if (g5.b.f28155a.c(str)) {
            if (this.f28165d.a(b.a.Left) == null) {
                return false;
            }
            this.f28163b.d(8388613);
            this.f28163b.K(8388611);
            return true;
        }
        if (g5.b.f28156b.c(str)) {
            this.f28163b.d(8388611);
            this.f28163b.d(8388613);
            return true;
        }
        if (!g5.b.f28157c.c(str) || this.f28165d.a(b.a.Right) == null) {
            return false;
        }
        this.f28163b.d(8388611);
        this.f28163b.K(8388613);
        return true;
    }

    @Override // f5.a, e5.i
    public void c(p pVar) {
        g5.a aVar = this.f28165d;
        if (aVar != null) {
            aVar.c(pVar);
        }
        d dVar = this.f28166e;
        if (dVar != null) {
            dVar.j(pVar);
        }
    }

    @Override // f5.a, e5.i
    public List d() {
        ArrayList arrayList = new ArrayList();
        j b10 = this.f28166e.b(b.a.Content);
        if (b10 != null) {
            arrayList.add(b10);
        }
        for (s4.a aVar : this.f28162a.g0()) {
            if (aVar != b10) {
                arrayList.add(aVar);
            }
        }
        ActivityHelper.b(this.f28162a, arrayList);
        for (b.a aVar2 : Arrays.asList(b.a.Left, b.a.Right)) {
            if (this.f28163b.C(d.c(aVar2))) {
                arrayList.add(this.f28166e.b(aVar2));
            }
        }
        return arrayList;
    }

    @Override // e5.i
    public Pair e(Bundle bundle, z2.b bVar) {
        ActivityHelper.H(this.f28162a);
        ActivityHelper.S(this.f28162a);
        this.f28162a.setContentView(u.f29151u);
        DrawerLayout drawerLayout = (DrawerLayout) this.f28162a.findViewById(t.f29129y);
        this.f28163b = drawerLayout;
        drawerLayout.U(s.E, 8388611);
        this.f28166e = new d(this.f28163b);
        ActivityHelper.V(this.f28162a);
        z(t.L);
        z(t.Y);
        androidx.appcompat.app.a supportActionBar = this.f28162a.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.x(true);
            supportActionBar.F(true);
        }
        CustomInsetsRelativeLayout customInsetsRelativeLayout = (CustomInsetsRelativeLayout) this.f28162a.findViewById(t.S);
        if (customInsetsRelativeLayout != null && Build.VERSION.SDK_INT > 22) {
            customInsetsRelativeLayout.setDrawShadow(true);
            if (supportActionBar != null) {
                supportActionBar.B(0.0f);
            }
        }
        FrameLayout frameLayout = (FrameLayout) this.f28162a.findViewById(t.f29089d0);
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        layoutParams.height = y2.a.n(this.f28162a);
        layoutParams.width = -1;
        frameLayout.setLayoutParams(layoutParams);
        Toolbar toolbar = (Toolbar) this.f28162a.findViewById(t.f29118s);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) toolbar.getLayoutParams();
        layoutParams2.setMargins(0, y2.a.n(this.f28162a), 0, 0);
        toolbar.setLayoutParams(layoutParams2);
        B(b.a.Left, g5.b.c(this.f28162a.getIntent(), bVar));
        return new Pair(this.f28163b, Boolean.TRUE);
    }

    @Override // f5.a, e5.i
    public void f(Bundle bundle) {
        C();
    }

    @Override // e5.i
    public boolean g(String str) {
        return true;
    }

    @Override // e5.i
    public boolean h(z2.b bVar, p pVar) {
        d dVar;
        GenexusActivity genexusActivity;
        g5.a aVar;
        b.a aVar2;
        j w10;
        j v10;
        j jVar;
        e3.a f10;
        if (pVar != null) {
            this.f28165d = g5.a.b(pVar);
        }
        if (this.f28165d == null) {
            this.f28165d = g5.b.c(this.f28162a.getIntent(), bVar);
        }
        if (g0.f34456a.get().H()) {
            dVar = this.f28166e;
            genexusActivity = this.f28162a;
            aVar = this.f28165d;
            aVar2 = aVar.f28153d ? b.a.Right : b.a.Content;
        } else {
            dVar = this.f28166e;
            genexusActivity = this.f28162a;
            aVar = this.f28165d;
            aVar2 = aVar.f28152c ? b.a.Left : b.a.Content;
        }
        dVar.k(genexusActivity, aVar.a(aVar2));
        b bVar2 = new b(this.f28162a, this.f28163b);
        this.f28164c = bVar2;
        this.f28163b.setDrawerListener(bVar2);
        this.f28164c.i(this.f28165d.f28150a);
        if (g0.f34456a.get().G() && this.f28165d.f28150a) {
            this.f28164c.i(false);
            ((Toolbar) this.f28162a.findViewById(t.f29118s)).setNavigationIcon(s.f29061f);
        }
        androidx.appcompat.app.a supportActionBar = this.f28162a.getSupportActionBar();
        if (supportActionBar != null && this.f28162a.K() != null && (f10 = this.f28162a.K().f("Back")) != null && !this.f28165d.f28150a && f5.b.q(f10)) {
            supportActionBar.x(false);
        }
        w m10 = this.f28162a.getSupportFragmentManager().m();
        if (g0.f34456a.get().H()) {
            w10 = w(m10, b.a.Content, !this.f28165d.f28153d);
            v10 = v(m10, b.a.Right, this.f28165d.f28153d);
            jVar = v(m10, b.a.Left, false);
        } else {
            w10 = w(m10, b.a.Content, !this.f28165d.f28152c);
            j v11 = v(m10, b.a.Left, this.f28165d.f28152c);
            v10 = v(m10, b.a.Right, false);
            jVar = v11;
        }
        this.f28166e.f(b.a.Left, jVar);
        this.f28166e.f(b.a.Content, w10);
        this.f28166e.f(b.a.Right, v10);
        this.f28166e.h(pVar);
        m10.h();
        if (!this.f28162a.m0()) {
            s();
        }
        return true;
    }

    @Override // e5.i
    public e5.j j(l lVar, Intent intent) {
        b.a aVar;
        e5.a a10 = e5.b.a(lVar.d(), lVar.c());
        if (e5.c.f27324c.b(a10)) {
            return e5.j.NOT_HANDLED;
        }
        if (f5.b.p(this.f28162a, lVar)) {
            return e5.j.HANDLED_WAIT_FOR_RESULT;
        }
        if (!t(lVar)) {
            return e5.j.NOT_HANDLED;
        }
        boolean z10 = false;
        boolean z11 = a10.a() == e5.d.REPLACE;
        if (g5.b.f28155a.b(a10)) {
            aVar = b.a.Left;
        } else if (g5.b.f28156b.b(a10)) {
            aVar = b.a.Content;
        } else if (g5.b.f28157c.b(a10)) {
            aVar = b.a.Right;
        } else {
            aVar = b.a.Content;
            d dVar = this.f28166e;
            b.a aVar2 = b.a.Left;
            boolean z12 = dVar.b(aVar2) != null && lVar.a().i() == this.f28166e.b(aVar2);
            d dVar2 = this.f28166e;
            b.a aVar3 = b.a.Right;
            boolean z13 = dVar2.b(aVar3) != null && lVar.a().i() == this.f28166e.b(aVar3);
            if (!g0.f34456a.get().H()) {
            }
        }
        z10 = true;
        if (!z10) {
            return e5.j.NOT_HANDLED;
        }
        if (this.f28165d.f28150a || aVar != b.a.Content || z11) {
            g0.f34458c.h(new a(lVar, aVar));
            return e5.j.HANDLED_CONTINUE;
        }
        intent.putExtra("com.artech.ui.navigation.slide.isHub", true);
        return e5.j.NOT_HANDLED;
    }

    @Override // f5.a, e5.i
    public void k() {
        if (this.f28166e != null && this.f28169h) {
            if (!this.f28168g) {
                if (this.f28162a.m0()) {
                    return;
                }
                s();
            } else {
                Pair pair = this.f28167f;
                this.f28167f = null;
                if (pair != null) {
                    y((l) pair.first, (b.a) pair.second);
                }
            }
        }
    }

    @Override // e5.i
    public e3.f m(String str) {
        return null;
    }

    @Override // e5.i
    public boolean n(String str) {
        DrawerLayout drawerLayout;
        int i10;
        if (g5.b.f28155a.c(str)) {
            if (this.f28165d.a(b.a.Left) == null) {
                return false;
            }
            drawerLayout = this.f28163b;
            i10 = 8388611;
        } else {
            if (!g5.b.f28157c.c(str) || this.f28165d.a(b.a.Right) == null) {
                return false;
            }
            drawerLayout = this.f28163b;
            i10 = 8388613;
        }
        drawerLayout.d(i10);
        return true;
    }

    @Override // f5.a, e5.i
    public void onConfigurationChanged(Configuration configuration) {
        androidx.appcompat.app.b bVar = this.f28164c;
        if (bVar != null) {
            bVar.f(configuration);
        }
    }

    @Override // e5.i
    public void onCreate(Bundle bundle) {
        this.f28169h = true;
    }
}
