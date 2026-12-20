package h5;

import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import androidx.fragment.app.w;
import com.genexus.android.core.activities.ActivityHelper;
import com.genexus.android.core.activities.GenexusActivity;
import e3.g;
import e3.h0;
import e3.w0;
import e5.l;
import h5.a;
import i2.t;
import i2.u;
import i2.z;
import k3.d0;
import s4.j;
import s4.p;
import u3.f;
import u3.g0;
import z2.d;

/* loaded from: classes.dex */
class b extends f5.a {

    /* renamed from: g, reason: collision with root package name */
    private static final z2.a f28686g = new z2.a(null, "[Split]Master");

    /* renamed from: h, reason: collision with root package name */
    private static final z2.a f28687h = new z2.a(null, "[Split]Detail");

    /* renamed from: a, reason: collision with root package name */
    private final GenexusActivity f28688a;

    /* renamed from: b, reason: collision with root package name */
    private w0 f28689b;

    /* renamed from: c, reason: collision with root package name */
    private final h0 f28690c;

    /* renamed from: d, reason: collision with root package name */
    private s4.a f28691d;

    /* renamed from: e, reason: collision with root package name */
    private s4.a f28692e;

    /* renamed from: f, reason: collision with root package name */
    private z2.b f28693f;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ z2.b f28694a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ p f28695b;

        a(z2.b bVar, p pVar) {
            this.f28694a = bVar;
            this.f28695b = pVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.z(this.f28694a);
            p pVar = this.f28695b;
            if (pVar == null) {
                b.this.t();
                return;
            }
            z2.b bVar = (z2.b) pVar.b(z2.b.class, "SplitDetail");
            if (bVar != null) {
                b.this.y(bVar);
            }
        }
    }

    /* renamed from: h5.b$b, reason: collision with other inner class name */
    class RunnableC0224b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f28697a;

        RunnableC0224b(l lVar) {
            this.f28697a = lVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.x(this.f28697a);
        }
    }

    class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f28699a;

        c(l lVar) {
            this.f28699a = lVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.w(this.f28699a);
        }
    }

    b(GenexusActivity genexusActivity, h0 h0Var) {
        this.f28689b = null;
        this.f28688a = genexusActivity;
        this.f28690c = h0Var;
        if (h0Var instanceof w0) {
            this.f28689b = (w0) h0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        e3.a c10 = h5.a.c(this.f28690c);
        s4.a aVar = this.f28691d;
        if (aVar == null || c10 == null) {
            return;
        }
        aVar.a(c10, null);
    }

    private boolean u(l lVar) {
        return lVar.d() != null && lVar.c() == 0;
    }

    private d0 v(int i10) {
        View findViewById = this.f28688a.findViewById(i10);
        if (findViewById == null) {
            throw new IllegalStateException(String.format("Container view with id %s not found!", Integer.valueOf(i10)));
        }
        if (findViewById.getMeasuredWidth() == 0 || findViewById.getMeasuredHeight() == 0) {
            return null;
        }
        return new d0(findViewById.getMeasuredWidth(), findViewById.getMeasuredHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(l lVar) {
        s4.a aVar = this.f28692e;
        if (aVar != null) {
            this.f28688a.E(aVar);
            this.f28692e = null;
            this.f28693f = null;
        }
        y(lVar.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(l lVar) {
        s4.a aVar = this.f28691d;
        if (aVar != null) {
            this.f28688a.E(aVar);
            this.f28691d = null;
        }
        z(lVar.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(z2.b bVar) {
        s4.a Q = this.f28688a.Q(f28687h, bVar, new d(false, null, v(t.f29085b0)), null);
        w m10 = this.f28688a.getSupportFragmentManager().m();
        m10.p(t.f29085b0, Q);
        m10.h();
        this.f28692e = Q;
        Q.L(true);
        this.f28693f = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(z2.b bVar) {
        s4.a Q = this.f28688a.Q(f28686g, bVar, new d(true, null, v(t.f29087c0)), null);
        w m10 = this.f28688a.getSupportFragmentManager().m();
        m10.p(t.f29087c0, Q);
        m10.h();
        this.f28691d = Q;
    }

    @Override // e5.i
    public boolean b(String str) {
        return false;
    }

    @Override // f5.a, e5.i
    public void c(p pVar) {
        super.c(pVar);
        if (this.f28692e != null) {
            pVar.g("SplitDetail", this.f28693f);
        }
    }

    @Override // e5.i
    public Pair e(Bundle bundle, z2.b bVar) {
        this.f28688a.setContentView(u.f29152v);
        return new Pair(this.f28688a.findViewById(t.T), Boolean.FALSE);
    }

    @Override // e5.i
    public boolean g(String str) {
        return true;
    }

    @Override // e5.i
    public boolean h(z2.b bVar, p pVar) {
        View findViewById = this.f28688a.findViewById(t.f29087c0);
        l lVar = new l(this.f28688a.p(), bVar);
        if (this.f28689b == null && lVar.e() != null) {
            ActivityHelper.d(this.f28688a, lVar.e());
        }
        z.a(findViewById, new a(bVar, pVar));
        return true;
    }

    @Override // f5.a, e5.i
    public boolean i(j jVar, CharSequence charSequence) {
        if (jVar != this.f28691d) {
            return true;
        }
        this.f28688a.setTitle(charSequence);
        return true;
    }

    @Override // e5.i
    public e5.j j(l lVar, Intent intent) {
        h0 h0Var;
        a.EnumC0223a enumC0223a;
        f fVar;
        Runnable cVar;
        e5.a a10 = e5.b.a(lVar.d(), lVar.c());
        if (e5.c.f27324c.b(a10)) {
            return e5.j.NOT_HANDLED;
        }
        if (f5.b.p(this.f28688a, lVar)) {
            return e5.j.HANDLED_WAIT_FOR_RESULT;
        }
        w0 w0Var = this.f28689b;
        if (w0Var != null && w0Var.R0().a() == lVar.d() && (lVar.d() instanceof e3.t) && lVar.c() == 0) {
            w(lVar);
            return e5.j.HANDLED_CONTINUE;
        }
        if (!u(lVar)) {
            return e5.j.NOT_HANDLED;
        }
        boolean z10 = true;
        boolean z11 = a10.a() == e5.d.REPLACE;
        if (h5.a.f28681a.b(a10)) {
            enumC0223a = a.EnumC0223a.Content;
        } else if (!h5.a.f28682b.b(a10) && ((h0Var = this.f28690c) == null || !(h0Var instanceof g) || lVar.a().i() == null || !this.f28690c.equals(lVar.a().i().getDefinition()) || x2.d.O("Split.Start"))) {
            enumC0223a = a.EnumC0223a.Content;
            z10 = ((lVar.d() instanceof e3.t) && this.f28690c.equals(lVar.a().i().getDefinition())) || z11;
        } else {
            enumC0223a = a.EnumC0223a.Left;
        }
        if (!z10) {
            return e5.j.NOT_HANDLED;
        }
        if (enumC0223a == a.EnumC0223a.Left) {
            g0.f34465j.b("replaceMasterComponent in target " + enumC0223a);
            fVar = g0.f34458c;
            cVar = new RunnableC0224b(lVar);
        } else {
            g0.f34465j.b("replaceDetailComponent in target " + enumC0223a);
            fVar = g0.f34458c;
            cVar = new c(lVar);
        }
        fVar.h(cVar);
        return e5.j.HANDLED_CONTINUE;
    }

    @Override // e5.i
    public e3.f m(String str) {
        return null;
    }

    @Override // e5.i
    public boolean n(String str) {
        return false;
    }

    @Override // e5.i
    public void onCreate(Bundle bundle) {
        ActivityHelper.U(this.f28688a);
        w0 w0Var = this.f28689b;
        if (w0Var != null) {
            ActivityHelper.d(this.f28688a, w0Var.P0("View"));
        }
    }
}
