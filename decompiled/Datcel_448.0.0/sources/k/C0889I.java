package k;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
import l0.C0938V;
import o.AbstractC1019a;
import q.C1120k;

/* renamed from: k.I, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0889I extends AbstractC1019a implements p.j {

    /* renamed from: c, reason: collision with root package name */
    public final Context f13488c;

    /* renamed from: d, reason: collision with root package name */
    public final p.l f13489d;

    /* renamed from: e, reason: collision with root package name */
    public b5.m f13490e;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f13491f;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ C0890J f13492t;

    public C0889I(C0890J c0890j, Context context, b5.m mVar) {
        this.f13492t = c0890j;
        this.f13488c = context;
        this.f13490e = mVar;
        p.l lVar = new p.l(context);
        lVar.f14836y = 1;
        this.f13489d = lVar;
        lVar.f14829e = this;
    }

    @Override // o.AbstractC1019a
    public final void a() {
        C0890J c0890j = this.f13492t;
        if (c0890j.f13503j != this) {
            return;
        }
        if (c0890j.f13508q) {
            c0890j.f13504k = this;
            c0890j.l = this.f13490e;
        } else {
            this.f13490e.S(this);
        }
        this.f13490e = null;
        c0890j.H(false);
        ActionBarContextView actionBarContextView = c0890j.f13500g;
        if (actionBarContextView.f8608x == null) {
            actionBarContextView.e();
        }
        c0890j.f13497d.setHideOnContentScrollEnabled(c0890j.f13513v);
        c0890j.f13503j = null;
    }

    @Override // o.AbstractC1019a
    public final View b() {
        WeakReference weakReference = this.f13491f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // p.j
    public final void c(p.l lVar) {
        if (this.f13490e == null) {
            return;
        }
        i();
        C1120k c1120k = this.f13492t.f13500g.f8601d;
        if (c1120k != null) {
            c1120k.l();
        }
    }

    @Override // o.AbstractC1019a
    public final p.l d() {
        return this.f13489d;
    }

    @Override // o.AbstractC1019a
    public final MenuInflater e() {
        return new o.h(this.f13488c);
    }

    @Override // o.AbstractC1019a
    public final CharSequence f() {
        return this.f13492t.f13500g.getSubtitle();
    }

    @Override // p.j
    public final boolean g(p.l lVar, MenuItem menuItem) {
        b5.m mVar = this.f13490e;
        if (mVar != null) {
            return ((C0938V) mVar.f9451b).q(this, menuItem);
        }
        return false;
    }

    @Override // o.AbstractC1019a
    public final CharSequence h() {
        return this.f13492t.f13500g.getTitle();
    }

    @Override // o.AbstractC1019a
    public final void i() {
        if (this.f13492t.f13503j != this) {
            return;
        }
        p.l lVar = this.f13489d;
        lVar.w();
        try {
            this.f13490e.W(this, lVar);
        } finally {
            lVar.v();
        }
    }

    @Override // o.AbstractC1019a
    public final boolean j() {
        return this.f13492t.f13500g.f8596F;
    }

    @Override // o.AbstractC1019a
    public final void k(View view) {
        this.f13492t.f13500g.setCustomView(view);
        this.f13491f = new WeakReference(view);
    }

    @Override // o.AbstractC1019a
    public final void l(int i9) {
        m(this.f13492t.f13495b.getResources().getString(i9));
    }

    @Override // o.AbstractC1019a
    public final void m(CharSequence charSequence) {
        this.f13492t.f13500g.setSubtitle(charSequence);
    }

    @Override // o.AbstractC1019a
    public final void n(int i9) {
        o(this.f13492t.f13495b.getResources().getString(i9));
    }

    @Override // o.AbstractC1019a
    public final void o(CharSequence charSequence) {
        this.f13492t.f13500g.setTitle(charSequence);
    }

    @Override // o.AbstractC1019a
    public final void p(boolean z8) {
        this.f14436b = z8;
        this.f13492t.f13500g.setTitleOptional(z8);
    }
}
