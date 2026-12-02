package androidx.appcompat.view;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.k;
import androidx.core.internal.view.SupportMenu;
import androidx.core.internal.view.SupportMenuItem;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class d extends android.view.ActionMode {

    /* renamed from: a, reason: collision with root package name */
    final Context f861a;

    /* renamed from: b, reason: collision with root package name */
    final ActionMode f862b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a implements ActionMode.Callback {

        /* renamed from: a, reason: collision with root package name */
        final ActionMode.Callback f863a;

        /* renamed from: b, reason: collision with root package name */
        final Context f864b;

        /* renamed from: c, reason: collision with root package name */
        final ArrayList f865c = new ArrayList();

        /* renamed from: d, reason: collision with root package name */
        final k.g f866d = new k.g();

        public a(Context context, ActionMode.Callback callback) {
            this.f864b = context;
            this.f863a = callback;
        }

        private Menu f(Menu menu) {
            Menu menu2 = (Menu) this.f866d.get(menu);
            if (menu2 == null) {
                k kVar = new k(this.f864b, (SupportMenu) menu);
                this.f866d.put(menu, kVar);
                return kVar;
            }
            return menu2;
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        public void a(ActionMode actionMode) {
            this.f863a.onDestroyActionMode(e(actionMode));
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        public boolean b(ActionMode actionMode, Menu menu) {
            return this.f863a.onCreateActionMode(e(actionMode), f(menu));
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        public boolean c(ActionMode actionMode, Menu menu) {
            return this.f863a.onPrepareActionMode(e(actionMode), f(menu));
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        public boolean d(ActionMode actionMode, MenuItem menuItem) {
            return this.f863a.onActionItemClicked(e(actionMode), new h(this.f864b, (SupportMenuItem) menuItem));
        }

        public android.view.ActionMode e(ActionMode actionMode) {
            int size = this.f865c.size();
            for (int i6 = 0; i6 < size; i6++) {
                d dVar = (d) this.f865c.get(i6);
                if (dVar != null && dVar.f862b == actionMode) {
                    return dVar;
                }
            }
            d dVar2 = new d(this.f864b, actionMode);
            this.f865c.add(dVar2);
            return dVar2;
        }
    }

    public d(Context context, ActionMode actionMode) {
        this.f861a = context;
        this.f862b = actionMode;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f862b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f862b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new k(this.f861a, (SupportMenu) this.f862b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f862b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f862b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f862b.h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f862b.i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f862b.j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f862b.k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f862b.l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f862b.m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f862b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f862b.p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f862b.r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z6) {
        this.f862b.s(z6);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i6) {
        this.f862b.n(i6);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i6) {
        this.f862b.q(i6);
    }
}
