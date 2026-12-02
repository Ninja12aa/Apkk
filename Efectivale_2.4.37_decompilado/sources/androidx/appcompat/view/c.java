package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c extends ActionMode implements MenuBuilder.Callback {

    /* renamed from: f, reason: collision with root package name */
    private Context f854f;

    /* renamed from: g, reason: collision with root package name */
    private ActionBarContextView f855g;

    /* renamed from: h, reason: collision with root package name */
    private ActionMode.Callback f856h;

    /* renamed from: i, reason: collision with root package name */
    private WeakReference f857i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f858j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f859k;

    /* renamed from: l, reason: collision with root package name */
    private MenuBuilder f860l;

    public c(Context context, ActionBarContextView actionBarContextView, ActionMode.Callback callback, boolean z6) {
        this.f854f = context;
        this.f855g = actionBarContextView;
        this.f856h = callback;
        MenuBuilder W = new MenuBuilder(actionBarContextView.getContext()).W(1);
        this.f860l = W;
        W.V(this);
        this.f859k = z6;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    public boolean a(MenuBuilder menuBuilder, MenuItem menuItem) {
        return this.f856h.d(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    public void b(MenuBuilder menuBuilder) {
        k();
        this.f855g.l();
    }

    @Override // androidx.appcompat.view.ActionMode
    public void c() {
        if (this.f858j) {
            return;
        }
        this.f858j = true;
        this.f856h.a(this);
    }

    @Override // androidx.appcompat.view.ActionMode
    public View d() {
        WeakReference weakReference = this.f857i;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.ActionMode
    public Menu e() {
        return this.f860l;
    }

    @Override // androidx.appcompat.view.ActionMode
    public MenuInflater f() {
        return new e(this.f855g.getContext());
    }

    @Override // androidx.appcompat.view.ActionMode
    public CharSequence g() {
        return this.f855g.getSubtitle();
    }

    @Override // androidx.appcompat.view.ActionMode
    public CharSequence i() {
        return this.f855g.getTitle();
    }

    @Override // androidx.appcompat.view.ActionMode
    public void k() {
        this.f856h.c(this, this.f860l);
    }

    @Override // androidx.appcompat.view.ActionMode
    public boolean l() {
        return this.f855g.j();
    }

    @Override // androidx.appcompat.view.ActionMode
    public void m(View view) {
        WeakReference weakReference;
        this.f855g.setCustomView(view);
        if (view != null) {
            weakReference = new WeakReference(view);
        } else {
            weakReference = null;
        }
        this.f857i = weakReference;
    }

    @Override // androidx.appcompat.view.ActionMode
    public void n(int i6) {
        o(this.f854f.getString(i6));
    }

    @Override // androidx.appcompat.view.ActionMode
    public void o(CharSequence charSequence) {
        this.f855g.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.ActionMode
    public void q(int i6) {
        r(this.f854f.getString(i6));
    }

    @Override // androidx.appcompat.view.ActionMode
    public void r(CharSequence charSequence) {
        this.f855g.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.ActionMode
    public void s(boolean z6) {
        super.s(z6);
        this.f855g.setTitleOptional(z6);
    }
}
