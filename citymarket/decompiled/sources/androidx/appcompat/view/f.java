package androidx.appcompat.view;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.b;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.o;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class f extends ActionMode {

    /* renamed from: a, reason: collision with root package name */
    final Context f1231a;

    /* renamed from: b, reason: collision with root package name */
    final b f1232b;

    public static class a implements b.a {

        /* renamed from: a, reason: collision with root package name */
        final ActionMode.Callback f1233a;

        /* renamed from: b, reason: collision with root package name */
        final Context f1234b;

        /* renamed from: c, reason: collision with root package name */
        final ArrayList f1235c = new ArrayList();

        /* renamed from: d, reason: collision with root package name */
        final androidx.collection.g f1236d = new androidx.collection.g();

        public a(Context context, ActionMode.Callback callback) {
            this.f1234b = context;
            this.f1233a = callback;
        }

        private Menu f(Menu menu) {
            Menu menu2 = (Menu) this.f1236d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            o oVar = new o(this.f1234b, (x.a) menu);
            this.f1236d.put(menu, oVar);
            return oVar;
        }

        @Override // androidx.appcompat.view.b.a
        public void a(b bVar) {
            this.f1233a.onDestroyActionMode(e(bVar));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(b bVar, Menu menu) {
            return this.f1233a.onCreateActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(b bVar, Menu menu) {
            return this.f1233a.onPrepareActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean d(b bVar, MenuItem menuItem) {
            return this.f1233a.onActionItemClicked(e(bVar), new j(this.f1234b, (x.b) menuItem));
        }

        public ActionMode e(b bVar) {
            int size = this.f1235c.size();
            for (int i10 = 0; i10 < size; i10++) {
                f fVar = (f) this.f1235c.get(i10);
                if (fVar != null && fVar.f1232b == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.f1234b, bVar);
            this.f1235c.add(fVar2);
            return fVar2;
        }
    }

    public f(Context context, b bVar) {
        this.f1231a = context;
        this.f1232b = bVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f1232b.a();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f1232b.b();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new o(this.f1231a, (x.a) this.f1232b.c());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f1232b.d();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f1232b.e();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f1232b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f1232b.g();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f1232b.h();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f1232b.i();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f1232b.j();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f1232b.k(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i10) {
        this.f1232b.l(i10);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f1232b.n(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i10) {
        this.f1232b.o(i10);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z10) {
        this.f1232b.q(z10);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f1232b.m(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f1232b.p(charSequence);
    }
}
