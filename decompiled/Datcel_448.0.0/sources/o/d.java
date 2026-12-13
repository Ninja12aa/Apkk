package o;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import b5.m;
import java.lang.ref.WeakReference;
import l0.C0938V;
import q.C1120k;

/* loaded from: classes.dex */
public final class d extends AbstractC1019a implements p.j {

    /* renamed from: c, reason: collision with root package name */
    public Context f14443c;

    /* renamed from: d, reason: collision with root package name */
    public ActionBarContextView f14444d;

    /* renamed from: e, reason: collision with root package name */
    public m f14445e;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f14446f;

    /* renamed from: t, reason: collision with root package name */
    public boolean f14447t;

    /* renamed from: u, reason: collision with root package name */
    public p.l f14448u;

    @Override // o.AbstractC1019a
    public final void a() {
        if (this.f14447t) {
            return;
        }
        this.f14447t = true;
        this.f14445e.S(this);
    }

    @Override // o.AbstractC1019a
    public final View b() {
        WeakReference weakReference = this.f14446f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // p.j
    public final void c(p.l lVar) {
        i();
        C1120k c1120k = this.f14444d.f8601d;
        if (c1120k != null) {
            c1120k.l();
        }
    }

    @Override // o.AbstractC1019a
    public final p.l d() {
        return this.f14448u;
    }

    @Override // o.AbstractC1019a
    public final MenuInflater e() {
        return new h(this.f14444d.getContext());
    }

    @Override // o.AbstractC1019a
    public final CharSequence f() {
        return this.f14444d.getSubtitle();
    }

    @Override // p.j
    public final boolean g(p.l lVar, MenuItem menuItem) {
        return ((C0938V) this.f14445e.f9451b).q(this, menuItem);
    }

    @Override // o.AbstractC1019a
    public final CharSequence h() {
        return this.f14444d.getTitle();
    }

    @Override // o.AbstractC1019a
    public final void i() {
        this.f14445e.W(this, this.f14448u);
    }

    @Override // o.AbstractC1019a
    public final boolean j() {
        return this.f14444d.f8596F;
    }

    @Override // o.AbstractC1019a
    public final void k(View view) {
        this.f14444d.setCustomView(view);
        this.f14446f = view != null ? new WeakReference(view) : null;
    }

    @Override // o.AbstractC1019a
    public final void l(int i9) {
        m(this.f14443c.getString(i9));
    }

    @Override // o.AbstractC1019a
    public final void m(CharSequence charSequence) {
        this.f14444d.setSubtitle(charSequence);
    }

    @Override // o.AbstractC1019a
    public final void n(int i9) {
        o(this.f14443c.getString(i9));
    }

    @Override // o.AbstractC1019a
    public final void o(CharSequence charSequence) {
        this.f14444d.setTitle(charSequence);
    }

    @Override // o.AbstractC1019a
    public final void p(boolean z8) {
        this.f14436b = z8;
        this.f14444d.setTitleOptional(z8);
    }
}
