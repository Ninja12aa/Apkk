package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.b;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class e extends b implements g.a {

    /* renamed from: c, reason: collision with root package name */
    private Context f1224c;

    /* renamed from: d, reason: collision with root package name */
    private ActionBarContextView f1225d;

    /* renamed from: e, reason: collision with root package name */
    private b.a f1226e;

    /* renamed from: f, reason: collision with root package name */
    private WeakReference f1227f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f1228g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f1229h;

    /* renamed from: i, reason: collision with root package name */
    private androidx.appcompat.view.menu.g f1230i;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z10) {
        this.f1224c = context;
        this.f1225d = actionBarContextView;
        this.f1226e = aVar;
        androidx.appcompat.view.menu.g defaultShowAsAction = new androidx.appcompat.view.menu.g(actionBarContextView.getContext()).setDefaultShowAsAction(1);
        this.f1230i = defaultShowAsAction;
        defaultShowAsAction.setCallback(this);
        this.f1229h = z10;
    }

    @Override // androidx.appcompat.view.b
    public void a() {
        if (this.f1228g) {
            return;
        }
        this.f1228g = true;
        this.f1226e.a(this);
    }

    @Override // androidx.appcompat.view.b
    public View b() {
        WeakReference weakReference = this.f1227f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.b
    public Menu c() {
        return this.f1230i;
    }

    @Override // androidx.appcompat.view.b
    public MenuInflater d() {
        return new g(this.f1225d.getContext());
    }

    @Override // androidx.appcompat.view.b
    public CharSequence e() {
        return this.f1225d.getSubtitle();
    }

    @Override // androidx.appcompat.view.b
    public CharSequence g() {
        return this.f1225d.getTitle();
    }

    @Override // androidx.appcompat.view.b
    public void i() {
        this.f1226e.c(this, this.f1230i);
    }

    @Override // androidx.appcompat.view.b
    public boolean j() {
        return this.f1225d.j();
    }

    @Override // androidx.appcompat.view.b
    public void k(View view) {
        this.f1225d.setCustomView(view);
        this.f1227f = view != null ? new WeakReference(view) : null;
    }

    @Override // androidx.appcompat.view.b
    public void l(int i10) {
        m(this.f1224c.getString(i10));
    }

    @Override // androidx.appcompat.view.b
    public void m(CharSequence charSequence) {
        this.f1225d.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void o(int i10) {
        p(this.f1224c.getString(i10));
    }

    @Override // androidx.appcompat.view.menu.g.a
    public boolean onMenuItemSelected(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
        return this.f1226e.d(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.g.a
    public void onMenuModeChange(androidx.appcompat.view.menu.g gVar) {
        i();
        this.f1225d.l();
    }

    @Override // androidx.appcompat.view.b
    public void p(CharSequence charSequence) {
        this.f1225d.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void q(boolean z10) {
        super.q(z10);
        this.f1225d.setTitleOptional(z10);
    }
}
